import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import ProjectService from '@/entities/project/project.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { ProjectStatus } from '@/shared/model/enumerations/project-status.model';
import { ProjectSummaryType } from '@/shared/model/enumerations/project-summary-type.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IProjectSummary, ProjectSummary } from '@/shared/model/project-summary.model';
import { type IProject } from '@/shared/model/project.model';

import ProjectSummaryService from './project-summary.service';

export default defineComponent({
  name: 'ProjectSummaryUpdate',
  setup() {
    const projectSummaryService = inject('projectSummaryService', () => new ProjectSummaryService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const projectSummary: Ref<IProjectSummary> = ref(new ProjectSummary());

    const projectService = inject('projectService', () => new ProjectService());

    const projects: Ref<IProject[]> = ref([]);

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);
    const projectSummaryTypeValues: Ref<string[]> = ref(Object.keys(ProjectSummaryType));
    const projectStatusValues: Ref<string[]> = ref(Object.keys(ProjectStatus));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveProjectSummary = async projectSummaryId => {
      try {
        const res = await projectSummaryService().find(projectSummaryId);
        res.reportedAt = new Date(res.reportedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        projectSummary.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.projectSummaryId) {
      retrieveProjectSummary(route.params.projectSummaryId);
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

    const dataUtils = useDataUtils();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      summaryCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      summaryType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      periodStart: {},
      periodEnd: {},
      overallStatus: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      executiveSummary: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      completedMilestones: {},
      risksAndIssues: {},
      lessonsLearned: {},
      nextSteps: {},
      finalCost: {},
      reportedAt: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      project: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      reportedBy: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
    };
    const v$ = useVuelidate(validationRules, projectSummary as any);
    v$.value.$validate();

    return {
      projectSummaryService,
      alertService,
      projectSummary,
      previousState,
      projectSummaryTypeValues,
      projectStatusValues,
      isSaving,
      currentLanguage,
      projects,
      organizationMembers,
      ...dataUtils,
      v$,
      ...useDateFormat({ entityRef: projectSummary }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.projectSummary.id) {
        this.projectSummaryService()
          .update(this.projectSummary)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.projectSummary.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.projectSummaryService()
          .create(this.projectSummary)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.projectSummary.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
