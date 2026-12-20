import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import ProjectTaskService from '@/entities/project-task/project-task.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import useDataUtils from '@/shared/data/data-utils.service';
import { ProjectExecutionStatus } from '@/shared/model/enumerations/project-execution-status.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IProjectExecutionRecord, ProjectExecutionRecord } from '@/shared/model/project-execution-record.model';
import { type IProjectTask } from '@/shared/model/project-task.model';

import ProjectExecutionRecordService from './project-execution-record.service';

export default defineComponent({
  name: 'ProjectExecutionRecordUpdate',
  setup() {
    const projectExecutionRecordService = inject('projectExecutionRecordService', () => new ProjectExecutionRecordService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const projectExecutionRecord: Ref<IProjectExecutionRecord> = ref(new ProjectExecutionRecord());

    const projectTaskService = inject('projectTaskService', () => new ProjectTaskService());

    const projectTasks: Ref<IProjectTask[]> = ref([]);

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);
    const projectExecutionStatusValues: Ref<string[]> = ref(Object.keys(ProjectExecutionStatus));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveProjectExecutionRecord = async projectExecutionRecordId => {
      try {
        const res = await projectExecutionRecordService().find(projectExecutionRecordId);
        res.recordedAt = new Date(res.recordedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        projectExecutionRecord.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.projectExecutionRecordId) {
      retrieveProjectExecutionRecord(route.params.projectExecutionRecordId);
    }

    const initRelationships = () => {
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
      executionDate: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      progressPct: {},
      workedHours: {},
      completedWork: {},
      issues: {},
      nextSteps: {},
      status: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      recordedAt: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      projectTask: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      recordedBy: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
    };
    const v$ = useVuelidate(validationRules, projectExecutionRecord as any);
    v$.value.$validate();

    return {
      projectExecutionRecordService,
      alertService,
      projectExecutionRecord,
      previousState,
      projectExecutionStatusValues,
      isSaving,
      currentLanguage,
      projectTasks,
      organizationMembers,
      ...dataUtils,
      v$,
      ...useDateFormat({ entityRef: projectExecutionRecord }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.projectExecutionRecord.id) {
        this.projectExecutionRecordService()
          .update(this.projectExecutionRecord)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.projectExecutionRecord.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.projectExecutionRecordService()
          .create(this.projectExecutionRecord)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.projectExecutionRecord.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
