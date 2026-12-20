import { type Ref, computed, defineComponent, inject, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';

import { useVuelidate } from '@vuelidate/core';

import EquipmentService from '@/entities/equipment/equipment.service';
import FunctionalLocationService from '@/entities/functional-location/functional-location.service';
import ObservationHazardousService from '@/entities/observation-hazardous/observation-hazardous.service';
import ObservationStatusService from '@/entities/observation-status/observation-status.service';
import OrganizationMemberService from '@/entities/organization-member/organization-member.service';
import WorkTaskCategoryService from '@/entities/work-task-category/work-task-category.service';
import WorkTaskPriorityService from '@/entities/work-task-priority/work-task-priority.service';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat, useValidation } from '@/shared/composables';
import { type IEquipment } from '@/shared/model/equipment.model';
import { type IFunctionalLocation } from '@/shared/model/functional-location.model';
import { type IObservationHazardous } from '@/shared/model/observation-hazardous.model';
import { type IObservationStatus } from '@/shared/model/observation-status.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IWorkTaskCategory } from '@/shared/model/work-task-category.model';
import { type IWorkTaskPriority } from '@/shared/model/work-task-priority.model';
import { type IWorkTask, WorkTask } from '@/shared/model/work-task.model';

import WorkTaskService from './work-task.service';

export default defineComponent({
  name: 'WorkTaskUpdate',
  setup() {
    const workTaskService = inject('workTaskService', () => new WorkTaskService());
    const alertService = inject('alertService', () => useAlertService(), true);

    const workTask: Ref<IWorkTask> = ref(new WorkTask());

    const observationHazardousService = inject('observationHazardousService', () => new ObservationHazardousService());

    const observationHazardouses: Ref<IObservationHazardous[]> = ref([]);

    const workTaskPriorityService = inject('workTaskPriorityService', () => new WorkTaskPriorityService());

    const workTaskPriorities: Ref<IWorkTaskPriority[]> = ref([]);

    const organizationMemberService = inject('organizationMemberService', () => new OrganizationMemberService());

    const organizationMembers: Ref<IOrganizationMember[]> = ref([]);

    const observationStatusService = inject('observationStatusService', () => new ObservationStatusService());

    const observationStatuses: Ref<IObservationStatus[]> = ref([]);

    const functionalLocationService = inject('functionalLocationService', () => new FunctionalLocationService());

    const functionalLocations: Ref<IFunctionalLocation[]> = ref([]);

    const equipmentService = inject('equipmentService', () => new EquipmentService());

    const equipments: Ref<IEquipment[]> = ref([]);

    const workTaskCategoryService = inject('workTaskCategoryService', () => new WorkTaskCategoryService());

    const workTaskCategories: Ref<IWorkTaskCategory[]> = ref([]);
    const isSaving = ref(false);
    const currentLanguage = inject('currentLanguage', () => computed(() => navigator.language ?? 'en'), true);

    const route = useRoute();
    const router = useRouter();

    const previousState = () => router.go(-1);

    const retrieveWorkTask = async workTaskId => {
      try {
        const res = await workTaskService().find(workTaskId);
        res.plannedCompletionDate = new Date(res.plannedCompletionDate);
        res.actualCompletionDate = new Date(res.actualCompletionDate);
        res.createdDate = new Date(res.createdDate);
        res.lastModifiedDate = new Date(res.lastModifiedDate);
        workTask.value = res;
      } catch (error) {
        alertService.showHttpError(error.response);
      }
    };

    if (route.params?.workTaskId) {
      retrieveWorkTask(route.params.workTaskId);
    }

    const initRelationships = () => {
      observationHazardousService()
        .retrieve()
        .then(res => {
          observationHazardouses.value = res.data;
        });
      workTaskPriorityService()
        .retrieve()
        .then(res => {
          workTaskPriorities.value = res.data;
        });
      organizationMemberService()
        .retrieve()
        .then(res => {
          organizationMembers.value = res.data;
        });
      observationStatusService()
        .retrieve()
        .then(res => {
          observationStatuses.value = res.data;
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
      workTaskCategoryService()
        .retrieve()
        .then(res => {
          workTaskCategories.value = res.data;
        });
    };

    initRelationships();

    const { t: t$ } = useI18n();
    const validations = useValidation();
    const validationRules = {
      taskNumber: {},
      description: {},
      memo: {},
      plannedCompletionDate: {},
      actualCompletionDate: {},
      createdBy: {},
      createdDate: {},
      lastModifiedBy: {},
      lastModifiedDate: {},
      observationHazardous: {},
      workTaskPriority: {},
      owner: {},
      observationStatus: {},
      approver: {},
      functionalLocations: {},
      equipments: {},
      workTaskCategorieses: {},
    };
    const v$ = useVuelidate(validationRules, workTask as any);
    v$.value.$validate();

    return {
      workTaskService,
      alertService,
      workTask,
      previousState,
      isSaving,
      currentLanguage,
      observationHazardouses,
      workTaskPriorities,
      organizationMembers,
      observationStatuses,
      functionalLocations,
      equipments,
      workTaskCategories,
      v$,
      ...useDateFormat({ entityRef: workTask }),
      t$,
    };
  },
  created(): void {
    this.workTask.functionalLocations = [];
    this.workTask.equipments = [];
    this.workTask.workTaskCategorieses = [];
  },
  methods: {
    save(): void {
      this.isSaving = true;
      if (this.workTask.id) {
        this.workTaskService()
          .update(this.workTask)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showInfo(this.t$('ocmmsApp.workTask.updated', { param: param.id }));
          })
          .catch(error => {
            this.isSaving = false;
            this.alertService.showHttpError(error.response);
          });
      } else {
        this.workTaskService()
          .create(this.workTask)
          .then(param => {
            this.isSaving = false;
            this.previousState();
            this.alertService.showSuccess(this.t$('ocmmsApp.workTask.created', { param: param.id }).toString());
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
