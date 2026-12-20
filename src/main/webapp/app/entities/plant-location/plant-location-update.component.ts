import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import OrganizationService from '@/entities/organization/organization.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IOrganization } from '@/shared/model/organization.model';
import { type IPlantLocation, PlantLocation } from '@/shared/model/plant-location.model';

import PlantLocationService from './plant-location.service';

export default defineComponent({
  name: 'PlantLocationUpdate',
  setup() {
    const plantLocationService = inject('plantLocationService', () => new PlantLocationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const plantLocation: Ref<IPlantLocation> = ref(new PlantLocation());

    const organizationService = inject('organizationService', () => new OrganizationService());

    const organizations: Ref<IOrganization[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrievePlantLocation = async plantLocationId => {
      try {
        const res = await plantLocationService().find(plantLocationId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        plantLocation.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.plantLocationId) {
      retrievePlantLocation(route.params.plantLocationId);
    }

    const initRelationships = () => {
      organizationService()
        .retrieve()
        .then(res => {
          organizations.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      code: {},
      description: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      organization: {},
    };
    const v$ = useVuelidate(validationRules, plantLocation as any);
    v$.value.$validate();

    return {
      plantLocationService,
      alertService,
      plantLocation,
      previousState,
      isSaving,
      currentLanguage,
      organizations,
      v$,
      ...useDateFormat({ entityRef: plantLocation }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.plantLocation.id) {
        this.plantLocationService()
          .update(this.plantLocation)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.plantLocation.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.plantLocationService()
          .create(this.plantLocation)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.plantLocation.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
