import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import OrganizationService from '@/entities/organization/organization.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { CostCenter, type ICostCenter } from '@/shared/model/cost-center.model';
import { type IOrganization } from '@/shared/model/organization.model';

import CostCenterService from './cost-center.service';

export default defineComponent({
  name: 'CostCenterUpdate',
  setup() {
    const costCenterService = inject('costCenterService', () => new CostCenterService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const costCenter: Ref<ICostCenter> = ref(new CostCenter());

    const organizationService = inject('organizationService', () => new OrganizationService());

    const organizations: Ref<IOrganization[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveCostCenter = async costCenterId => {
      try {
        const res = await costCenterService().find(costCenterId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        costCenter.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.costCenterId) {
      retrieveCostCenter(route.params.costCenterId);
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
      code: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      description: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      organization: {},
    };
    const v$ = useVuelidate(validationRules, costCenter as any);
    v$.value.$validate();

    return {
      costCenterService,
      alertService,
      costCenter,
      previousState,
      isSaving,
      currentLanguage,
      organizations,
      v$,
      ...useDateFormat({ entityRef: costCenter }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.costCenter.id) {
        this.costCenterService()
          .update(this.costCenter)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.costCenter.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.costCenterService()
          .create(this.costCenter)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.costCenter.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
