import { type Ref, defineComponent, inject, onMounted, ref, watch } from 'vue';
import { useI18n } from 'vue-i18n';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IWorkPermitRiskAnalysis } from '@/shared/model/work-permit-risk-analysis.model';

import WorkPermitRiskAnalysisService from './work-permit-risk-analysis.service';

export default defineComponent({
  name: 'WorkPermitRiskAnalysis',
  setup() {
    const { t: t$ } = useI18n();
    const dateFormat = useDateFormat();
    const workPermitRiskAnalysisService = inject('workPermitRiskAnalysisService', () => new WorkPermitRiskAnalysisService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const itemsPerPage = ref(20);
    const queryCount: Ref<number> = ref(null);
    const page: Ref<number> = ref(1);
    const propOrder = ref('id');
    const reverse = ref(false);
    const totalItems = ref(0);

    const workPermitRiskAnalyses: Ref<IWorkPermitRiskAnalysis[]> = ref([]);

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

    const retrieveWorkPermitRiskAnalysiss = async () => {
      isFetching.value = true;
      try {
        const paginationQuery = {
          page: page.value - 1,
          size: itemsPerPage.value,
          sort: sort(),
        };
        const res = await workPermitRiskAnalysisService().retrieve(paginationQuery);
        totalItems.value = Number(res.headers['x-total-count']);
        queryCount.value = totalItems.value;
        workPermitRiskAnalyses.value = res.data;
      } catch (err) {
        alertService.showHttpError(err.response);
      } finally {
        isFetching.value = false;
      }
    };

    const handleSyncList = () => {
      retrieveWorkPermitRiskAnalysiss();
    };

    onMounted(async () => {
      await retrieveWorkPermitRiskAnalysiss();
    });

    const removeId: Ref<number> = ref(null);
    const removeEntity = ref<any>(null);
    const prepareRemove = (instance: IWorkPermitRiskAnalysis) => {
      removeId.value = instance.id;
      removeEntity.value.show();
    };
    const closeDialog = () => {
      removeEntity.value.hide();
    };
    const removeWorkPermitRiskAnalysis = async () => {
      try {
        await workPermitRiskAnalysisService().delete(removeId.value);
        const message = t$('ocmmsApp.workPermitRiskAnalysis.deleted', { param: removeId.value }).toString();
        alertService.showInfo(message, { variant: 'danger' });
        removeId.value = null;
        retrieveWorkPermitRiskAnalysiss();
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
        await retrieveWorkPermitRiskAnalysiss();
      } else {
        // reset the pagination
        clear();
      }
    });

    // Whenever page changes, switch to the new page.
    watch(page, async () => {
      await retrieveWorkPermitRiskAnalysiss();
    });

    return {
      workPermitRiskAnalyses,
      handleSyncList,
      isFetching,
      retrieveWorkPermitRiskAnalysiss,
      clear,
      ...dateFormat,
      removeId,
      removeEntity,
      prepareRemove,
      closeDialog,
      removeWorkPermitRiskAnalysis,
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
