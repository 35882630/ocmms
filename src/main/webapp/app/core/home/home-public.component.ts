import { defineComponent, inject, onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';

import { useLoginModal } from '@/account/login-modal';
import { useDateFormat } from '@/shared/composables';

import HomeDashboardService, { type IHomeNotice } from './home-dashboard.service';

export default defineComponent({
  name: 'PublicHome',
  setup() {
    const { t: t$ } = useI18n();
    const { showLogin } = useLoginModal();
    const { formatDateShort } = useDateFormat();
    const dashboardService = inject<HomeDashboardService>('homeDashboardService', () => new HomeDashboardService(), true);

    const notices = ref<IHomeNotice[]>([]);
    const isLoading = ref(true);
    const loadError = ref(false);

    const loadNotices = async () => {
      isLoading.value = true;
      loadError.value = false;
      try {
        notices.value = await dashboardService.getPublicNotices();
      } catch {
        loadError.value = true;
      } finally {
        isLoading.value = false;
      }
    };

    onMounted(loadNotices);

    return {
      notices,
      isLoading,
      loadError,
      loadNotices,
      showLogin,
      formatDateShort,
      t$,
    };
  },
});
