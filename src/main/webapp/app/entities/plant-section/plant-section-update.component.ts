import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import OrganizationService from '@/entities/organization/organization.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IOrganization } from '@/shared/model/organization.model';
import { type IPlantSection, PlantSection } from '@/shared/model/plant-section.model';

import PlantSectionService from './plant-section.service';

export default defineComponent({
  name: 'PlantSectionUpdate',
  setup() {
    const plantSectionService = inject('plantSectionService', () => new PlantSectionService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const plantSection: Ref<IPlantSection> = ref(new PlantSection());

    const organizationService = inject('organizationService', () => new OrganizationService());

    const organizations: Ref<IOrganization[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrievePlantSection = async plantSectionId => {
      try {
        const res = await plantSectionService().find(plantSectionId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        plantSection.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.plantSectionId) {
      retrievePlantSection(route.params.plantSectionId);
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
      description: {},
      code: {},
      sectionPhoneNumber: {},
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      organization: {},
    };
    const v$ = useVuelidate(validationRules, plantSection as any);
    v$.value.$validate();

    return {
      plantSectionService,
      alertService,
      plantSection,
      previousState,
      isSaving,
      currentLanguage,
      organizations,
      v$,
      ...useDateFormat({ entityRef: plantSection }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.plantSection.id) {
        this.plantSectionService()
          .update(this.plantSection)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.plantSection.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.plantSectionService()
          .create(this.plantSection)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.plantSection.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
