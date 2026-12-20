import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import MailTemplateService from '@/entities/mail-template/mail-template.service';
import ReportDefineService from '@/entities/report-define/report-define.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IMailTemplate } from '@/shared/model/mail-template.model';
import { type IReportDefine } from '@/shared/model/report-define.model';
import { type IReportTemplate, ReportTemplate } from '@/shared/model/report-template.model';

import ReportTemplateService from './report-template.service';

export default defineComponent({
  name: 'ReportTemplateUpdate',
  setup() {
    const reportTemplateService = inject('reportTemplateService', () => new ReportTemplateService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const reportTemplate: Ref<IReportTemplate> = ref(new ReportTemplate());

    const mailTemplateService = inject('mailTemplateService', () => new MailTemplateService());

    const mailTemplates: Ref<IMailTemplate[]> = ref([]);

    const reportDefineService = inject('reportDefineService', () => new ReportDefineService());

    const reportDefines: Ref<IReportDefine[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveReportTemplate = async reportTemplateId => {
      try {
        const res = await reportTemplateService().find(reportTemplateId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        reportTemplate.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.reportTemplateId) {
      retrieveReportTemplate(route.params.reportTemplateId);
    }

    const initRelationships = () => {
      mailTemplateService()
        .retrieve()
        .then(res => {
          mailTemplates.value = res.data;
        });
      reportDefineService()
        .retrieve()
        .then(res => {
          reportDefines.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      entityName: {},
      description: {},
      parameters: {},
      sqlQuery: {},
      reportTemplate: {},
      title: {},
      subReport: {},
      subReportEntityName: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      mailTemplates: {},
      reportDefines: {},
    };
    const v$ = useVuelidate(validationRules, reportTemplate as any);
    v$.value.$validate();

    return {
      reportTemplateService,
      alertService,
      reportTemplate,
      previousState,
      isSaving,
      currentLanguage,
      mailTemplates,
      reportDefines,
      v$,
      ...useDateFormat({ entityRef: reportTemplate }),
      t$,
    };
  },
  created(): void {
    this.reportTemplate.mailTemplates = [];
    this.reportTemplate.reportDefines = [];
  },
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.reportTemplate.id) {
        this.reportTemplateService()
          .update(this.reportTemplate)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.reportTemplate.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.reportTemplateService()
          .create(this.reportTemplate)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.reportTemplate.created', { param: param.id }).toString());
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
