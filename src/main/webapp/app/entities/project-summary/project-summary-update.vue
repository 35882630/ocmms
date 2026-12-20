<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.projectSummary.home.createOrEditLabel" data-cy="ProjectSummaryCreateUpdateHeading">
          {{ t$('ocmmsApp.projectSummary.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="projectSummary.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="projectSummary.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-summary-summaryCode">{{ t$('ocmmsApp.projectSummary.summaryCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="summaryCode"
              id="project-summary-summaryCode"
              data-cy="summaryCode"
              :class="{ valid: !v$.summaryCode.$invalid, invalid: v$.summaryCode.$invalid }"
              v-model="v$.summaryCode.$model"
              required
            />
            <div v-if="v$.summaryCode.$anyDirty && v$.summaryCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.summaryCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-summary-summaryType">{{ t$('ocmmsApp.projectSummary.summaryType') }}</label>
            <select
              class="form-select"
              name="summaryType"
              :class="{ valid: !v$.summaryType.$invalid, invalid: v$.summaryType.$invalid }"
              v-model="v$.summaryType.$model"
              id="project-summary-summaryType"
              data-cy="summaryType"
              required
            >
              <option
                v-for="projectSummaryType in projectSummaryTypeValues"
                :key="projectSummaryType"
                :value="projectSummaryType"
                :label="t$('ocmmsApp.ProjectSummaryType.' + projectSummaryType)"
              >
                {{ projectSummaryType }}
              </option>
            </select>
            <div v-if="v$.summaryType.$anyDirty && v$.summaryType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.summaryType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-summary-periodStart">{{ t$('ocmmsApp.projectSummary.periodStart') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="project-summary-periodStart"
                  v-model="v$.periodStart.$model"
                  name="periodStart"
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
                id="project-summary-periodStart"
                data-cy="periodStart"
                type="text"
                class="form-control"
                name="periodStart"
                :class="{ valid: !v$.periodStart.$invalid, invalid: v$.periodStart.$invalid }"
                v-model="v$.periodStart.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-summary-periodEnd">{{ t$('ocmmsApp.projectSummary.periodEnd') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="project-summary-periodEnd"
                  v-model="v$.periodEnd.$model"
                  name="periodEnd"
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
                id="project-summary-periodEnd"
                data-cy="periodEnd"
                type="text"
                class="form-control"
                name="periodEnd"
                :class="{ valid: !v$.periodEnd.$invalid, invalid: v$.periodEnd.$invalid }"
                v-model="v$.periodEnd.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-summary-overallStatus">{{ t$('ocmmsApp.projectSummary.overallStatus') }}</label>
            <select
              class="form-select"
              name="overallStatus"
              :class="{ valid: !v$.overallStatus.$invalid, invalid: v$.overallStatus.$invalid }"
              v-model="v$.overallStatus.$model"
              id="project-summary-overallStatus"
              data-cy="overallStatus"
              required
            >
              <option
                v-for="projectStatus in projectStatusValues"
                :key="projectStatus"
                :value="projectStatus"
                :label="t$('ocmmsApp.ProjectStatus.' + projectStatus)"
              >
                {{ projectStatus }}
              </option>
            </select>
            <div v-if="v$.overallStatus.$anyDirty && v$.overallStatus.$invalid">
              <small class="form-text text-danger" v-for="error of v$.overallStatus.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-summary-executiveSummary">{{
              t$('ocmmsApp.projectSummary.executiveSummary')
            }}</label>
            <textarea
              class="form-control"
              name="executiveSummary"
              id="project-summary-executiveSummary"
              data-cy="executiveSummary"
              :class="{ valid: !v$.executiveSummary.$invalid, invalid: v$.executiveSummary.$invalid }"
              v-model="v$.executiveSummary.$model"
              required
            ></textarea>
            <div v-if="v$.executiveSummary.$anyDirty && v$.executiveSummary.$invalid">
              <small class="form-text text-danger" v-for="error of v$.executiveSummary.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-summary-completedMilestones">{{
              t$('ocmmsApp.projectSummary.completedMilestones')
            }}</label>
            <textarea
              class="form-control"
              name="completedMilestones"
              id="project-summary-completedMilestones"
              data-cy="completedMilestones"
              :class="{ valid: !v$.completedMilestones.$invalid, invalid: v$.completedMilestones.$invalid }"
              v-model="v$.completedMilestones.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-summary-risksAndIssues">{{
              t$('ocmmsApp.projectSummary.risksAndIssues')
            }}</label>
            <textarea
              class="form-control"
              name="risksAndIssues"
              id="project-summary-risksAndIssues"
              data-cy="risksAndIssues"
              :class="{ valid: !v$.risksAndIssues.$invalid, invalid: v$.risksAndIssues.$invalid }"
              v-model="v$.risksAndIssues.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-summary-lessonsLearned">{{
              t$('ocmmsApp.projectSummary.lessonsLearned')
            }}</label>
            <textarea
              class="form-control"
              name="lessonsLearned"
              id="project-summary-lessonsLearned"
              data-cy="lessonsLearned"
              :class="{ valid: !v$.lessonsLearned.$invalid, invalid: v$.lessonsLearned.$invalid }"
              v-model="v$.lessonsLearned.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-summary-nextSteps">{{ t$('ocmmsApp.projectSummary.nextSteps') }}</label>
            <textarea
              class="form-control"
              name="nextSteps"
              id="project-summary-nextSteps"
              data-cy="nextSteps"
              :class="{ valid: !v$.nextSteps.$invalid, invalid: v$.nextSteps.$invalid }"
              v-model="v$.nextSteps.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-summary-finalCost">{{ t$('ocmmsApp.projectSummary.finalCost') }}</label>
            <input
              type="number"
              class="form-control"
              name="finalCost"
              id="project-summary-finalCost"
              data-cy="finalCost"
              :class="{ valid: !v$.finalCost.$invalid, invalid: v$.finalCost.$invalid }"
              v-model.number="v$.finalCost.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-summary-reportedAt">{{ t$('ocmmsApp.projectSummary.reportedAt') }}</label>
            <div class="d-flex">
              <input
                id="project-summary-reportedAt"
                data-cy="reportedAt"
                type="datetime-local"
                class="form-control"
                name="reportedAt"
                :class="{ valid: !v$.reportedAt.$invalid, invalid: v$.reportedAt.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.reportedAt.$model)"
                @change="updateZonedDateTimeField('reportedAt', $event)"
              />
            </div>
            <div v-if="v$.reportedAt.$anyDirty && v$.reportedAt.$invalid">
              <small class="form-text text-danger" v-for="error of v$.reportedAt.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-summary-createdBy">{{ t$('ocmmsApp.projectSummary.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="project-summary-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-summary-createdDate">{{ t$('ocmmsApp.projectSummary.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="project-summary-createdDate"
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
            <label class="form-control-label" for="project-summary-lastModifiedBy">{{
              t$('ocmmsApp.projectSummary.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="project-summary-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-summary-lastModifiedDate">{{
              t$('ocmmsApp.projectSummary.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="project-summary-lastModifiedDate"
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
            <label class="form-control-label" for="project-summary">{{ t$('ocmmsApp.projectSummary.project') }}</label>
            <select
              class="form-select"
              id="project-summary-project"
              data-cy="project"
              name="project"
              v-model="projectSummary.project"
              required
            >
              <option v-if="!projectSummary.project" :value="null" selected></option>
              <option
                :value="projectSummary.project && projectOption.id === projectSummary.project.id ? projectSummary.project : projectOption"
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
            <label class="form-control-label" for="project-summary">{{ t$('ocmmsApp.projectSummary.reportedBy') }}</label>
            <select
              class="form-select"
              id="project-summary-reportedBy"
              data-cy="reportedBy"
              name="reportedBy"
              v-model="projectSummary.reportedBy"
              required
            >
              <option v-if="!projectSummary.reportedBy" :value="null" selected></option>
              <option
                :value="
                  projectSummary.reportedBy && organizationMemberOption.id === projectSummary.reportedBy.id
                    ? projectSummary.reportedBy
                    : organizationMemberOption
                "
                v-for="organizationMemberOption in organizationMembers"
                :key="organizationMemberOption.id"
              >
                {{ organizationMemberOption.fullName }}
              </option>
            </select>
          </div>
          <div v-if="v$.reportedBy.$anyDirty && v$.reportedBy.$invalid">
            <small class="form-text text-danger" v-for="error of v$.reportedBy.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./project-summary-update.component.ts"></script>
