<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.project.home.createOrEditLabel" data-cy="ProjectCreateUpdateHeading">
          {{ t$('ocmmsApp.project.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="project.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="project.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-projectCode">{{ t$('ocmmsApp.project.projectCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="projectCode"
              id="project-projectCode"
              data-cy="projectCode"
              :class="{ valid: !v$.projectCode.$invalid, invalid: v$.projectCode.$invalid }"
              v-model="v$.projectCode.$model"
              required
            />
            <div v-if="v$.projectCode.$anyDirty && v$.projectCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.projectCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-name">{{ t$('ocmmsApp.project.name') }}</label>
            <input
              type="text"
              class="form-control"
              name="name"
              id="project-name"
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
            <label class="form-control-label" for="project-projectType">{{ t$('ocmmsApp.project.projectType') }}</label>
            <select
              class="form-select"
              name="projectType"
              :class="{ valid: !v$.projectType.$invalid, invalid: v$.projectType.$invalid }"
              v-model="v$.projectType.$model"
              id="project-projectType"
              data-cy="projectType"
              required
            >
              <option
                v-for="projectType in projectTypeValues"
                :key="projectType"
                :value="projectType"
                :label="t$('ocmmsApp.ProjectType.' + projectType)"
              >
                {{ projectType }}
              </option>
            </select>
            <div v-if="v$.projectType.$anyDirty && v$.projectType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.projectType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-status">{{ t$('ocmmsApp.project.status') }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="project-status"
              data-cy="status"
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
            <div v-if="v$.status.$anyDirty && v$.status.$invalid">
              <small class="form-text text-danger" v-for="error of v$.status.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-priority">{{ t$('ocmmsApp.project.priority') }}</label>
            <select
              class="form-select"
              name="priority"
              :class="{ valid: !v$.priority.$invalid, invalid: v$.priority.$invalid }"
              v-model="v$.priority.$model"
              id="project-priority"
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
            <label class="form-control-label" for="project-description">{{ t$('ocmmsApp.project.description') }}</label>
            <textarea
              class="form-control"
              name="description"
              id="project-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-plannedStart">{{ t$('ocmmsApp.project.plannedStart') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="project-plannedStart"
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
                id="project-plannedStart"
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
            <label class="form-control-label" for="project-plannedFinish">{{ t$('ocmmsApp.project.plannedFinish') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="project-plannedFinish"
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
                id="project-plannedFinish"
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
            <label class="form-control-label" for="project-actualStart">{{ t$('ocmmsApp.project.actualStart') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="project-actualStart"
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
                id="project-actualStart"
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
            <label class="form-control-label" for="project-actualFinish">{{ t$('ocmmsApp.project.actualFinish') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="project-actualFinish"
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
                id="project-actualFinish"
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
            <label class="form-control-label" for="project-approvedBudget">{{ t$('ocmmsApp.project.approvedBudget') }}</label>
            <input
              type="number"
              class="form-control"
              name="approvedBudget"
              id="project-approvedBudget"
              data-cy="approvedBudget"
              :class="{ valid: !v$.approvedBudget.$invalid, invalid: v$.approvedBudget.$invalid }"
              v-model.number="v$.approvedBudget.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-forecastCost">{{ t$('ocmmsApp.project.forecastCost') }}</label>
            <input
              type="number"
              class="form-control"
              name="forecastCost"
              id="project-forecastCost"
              data-cy="forecastCost"
              :class="{ valid: !v$.forecastCost.$invalid, invalid: v$.forecastCost.$invalid }"
              v-model.number="v$.forecastCost.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-actualCost">{{ t$('ocmmsApp.project.actualCost') }}</label>
            <input
              type="number"
              class="form-control"
              name="actualCost"
              id="project-actualCost"
              data-cy="actualCost"
              :class="{ valid: !v$.actualCost.$invalid, invalid: v$.actualCost.$invalid }"
              v-model.number="v$.actualCost.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-createdBy">{{ t$('ocmmsApp.project.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="project-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-createdDate">{{ t$('ocmmsApp.project.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="project-createdDate"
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
            <label class="form-control-label" for="project-lastModifiedBy">{{ t$('ocmmsApp.project.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="project-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-lastModifiedDate">{{ t$('ocmmsApp.project.lastModifiedDate') }}</label>
            <div class="d-flex">
              <input
                id="project-lastModifiedDate"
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
            <label class="form-control-label" for="project">{{ t$('ocmmsApp.project.manager') }}</label>
            <select class="form-select" id="project-manager" data-cy="manager" name="manager" v-model="project.manager" required>
              <option v-if="!project.manager" :value="null" selected></option>
              <option
                :value="project.manager && organizationMemberOption.id === project.manager.id ? project.manager : organizationMemberOption"
                v-for="organizationMemberOption in organizationMembers"
                :key="organizationMemberOption.id"
              >
                {{ organizationMemberOption.fullName }}
              </option>
            </select>
          </div>
          <div v-if="v$.manager.$anyDirty && v$.manager.$invalid">
            <small class="form-text text-danger" v-for="error of v$.manager.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project">{{ t$('ocmmsApp.project.sponsor') }}</label>
            <select class="form-select" id="project-sponsor" data-cy="sponsor" name="sponsor" v-model="project.sponsor">
              <option :value="null"></option>
              <option
                :value="project.sponsor && organizationMemberOption.id === project.sponsor.id ? project.sponsor : organizationMemberOption"
                v-for="organizationMemberOption in organizationMembers"
                :key="organizationMemberOption.id"
              >
                {{ organizationMemberOption.fullName }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project">{{ t$('ocmmsApp.project.customer') }}</label>
            <select class="form-select" id="project-customer" data-cy="customer" name="customer" v-model="project.customer">
              <option :value="null"></option>
              <option
                :value="project.customer && organizationOption.id === project.customer.id ? project.customer : organizationOption"
                v-for="organizationOption in organizations"
                :key="organizationOption.id"
              >
                {{ organizationOption.orgName }}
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
<script lang="ts" src="./project-update.component.ts"></script>
