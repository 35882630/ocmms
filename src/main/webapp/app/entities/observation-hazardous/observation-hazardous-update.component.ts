import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import AbcIndicatorService from '@/entities/abc-indicator/abc-indicator.service';
import EquipmentService from '@/entities/equipment/equipment.service';
import FunctionalLocationService from '@/entities/functional-location/functional-location.service';
import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IAbcIndicator } from '@/shared/model/abc-indicator.model';
import { IncidentCategory } from '@/shared/model/enumerations/incident-category.model';
import { IncidentSeverity } from '@/shared/model/enumerations/incident-severity.model';
import { IncidentType } from '@/shared/model/enumerations/incident-type.model';
import { ObservationStatus } from '@/shared/model/enumerations/observation-status.model';
import { type IEquipment } from '@/shared/model/equipment.model';
import { type IFunctionalLocation } from '@/shared/model/functional-location.model';
import { type IObservationHazardous, ObservationHazardous } from '@/shared/model/observation-hazardous.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';

import ObservationHazardousService from './observation-hazardous.service';

export default defineComponent({
  name: 'ObservationHazardousUpdate',
  setup() {
    const observationHazardousService = inject('observationHazardousService', () => new ObservationHazardousService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const observationHazardous: Ref<IObservationHazardous> = ref(new ObservationHazardous());

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);

    const functionalLocationService = inject('functionalLocationService', () => new FunctionalLocationService());

    const functionalLocations: Ref<IFunctionalLocation[]> = ref([]);

    const equipmentService = inject('equipmentService', () => new EquipmentService());

    const equipments: Ref<IEquipment[]> = ref([]);

    const abcIndicatorService = inject('abcIndicatorService', () => new AbcIndicatorService());

    const abcIndicators: Ref<IAbcIndicator[]> = ref([]);
    const incidentSeverityValues: Ref<string[]> = ref(Object.keys(IncidentSeverity));
    const incidentCategoryValues: Ref<string[]> = ref(Object.keys(IncidentCategory));
    const incidentTypeValues: Ref<string[]> = ref(Object.keys(IncidentType));
    const observationStatusValues: Ref<string[]> = ref(Object.keys(ObservationStatus));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveObservationHazardous = async observationHazardousId => {
      try {
        const res = await observationHazardousService().find(observationHazardousId);
        res.observationDateTime = new Date(res.observationDateTime);
        res.plannedCompletionTime = new Date(res.plannedCompletionTime);
        res.actualCompletionTime = new Date(res.actualCompletionTime);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        observationHazardous.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.observationHazardousId) {
      retrieveObservationHazardous(route.params.observationHazardousId);
    }

    const initRelationships = () => {
      organizationMemberService()
        .retrieve()
        .then(res => {
          organizationMembers.value = res.data;
        });
      functionalLocationService()
        .retrieve()
        .then(res => {
          functionalLocations.value = res.data;
        });
      equipmentService()
        .retrieve()
        .then(res => {
          equipments.value = res.data;
        });
      abcIndicatorService()
        .retrieve()
        .then(res => {
          abcIndicators.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      description: {},
      submitDate: {},
      observationDateTime: {},
      highPotential: {},
      memo: {},
      rewardPoint: {},
      plannedCompletionTime: {},
      overDue: {},
      actualCompletionTime: {},
      code: {},
      severity: {},
      category: {},
      type: {},
      status: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      submitter: {},
      owner: {},
      functionalLocation: {},
      equipment: {},
      abcIndicator: {},
    };
    const v$ = useVuelidate(validationRules, observationHazardous as any);
    v$.value.$validate();

    return {
      observationHazardousService,
      alertService,
      observationHazardous,
      previousState,
      incidentSeverityValues,
      incidentCategoryValues,
      incidentTypeValues,
      observationStatusValues,
      isSaving,
      currentLanguage,
      organizationMembers,
      functionalLocations,
      equipments,
      abcIndicators,
      v$,
      ...useDateFormat({ entityRef: observationHazardous }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.observationHazardous.id) {
        this.observationHazardousService()
          .update(this.observationHazardous)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.observationHazardous.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.observationHazardousService()
          .create(this.observationHazardous)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.observationHazardous.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
