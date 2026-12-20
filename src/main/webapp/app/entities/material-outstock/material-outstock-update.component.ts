import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import MaterialInstockService from '@/entities/material-instock/material-instock.service';
import MaterialInventoryService from '@/entities/material-inventory/material-inventory.service';
import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import ProcurementInformationService from '@/entities/procurement-information/procurement-information.service';
import WorkTaskService from '@/entities/work-task/work-task.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IMaterialInstock } from '@/shared/model/material-instock.model';
import { type IMaterialInventory } from '@/shared/model/material-inventory.model';
import { type IMaterialOutstock, MaterialOutstock } from '@/shared/model/material-outstock.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IProcurementInformation } from '@/shared/model/procurement-information.model';
import { type IWorkTask } from '@/shared/model/work-task.model';

import MaterialOutstockService from './material-outstock.service';

export default defineComponent({
  name: 'MaterialOutstockUpdate',
  setup() {
    const materialOutstockService = inject('materialOutstockService', () => new MaterialOutstockService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const materialOutstock: Ref<IMaterialOutstock> = ref(new MaterialOutstock());

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);

    const workTaskService = inject('workTaskService', () => new WorkTaskService());

    const workTasks: Ref<IWorkTask[]> = ref([]);

    const materialInstockService = inject('materialInstockService', () => new MaterialInstockService());

    const materialInstocks: Ref<IMaterialInstock[]> = ref([]);

    const materialInventoryService = inject('materialInventoryService', () => new MaterialInventoryService());

    const materialInventories: Ref<IMaterialInventory[]> = ref([]);

    const procurementInformationService = inject('procurementInformationService', () => new ProcurementInformationService());

    const procurementInformations: Ref<IProcurementInformation[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveMaterialOutstock = async materialOutstockId => {
      try {
        const res = await materialOutstockService().find(materialOutstockId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        materialOutstock.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.materialOutstockId) {
      retrieveMaterialOutstock(route.params.materialOutstockId);
    }

    const initRelationships = () => {
      organizationMemberService()
        .retrieve()
        .then(res => {
          organizationMembers.value = res.data;
        });
      workTaskService()
        .retrieve()
        .then(res => {
          workTasks.value = res.data;
        });
      materialInstockService()
        .retrieve()
        .then(res => {
          materialInstocks.value = res.data;
        });
      materialInventoryService()
        .retrieve()
        .then(res => {
          materialInventories.value = res.data;
        });
      procurementInformationService()
        .retrieve()
        .then(res => {
          procurementInformations.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      outstockDate: {},
      quantity: {},
      memo: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      receiver: {},
      keeper: {},
      workTask: {},
      materialInstock: {},
      materialInventory: {},
      procurementInformation: {},
    };
    const v$ = useVuelidate(validationRules, materialOutstock as any);
    v$.value.$validate();

    return {
      materialOutstockService,
      alertService,
      materialOutstock,
      previousState,
      isSaving,
      currentLanguage,
      organizationMembers,
      workTasks,
      materialInstocks,
      materialInventories,
      procurementInformations,
      v$,
      ...useDateFormat({ entityRef: materialOutstock }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.materialOutstock.id) {
        this.materialOutstockService()
          .update(this.materialOutstock)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.materialOutstock.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.materialOutstockService()
          .create(this.materialOutstock)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.materialOutstock.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
