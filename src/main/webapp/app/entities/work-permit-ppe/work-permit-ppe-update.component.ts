import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import PpeTypeService from '@/entities/ppe-type/ppe-type.service';
import WorkPermitService from '@/entities/work-permit/work-permit.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IPpeType } from '@/shared/model/ppe-type.model';
import { type IWorkPermitPpe, WorkPermitPpe } from '@/shared/model/work-permit-ppe.model';
import { type IWorkPermit } from '@/shared/model/work-permit.model';

import WorkPermitPpeService from './work-permit-ppe.service';

export default defineComponent({
  name: 'WorkPermitPpeUpdate',
  setup() {
    const workPermitPpeService = inject('workPermitPpeService', () => new WorkPermitPpeService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const workPermitPpe: Ref<IWorkPermitPpe> = ref(new WorkPermitPpe());

    const workPermitService = inject('workPermitService', () => new WorkPermitService());

    const workPermits: Ref<IWorkPermit[]> = ref([]);

    const ppeTypeService = inject('ppeTypeService', () => new PpeTypeService());

    const ppeTypes: Ref<IPpeType[]> = ref([]);

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveWorkPermitPpe = async workPermitPpeId => {
      try {
        const res = await workPermitPpeService().find(workPermitPpeId);
        res.verifiedAt = new Date(res.verifiedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        workPermitPpe.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.workPermitPpeId) {
      retrieveWorkPermitPpe(route.params.workPermitPpeId);
    }

    const initRelationships = () => {
      workPermitService()
        .retrieve()
        .then(res => {
          workPermits.value = res.data;
        });
      ppeTypeService()
        .retrieve()
        .then(res => {
          ppeTypes.value = res.data;
        });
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
      quantityRequired: {
        required: validations.required(t$('entity.validation.required').toString()),
        integer: validations.integer(t$('entity.validation.number').toString()),
      },
      verified: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      verificationNote: {},
      verifiedAt: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      workPermit: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      ppeType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      verifiedBy: {},
    };
    const v$ = useVuelidate(validationRules, workPermitPpe as any);
    v$.value.$validate();

    return {
      workPermitPpeService,
      alertService,
      workPermitPpe,
      previousState,
      isSaving,
      currentLanguage,
      workPermits,
      ppeTypes,
      organizationMembers,
      v$,
      ...useDateFormat({ entityRef: workPermitPpe }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.workPermitPpe.id) {
        this.workPermitPpeService()
          .update(this.workPermitPpe)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.workPermitPpe.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.workPermitPpeService()
          .create(this.workPermitPpe)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.workPermitPpe.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
