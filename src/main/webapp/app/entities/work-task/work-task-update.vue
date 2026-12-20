<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.workTask.home.createOrEditLabel" data-cy="WorkTaskCreateUpdateHeading">
          {{ t$('ocmmsApp.workTask.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="workTask.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="workTask.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-task-taskNumber">{{ t$('ocmmsApp.workTask.taskNumber') }}</label>
            <input
              type="text"
              class="form-control"
              name="taskNumber"
              id="work-task-taskNumber"
              data-cy="taskNumber"
              :class="{ valid: !v$.taskNumber.$invalid, invalid: v$.taskNumber.$invalid }"
              v-model="v$.taskNumber.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-task-description">{{ t$('ocmmsApp.workTask.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="work-task-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-task-memo">{{ t$('ocmmsApp.workTask.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="work-task-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-task-plannedCompletionDate">{{
              t$('ocmmsApp.workTask.plannedCompletionDate')
            }}</label>
            <div class="d-flex">
              <input
                id="work-task-plannedCompletionDate"
                data-cy="plannedCompletionDate"
                type="datetime-local"
                class="form-control"
                name="plannedCompletionDate"
                :class="{ valid: !v$.plannedCompletionDate.$invalid, invalid: v$.plannedCompletionDate.$invalid }"
                :value="convertDateTimeFromServer(v$.plannedCompletionDate.$model)"
                @change="updateZonedDateTimeField('plannedCompletionDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-task-actualCompletionDate">{{
              t$('ocmmsApp.workTask.actualCompletionDate')
            }}</label>
            <div class="d-flex">
              <input
                id="work-task-actualCompletionDate"
                data-cy="actualCompletionDate"
                type="datetime-local"
                class="form-control"
                name="actualCompletionDate"
                :class="{ valid: !v$.actualCompletionDate.$invalid, invalid: v$.actualCompletionDate.$invalid }"
                :value="convertDateTimeFromServer(v$.actualCompletionDate.$model)"
                @change="updateZonedDateTimeField('actualCompletionDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-task-createdBy">{{ t$('ocmmsApp.workTask.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="work-task-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-task-createdDate">{{ t$('ocmmsApp.workTask.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="work-task-createdDate"
                data-cy="createdDate"
                type="datetime-local"
                class="form-control"
                name="createdDate"
                :class="{ valid: !v$.createdDate.$invalid, invalid: v$.createdDate.$invalid }"
                :value="convertDateTimeFromServer(v$.createdDate.$model)"
                @change="updateInstantField('createdDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-task-lastModifiedBy">{{ t$('ocmmsApp.workTask.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="work-task-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-task-lastModifiedDate">{{ t$('ocmmsApp.workTask.lastModifiedDate') }}</label>
            <div class="d-flex">
              <input
                id="work-task-lastModifiedDate"
                data-cy="lastModifiedDate"
                type="datetime-local"
                class="form-control"
                name="lastModifiedDate"
                :class="{ valid: !v$.lastModifiedDate.$invalid, invalid: v$.lastModifiedDate.$invalid }"
                :value="convertDateTimeFromServer(v$.lastModifiedDate.$model)"
                @change="updateInstantField('lastModifiedDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-task">{{ t$('ocmmsApp.workTask.observationHazardous') }}</label>
            <select
              class="form-select"
              id="work-task-observationHazardous"
              data-cy="observationHazardous"
              name="observationHazardous"
              v-model="workTask.observationHazardous"
            >
              <option :value="null"></option>
              <option
                :value="
                  workTask.observationHazardous && observationHazardousOption.id === workTask.observationHazardous.id
                    ? workTask.observationHazardous
                    : observationHazardousOption
                "
                v-for="observationHazardousOption in observationHazardouses"
                :key="observationHazardousOption.id"
              >
                {{ observationHazardousOption.description }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-task">{{ t$('ocmmsApp.workTask.workTaskPriority') }}</label>
            <select
              class="form-select"
              id="work-task-workTaskPriority"
              data-cy="workTaskPriority"
              name="workTaskPriority"
              v-model="workTask.workTaskPriority"
            >
              <option :value="null"></option>
              <option
                :value="
                  workTask.workTaskPriority && workTaskPriorityOption.id === workTask.workTaskPriority.id
                    ? workTask.workTaskPriority
                    : workTaskPriorityOption
                "
                v-for="workTaskPriorityOption in workTaskPriorities"
                :key="workTaskPriorityOption.id"
              >
                {{ workTaskPriorityOption.priority }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-task">{{ t$('ocmmsApp.workTask.owner') }}</label>
            <select class="form-select" id="work-task-owner" data-cy="owner" name="owner" v-model="workTask.owner">
              <option :value="null"></option>
              <option
                :value="workTask.owner && organizationMemberOption.id === workTask.owner.id ? workTask.owner : organizationMemberOption"
                v-for="organizationMemberOption in organizationMembers"
                :key="organizationMemberOption.id"
              >
                {{ organizationMemberOption.fullName }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-task">{{ t$('ocmmsApp.workTask.observationStatus') }}</label>
            <select
              class="form-select"
              id="work-task-observationStatus"
              data-cy="observationStatus"
              name="observationStatus"
              v-model="workTask.observationStatus"
            >
              <option :value="null"></option>
              <option
                :value="
                  workTask.observationStatus && observationStatusOption.id === workTask.observationStatus.id
                    ? workTask.observationStatus
                    : observationStatusOption
                "
                v-for="observationStatusOption in observationStatuses"
                :key="observationStatusOption.id"
              >
                {{ observationStatusOption.code }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-task">{{ t$('ocmmsApp.workTask.approver') }}</label>
            <select class="form-select" id="work-task-approver" data-cy="approver" name="approver" v-model="workTask.approver">
              <option :value="null"></option>
              <option
                :value="
                  workTask.approver && organizationMemberOption.id === workTask.approver.id ? workTask.approver : organizationMemberOption
                "
                v-for="organizationMemberOption in organizationMembers"
                :key="organizationMemberOption.id"
              >
                {{ organizationMemberOption.fullName }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label for="work-task">{{ t$('ocmmsApp.workTask.functionalLocation') }}</label>
            <select
              class="form-select"
              id="work-task-functionalLocations"
              data-cy="functionalLocation"
              multiple
              name="functionalLocation"
              v-if="workTask.functionalLocations !== undefined"
              v-model="workTask.functionalLocations"
            >
              <option
                :value="getSelected(workTask.functionalLocations, functionalLocationOption, 'id')"
                v-for="functionalLocationOption in functionalLocations"
                :key="functionalLocationOption.id"
              >
                {{ functionalLocationOption.tag }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label for="work-task">{{ t$('ocmmsApp.workTask.equipment') }}</label>
            <select
              class="form-select"
              id="work-task-equipments"
              data-cy="equipment"
              multiple
              name="equipment"
              v-if="workTask.equipments !== undefined"
              v-model="workTask.equipments"
            >
              <option
                :value="getSelected(workTask.equipments, equipmentOption, 'id')"
                v-for="equipmentOption in equipments"
                :key="equipmentOption.id"
              >
                {{ equipmentOption.tag }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label for="work-task">{{ t$('ocmmsApp.workTask.workTaskCategories') }}</label>
            <select
              class="form-select"
              id="work-task-workTaskCategorieses"
              data-cy="workTaskCategories"
              multiple
              name="workTaskCategories"
              v-if="workTask.workTaskCategorieses !== undefined"
              v-model="workTask.workTaskCategorieses"
            >
              <option
                :value="getSelected(workTask.workTaskCategorieses, workTaskCategoryOption, 'id')"
                v-for="workTaskCategoryOption in workTaskCategories"
                :key="workTaskCategoryOption.id"
              >
                {{ workTaskCategoryOption.description }}
              </option>
            </select>
          </div>
        </div>
        <div>
          <button type="button" id="cancel-save" data-cy="entityCreateCancelButton" class="btn btn-info" @click="previousState()">
            <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
          </button>
          <button
            type="submit"
            id="save-entity"
            data-cy="entityCreateSaveButton"
            :disabled="v$.$invalid || isSaving"
            class="btn btn-primary"
          >
            <font-awesome-icon icon="save"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.save') }}</span>
          </button>
        </div>
      </form>
    </div>
  </div>
</template>
<script lang="ts" src="./work-task-update.component.ts"></script>
