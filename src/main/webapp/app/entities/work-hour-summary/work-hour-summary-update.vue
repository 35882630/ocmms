<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.workHourSummary.home.createOrEditLabel" data-cy="WorkHourSummaryCreateUpdateHeading">
          {{ t$('ocmmsApp.workHourSummary.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="workHourSummary.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="workHourSummary.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-hour-summary-periodType">{{ t$('ocmmsApp.workHourSummary.periodType') }}</label>
            <select
              class="form-select"
              name="periodType"
              :class="{ valid: !v$.periodType.$invalid, invalid: v$.periodType.$invalid }"
              v-model="v$.periodType.$model"
              id="work-hour-summary-periodType"
              data-cy="periodType"
              required
            >
              <option
                v-for="workHourPeriodType in workHourPeriodTypeValues"
                :key="workHourPeriodType"
                :value="workHourPeriodType"
                :label="t$('ocmmsApp.WorkHourPeriodType.' + workHourPeriodType)"
              >
                {{ workHourPeriodType }}
              </option>
            </select>
            <div v-if="v$.periodType.$anyDirty && v$.periodType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.periodType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-hour-summary-periodStart">{{ t$('ocmmsApp.workHourSummary.periodStart') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="work-hour-summary-periodStart"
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
                id="work-hour-summary-periodStart"
                data-cy="periodStart"
                type="text"
                class="form-control"
                name="periodStart"
                :class="{ valid: !v$.periodStart.$invalid, invalid: v$.periodStart.$invalid }"
                v-model="v$.periodStart.$model"
                required
              />
            </b-input-group>
            <div v-if="v$.periodStart.$anyDirty && v$.periodStart.$invalid">
              <small class="form-text text-danger" v-for="error of v$.periodStart.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-hour-summary-periodEnd">{{ t$('ocmmsApp.workHourSummary.periodEnd') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="work-hour-summary-periodEnd"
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
                id="work-hour-summary-periodEnd"
                data-cy="periodEnd"
                type="text"
                class="form-control"
                name="periodEnd"
                :class="{ valid: !v$.periodEnd.$invalid, invalid: v$.periodEnd.$invalid }"
                v-model="v$.periodEnd.$model"
                required
              />
            </b-input-group>
            <div v-if="v$.periodEnd.$anyDirty && v$.periodEnd.$invalid">
              <small class="form-text text-danger" v-for="error of v$.periodEnd.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-hour-summary-scheduledHours">{{
              t$('ocmmsApp.workHourSummary.scheduledHours')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="scheduledHours"
              id="work-hour-summary-scheduledHours"
              data-cy="scheduledHours"
              :class="{ valid: !v$.scheduledHours.$invalid, invalid: v$.scheduledHours.$invalid }"
              v-model.number="v$.scheduledHours.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-hour-summary-actualHours">{{ t$('ocmmsApp.workHourSummary.actualHours') }}</label>
            <input
              type="number"
              class="form-control"
              name="actualHours"
              id="work-hour-summary-actualHours"
              data-cy="actualHours"
              :class="{ valid: !v$.actualHours.$invalid, invalid: v$.actualHours.$invalid }"
              v-model.number="v$.actualHours.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-hour-summary-regularHours">{{ t$('ocmmsApp.workHourSummary.regularHours') }}</label>
            <input
              type="number"
              class="form-control"
              name="regularHours"
              id="work-hour-summary-regularHours"
              data-cy="regularHours"
              :class="{ valid: !v$.regularHours.$invalid, invalid: v$.regularHours.$invalid }"
              v-model.number="v$.regularHours.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-hour-summary-overtimeHours">{{
              t$('ocmmsApp.workHourSummary.overtimeHours')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="overtimeHours"
              id="work-hour-summary-overtimeHours"
              data-cy="overtimeHours"
              :class="{ valid: !v$.overtimeHours.$invalid, invalid: v$.overtimeHours.$invalid }"
              v-model.number="v$.overtimeHours.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-hour-summary-approvedOvertimeHours">{{
              t$('ocmmsApp.workHourSummary.approvedOvertimeHours')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="approvedOvertimeHours"
              id="work-hour-summary-approvedOvertimeHours"
              data-cy="approvedOvertimeHours"
              :class="{ valid: !v$.approvedOvertimeHours.$invalid, invalid: v$.approvedOvertimeHours.$invalid }"
              v-model.number="v$.approvedOvertimeHours.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-hour-summary-leaveHours">{{ t$('ocmmsApp.workHourSummary.leaveHours') }}</label>
            <input
              type="number"
              class="form-control"
              name="leaveHours"
              id="work-hour-summary-leaveHours"
              data-cy="leaveHours"
              :class="{ valid: !v$.leaveHours.$invalid, invalid: v$.leaveHours.$invalid }"
              v-model.number="v$.leaveHours.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-hour-summary-absenceHours">{{ t$('ocmmsApp.workHourSummary.absenceHours') }}</label>
            <input
              type="number"
              class="form-control"
              name="absenceHours"
              id="work-hour-summary-absenceHours"
              data-cy="absenceHours"
              :class="{ valid: !v$.absenceHours.$invalid, invalid: v$.absenceHours.$invalid }"
              v-model.number="v$.absenceHours.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-hour-summary-lateCount">{{ t$('ocmmsApp.workHourSummary.lateCount') }}</label>
            <input
              type="number"
              class="form-control"
              name="lateCount"
              id="work-hour-summary-lateCount"
              data-cy="lateCount"
              :class="{ valid: !v$.lateCount.$invalid, invalid: v$.lateCount.$invalid }"
              v-model.number="v$.lateCount.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-hour-summary-calculatedAt">{{ t$('ocmmsApp.workHourSummary.calculatedAt') }}</label>
            <div class="d-flex">
              <input
                id="work-hour-summary-calculatedAt"
                data-cy="calculatedAt"
                type="datetime-local"
                class="form-control"
                name="calculatedAt"
                :class="{ valid: !v$.calculatedAt.$invalid, invalid: v$.calculatedAt.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.calculatedAt.$model)"
                @change="updateZonedDateTimeField('calculatedAt', $event)"
              />
            </div>
            <div v-if="v$.calculatedAt.$anyDirty && v$.calculatedAt.$invalid">
              <small class="form-text text-danger" v-for="error of v$.calculatedAt.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-hour-summary-createdBy">{{ t$('ocmmsApp.workHourSummary.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="work-hour-summary-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-hour-summary-createdDate">{{ t$('ocmmsApp.workHourSummary.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="work-hour-summary-createdDate"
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
            <label class="form-control-label" for="work-hour-summary-lastModifiedBy">{{
              t$('ocmmsApp.workHourSummary.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="work-hour-summary-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-hour-summary-lastModifiedDate">{{
              t$('ocmmsApp.workHourSummary.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="work-hour-summary-lastModifiedDate"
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
            <label class="form-control-label" for="work-hour-summary">{{ t$('ocmmsApp.workHourSummary.member') }}</label>
            <select
              class="form-select"
              id="work-hour-summary-member"
              data-cy="member"
              name="member"
              v-model="workHourSummary.member"
              required
            >
              <option v-if="!workHourSummary.member" :value="null" selected></option>
              <option
                :value="
                  workHourSummary.member && organizationMemberOption.id === workHourSummary.member.id
                    ? workHourSummary.member
                    : organizationMemberOption
                "
                v-for="organizationMemberOption in organizationMembers"
                :key="organizationMemberOption.id"
              >
                {{ organizationMemberOption.fullName }}
              </option>
            </select>
          </div>
          <div v-if="v$.member.$anyDirty && v$.member.$invalid">
            <small class="form-text text-danger" v-for="error of v$.member.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-hour-summary">{{ t$('ocmmsApp.workHourSummary.plantSection') }}</label>
            <select
              class="form-select"
              id="work-hour-summary-plantSection"
              data-cy="plantSection"
              name="plantSection"
              v-model="workHourSummary.plantSection"
            >
              <option :value="null"></option>
              <option
                :value="
                  workHourSummary.plantSection && plantSectionOption.id === workHourSummary.plantSection.id
                    ? workHourSummary.plantSection
                    : plantSectionOption
                "
                v-for="plantSectionOption in plantSections"
                :key="plantSectionOption.id"
              >
                {{ plantSectionOption.code }}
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
<script lang="ts" src="./work-hour-summary-update.component.ts"></script>
