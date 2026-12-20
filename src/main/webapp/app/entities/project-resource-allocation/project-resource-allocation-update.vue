<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.projectResourceAllocation.home.createOrEditLabel" data-cy="ProjectResourceAllocationCreateUpdateHeading">
          {{ t$('ocmmsApp.projectResourceAllocation.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="projectResourceAllocation.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="projectResourceAllocation.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-resource-allocation-allocationCode">{{
              t$('ocmmsApp.projectResourceAllocation.allocationCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="allocationCode"
              id="project-resource-allocation-allocationCode"
              data-cy="allocationCode"
              :class="{ valid: !v$.allocationCode.$invalid, invalid: v$.allocationCode.$invalid }"
              v-model="v$.allocationCode.$model"
              required
            />
            <div v-if="v$.allocationCode.$anyDirty && v$.allocationCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.allocationCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-resource-allocation-resourceType">{{
              t$('ocmmsApp.projectResourceAllocation.resourceType')
            }}</label>
            <select
              class="form-select"
              name="resourceType"
              :class="{ valid: !v$.resourceType.$invalid, invalid: v$.resourceType.$invalid }"
              v-model="v$.resourceType.$model"
              id="project-resource-allocation-resourceType"
              data-cy="resourceType"
              required
            >
              <option
                v-for="projectResourceType in projectResourceTypeValues"
                :key="projectResourceType"
                :value="projectResourceType"
                :label="t$('ocmmsApp.ProjectResourceType.' + projectResourceType)"
              >
                {{ projectResourceType }}
              </option>
            </select>
            <div v-if="v$.resourceType.$anyDirty && v$.resourceType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.resourceType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-resource-allocation-resourceName">{{
              t$('ocmmsApp.projectResourceAllocation.resourceName')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="resourceName"
              id="project-resource-allocation-resourceName"
              data-cy="resourceName"
              :class="{ valid: !v$.resourceName.$invalid, invalid: v$.resourceName.$invalid }"
              v-model="v$.resourceName.$model"
              required
            />
            <div v-if="v$.resourceName.$anyDirty && v$.resourceName.$invalid">
              <small class="form-text text-danger" v-for="error of v$.resourceName.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-resource-allocation-plannedQuantity">{{
              t$('ocmmsApp.projectResourceAllocation.plannedQuantity')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="plannedQuantity"
              id="project-resource-allocation-plannedQuantity"
              data-cy="plannedQuantity"
              :class="{ valid: !v$.plannedQuantity.$invalid, invalid: v$.plannedQuantity.$invalid }"
              v-model.number="v$.plannedQuantity.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-resource-allocation-actualQuantity">{{
              t$('ocmmsApp.projectResourceAllocation.actualQuantity')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="actualQuantity"
              id="project-resource-allocation-actualQuantity"
              data-cy="actualQuantity"
              :class="{ valid: !v$.actualQuantity.$invalid, invalid: v$.actualQuantity.$invalid }"
              v-model.number="v$.actualQuantity.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-resource-allocation-unit">{{
              t$('ocmmsApp.projectResourceAllocation.unit')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="unit"
              id="project-resource-allocation-unit"
              data-cy="unit"
              :class="{ valid: !v$.unit.$invalid, invalid: v$.unit.$invalid }"
              v-model="v$.unit.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-resource-allocation-plannedHours">{{
              t$('ocmmsApp.projectResourceAllocation.plannedHours')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="plannedHours"
              id="project-resource-allocation-plannedHours"
              data-cy="plannedHours"
              :class="{ valid: !v$.plannedHours.$invalid, invalid: v$.plannedHours.$invalid }"
              v-model.number="v$.plannedHours.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-resource-allocation-actualHours">{{
              t$('ocmmsApp.projectResourceAllocation.actualHours')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="actualHours"
              id="project-resource-allocation-actualHours"
              data-cy="actualHours"
              :class="{ valid: !v$.actualHours.$invalid, invalid: v$.actualHours.$invalid }"
              v-model.number="v$.actualHours.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-resource-allocation-plannedCost">{{
              t$('ocmmsApp.projectResourceAllocation.plannedCost')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="plannedCost"
              id="project-resource-allocation-plannedCost"
              data-cy="plannedCost"
              :class="{ valid: !v$.plannedCost.$invalid, invalid: v$.plannedCost.$invalid }"
              v-model.number="v$.plannedCost.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-resource-allocation-actualCost">{{
              t$('ocmmsApp.projectResourceAllocation.actualCost')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="actualCost"
              id="project-resource-allocation-actualCost"
              data-cy="actualCost"
              :class="{ valid: !v$.actualCost.$invalid, invalid: v$.actualCost.$invalid }"
              v-model.number="v$.actualCost.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-resource-allocation-assignedFrom">{{
              t$('ocmmsApp.projectResourceAllocation.assignedFrom')
            }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="project-resource-allocation-assignedFrom"
                  v-model="v$.assignedFrom.$model"
                  name="assignedFrom"
                  class="form-control"
                  :locale="currentLanguage"
                  button-only
                  today-button
                  reset-button
                  close-button
                >
                </b-form-datepicker>
              </b-input-group-prepend>
              <b-form-input
                id="project-resource-allocation-assignedFrom"
                data-cy="assignedFrom"
                type="text"
                class="form-control"
                name="assignedFrom"
                :class="{ valid: !v$.assignedFrom.$invalid, invalid: v$.assignedFrom.$invalid }"
                v-model="v$.assignedFrom.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-resource-allocation-assignedTo">{{
              t$('ocmmsApp.projectResourceAllocation.assignedTo')
            }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="project-resource-allocation-assignedTo"
                  v-model="v$.assignedTo.$model"
                  name="assignedTo"
                  class="form-control"
                  :locale="currentLanguage"
                  button-only
                  today-button
                  reset-button
                  close-button
                >
                </b-form-datepicker>
              </b-input-group-prepend>
              <b-form-input
                id="project-resource-allocation-assignedTo"
                data-cy="assignedTo"
                type="text"
                class="form-control"
                name="assignedTo"
                :class="{ valid: !v$.assignedTo.$invalid, invalid: v$.assignedTo.$invalid }"
                v-model="v$.assignedTo.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-resource-allocation-status">{{
              t$('ocmmsApp.projectResourceAllocation.status')
            }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="project-resource-allocation-status"
              data-cy="status"
              required
            >
              <option
                v-for="projectResourceStatus in projectResourceStatusValues"
                :key="projectResourceStatus"
                :value="projectResourceStatus"
                :label="t$('ocmmsApp.ProjectResourceStatus.' + projectResourceStatus)"
              >
                {{ projectResourceStatus }}
              </option>
            </select>
            <div v-if="v$.status.$anyDirty && v$.status.$invalid">
              <small class="form-text text-danger" v-for="error of v$.status.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-resource-allocation-createdBy">{{
              t$('ocmmsApp.projectResourceAllocation.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="project-resource-allocation-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-resource-allocation-createdDate">{{
              t$('ocmmsApp.projectResourceAllocation.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="project-resource-allocation-createdDate"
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
            <label class="form-control-label" for="project-resource-allocation-lastModifiedBy">{{
              t$('ocmmsApp.projectResourceAllocation.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="project-resource-allocation-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-resource-allocation-lastModifiedDate">{{
              t$('ocmmsApp.projectResourceAllocation.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="project-resource-allocation-lastModifiedDate"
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
            <label class="form-control-label" for="project-resource-allocation">{{
              t$('ocmmsApp.projectResourceAllocation.project')
            }}</label>
            <select
              class="form-select"
              id="project-resource-allocation-project"
              data-cy="project"
              name="project"
              v-model="projectResourceAllocation.project"
              required
            >
              <option v-if="!projectResourceAllocation.project" :value="null" selected></option>
              <option
                :value="
                  projectResourceAllocation.project && projectOption.id === projectResourceAllocation.project.id
                    ? projectResourceAllocation.project
                    : projectOption
                "
                v-for="projectOption in projects"
                :key="projectOption.id"
              >
                {{ projectOption.projectCode }}
              </option>
            </select>
          </div>
          <div v-if="v$.project.$anyDirty && v$.project.$invalid">
            <small class="form-text text-danger" v-for="error of v$.project.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-resource-allocation">{{
              t$('ocmmsApp.projectResourceAllocation.projectTask')
            }}</label>
            <select
              class="form-select"
              id="project-resource-allocation-projectTask"
              data-cy="projectTask"
              name="projectTask"
              v-model="projectResourceAllocation.projectTask"
            >
              <option :value="null"></option>
              <option
                :value="
                  projectResourceAllocation.projectTask && projectTaskOption.id === projectResourceAllocation.projectTask.id
                    ? projectResourceAllocation.projectTask
                    : projectTaskOption
                "
                v-for="projectTaskOption in projectTasks"
                :key="projectTaskOption.id"
              >
                {{ projectTaskOption.taskCode }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-resource-allocation">{{
              t$('ocmmsApp.projectResourceAllocation.member')
            }}</label>
            <select
              class="form-select"
              id="project-resource-allocation-member"
              data-cy="member"
              name="member"
              v-model="projectResourceAllocation.member"
            >
              <option :value="null"></option>
              <option
                :value="
                  projectResourceAllocation.member && organizationMemberOption.id === projectResourceAllocation.member.id
                    ? projectResourceAllocation.member
                    : organizationMemberOption
                "
                v-for="organizationMemberOption in organizationMembers"
                :key="organizationMemberOption.id"
              >
                {{ organizationMemberOption.fullName }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-resource-allocation">{{
              t$('ocmmsApp.projectResourceAllocation.equipment')
            }}</label>
            <select
              class="form-select"
              id="project-resource-allocation-equipment"
              data-cy="equipment"
              name="equipment"
              v-model="projectResourceAllocation.equipment"
            >
              <option :value="null"></option>
              <option
                :value="
                  projectResourceAllocation.equipment && equipmentOption.id === projectResourceAllocation.equipment.id
                    ? projectResourceAllocation.equipment
                    : equipmentOption
                "
                v-for="equipmentOption in equipments"
                :key="equipmentOption.id"
              >
                {{ equipmentOption.tag }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-resource-allocation">{{
              t$('ocmmsApp.projectResourceAllocation.materialInventory')
            }}</label>
            <select
              class="form-select"
              id="project-resource-allocation-materialInventory"
              data-cy="materialInventory"
              name="materialInventory"
              v-model="projectResourceAllocation.materialInventory"
            >
              <option :value="null"></option>
              <option
                :value="
                  projectResourceAllocation.materialInventory &&
                  materialInventoryOption.id === projectResourceAllocation.materialInventory.id
                    ? projectResourceAllocation.materialInventory
                    : materialInventoryOption
                "
                v-for="materialInventoryOption in materialInventories"
                :key="materialInventoryOption.id"
              >
                {{ materialInventoryOption.code }}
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
<script lang="ts" src="./project-resource-allocation-update.component.ts"></script>
