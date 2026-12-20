import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import ReportTemplateService from '@/entities/report-template/report-template.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IMailTemplate, MailTemplate } from '@/shared/model/mail-template.model';
import { type IReportTemplate } from '@/shared/model/report-template.model';

import MailTemplateService from './mail-template.service';

export default defineComponent({
  name: 'MailTemplateUpdate',
  setup() {
    const mailTemplateService = inject('mailTemplateService', () => new MailTemplateService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const mailTemplate: Ref<IMailTemplate> = ref(new MailTemplate());

    const reportTemplateService = inject('reportTemplateService', () => new ReportTemplateService());

    const reportTemplates: Ref<IReportTemplate[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveMailTemplate = async mailTemplateId => {
      try {
        const res = await mailTemplateService().find(mailTemplateId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        mailTemplate.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.mailTemplateId) {
      retrieveMailTemplate(route.params.mailTemplateId);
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
      content: {},
      title: {},
      template: {},
      name: {},
      recepientAddress: {},
      copyAddress: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      reportTemplates: {},
    };
    const v$ = useVuelidate(validationRules, mailTemplate as any);
    v$.value.$validate();

    return {
      mailTemplateService,
      alertService,
      mailTemplate,
      previousState,
      isSaving,
      currentLanguage,
      reportTemplates,
      v$,
      ...useDateFormat({ entityRef: mailTemplate }),
      t$,
    };
  },
  created(): void {
    this.mailTemplate.reportTemplates = [];
  },
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.mailTemplate.id) {
        this.mailTemplateService()
          .update(this.mailTemplate)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.mailTemplate.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.mailTemplateService()
          .create(this.mailTemplate)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.mailTemplate.created', { param: param.id }).toString());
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
