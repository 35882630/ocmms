<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.projectExecutionRecord.home.createOrEditLabel" data-cy="ProjectExecutionRecordCreateUpdateHeading">
          {{ t$('ocmmsApp.projectExecutionRecord.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="projectExecutionRecord.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="projectExecutionRecord.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-execution-record-executionDate">{{
              t$('ocmmsApp.projectExecutionRecord.executionDate')
            }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="project-execution-record-executionDate"
                  v-model="v$.executionDate.$model"
                  name="executionDate"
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
                id="project-execution-record-executionDate"
                data-cy="executionDate"
                type="text"
                class="form-control"
                name="executionDate"
                :class="{ valid: !v$.executionDate.$invalid, invalid: v$.executionDate.$invalid }"
                v-model="v$.executionDate.$model"
                required
              />
            </b-input-group>
            <div v-if="v$.executionDate.$anyDirty && v$.executionDate.$invalid">
              <small class="form-text text-danger" v-for="error of v$.executionDate.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-execution-record-progressPct">{{
              t$('ocmmsApp.projectExecutionRecord.progressPct')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="progressPct"
              id="project-execution-record-progressPct"
              data-cy="progressPct"
              :class="{ valid: !v$.progressPct.$invalid, invalid: v$.progressPct.$invalid }"
              v-model.number="v$.progressPct.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-execution-record-workedHours">{{
              t$('ocmmsApp.projectExecutionRecord.workedHours')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="workedHours"
              id="project-execution-record-workedHours"
              data-cy="workedHours"
              :class="{ valid: !v$.workedHours.$invalid, invalid: v$.workedHours.$invalid }"
              v-model.number="v$.workedHours.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-execution-record-completedWork">{{
              t$('ocmmsApp.projectExecutionRecord.completedWork')
            }}</label>
            <textarea
              class="form-control"
              name="completedWork"
              id="project-execution-record-completedWork"
              data-cy="completedWork"
              :class="{ valid: !v$.completedWork.$invalid, invalid: v$.completedWork.$invalid }"
              v-model="v$.completedWork.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-execution-record-issues">{{
              t$('ocmmsApp.projectExecutionRecord.issues')
            }}</label>
            <textarea
              class="form-control"
              name="issues"
              id="project-execution-record-issues"
              data-cy="issues"
              :class="{ valid: !v$.issues.$invalid, invalid: v$.issues.$invalid }"
              v-model="v$.issues.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-execution-record-nextSteps">{{
              t$('ocmmsApp.projectExecutionRecord.nextSteps')
            }}</label>
            <textarea
              class="form-control"
              name="nextSteps"
              id="project-execution-record-nextSteps"
              data-cy="nextSteps"
              :class="{ valid: !v$.nextSteps.$invalid, invalid: v$.nextSteps.$invalid }"
              v-model="v$.nextSteps.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-execution-record-status">{{
              t$('ocmmsApp.projectExecutionRecord.status')
            }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="project-execution-record-status"
              data-cy="status"
              required
            >
              <option
                v-for="projectExecutionStatus in projectExecutionStatusValues"
                :key="projectExecutionStatus"
                :value="projectExecutionStatus"
                :label="t$('ocmmsApp.ProjectExecutionStatus.' + projectExecutionStatus)"
              >
                {{ projectExecutionStatus }}
              </option>
            </select>
            <div v-if="v$.status.$anyDirty && v$.status.$invalid">
              <small class="form-text text-danger" v-for="error of v$.status.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-execution-record-recordedAt">{{
              t$('ocmmsApp.projectExecutionRecord.recordedAt')
            }}</label>
            <div class="d-flex">
              <input
                id="project-execution-record-recordedAt"
                data-cy="recordedAt"
                type="datetime-local"
                class="form-control"
                name="recordedAt"
                :class="{ valid: !v$.recordedAt.$invalid, invalid: v$.recordedAt.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.recordedAt.$model)"
                @change="updateZonedDateTimeField('recordedAt', $event)"
              />
            </div>
            <div v-if="v$.recordedAt.$anyDirty && v$.recordedAt.$invalid">
              <small class="form-text text-danger" v-for="error of v$.recordedAt.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-execution-record-createdBy">{{
              t$('ocmmsApp.projectExecutionRecord.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="project-execution-record-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-execution-record-createdDate">{{
              t$('ocmmsApp.projectExecutionRecord.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="project-execution-record-createdDate"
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
            <label class="form-control-label" for="project-execution-record-lastModifiedBy">{{
              t$('ocmmsApp.projectExecutionRecord.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="project-execution-record-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-execution-record-lastModifiedDate">{{
              t$('ocmmsApp.projectExecutionRecord.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="project-execution-record-lastModifiedDate"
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
            <label class="form-control-label" for="project-execution-record">{{ t$('ocmmsApp.projectExecutionRecord.projectTask') }}</label>
            <select
              class="form-select"
              id="project-execution-record-projectTask"
              data-cy="projectTask"
              name="projectTask"
              v-model="projectExecutionRecord.projectTask"
              required
            >
              <option v-if="!projectExecutionRecord.projectTask" :value="null" selected></option>
              <option
                :value="
                  projectExecutionRecord.projectTask && projectTaskOption.id === projectExecutionRecord.projectTask.id
                    ? projectExecutionRecord.projectTask
                    : projectTaskOption
                "
                v-for="projectTaskOption in projectTasks"
                :key="projectTaskOption.id"
              >
                {{ projectTaskOption.taskCode }}
              </option>
            </select>
          </div>
          <div v-if="v$.projectTask.$anyDirty && v$.projectTask.$invalid">
            <small class="form-text text-danger" v-for="error of v$.projectTask.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-execution-record">{{ t$('ocmmsApp.projectExecutionRecord.recordedBy') }}</label>
            <select
              class="form-select"
              id="project-execution-record-recordedBy"
              data-cy="recordedBy"
              name="recordedBy"
              v-model="projectExecutionRecord.recordedBy"
              required
            >
              <option v-if="!projectExecutionRecord.recordedBy" :value="null" selected></option>
              <option
                :value="
                  projectExecutionRecord.recordedBy && organizationMemberOption.id === projectExecutionRecord.recordedBy.id
                    ? projectExecutionRecord.recordedBy
                    : organizationMemberOption
                "
                v-for="organizationMemberOption in organizationMembers"
                :key="organizationMemberOption.id"
              >
                {{ organizationMemberOption.fullName }}
              </option>
            </select>
          </div>
          <div v-if="v$.recordedBy.$anyDirty && v$.recordedBy.$invalid">
            <small class="form-text text-danger" v-for="error of v$.recordedBy.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./project-execution-record-update.component.ts"></script>
