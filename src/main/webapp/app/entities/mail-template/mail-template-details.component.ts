import { type Ref, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';
import { type IMailTemplate } from '@/shared/model/mail-template.model';

import MailTemplateService from './mail-template.service';

export default defineComponent({
  name: 'MailTemplateDetails',
  setup() {
    const dateFormat = useDateFormat();
    const mailTemplateService = inject('mailTemplateService', () => new MailTemplateService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);
    const mailTemplate: Ref<IMailTemplate> = ref({});

    const retrieveMailTemplate = async mailTemplateId => {
      try {
        const res = await mailTemplateService().find(mailTemplateId);
        mailTemplate.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.mailTemplateId) {
      retrieveMailTemplate(route.params.mailTemplateId);
    }

    return {
      ...dateFormat,
      mailTemplate,

      previousState,
      t$: useI18n().t,
    };
  },
});
