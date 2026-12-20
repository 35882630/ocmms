import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IMenuItem, MenuItem } from '@/shared/model/menu-item.model';

import MenuItemService from './menu-item.service';

export default defineComponent({
  name: 'MenuItemUpdate',
  setup() {
    const menuItemService = inject('menuItemService', () => new MenuItemService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const menuItem: Ref<IMenuItem> = ref(new MenuItem());

    const menuItems: Ref<IMenuItem[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveMenuItem = async menuItemId => {
      try {
        const res = await menuItemService().find(menuItemId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        menuItem.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.menuItemId) {
      retrieveMenuItem(route.params.menuItemId);
    }

    const initRelationships = () => {
      menuItemService()
        .retrieve()
        .then(res => {
          menuItems.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      path: {},
      labelKey: {},
      authorities: {},
      displayOrder: {},
      newWindow: {},
      active: {},
      code: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      menuItem: {},
      menuItemses: {},
    };
    const v$ = useVuelidate(validationRules, menuItem as any);
    v$.value.$validate();

    return {
      menuItemService,
      alertService,
      menuItem,
      previousState,
      isSaving,
      currentLanguage,
      menuItems,
      v$,
      ...useDateFormat({ entityRef: menuItem }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.menuItem.id) {
        this.menuItemService()
          .update(this.menuItem)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.menuItem.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.menuItemService()
          .create(this.menuItem)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.menuItem.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
