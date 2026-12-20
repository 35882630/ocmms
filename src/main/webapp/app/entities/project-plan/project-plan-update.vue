<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.projectPlan.home.createOrEditLabel" data-cy="ProjectPlanCreateUpdateHeading">
          {{ t$('ocmmsApp.projectPlan.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="projectPlan.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="projectPlan.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-plan-planCode">{{ t$('ocmmsApp.projectPlan.planCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="planCode"
              id="project-plan-planCode"
              data-cy="planCode"
              :class="{ valid: !v$.planCode.$invalid, invalid: v$.planCode.$invalid }"
              v-model="v$.planCode.$model"
              required
            />
            <div v-if="v$.planCode.$anyDirty && v$.planCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.planCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-plan-versionNumber">{{ t$('ocmmsApp.projectPlan.versionNumber') }}</label>
            <input
              type="number"
              class="form-control"
              name="versionNumber"
              id="project-plan-versionNumber"
              data-cy="versionNumber"
              :class="{ valid: !v$.versionNumber.$invalid, invalid: v$.versionNumber.$invalid }"
              v-model.number="v$.versionNumber.$model"
              required
            />
            <div v-if="v$.versionNumber.$anyDirty && v$.versionNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.versionNumber.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-plan-planType">{{ t$('ocmmsApp.projectPlan.planType') }}</label>
            <select
              class="form-select"
              name="planType"
              :class="{ valid: !v$.planType.$invalid, invalid: v$.planType.$invalid }"
              v-model="v$.planType.$model"
              id="project-plan-planType"
              data-cy="planType"
              required
            >
              <option
                v-for="projectPlanType in projectPlanTypeValues"
                :key="projectPlanType"
                :value="projectPlanType"
                :label="t$('ocmmsApp.ProjectPlanType.' + projectPlanType)"
              >
                {{ projectPlanType }}
              </option>
            </select>
            <div v-if="v$.planType.$anyDirty && v$.planType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.planType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-plan-status">{{ t$('ocmmsApp.projectPlan.status') }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="project-plan-status"
              data-cy="status"
              required
            >
              <option
                v-for="projectPlanStatus in projectPlanStatusValues"
                :key="projectPlanStatus"
                :value="projectPlanStatus"
                :label="t$('ocmmsApp.ProjectPlanStatus.' + projectPlanStatus)"
              >
                {{ projectPlanStatus }}
              </option>
            </select>
            <div v-if="v$.status.$anyDirty && v$.status.$invalid">
              <small class="form-text text-danger" v-for="error of v$.status.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-plan-plannedStart">{{ t$('ocmmsApp.projectPlan.plannedStart') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="project-plan-plannedStart"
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
                id="project-plan-plannedStart"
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
            <label class="form-control-label" for="project-plan-plannedFinish">{{ t$('ocmmsApp.projectPlan.plannedFinish') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="project-plan-plannedFinish"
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
                id="project-plan-plannedFinish"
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
            <label class="form-control-label" for="project-plan-baselineStart">{{ t$('ocmmsApp.projectPlan.baselineStart') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="project-plan-baselineStart"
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
                id="project-plan-baselineStart"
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
            <label class="form-control-label" for="project-plan-baselineFinish">{{ t$('ocmmsApp.projectPlan.baselineFinish') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="project-plan-baselineFinish"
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
                id="project-plan-baselineFinish"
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
            <label class="form-control-label" for="project-plan-budgetBaseline">{{ t$('ocmmsApp.projectPlan.budgetBaseline') }}</label>
            <input
              type="number"
              class="form-control"
              name="budgetBaseline"
              id="project-plan-budgetBaseline"
              data-cy="budgetBaseline"
              :class="{ valid: !v$.budgetBaseline.$invalid, invalid: v$.budgetBaseline.$invalid }"
              v-model.number="v$.budgetBaseline.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-plan-approvedAt">{{ t$('ocmmsApp.projectPlan.approvedAt') }}</label>
            <div class="d-flex">
              <input
                id="project-plan-approvedAt"
                data-cy="approvedAt"
                type="datetime-local"
                class="form-control"
                name="approvedAt"
                :class="{ valid: !v$.approvedAt.$invalid, invalid: v$.approvedAt.$invalid }"
                :value="convertDateTimeFromServer(v$.approvedAt.$model)"
                @change="updateZonedDateTimeField('approvedAt', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-plan-changeSummary">{{ t$('ocmmsApp.projectPlan.changeSummary') }}</label>
            <input
              type="text"
              class="form-control"
              name="changeSummary"
              id="project-plan-changeSummary"
              data-cy="changeSummary"
              :class="{ valid: !v$.changeSummary.$invalid, invalid: v$.changeSummary.$invalid }"
              v-model="v$.changeSummary.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-plan-createdBy">{{ t$('ocmmsApp.projectPlan.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="project-plan-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-plan-createdDate">{{ t$('ocmmsApp.projectPlan.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="project-plan-createdDate"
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
            <label class="form-control-label" for="project-plan-lastModifiedBy">{{ t$('ocmmsApp.projectPlan.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="project-plan-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-plan-lastModifiedDate">{{ t$('ocmmsApp.projectPlan.lastModifiedDate') }}</label>
            <div class="d-flex">
              <input
                id="project-plan-lastModifiedDate"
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
            <label class="form-control-label" for="project-plan">{{ t$('ocmmsApp.projectPlan.project') }}</label>
            <select class="form-select" id="project-plan-project" data-cy="project" name="project" v-model="projectPlan.project" required>
              <option v-if="!projectPlan.project" :value="null" selected></option>
              <option
                :value="projectPlan.project && projectOption.id === projectPlan.project.id ? projectPlan.project : projectOption"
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
            <label class="form-control-label" for="project-plan">{{ t$('ocmmsApp.projectPlan.approvedBy') }}</label>
            <select
              class="form-select"
              id="project-plan-approvedBy"
              data-cy="approvedBy"
              name="approvedBy"
              v-model="projectPlan.approvedBy"
            >
              <option :value="null"></option>
              <option
                :value="
                  projectPlan.approvedBy && organizationMemberOption.id === projectPlan.approvedBy.id
                    ? projectPlan.approvedBy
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
          <button type="button" id="cancel-save" data-cy="entityCreateCancelButton" class="btn btn-secondary" @click="previousState()">
            <font-awesome-icon icon="ban"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.cancel') }}</span>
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
<script lang="ts" src="./project-plan-update.component.ts"></script>
