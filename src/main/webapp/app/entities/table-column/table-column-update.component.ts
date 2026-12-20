import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type ITableColumn, TableColumn } from '@/shared/model/table-column.model';

import TableColumnService from './table-column.service';

export default defineComponent({
  name: 'TableColumnUpdate',
  setup() {
    const tableColumnService = inject('tableColumnService', () => new TableColumnService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const tableColumn: Ref<ITableColumn> = ref(new TableColumn());
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveTableColumn = async tableColumnId => {
      try {
        const res = await tableColumnService().find(tableColumnId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        tableColumn.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.tableColumnId) {
      retrieveTableColumn(route.params.tableColumnId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      entityRoute: {},
      tableName: {},
      fieldName: {},
      displayField: {},
      sortField: {},
      labelKey: {},
      sortable: {},
      defaultVisible: {},
      width: {},
      displayOrder: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, tableColumn as any);
    v$.value.$validate();

    return {
      tableColumnService,
      alertService,
      tableColumn,
      previousState,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: tableColumn }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.tableColumn.id) {
        this.tableColumnService()
          .update(this.tableColumn)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.tableColumn.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.tableColumnService()
          .create(this.tableColumn)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.tableColumn.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
