import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import WorkPermitService from '@/entities/work-permit/work-permit.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { RiskLevel } from '@/shared/model/enumerations/risk-level.model';
import { RiskLikelihood } from '@/shared/model/enumerations/risk-likelihood.model';
import { RiskSeverity } from '@/shared/model/enumerations/risk-severity.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IWorkPermitRiskAnalysis, WorkPermitRiskAnalysis } from '@/shared/model/work-permit-risk-analysis.model';
import { type IWorkPermit } from '@/shared/model/work-permit.model';

import WorkPermitRiskAnalysisService from './work-permit-risk-analysis.service';

export default defineComponent({
  name: 'WorkPermitRiskAnalysisUpdate',
  setup() {
    const workPermitRiskAnalysisService = inject('workPermitRiskAnalysisService', () => new WorkPermitRiskAnalysisService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const workPermitRiskAnalysis: Ref<IWorkPermitRiskAnalysis> = ref(new WorkPermitRiskAnalysis());

    const workPermitService = inject('workPermitService', () => new WorkPermitService());

    const workPermits: Ref<IWorkPermit[]> = ref([]);

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);
    const riskLikelihoodValues: Ref<string[]> = ref(Object.keys(RiskLikelihood));
    const riskSeverityValues: Ref<string[]> = ref(Object.keys(RiskSeverity));
    const riskLevelValues: Ref<string[]> = ref(Object.keys(RiskLevel));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveWorkPermitRiskAnalysis = async workPermitRiskAnalysisId => {
      try {
        const res = await workPermitRiskAnalysisService().find(workPermitRiskAnalysisId);
        res.reviewedAt = new Date(res.reviewedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        workPermitRiskAnalysis.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.workPermitRiskAnalysisId) {
      retrieveWorkPermitRiskAnalysis(route.params.workPermitRiskAnalysisId);
    }

    const initRelationships = () => {
      workPermitService()
        .retrieve()
        .then(res => {
          workPermits.value = res.data;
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
      riskNumber: {
        required: validations.required(t$('entity.validation.required').toString()),
        integer: validations.integer(t$('entity.validation.number').toString()),
      },
      hazard: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      potentialConsequence: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      likelihood: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      severity: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      initialRiskLevel: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      controlMeasures: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      residualRiskLevel: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      responsiblePerson: {},
      controlVerified: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      reviewedAt: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      workPermit: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      assessedBy: {},
    };
    const v$ = useVuelidate(validationRules, workPermitRiskAnalysis as any);
    v$.value.$validate();

    return {
      workPermitRiskAnalysisService,
      alertService,
      workPermitRiskAnalysis,
      previousState,
      riskLikelihoodValues,
      riskSeverityValues,
      riskLevelValues,
      isSaving,
      currentLanguage,
      workPermits,
      organizationMembers,
      v$,
      ...useDateFormat({ entityRef: workPermitRiskAnalysis }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.workPermitRiskAnalysis.id) {
        this.workPermitRiskAnalysisService()
          .update(this.workPermitRiskAnalysis)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.workPermitRiskAnalysis.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.workPermitRiskAnalysisService()
          .create(this.workPermitRiskAnalysis)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.workPermitRiskAnalysis.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
