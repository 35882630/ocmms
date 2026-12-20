import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import ReportTemplateService from '@/entities/report-template/report-template.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IReportDefine, ReportDefine } from '@/shared/model/report-define.model';
import { type IReportTemplate } from '@/shared/model/report-template.model';

import ReportDefineService from './report-define.service';

export default defineComponent({
  name: 'ReportDefineUpdate',
  setup() {
    const reportDefineService = inject('reportDefineService', () => new ReportDefineService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const reportDefine: Ref<IReportDefine> = ref(new ReportDefine());

    const reportTemplateService = inject('reportTemplateService', () => new ReportTemplateService());

    const reportTemplates: Ref<IReportTemplate[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveReportDefine = async reportDefineId => {
      try {
        const res = await reportDefineService().find(reportDefineId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        reportDefine.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.reportDefineId) {
      retrieveReportDefine(route.params.reportDefineId);
    }

    const initRelationships = () => {
      reportTemplateService()
        .retrieve()
        .then(res => {
          reportTemplates.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      name: {},
      parameters: {},
      title: {},
      entityName: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      reportTemplates: {},
    };
    const v$ = useVuelidate(validationRules, reportDefine as any);
    v$.value.$validate();

    return {
      reportDefineService,
      alertService,
      reportDefine,
      previousState,
      isSaving,
      currentLanguage,
      reportTemplates,
      v$,
      ...useDateFormat({ entityRef: reportDefine }),
      t$,
    };
  },
  created(): void {
    this.reportDefine.reportTemplates = [];
  },
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.reportDefine.id) {
        this.reportDefineService()
          .update(this.reportDefine)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.reportDefine.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.reportDefineService()
          .create(this.reportDefine)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.reportDefine.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },

    getSelected(selectedVals, option, pkField = 'id'): any {
      if (selectedVals) {
        return selectedVals.find(value => option[pkField] === value[pkField]) ?? option;
      }
      return option;
    },
  },
});
