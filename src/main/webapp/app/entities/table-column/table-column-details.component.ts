import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type ITableColumn } from '@/shared/model/table-column.model';

import TableColumnService from './table-column.service';

export default defineComponent({
  name: 'TableColumnDetails',
  setup() {
    const dateFormat = useDateFormat();
    const tableColumnService = inject('tableColumnService', () => new TableColumnService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const tableColumn: Ref<ITableColumn> = ref({});

    const retrieveTableColumn = async tableColumnId => {
      try {
        const res = await tableColumnService().find(tableColumnId);
        tableColumn.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.tableColumnId) {
      retrieveTableColumn(route.params.tableColumnId);
    }

    return {
      ...dateFormat,
      tableColumn,

      previousState,
      t$: useI18n().t,
    };
  },
});
