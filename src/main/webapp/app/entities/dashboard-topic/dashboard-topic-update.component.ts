import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { DashboardTopic, type IDashboardTopic } from '@/shared/model/dashboard-topic.model';
import { Topic } from '@/shared/model/enumerations/topic.model';

import DashboardTopicService from './dashboard-topic.service';

export default defineComponent({
  name: 'DashboardTopicUpdate',
  setup() {
    const dashboardTopicService = inject('dashboardTopicService', () => new DashboardTopicService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const dashboardTopic: Ref<IDashboardTopic> = ref(new DashboardTopic());
    const topicValues: Ref<string[]> = ref(Object.keys(Topic));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveDashboardTopic = async dashboardTopicId => {
      try {
        const res = await dashboardTopicService().find(dashboardTopicId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        dashboardTopic.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.dashboardTopicId) {
      retrieveDashboardTopic(route.params.dashboardTopicId);
    }

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      title: {},
      department: {},
      description: {},
      topic: {},
      enabled: {},
      cronExpression: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
    };
    const v$ = useVuelidate(validationRules, dashboardTopic as any);
    v$.value.$validate();

    return {
      dashboardTopicService,
      alertService,
      dashboardTopic,
      previousState,
      topicValues,
      isSaving,
      currentLanguage,
      v$,
      ...useDateFormat({ entityRef: dashboardTopic }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.dashboardTopic.id) {
        this.dashboardTopicService()
          .update(this.dashboardTopic)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.dashboardTopic.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.dashboardTopicService()
          .create(this.dashboardTopic)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.dashboardTopic.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
