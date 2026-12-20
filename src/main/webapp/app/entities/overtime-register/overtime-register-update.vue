<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.overtimeRegister.home.createOrEditLabel" data-cy="OvertimeRegisterCreateUpdateHeading">
          {{ t$('ocmmsApp.overtimeRegister.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="overtimeRegister.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="overtimeRegister.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overtime-register-requestCode">{{ t$('ocmmsApp.overtimeRegister.requestCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="requestCode"
              id="overtime-register-requestCode"
              data-cy="requestCode"
              :class="{ valid: !v$.requestCode.$invalid, invalid: v$.requestCode.$invalid }"
              v-model="v$.requestCode.$model"
              required
            />
            <div v-if="v$.requestCode.$anyDirty && v$.requestCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.requestCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overtime-register-startDateTime">{{
              t$('ocmmsApp.overtimeRegister.startDateTime')
            }}</label>
            <div class="d-flex">
              <input
                id="overtime-register-startDateTime"
                data-cy="startDateTime"
                type="datetime-local"
                class="form-control"
                name="startDateTime"
                :class="{ valid: !v$.startDateTime.$invalid, invalid: v$.startDateTime.$invalid }"
                :value="convertDateTimeFromServer(v$.startDateTime.$model)"
                @change="updateZonedDateTimeField('startDateTime', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overtime-register-endDateTime">{{ t$('ocmmsApp.overtimeRegister.endDateTime') }}</label>
            <div class="d-flex">
              <input
                id="overtime-register-endDateTime"
                data-cy="endDateTime"
                type="datetime-local"
                class="form-control"
                name="endDateTime"
                :class="{ valid: !v$.endDateTime.$invalid, invalid: v$.endDateTime.$invalid }"
                :value="convertDateTimeFromServer(v$.endDateTime.$model)"
                @change="updateZonedDateTimeField('endDateTime', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overtime-register-description">{{ t$('ocmmsApp.overtimeRegister.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="overtime-register-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overtime-register-overtimeHours">{{
              t$('ocmmsApp.overtimeRegister.overtimeHours')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="overtimeHours"
              id="overtime-register-overtimeHours"
              data-cy="overtimeHours"
              :class="{ valid: !v$.overtimeHours.$invalid, invalid: v$.overtimeHours.$invalid }"
              v-model.number="v$.overtimeHours.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overtime-register-approvedHours">{{
              t$('ocmmsApp.overtimeRegister.approvedHours')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="approvedHours"
              id="overtime-register-approvedHours"
              data-cy="approvedHours"
              :class="{ valid: !v$.approvedHours.$invalid, invalid: v$.approvedHours.$invalid }"
              v-model.number="v$.approvedHours.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overtime-register-confirmedHours">{{
              t$('ocmmsApp.overtimeRegister.confirmedHours')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="confirmedHours"
              id="overtime-register-confirmedHours"
              data-cy="confirmedHours"
              :class="{ valid: !v$.confirmedHours.$invalid, invalid: v$.confirmedHours.$invalid }"
              v-model.number="v$.confirmedHours.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overtime-register-payroll">{{ t$('ocmmsApp.overtimeRegister.payroll') }}</label>
            <select
              class="form-select"
              name="payroll"
              :class="{ valid: !v$.payroll.$invalid, invalid: v$.payroll.$invalid }"
              v-model="v$.payroll.$model"
              id="overtime-register-payroll"
              data-cy="payroll"
            >
              <option
                v-for="overtimeRate in overtimeRateValues"
                :key="overtimeRate"
                :value="overtimeRate"
                :label="t$('ocmmsApp.OvertimeRate.' + overtimeRate)"
              >
                {{ overtimeRate }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overtime-register-overtimeType">{{
              t$('ocmmsApp.overtimeRegister.overtimeType')
            }}</label>
            <select
              class="form-select"
              name="overtimeType"
              :class="{ valid: !v$.overtimeType.$invalid, invalid: v$.overtimeType.$invalid }"
              v-model="v$.overtimeType.$model"
              id="overtime-register-overtimeType"
              data-cy="overtimeType"
            >
              <option
                v-for="overtimeType in overtimeTypeValues"
                :key="overtimeType"
                :value="overtimeType"
                :label="t$('ocmmsApp.OvertimeType.' + overtimeType)"
              >
                {{ overtimeType }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overtime-register-compensationType">{{
              t$('ocmmsApp.overtimeRegister.compensationType')
            }}</label>
            <select
              class="form-select"
              name="compensationType"
              :class="{ valid: !v$.compensationType.$invalid, invalid: v$.compensationType.$invalid }"
              v-model="v$.compensationType.$model"
              id="overtime-register-compensationType"
              data-cy="compensationType"
            >
              <option
                v-for="compensationType in compensationTypeValues"
                :key="compensationType"
                :value="compensationType"
                :label="t$('ocmmsApp.CompensationType.' + compensationType)"
              >
                {{ compensationType }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overtime-register-status">{{ t$('ocmmsApp.overtimeRegister.status') }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="overtime-register-status"
              data-cy="status"
              required
            >
              <option
                v-for="overtimeRequestStatus in overtimeRequestStatusValues"
                :key="overtimeRequestStatus"
                :value="overtimeRequestStatus"
                :label="t$('ocmmsApp.OvertimeRequestStatus.' + overtimeRequestStatus)"
              >
                {{ overtimeRequestStatus }}
              </option>
            </select>
            <div v-if="v$.status.$anyDirty && v$.status.$invalid">
              <small class="form-text text-danger" v-for="error of v$.status.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overtime-register-submittedAt">{{ t$('ocmmsApp.overtimeRegister.submittedAt') }}</label>
            <div class="d-flex">
              <input
                id="overtime-register-submittedAt"
                data-cy="submittedAt"
                type="datetime-local"
                class="form-control"
                name="submittedAt"
                :class="{ valid: !v$.submittedAt.$invalid, invalid: v$.submittedAt.$invalid }"
                :value="convertDateTimeFromServer(v$.submittedAt.$model)"
                @change="updateZonedDateTimeField('submittedAt', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overtime-register-requestDate">{{ t$('ocmmsApp.overtimeRegister.requestDate') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="overtime-register-requestDate"
                  v-model="v$.requestDate.$model"
                  name="requestDate"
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
                id="overtime-register-requestDate"
                data-cy="requestDate"
                type="text"
                class="form-control"
                name="requestDate"
                :class="{ valid: !v$.requestDate.$invalid, invalid: v$.requestDate.$invalid }"
                v-model="v$.requestDate.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overtime-register-requestApproveDate">{{
              t$('ocmmsApp.overtimeRegister.requestApproveDate')
            }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="overtime-register-requestApproveDate"
                  v-model="v$.requestApproveDate.$model"
                  name="requestApproveDate"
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
                id="overtime-register-requestApproveDate"
                data-cy="requestApproveDate"
                type="text"
                class="form-control"
                name="requestApproveDate"
                :class="{ valid: !v$.requestApproveDate.$invalid, invalid: v$.requestApproveDate.$invalid }"
                v-model="v$.requestApproveDate.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overtime-register-confirmApproveDate">{{
              t$('ocmmsApp.overtimeRegister.confirmApproveDate')
            }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="overtime-register-confirmApproveDate"
                  v-model="v$.confirmApproveDate.$model"
                  name="confirmApproveDate"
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
                id="overtime-register-confirmApproveDate"
                data-cy="confirmApproveDate"
                type="text"
                class="form-control"
                name="confirmApproveDate"
                :class="{ valid: !v$.confirmApproveDate.$invalid, invalid: v$.confirmApproveDate.$invalid }"
                v-model="v$.confirmApproveDate.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overtime-register-memo">{{ t$('ocmmsApp.overtimeRegister.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="overtime-register-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overtime-register-createdBy">{{ t$('ocmmsApp.overtimeRegister.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="overtime-register-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overtime-register-createdDate">{{ t$('ocmmsApp.overtimeRegister.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="overtime-register-createdDate"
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
            <label class="form-control-label" for="overtime-register-lastModifiedBy">{{
              t$('ocmmsApp.overtimeRegister.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="overtime-register-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overtime-register-lastModifiedDate">{{
              t$('ocmmsApp.overtimeRegister.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="overtime-register-lastModifiedDate"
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
            <label class="form-control-label" for="overtime-register">{{ t$('ocmmsApp.overtimeRegister.requester') }}</label>
            <select
              class="form-select"
              id="overtime-register-requester"
              data-cy="requester"
              name="requester"
              v-model="overtimeRegister.requester"
            >
              <option :value="null"></option>
              <option
                :value="
                  overtimeRegister.requester && organizationMemberOption.id === overtimeRegister.requester.id
                    ? overtimeRegister.requester
                    : organizationMemberOption
                "
                v-for="organizationMemberOption in organizationMembers"
                :key="organizationMemberOption.id"
              >
                {{ organizationMemberOption.id }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overtime-register">{{ t$('ocmmsApp.overtimeRegister.approvedBy') }}</label>
            <select
              class="form-select"
              id="overtime-register-approvedBy"
              data-cy="approvedBy"
              name="approvedBy"
              v-model="overtimeRegister.approvedBy"
            >
              <option :value="null"></option>
              <option
                :value="
                  overtimeRegister.approvedBy && organizationMemberOption.id === overtimeRegister.approvedBy.id
                    ? overtimeRegister.approvedBy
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
            <label class="form-control-label" for="overtime-register">{{ t$('ocmmsApp.overtimeRegister.confirmedBy') }}</label>
            <select
              class="form-select"
              id="overtime-register-confirmedBy"
              data-cy="confirmedBy"
              name="confirmedBy"
              v-model="overtimeRegister.confirmedBy"
            >
              <option :value="null"></option>
              <option
                :value="
                  overtimeRegister.confirmedBy && organizationMemberOption.id === overtimeRegister.confirmedBy.id
                    ? overtimeRegister.confirmedBy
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
<script lang="ts" src="./overtime-register-update.component.ts"></script>
