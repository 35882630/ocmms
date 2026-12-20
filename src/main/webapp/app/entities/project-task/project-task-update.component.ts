import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import ProjectService from '@/entities/project/project.service';
import ProjectPlanService from '@/entities/project-plan/project-plan.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { ProjectPriority } from '@/shared/model/enumerations/project-priority.model';
import { ProjectTaskStatus } from '@/shared/model/enumerations/project-task-status.model';
import { ProjectTaskType } from '@/shared/model/enumerations/project-task-type.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IProjectPlan } from '@/shared/model/project-plan.model';
import { type IProjectTask, ProjectTask } from '@/shared/model/project-task.model';
import { type IProject } from '@/shared/model/project.model';

import ProjectTaskService from './project-task.service';

export default defineComponent({
  name: 'ProjectTaskUpdate',
  setup() {
    const projectTaskService = inject('projectTaskService', () => new ProjectTaskService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const projectTask: Ref<IProjectTask> = ref(new ProjectTask());

    const projectService = inject('projectService', () => new ProjectService());

    const projects: Ref<IProject[]> = ref([]);

    const projectPlanService = inject('projectPlanService', () => new ProjectPlanService());

    const projectPlans: Ref<IProjectPlan[]> = ref([]);

    const projectTasks: Ref<IProjectTask[]> = ref([]);

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);
    const projectTaskTypeValues: Ref<string[]> = ref(Object.keys(ProjectTaskType));
    const projectTaskStatusValues: Ref<string[]> = ref(Object.keys(ProjectTaskStatus));
    const projectPriorityValues: Ref<string[]> = ref(Object.keys(ProjectPriority));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveProjectTask = async projectTaskId => {
      try {
        const res = await projectTaskService().find(projectTaskId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        projectTask.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.projectTaskId) {
      retrieveProjectTask(route.params.projectTaskId);
    }

    const initRelationships = () => {
      projectService()
        .retrieve()
        .then(res => {
          projects.value = res.data;
        });
      projectPlanService()
        .retrieve()
        .then(res => {
          projectPlans.value = res.data;
        });
      projectTaskService()
        .retrieve()
        .then(res => {
          projectTasks.value = res.data;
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
      taskCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      wbsCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      name: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      description: {},
      taskType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      status: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      priority: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      sortOrder: {},
      plannedStart: {},
      plannedFinish: {},
      baselineStart: {},
      baselineFinish: {},
      actualStart: {},
      actualFinish: {},
      progressPct: {},
      estimatedHours: {},
      actualHours: {},
      plannedCost: {},
      actualCost: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      project: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      plan: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      parent: {},
      assignee: {},
      childrens: {},
    };
    const v$ = useVuelidate(validationRules, projectTask as any);
    v$.value.$validate();

    return {
      projectTaskService,
      alertService,
      projectTask,
      previousState,
      projectTaskTypeValues,
      projectTaskStatusValues,
      projectPriorityValues,
      isSaving,
      currentLanguage,
      projects,
      projectPlans,
      projectTasks,
      organizationMembers,
      ...dataUtils,
      v$,
      ...useDateFormat({ entityRef: projectTask }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.projectTask.id) {
        this.projectTaskService()
          .update(this.projectTask)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.projectTask.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.projectTaskService()
          .create(this.projectTask)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.projectTask.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
