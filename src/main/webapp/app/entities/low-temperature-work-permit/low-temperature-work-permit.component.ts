import { type Ref, defineComponent, inject, onMounted, ref, watch } from 'vue';
import { useI18n } from 'vue-i18n';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type ILowTemperatureWorkPermit } from '@/shared/model/low-temperature-work-permit.model';

import LowTemperatureWorkPermitService from './low-temperature-work-permit.service';

export default defineComponent({
  name: 'LowTemperatureWorkPermit',
  setup() {
    const { t: t$ } = useI18n();
    const dateFormat = useDateFormat();
    const lowTemperatureWorkPermitService = inject('lowTemperatureWorkPermitService', () => new LowTemperatureWorkPermitService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const itemsPerPage = ref(20);
    const queryCount: Ref<number> = ref(null);
    const page: Ref<number> = ref(1);
    const propOrder = ref('id');
    const reverse = ref(false);
    const totalItems = ref(0);

    const lowTemperatureWorkPermits: Ref<ILowTemperatureWorkPermit[]> = ref([]);

    const isFetching = ref(false);

    const clear = () => {
      page.value = 1;
    };

    const sort = (): Array<any> => {
      const result = [`${propOrder.value},${reverse.value ? 'desc' : 'asc'}`];
      if (propOrder.value !== 'id') {
        result.push('id');
      }
      return result;
    };

    const retrieveLowTemperatureWorkPermits = async () => {
      isFetching.value = true;
      try {
        const paginationQuery = {
          page: page.value - 1,
          size: itemsPerPage.value,
          sort: sort(),
        };
        const res = await lowTemperatureWorkPermitService().retrieve(paginationQuery);
        totalItems.value = Number(res.headers['x-total-count']);
        queryCount.value = totalItems.value;
        lowTemperatureWorkPermits.value = res.data;
      } catch (err) {
        alertService.showHttpError(err.response);
      } finally {
        isFetching.value = false;
      }
    };

    const handleSyncList = () => {
      retrieveLowTemperatureWorkPermits();
    };

    onMounted(async () => {
      await retrieveLowTemperatureWorkPermits();
    });

    const removeId: Ref<number> = ref(null);
    const removeEntity = ref<any>(null);
    const prepareRemove = (instance: ILowTemperatureWorkPermit) => {
      removeId.value = instance.id;
      removeEntity.value.show();
    };
    const closeDialog = () => {
      removeEntity.value.hide();
    };
    const removeLowTemperatureWorkPermit = async () => {
      try {
        await lowTemperatureWorkPermitService().delete(removeId.value);
        const message = t$('ocmmsApp.lowTemperatureWorkPermit.deleted', { param: removeId.value }).toString();
        alertService.showInfo(message, { variant: 'danger' });
        removeId.value = null;
        retrieveLowTemperatureWorkPermits();
        closeDialog();
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    const changeOrder = (newOrder: string) => {
      if (propOrder.value === newOrder) {
        reverse.value = !reverse.value;
      } else {
        reverse.value = false;
      }
      propOrder.value = newOrder;
    };

    // Whenever order changes, reset the pagination
    watch([propOrder, reverse], async () => {
      if (page.value === 1) {
        // first page, retrieve new data
        await retrieveLowTemperatureWorkPermits();
      } else {
        // reset the pagination
        clear();
      }
    });

    // Whenever page changes, switch to the new page.
    watch(page, async () => {
      await retrieveLowTemperatureWorkPermits();
    });

    return {
      lowTemperatureWorkPermits,
      handleSyncList,
      isFetching,
      retrieveLowTemperatureWorkPermits,
      clear,
      ...dateFormat,
      removeId,
      removeEntity,
      prepareRemove,
      closeDialog,
      removeLowTemperatureWorkPermit,
      itemsPerPage,
      queryCount,
      page,
      propOrder,
      reverse,
      totalItems,
      changeOrder,
      t$,
    };
  },
});
