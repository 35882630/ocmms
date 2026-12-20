import { type Ref, computed, defineComponent, inject, ref, watch } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRouter } from 'vue-router';

import { storeToRefs } from 'pinia';

import { BOffcanvas } from 'bootstrap-vue-next';
import axios from 'axios';
import type AccountService from '@/account/account.service';
import { useLoginModal } from '@/account/login-modal';
import languages from '@/shared/config/languages';
import { AUTHENTICATION_TOKEN_KEY } from '@/shared/jhipster/constants';
import { useAlertService } from '@/shared/alert/alert.service';
import { useStore } from '@/store';

import EntityDirectory from './EntityDirectory.vue';
import {
  createEmptyEntityMenuConfiguration,
  filterEntityMenuConfiguration,
  flattenEntityMenuEntries,
  type EntityMenuConfiguration,
} from './entity-menu-data';
import EntityMenuService from './entity-menu.service';

export default defineComponent({
  name: 'JhiNavbar',
  components: {
    BOffcanvas,
    EntityDirectory,
  },
  setup() {
    const { showLogin } = useLoginModal();
    const accountService = inject<AccountService>('accountService');
    const alertService = inject('alertService', () => useAlertService(), true);
    const entityMenuService = inject('entityMenuService', () => new EntityMenuService(), true);
    const { t: translate } = useI18n();
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);
    const changeLanguage = inject<(string) => Promise<void>>('changeLanguage');

    const isActiveLanguage = (key: string) => key === currentLanguage.value;

    const router = useRouter();
    const store = useStore();

    const version = `v${APP_VERSION}`;
    const hasAnyAuthorityValues: Ref = ref({});
    const entityMenuOpen = ref(false);
    const entityMenuConfiguration: Ref<EntityMenuConfiguration> = ref(createEmptyEntityMenuConfiguration());
    let configurationRequest = 0;

    const openAPIEnabled = computed(() => store.activeProfiles.includes('api-docs'));
    const inProduction = computed(() => store.activeProfiles.includes('prod'));
    const { authenticated, account } = storeToRefs(store);
    const visibleEntityMenuConfiguration = computed(() =>
      filterEntityMenuConfiguration(entityMenuConfiguration.value, account.value?.authorities ?? []),
    );
    const visibleEntityMenuEntries = computed(() => flattenEntityMenuEntries(visibleEntityMenuConfiguration.value));

    watch(
      () => [authenticated.value, account.value?.authorities?.join(',')],
      async ([isAuthenticated]) => {
        const request = ++configurationRequest;
        if (!isAuthenticated) {
          entityMenuConfiguration.value = createEmptyEntityMenuConfiguration();
          return;
        }

        try {
          const configuration = await entityMenuService.getVisibleConfiguration();
          if (request === configurationRequest) {
            entityMenuConfiguration.value = configuration;
          }
        } catch (error) {
          if (request === configurationRequest) {
            entityMenuConfiguration.value = createEmptyEntityMenuConfiguration();
            if (axios.isAxiosError(error)) {
              alertService.showHttpError(error.response ?? { status: 0 });
            } else {
              alertService.showError(translate('global.entityMenuManagement.requestFailed').toString());
            }
          }
        }
      },
      { immediate: true },
    );

    const subIsActive = (input: string | string[]) => {
      const paths = Array.isArray(input) ? input : [input];
      // current path starts with this path string
      return paths.some(path => router.currentRoute.value.path.startsWith(path));
    };

    const logout = async () => {
      localStorage.removeItem(AUTHENTICATION_TOKEN_KEY);
      sessionStorage.removeItem(AUTHENTICATION_TOKEN_KEY);
      store.logout();
      if (router.currentRoute.value.path !== '/') {
        await router.push('/');
      }
    };

    return {
      logout,
      subIsActive,
      accountService,
      showLogin,
      changeLanguage,
      languages: languages(),
      isActiveLanguage,
      version,
      currentLanguage,
      hasAnyAuthorityValues,
      openAPIEnabled,
      inProduction,
      entityMenuOpen,
      visibleEntityMenuConfiguration,
      visibleEntityMenuEntries,
      authenticated,
      t$: translate,
    };
  },
  methods: {
    hasAnyAuthority(authorities: any): boolean {
      this.accountService.hasAnyAuthorityAndCheckAuth(authorities).then(value => {
        if (this.hasAnyAuthorityValues[authorities] !== value) {
          this.hasAnyAuthorityValues = { ...this.hasAnyAuthorityValues, [authorities]: value };
        }
      });
      return this.hasAnyAuthorityValues[authorities] ?? false;
    },
  },
});
