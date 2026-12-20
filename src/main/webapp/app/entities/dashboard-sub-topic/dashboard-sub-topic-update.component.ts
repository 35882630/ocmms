import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import DashboardTopicService from '@/entities/dashboard-topic/dashboard-topic.service';
import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import OtTagConfigurationService from '@/entities/ot-tag-configuration/ot-tag-configuration.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { DashboardSubTopic, type IDashboardSubTopic } from '@/shared/model/dashboard-sub-topic.model';
import { type IDashboardTopic } from '@/shared/model/dashboard-topic.model';
import { ChartType } from '@/shared/model/enumerations/chart-type.model';
import { PeriodType } from '@/shared/model/enumerations/period-type.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IOtTagConfiguration } from '@/shared/model/ot-tag-configuration.model';

import DashboardSubTopicService from './dashboard-sub-topic.service';

export default defineComponent({
  name: 'DashboardSubTopicUpdate',
  setup() {
    const dashboardSubTopicService = inject('dashboardSubTopicService', () => new DashboardSubTopicService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const dashboardSubTopic: Ref<IDashboardSubTopic> = ref(new DashboardSubTopic());

    const dashboardTopicService = inject('dashboardTopicService', () => new DashboardTopicService());

    const dashboardTopics: Ref<IDashboardTopic[]> = ref([]);

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);

    const otTagConfigurationService = inject('otTagConfigurationService', () => new OtTagConfigurationService());

    const otTagConfigurations: Ref<IOtTagConfiguration[]> = ref([]);
    const periodTypeValues: Ref<string[]> = ref(Object.keys(PeriodType));
    const chartTypeValues: Ref<string[]> = ref(Object.keys(ChartType));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveDashboardSubTopic = async dashboardSubTopicId => {
      try {
        const res = await dashboardSubTopicService().find(dashboardSubTopicId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        dashboardSubTopic.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.dashboardSubTopicId) {
      retrieveDashboardSubTopic(route.params.dashboardSubTopicId);
    }

    const initRelationships = () => {
      dashboardTopicService()
        .retrieve()
        .then(res => {
          dashboardTopics.value = res.data;
        });
      organizationMemberService()
        .retrieve()
        .then(res => {
          organizationMembers.value = res.data;
        });
      otTagConfigurationService()
        .retrieve()
        .then(res => {
          otTagConfigurations.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      department: {},
      title: {},
      subTopic: {},
      description: {},
      sequence: {},
      periodCount: {},
      uom: {},
      format: {},
      legend: {},
      enabled: {},
      serviceClass: {},
      periodType: {},
      chartType: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      dashboardTopic: {},
      owner: {},
      otTagName: {},
    };
    const v$ = useVuelidate(validationRules, dashboardSubTopic as any);
    v$.value.$validate();

    return {
      dashboardSubTopicService,
      alertService,
      dashboardSubTopic,
      previousState,
      periodTypeValues,
      chartTypeValues,
      isSaving,
      currentLanguage,
      dashboardTopics,
      organizationMembers,
      otTagConfigurations,
      v$,
      ...useDateFormat({ entityRef: dashboardSubTopic }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.dashboardSubTopic.id) {
        this.dashboardSubTopicService()
          .update(this.dashboardSubTopic)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.dashboardSubTopic.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.dashboardSubTopicService()
          .create(this.dashboardSubTopic)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.dashboardSubTopic.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
