import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import DashboardSubTopicService from '@/entities/dashboard-sub-topic/dashboard-sub-topic.service';
import UnitOfMeasureService from '@/entities/unit-of-measure/unit-of-measure.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IDashboardSubTopic } from '@/shared/model/dashboard-sub-topic.model';
import { type IQualityIssue, QualityIssue } from '@/shared/model/quality-issue.model';
import { type IUnitOfMeasure } from '@/shared/model/unit-of-measure.model';

import QualityIssueService from './quality-issue.service';

export default defineComponent({
  name: 'QualityIssueUpdate',
  setup() {
    const qualityIssueService = inject('qualityIssueService', () => new QualityIssueService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const qualityIssue: Ref<IQualityIssue> = ref(new QualityIssue());

    const unitOfMeasureService = inject('unitOfMeasureService', () => new UnitOfMeasureService());

    const unitOfMeasures: Ref<IUnitOfMeasure[]> = ref([]);

    const dashboardSubTopicService = inject('dashboardSubTopicService', () => new DashboardSubTopicService());

    const dashboardSubTopics: Ref<IDashboardSubTopic[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveQualityIssue = async qualityIssueId => {
      try {
        const res = await qualityIssueService().find(qualityIssueId);
        res.dataRecordTime = new Date(res.dataRecordTime);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        qualityIssue.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.qualityIssueId) {
      retrieveQualityIssue(route.params.qualityIssueId);
    }

    const initRelationships = () => {
      unitOfMeasureService()
        .retrieve()
        .then(res => {
          unitOfMeasures.value = res.data;
        });
      dashboardSubTopicService()
        .retrieve()
        .then(res => {
          dashboardSubTopics.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      dataRecordTime: {},
      resultValue: {},
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      uom: {},
      dashboardSubTopic: {},
    };
    const v$ = useVuelidate(validationRules, qualityIssue as any);
    v$.value.$validate();

    return {
      qualityIssueService,
      alertService,
      qualityIssue,
      previousState,
      isSaving,
      currentLanguage,
      unitOfMeasures,
      dashboardSubTopics,
      v$,
      ...useDateFormat({ entityRef: qualityIssue }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.qualityIssue.id) {
        this.qualityIssueService()
          .update(this.qualityIssue)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.qualityIssue.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.qualityIssueService()
          .create(this.qualityIssue)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.qualityIssue.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
