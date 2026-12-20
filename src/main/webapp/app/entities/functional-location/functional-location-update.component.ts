import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import AbcIndicatorService from '@/entities/abc-indicator/abc-indicator.service';
import OrganizationService from '@/entities/organization/organization.service';
import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import PlantLocationService from '@/entities/plant-location/plant-location.service';
import PlantSectionService from '@/entities/plant-section/plant-section.service';
import WorkTaskService from '@/entities/work-task/work-task.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IAbcIndicator } from '@/shared/model/abc-indicator.model';
import { FunctionalLocation, type IFunctionalLocation } from '@/shared/model/functional-location.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IOrganization } from '@/shared/model/organization.model';
import { type IPlantLocation } from '@/shared/model/plant-location.model';
import { type IPlantSection } from '@/shared/model/plant-section.model';
import { type IWorkTask } from '@/shared/model/work-task.model';

import FunctionalLocationService from './functional-location.service';

export default defineComponent({
  name: 'FunctionalLocationUpdate',
  setup() {
    const functionalLocationService = inject('functionalLocationService', () => new FunctionalLocationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const functionalLocation: Ref<IFunctionalLocation> = ref(new FunctionalLocation());

    const abcIndicatorService = inject('abcIndicatorService', () => new AbcIndicatorService());

    const abcIndicators: Ref<IAbcIndicator[]> = ref([]);

    const organizationService = inject('organizationService', () => new OrganizationService());

    const organizations: Ref<IOrganization[]> = ref([]);

    const plantSectionService = inject('plantSectionService', () => new PlantSectionService());

    const plantSections: Ref<IPlantSection[]> = ref([]);

    const plantLocationService = inject('plantLocationService', () => new PlantLocationService());

    const plantLocations: Ref<IPlantLocation[]> = ref([]);

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);

    const functionalLocations: Ref<IFunctionalLocation[]> = ref([]);

    const workTaskService = inject('workTaskService', () => new WorkTaskService());

    const workTasks: Ref<IWorkTask[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveFunctionalLocation = async functionalLocationId => {
      try {
        const res = await functionalLocationService().find(functionalLocationId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        functionalLocation.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.functionalLocationId) {
      retrieveFunctionalLocation(route.params.functionalLocationId);
    }

    const initRelationships = () => {
      abcIndicatorService()
        .retrieve()
        .then(res => {
          abcIndicators.value = res.data;
        });
      organizationService()
        .retrieve()
        .then(res => {
          organizations.value = res.data;
        });
      plantSectionService()
        .retrieve()
        .then(res => {
          plantSections.value = res.data;
        });
      plantLocationService()
        .retrieve()
        .then(res => {
          plantLocations.value = res.data;
        });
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
      workTaskService()
        .retrieve()
        .then(res => {
          workTasks.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      root: {},
      tag: {},
      description: {},
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      abcIndicator: {},
      organization: {},
      plantSection: {},
      plantLocation: {},
      owner: {},
      parentLocation: {},
      workTasks: {},
    };
    const v$ = useVuelidate(validationRules, functionalLocation as any);
    v$.value.$validate();

    return {
      functionalLocationService,
      alertService,
      functionalLocation,
      previousState,
      isSaving,
      currentLanguage,
      abcIndicators,
      organizations,
      plantSections,
      plantLocations,
      organizationMembers,
      functionalLocations,
      workTasks,
      v$,
      ...useDateFormat({ entityRef: functionalLocation }),
      t$,
    };
  },
  created(): void {
    this.functionalLocation.workTasks = [];
  },
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.functionalLocation.id) {
        this.functionalLocationService()
          .update(this.functionalLocation)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.functionalLocation.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.functionalLocationService()
          .create(this.functionalLocation)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.functionalLocation.created', { param: param.id }).toString());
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
