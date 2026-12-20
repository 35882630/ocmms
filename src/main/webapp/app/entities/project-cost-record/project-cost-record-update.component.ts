import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import CurrencyService from '@/entities/currency/currency.service';
import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import ProjectService from '@/entities/project/project.service';
import ProjectResourceAllocationService from '@/entities/project-resource-allocation/project-resource-allocation.service';
import ProjectTaskService from '@/entities/project-task/project-task.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type ICurrency } from '@/shared/model/currency.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IProjectResourceAllocation } from '@/shared/model/project-resource-allocation.model';
import { type IProjectTask } from '@/shared/model/project-task.model';
import { type IProject } from '@/shared/model/project.model';
import { type IProjectCostRecord, ProjectCostRecord } from '@/shared/model/project-cost-record.model';

import ProjectCostRecordService from './project-cost-record.service';
import { ProjectCostType } from '@/shared/model/enumerations/project-cost-type.model';
import { ProjectCostStatus } from '@/shared/model/enumerations/project-cost-status.model';

export default defineComponent({
  name: 'ProjectCostRecordUpdate',
  setup() {
    const projectCostRecordService = inject('projectCostRecordService', () => new ProjectCostRecordService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const projectCostRecord: Ref<IProjectCostRecord> = ref(new ProjectCostRecord());

    const projectService = inject('projectService', () => new ProjectService());

    const projects: Ref<IProject[]> = ref([]);

    const projectTaskService = inject('projectTaskService', () => new ProjectTaskService());

    const projectTasks: Ref<IProjectTask[]> = ref([]);

    const projectResourceAllocationService = inject('projectResourceAllocationService', () => new ProjectResourceAllocationService());

    const projectResourceAllocations: Ref<IProjectResourceAllocation[]> = ref([]);

    const currencyService = inject('currencyService', () => new CurrencyService());

    const currencies: Ref<ICurrency[]> = ref([]);

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);
    const projectCostTypeValues: Ref<string[]> = ref(Object.keys(ProjectCostType));
    const projectCostStatusValues: Ref<string[]> = ref(Object.keys(ProjectCostStatus));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveProjectCostRecord = async projectCostRecordId => {
      try {
        const res = await projectCostRecordService().find(projectCostRecordId);
        res.recordedAt = new Date(res.recordedAt);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        projectCostRecord.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.projectCostRecordId) {
      retrieveProjectCostRecord(route.params.projectCostRecordId);
    }

    const initRelationships = () => {
      projectService()
        .retrieve()
        .then(res => {
          projects.value = res.data;
        });
      projectTaskService()
        .retrieve()
        .then(res => {
          projectTasks.value = res.data;
        });
      projectResourceAllocationService()
        .retrieve()
        .then(res => {
          projectResourceAllocations.value = res.data;
        });
      currencyService()
        .retrieve()
        .then(res => {
          currencies.value = res.data;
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
      costCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      costType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      incurredAt: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      amount: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      taxAmount: {},
      invoiceNumber: {},
      vendorName: {},
      description: {},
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
      project: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      projectTask: {},
      resourceAllocation: {},
      currency: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      approvedBy: {},
    };
    const v$ = useVuelidate(validationRules, projectCostRecord as any);
    v$.value.$validate();

    return {
      projectCostRecordService,
      alertService,
      projectCostRecord,
      previousState,
      projectCostTypeValues,
      projectCostStatusValues,
      isSaving,
      currentLanguage,
      projects,
      projectTasks,
      projectResourceAllocations,
      currencies,
      organizationMembers,
      v$,
      ...useDateFormat({ entityRef: projectCostRecord }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.projectCostRecord.id) {
        this.projectCostRecordService()
          .update(this.projectCostRecord)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.projectCostRecord.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.projectCostRecordService()
          .create(this.projectCostRecord)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.projectCostRecord.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
