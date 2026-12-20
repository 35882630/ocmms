import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import EquipmentService from '@/entities/equipment/equipment.service';
import MaterialInventoryService from '@/entities/material-inventory/material-inventory.service';
import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import ProjectService from '@/entities/project/project.service';
import ProjectTaskService from '@/entities/project-task/project-task.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { ProjectResourceType } from '@/shared/model/enumerations/project-resource-type.model';
import { type IEquipment } from '@/shared/model/equipment.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IProjectTask } from '@/shared/model/project-task.model';
import { type IProject } from '@/shared/model/project.model';
import { type IMaterialInventory } from '@/shared/model/material-inventory.model';
import { type IProjectResourceAllocation, ProjectResourceAllocation } from '@/shared/model/project-resource-allocation.model';

import ProjectResourceAllocationService from './project-resource-allocation.service';
import { ProjectResourceStatus } from '@/shared/model/enumerations/project-resource-status.model';

export default defineComponent({
  name: 'ProjectResourceAllocationUpdate',
  setup() {
    const projectResourceAllocationService = inject('projectResourceAllocationService', () => new ProjectResourceAllocationService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const projectResourceAllocation: Ref<IProjectResourceAllocation> = ref(new ProjectResourceAllocation());

    const projectService = inject('projectService', () => new ProjectService());

    const projects: Ref<IProject[]> = ref([]);

    const projectTaskService = inject('projectTaskService', () => new ProjectTaskService());

    const projectTasks: Ref<IProjectTask[]> = ref([]);

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);

    const equipmentService = inject('equipmentService', () => new EquipmentService());

    const equipments: Ref<IEquipment[]> = ref([]);

    const materialInventoryService = inject('materialInventoryService', () => new MaterialInventoryService());

    const materialInventories: Ref<IMaterialInventory[]> = ref([]);
    const projectResourceTypeValues: Ref<string[]> = ref(Object.keys(ProjectResourceType));
    const projectResourceStatusValues: Ref<string[]> = ref(Object.keys(ProjectResourceStatus));
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveProjectResourceAllocation = async projectResourceAllocationId => {
      try {
        const res = await projectResourceAllocationService().find(projectResourceAllocationId);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        projectResourceAllocation.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.projectResourceAllocationId) {
      retrieveProjectResourceAllocation(route.params.projectResourceAllocationId);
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
      organizationMemberService()
        .retrieve()
        .then(res => {
          organizationMembers.value = res.data;
        });
      equipmentService()
        .retrieve()
        .then(res => {
          equipments.value = res.data;
        });
      materialInventoryService()
        .retrieve()
        .then(res => {
          materialInventories.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      allocationCode: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      resourceType: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      resourceName: {
        required: validations.required(t$('entity.validation.required').toString()),
      },
      plannedQuantity: {},
      actualQuantity: {},
      unit: {},
      plannedHours: {},
      actualHours: {},
      plannedCost: {},
      actualCost: {},
      assignedFrom: {},
      assignedTo: {},
      status: {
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
      member: {},
      equipment: {},
      materialInventory: {},
    };
    const v$ = useVuelidate(validationRules, projectResourceAllocation as any);
    v$.value.$validate();

    return {
      projectResourceAllocationService,
      alertService,
      projectResourceAllocation,
      previousState,
      projectResourceTypeValues,
      projectResourceStatusValues,
      isSaving,
      currentLanguage,
      projects,
      projectTasks,
      organizationMembers,
      equipments,
      materialInventories,
      v$,
      ...useDateFormat({ entityRef: projectResourceAllocation }),
      t$,
    };
  },
  created(): void {},
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.projectResourceAllocation.id) {
        this.projectResourceAllocationService()
          .update(this.projectResourceAllocation)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.projectResourceAllocation.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.projectResourceAllocationService()
          .create(this.projectResourceAllocation)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.projectResourceAllocation.created', { param: param.id }).toString());
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      }
    },
  },
});
