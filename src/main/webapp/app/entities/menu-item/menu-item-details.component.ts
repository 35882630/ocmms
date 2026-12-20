import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IMenuItem } from '@/shared/model/menu-item.model';

import MenuItemService from './menu-item.service';

export default defineComponent({
  name: 'MenuItemDetails',
  setup() {
    const dateFormat = useDateFormat();
    const menuItemService = inject('menuItemService', () => new MenuItemService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const menuItem: Ref<IMenuItem> = ref({});

    const retrieveMenuItem = async menuItemId => {
      try {
        const res = await menuItemService().find(menuItemId);
        menuItem.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.menuItemId) {
      retrieveMenuItem(route.params.menuItemId);
    }

    return {
      ...dateFormat,
      menuItem,

      previousState,
      t$: useI18n().t,
    };
  },
});
