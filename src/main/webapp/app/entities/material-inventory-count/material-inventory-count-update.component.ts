import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { FixedAssetInventoryStatus } from '@/shared/model/enumerations/fixed-asset-inventory-status.model';
import { FixedAssetInventoryType } from '@/shared/model/enumerations/fixed-asset-inventory-type.model';
import { type IMaterialInventoryCount, MaterialInventoryCount } from '@/shared/model/material-inventory-count.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';

import MaterialInventoryCountService from './material-inventory-count.service';

export default defineComponent({
  name: 'MaterialInventoryCountUpdate',
  setup() {
    const materialInventoryCountService = inject('materialInventoryCountService', () => new MaterialInventoryCountService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const materialInventoryCount: Ref<IMaterialInventoryCount> = ref(new MaterialInventoryCount());

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);
    const fixedAssetInventoryTypeValues: Ref<string[]> = ref(Object.keys(FixedAssetInventoryType));
    const fixedAssetInventoryStatusValues: Ref<string[]> = ref(Object.keys(FixedAssetInventoryStatus));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveMaterialInventoryCount = async materialInventoryCountId => {
      try {
        const res = await materialInventoryCountService().find(materialInventoryCountId);
        res.plannedStart = new Date(res.plannedStart);
        res.plannedFinish = new Date(res.plannedFinish);
        res.startedAt = new Date(res.startedAt);
        res.submittedAt = new Date(res.submittedAt);
        res.approvedAt = new Date(res.approvedAt);
        res.closedAt = new Date(res.closedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        materialInventoryCount.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.materialInventoryCountId) {
      retrieveMaterialInventoryCount(route.params.materialInventoryCountId);
    }

    const initRelationships = () => {
      organizationMemberService()
        .retrieve()
        .then(res => {
          organizationMembers.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      inventoryCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      name: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      inventoryType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      status: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      scopeDescription: {},
      inventoryDate: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      plannedStart: {},
      plannedFinish: {},
      startedAt: {},
      submittedAt: {},
      approvedAt: {},
      closedAt: {},
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      coordinator: {},
      approvedBy: {},
    };
    const v$ = useVuelidate(validationRules, materialInventoryCount as any);
    v$.value.$validate();

    return {
      materialInventoryCountService,
      alertService,
      materialInventoryCount,
      previousState,
      fixedAssetInventoryTypeValues,
      fixedAssetInventoryStatusValues,
      isSaving,
      currentLanguage,
      organizationMembers,
      v$,
      ...useDateFormat({ entityRef: materialInventoryCount }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.materialInventoryCount.id) {
        this.materialInventoryCountService()
          .update(this.materialInventoryCount)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.materialInventoryCount.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.materialInventoryCountService()
          .create(this.materialInventoryCount)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.materialInventoryCount.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
