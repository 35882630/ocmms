import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import ProjectService from '@/entities/project/project.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { ProjectPlanStatus } from '@/shared/model/enumerations/project-plan-status.model';
import { ProjectPlanType } from '@/shared/model/enumerations/project-plan-type.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IProjectPlan, ProjectPlan } from '@/shared/model/project-plan.model';
import { type IProject } from '@/shared/model/project.model';

import ProjectPlanService from './project-plan.service';

export default defineComponent({
  name: 'ProjectPlanUpdate',
  setup() {
    const projectPlanService = inject('projectPlanService', () => new ProjectPlanService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const projectPlan: Ref<IProjectPlan> = ref(new ProjectPlan());

    const projectService = inject('projectService', () => new ProjectService());

    const projects: Ref<IProject[]> = ref([]);

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);
    const projectPlanTypeValues: Ref<string[]> = ref(Object.keys(ProjectPlanType));
    const projectPlanStatusValues: Ref<string[]> = ref(Object.keys(ProjectPlanStatus));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveProjectPlan = async projectPlanId => {
      try {
        const res = await projectPlanService().find(projectPlanId);
        res.approvedAt = new Date(res.approvedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        projectPlan.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.projectPlanId) {
      retrieveProjectPlan(route.params.projectPlanId);
    }

    const initRelationships = () => {
      projectService()
        .retrieve()
        .then(res => {
          projects.value = res.data;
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
      planCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      versionNumber: {
        required: validations.required(t$('entity.validation.required').toString()),
        integer: validations.integer(t$('entity.validation.number').toString()),
      },
      planType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      status: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      plannedStart: {},
      plannedFinish: {},
      baselineStart: {},
      baselineFinish: {},
      budgetBaseline: {},
      approvedAt: {},
      changeSummary: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      project: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      approvedBy: {},
    };
    const v$ = useVuelidate(validationRules, projectPlan as any);
    v$.value.$validate();

    return {
      projectPlanService,
      alertService,
      projectPlan,
      previousState,
      projectPlanTypeValues,
      projectPlanStatusValues,
      isSaving,
      currentLanguage,
      projects,
      organizationMembers,
      v$,
      ...useDateFormat({ entityRef: projectPlan }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.projectPlan.id) {
        this.projectPlanService()
          .update(this.projectPlan)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.projectPlan.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.projectPlanService()
          .create(this.projectPlan)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.projectPlan.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
