<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.projectTask.home.createOrEditLabel" data-cy="ProjectTaskCreateUpdateHeading">
          {{ t$('ocmmsApp.projectTask.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="projectTask.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="projectTask.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-task-taskCode">{{ t$('ocmmsApp.projectTask.taskCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="taskCode"
              id="project-task-taskCode"
              data-cy="taskCode"
              :class="{ valid: !v$.taskCode.$invalid, invalid: v$.taskCode.$invalid }"
              v-model="v$.taskCode.$model"
              required
            />
            <div v-if="v$.taskCode.$anyDirty && v$.taskCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.taskCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-task-wbsCode">{{ t$('ocmmsApp.projectTask.wbsCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="wbsCode"
              id="project-task-wbsCode"
              data-cy="wbsCode"
              :class="{ valid: !v$.wbsCode.$invalid, invalid: v$.wbsCode.$invalid }"
              v-model="v$.wbsCode.$model"
              required
            />
            <div v-if="v$.wbsCode.$anyDirty && v$.wbsCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.wbsCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-task-name">{{ t$('ocmmsApp.projectTask.name') }}</label>
            <input
              type="text"
              class="form-control"
              name="name"
              id="project-task-name"
              data-cy="name"
              :class="{ valid: !v$.name.$invalid, invalid: v$.name.$invalid }"
              v-model="v$.name.$model"
              required
            />
            <div v-if="v$.name.$anyDirty && v$.name.$invalid">
              <small class="form-text text-danger" v-for="error of v$.name.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-task-description">{{ t$('ocmmsApp.projectTask.description') }}</label>
            <textarea
              class="form-control"
              name="description"
              id="project-task-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-task-taskType">{{ t$('ocmmsApp.projectTask.taskType') }}</label>
            <select
              class="form-select"
              name="taskType"
              :class="{ valid: !v$.taskType.$invalid, invalid: v$.taskType.$invalid }"
              v-model="v$.taskType.$model"
              id="project-task-taskType"
              data-cy="taskType"
              required
            >
              <option
                v-for="projectTaskType in projectTaskTypeValues"
                :key="projectTaskType"
                :value="projectTaskType"
                :label="t$('ocmmsApp.ProjectTaskType.' + projectTaskType)"
              >
                {{ projectTaskType }}
              </option>
            </select>
            <div v-if="v$.taskType.$anyDirty && v$.taskType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.taskType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-task-status">{{ t$('ocmmsApp.projectTask.status') }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="project-task-status"
              data-cy="status"
              required
            >
              <option
                v-for="projectTaskStatus in projectTaskStatusValues"
                :key="projectTaskStatus"
                :value="projectTaskStatus"
                :label="t$('ocmmsApp.ProjectTaskStatus.' + projectTaskStatus)"
              >
                {{ projectTaskStatus }}
              </option>
            </select>
            <div v-if="v$.status.$anyDirty && v$.status.$invalid">
              <small class="form-text text-danger" v-for="error of v$.status.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-task-priority">{{ t$('ocmmsApp.projectTask.priority') }}</label>
            <select
              class="form-select"
              name="priority"
              :class="{ valid: !v$.priority.$invalid, invalid: v$.priority.$invalid }"
              v-model="v$.priority.$model"
              id="project-task-priority"
              data-cy="priority"
              required
            >
              <option
                v-for="projectPriority in projectPriorityValues"
                :key="projectPriority"
                :value="projectPriority"
                :label="t$('ocmmsApp.ProjectPriority.' + projectPriority)"
              >
                {{ projectPriority }}
              </option>
            </select>
            <div v-if="v$.priority.$anyDirty && v$.priority.$invalid">
              <small class="form-text text-danger" v-for="error of v$.priority.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-task-sortOrder">{{ t$('ocmmsApp.projectTask.sortOrder') }}</label>
            <input
              type="number"
              class="form-control"
              name="sortOrder"
              id="project-task-sortOrder"
              data-cy="sortOrder"
              :class="{ valid: !v$.sortOrder.$invalid, invalid: v$.sortOrder.$invalid }"
              v-model.number="v$.sortOrder.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-task-plannedStart">{{ t$('ocmmsApp.projectTask.plannedStart') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="project-task-plannedStart"
                  v-model="v$.plannedStart.$model"
                  name="plannedStart"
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
                id="project-task-plannedStart"
                data-cy="plannedStart"
                type="text"
                class="form-control"
                name="plannedStart"
                :class="{ valid: !v$.plannedStart.$invalid, invalid: v$.plannedStart.$invalid }"
                v-model="v$.plannedStart.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-task-plannedFinish">{{ t$('ocmmsApp.projectTask.plannedFinish') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="project-task-plannedFinish"
                  v-model="v$.plannedFinish.$model"
                  name="plannedFinish"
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
                id="project-task-plannedFinish"
                data-cy="plannedFinish"
                type="text"
                class="form-control"
                name="plannedFinish"
                :class="{ valid: !v$.plannedFinish.$invalid, invalid: v$.plannedFinish.$invalid }"
                v-model="v$.plannedFinish.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-task-baselineStart">{{ t$('ocmmsApp.projectTask.baselineStart') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="project-task-baselineStart"
                  v-model="v$.baselineStart.$model"
                  name="baselineStart"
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
                id="project-task-baselineStart"
                data-cy="baselineStart"
                type="text"
                class="form-control"
                name="baselineStart"
                :class="{ valid: !v$.baselineStart.$invalid, invalid: v$.baselineStart.$invalid }"
                v-model="v$.baselineStart.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-task-baselineFinish">{{ t$('ocmmsApp.projectTask.baselineFinish') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="project-task-baselineFinish"
                  v-model="v$.baselineFinish.$model"
                  name="baselineFinish"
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
                id="project-task-baselineFinish"
                data-cy="baselineFinish"
                type="text"
                class="form-control"
                name="baselineFinish"
                :class="{ valid: !v$.baselineFinish.$invalid, invalid: v$.baselineFinish.$invalid }"
                v-model="v$.baselineFinish.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-task-actualStart">{{ t$('ocmmsApp.projectTask.actualStart') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="project-task-actualStart"
                  v-model="v$.actualStart.$model"
                  name="actualStart"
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
                id="project-task-actualStart"
                data-cy="actualStart"
                type="text"
                class="form-control"
                name="actualStart"
                :class="{ valid: !v$.actualStart.$invalid, invalid: v$.actualStart.$invalid }"
                v-model="v$.actualStart.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-task-actualFinish">{{ t$('ocmmsApp.projectTask.actualFinish') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="project-task-actualFinish"
                  v-model="v$.actualFinish.$model"
                  name="actualFinish"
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
                id="project-task-actualFinish"
                data-cy="actualFinish"
                type="text"
                class="form-control"
                name="actualFinish"
                :class="{ valid: !v$.actualFinish.$invalid, invalid: v$.actualFinish.$invalid }"
                v-model="v$.actualFinish.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-task-progressPct">{{ t$('ocmmsApp.projectTask.progressPct') }}</label>
            <input
              type="number"
              class="form-control"
              name="progressPct"
              id="project-task-progressPct"
              data-cy="progressPct"
              :class="{ valid: !v$.progressPct.$invalid, invalid: v$.progressPct.$invalid }"
              v-model.number="v$.progressPct.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-task-estimatedHours">{{ t$('ocmmsApp.projectTask.estimatedHours') }}</label>
            <input
              type="number"
              class="form-control"
              name="estimatedHours"
              id="project-task-estimatedHours"
              data-cy="estimatedHours"
              :class="{ valid: !v$.estimatedHours.$invalid, invalid: v$.estimatedHours.$invalid }"
              v-model.number="v$.estimatedHours.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-task-actualHours">{{ t$('ocmmsApp.projectTask.actualHours') }}</label>
            <input
              type="number"
              class="form-control"
              name="actualHours"
              id="project-task-actualHours"
              data-cy="actualHours"
              :class="{ valid: !v$.actualHours.$invalid, invalid: v$.actualHours.$invalid }"
              v-model.number="v$.actualHours.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-task-plannedCost">{{ t$('ocmmsApp.projectTask.plannedCost') }}</label>
            <input
              type="number"
              class="form-control"
              name="plannedCost"
              id="project-task-plannedCost"
              data-cy="plannedCost"
              :class="{ valid: !v$.plannedCost.$invalid, invalid: v$.plannedCost.$invalid }"
              v-model.number="v$.plannedCost.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-task-actualCost">{{ t$('ocmmsApp.projectTask.actualCost') }}</label>
            <input
              type="number"
              class="form-control"
              name="actualCost"
              id="project-task-actualCost"
              data-cy="actualCost"
              :class="{ valid: !v$.actualCost.$invalid, invalid: v$.actualCost.$invalid }"
              v-model.number="v$.actualCost.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-task-createdBy">{{ t$('ocmmsApp.projectTask.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="project-task-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-task-createdDate">{{ t$('ocmmsApp.projectTask.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="project-task-createdDate"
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
            <label class="form-control-label" for="project-task-lastModifiedBy">{{ t$('ocmmsApp.projectTask.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="project-task-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-task-lastModifiedDate">{{ t$('ocmmsApp.projectTask.lastModifiedDate') }}</label>
            <div class="d-flex">
              <input
                id="project-task-lastModifiedDate"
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
            <label class="form-control-label" for="project-task">{{ t$('ocmmsApp.projectTask.project') }}</label>
            <select class="form-select" id="project-task-project" data-cy="project" name="project" v-model="projectTask.project" required>
              <option v-if="!projectTask.project" :value="null" selected></option>
              <option
                :value="projectTask.project && projectOption.id === projectTask.project.id ? projectTask.project : projectOption"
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
            <label class="form-control-label" for="project-task">{{ t$('ocmmsApp.projectTask.plan') }}</label>
            <select class="form-select" id="project-task-plan" data-cy="plan" name="plan" v-model="projectTask.plan" required>
              <option v-if="!projectTask.plan" :value="null" selected></option>
              <option
                :value="projectTask.plan && projectPlanOption.id === projectTask.plan.id ? projectTask.plan : projectPlanOption"
                v-for="projectPlanOption in projectPlans"
                :key="projectPlanOption.id"
              >
                {{ projectPlanOption.planCode }}
              </option>
            </select>
          </div>
          <div v-if="v$.plan.$anyDirty && v$.plan.$invalid">
            <small class="form-text text-danger" v-for="error of v$.plan.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-task">{{ t$('ocmmsApp.projectTask.parent') }}</label>
            <select class="form-select" id="project-task-parent" data-cy="parent" name="parent" v-model="projectTask.parent">
              <option :value="null"></option>
              <option
                :value="projectTask.parent && projectTaskOption.id === projectTask.parent.id ? projectTask.parent : projectTaskOption"
                v-for="projectTaskOption in projectTasks"
                :key="projectTaskOption.id"
              >
                {{ projectTaskOption.wbsCode }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-task">{{ t$('ocmmsApp.projectTask.assignee') }}</label>
            <select class="form-select" id="project-task-assignee" data-cy="assignee" name="assignee" v-model="projectTask.assignee">
              <option :value="null"></option>
              <option
                :value="
                  projectTask.assignee && organizationMemberOption.id === projectTask.assignee.id
                    ? projectTask.assignee
                    : organizationMemberOption
                "
                v-for="organizationMemberOption in organizationMembers"
                :key="organizationMemberOption.id"
              >
                {{ organizationMemberOption.fullName }}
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
<script lang="ts" src="./project-task-update.component.ts"></script>
