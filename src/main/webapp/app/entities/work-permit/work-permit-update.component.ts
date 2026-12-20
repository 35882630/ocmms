import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import DocumentService from '@/entities/document/document.service';
import EquipmentService from '@/entities/equipment/equipment.service';
import FunctionalLocationService from '@/entities/functional-location/functional-location.service';
import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IDocument } from '@/shared/model/document.model';
import { WorkPermitStatus } from '@/shared/model/enumerations/work-permit-status.model';
import { WorkPermitType } from '@/shared/model/enumerations/work-permit-type.model';
import { type IEquipment } from '@/shared/model/equipment.model';
import { type IFunctionalLocation } from '@/shared/model/functional-location.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IWorkPermit, WorkPermit } from '@/shared/model/work-permit.model';

import WorkPermitService from './work-permit.service';

export default defineComponent({
  name: 'WorkPermitUpdate',
  setup() {
    const workPermitService = inject('workPermitService', () => new WorkPermitService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const workPermit: Ref<IWorkPermit> = ref(new WorkPermit());

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);

    const functionalLocationService = inject('functionalLocationService', () => new FunctionalLocationService());

    const functionalLocations: Ref<IFunctionalLocation[]> = ref([]);

    const equipmentService = inject('equipmentService', () => new EquipmentService());

    const equipments: Ref<IEquipment[]> = ref([]);

    const documentService = inject('documentService', () => new DocumentService());

    const documents: Ref<IDocument[]> = ref([]);
    const workPermitTypeValues: Ref<string[]> = ref(Object.keys(WorkPermitType));
    const workPermitStatusValues: Ref<string[]> = ref(Object.keys(WorkPermitStatus));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveWorkPermit = async workPermitId => {
      try {
        const res = await workPermitService().find(workPermitId);
        res.plannedStart = new Date(res.plannedStart);
        res.plannedEnd = new Date(res.plannedEnd);
        res.submittedAt = new Date(res.submittedAt);
        res.approvedAt = new Date(res.approvedAt);
        res.closedAt = new Date(res.closedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        workPermit.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.workPermitId) {
      retrieveWorkPermit(route.params.workPermitId);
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
      documentService()
        .retrieve()
        .then(res => {
          documents.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      permitNumber: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      title: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      workDescription: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      worksite: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      permitType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      status: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      plannedStart: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      plannedEnd: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      submittedAt: {},
      approvedAt: {},
      closedAt: {},
      emergency: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      requester: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      functionalLocation: {},
      equipment: {},
      supportingDocumentses: {},
      hotWorkPermit: {},
      confinedSpacePermit: {},
      workAtHeightPermit: {},
      electricalWorkPermit: {},
      excavationPermit: {},
      lowTemperatureWorkPermit: {},
      radiationWorkPermit: {},
      liftingWorkPermit: {},
    };
    const v$ = useVuelidate(validationRules, workPermit as any);
    v$.value.$validate();

    return {
      workPermitService,
      alertService,
      workPermit,
      previousState,
      workPermitTypeValues,
      workPermitStatusValues,
      isSaving,
      currentLanguage,
      organizationMembers,
      functionalLocations,
      equipments,
      documents,
      v$,
      ...useDateFormat({ entityRef: workPermit }),
      t$,
    };
  },
  created(): void {
    this.workPermit.supportingDocumentses = [];
  },
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.workPermit.id) {
        this.workPermitService()
          .update(this.workPermit)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.workPermit.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.workPermitService()
          .create(this.workPermit)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.workPermit.created', { param: param.id }).toString());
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
