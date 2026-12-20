import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import DashboardSubTopicService from '@/entities/dashboard-sub-topic/dashboard-sub-topic.service';
import UnitOfMeasureService from '@/entities/unit-of-measure/unit-of-measure.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IDashboardSubTopic } from '@/shared/model/dashboard-sub-topic.model';
import { EffectiveCapability, type IEffectiveCapability } from '@/shared/model/effective-capability.model';
import { type IUnitOfMeasure } from '@/shared/model/unit-of-measure.model';

import EffectiveCapabilityService from './effective-capability.service';

export default defineComponent({
  name: 'EffectiveCapabilityUpdate',
  setup() {
    const effectiveCapabilityService = inject('effectiveCapabilityService', () => new EffectiveCapabilityService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const effectiveCapability: Ref<IEffectiveCapability> = ref(new EffectiveCapability());

    const unitOfMeasureService = inject('unitOfMeasureService', () => new UnitOfMeasureService());

    const unitOfMeasures: Ref<IUnitOfMeasure[]> = ref([]);

    const dashboardSubTopicService = inject('dashboardSubTopicService', () => new DashboardSubTopicService());

    const dashboardSubTopics: Ref<IDashboardSubTopic[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveEffectiveCapability = async effectiveCapabilityId => {
      try {
        const res = await effectiveCapabilityService().find(effectiveCapabilityId);
        res.dataRecordTime = new Date(res.dataRecordTime);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        effectiveCapability.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.effectiveCapabilityId) {
      retrieveEffectiveCapability(route.params.effectiveCapabilityId);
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
    const v$ = useVuelidate(validationRules, effectiveCapability as any);
    v$.value.$validate();

    return {
      effectiveCapabilityService,
      alertService,
      effectiveCapability,
      previousState,
      isSaving,
      currentLanguage,
      unitOfMeasures,
      dashboardSubTopics,
      v$,
      ...useDateFormat({ entityRef: effectiveCapability }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.effectiveCapability.id) {
        this.effectiveCapabilityService()
          .update(this.effectiveCapability)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.effectiveCapability.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.effectiveCapabilityService()
          .create(this.effectiveCapability)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.effectiveCapability.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
