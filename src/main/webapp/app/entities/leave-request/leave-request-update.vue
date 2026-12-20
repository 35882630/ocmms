<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.leaveRequest.home.createOrEditLabel" data-cy="LeaveRequestCreateUpdateHeading">
          {{ t$('ocmmsApp.leaveRequest.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="leaveRequest.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="leaveRequest.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="leave-request-requestCode">{{ t$('ocmmsApp.leaveRequest.requestCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="requestCode"
              id="leave-request-requestCode"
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
            <label class="form-control-label" for="leave-request-leaveType">{{ t$('ocmmsApp.leaveRequest.leaveType') }}</label>
            <select
              class="form-select"
              name="leaveType"
              :class="{ valid: !v$.leaveType.$invalid, invalid: v$.leaveType.$invalid }"
              v-model="v$.leaveType.$model"
              id="leave-request-leaveType"
              data-cy="leaveType"
            >
              <option
                v-for="leaveType in leaveTypeValues"
                :key="leaveType"
                :value="leaveType"
                :label="t$('ocmmsApp.LeaveType.' + leaveType)"
              >
                {{ leaveType }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="leave-request-startDateTime">{{ t$('ocmmsApp.leaveRequest.startDateTime') }}</label>
            <div class="d-flex">
              <input
                id="leave-request-startDateTime"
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
            <label class="form-control-label" for="leave-request-endDateTime">{{ t$('ocmmsApp.leaveRequest.endDateTime') }}</label>
            <div class="d-flex">
              <input
                id="leave-request-endDateTime"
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
            <label class="form-control-label" for="leave-request-approveDateTime">{{ t$('ocmmsApp.leaveRequest.approveDateTime') }}</label>
            <div class="d-flex">
              <input
                id="leave-request-approveDateTime"
                data-cy="approveDateTime"
                type="datetime-local"
                class="form-control"
                name="approveDateTime"
                :class="{ valid: !v$.approveDateTime.$invalid, invalid: v$.approveDateTime.$invalid }"
                :value="convertDateTimeFromServer(v$.approveDateTime.$model)"
                @change="updateZonedDateTimeField('approveDateTime', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="leave-request-requestDate">{{ t$('ocmmsApp.leaveRequest.requestDate') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="leave-request-requestDate"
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
                id="leave-request-requestDate"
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
            <label class="form-control-label" for="leave-request-durationHours">{{ t$('ocmmsApp.leaveRequest.durationHours') }}</label>
            <input
              type="number"
              class="form-control"
              name="durationHours"
              id="leave-request-durationHours"
              data-cy="durationHours"
              :class="{ valid: !v$.durationHours.$invalid, invalid: v$.durationHours.$invalid }"
              v-model.number="v$.durationHours.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="leave-request-description">{{ t$('ocmmsApp.leaveRequest.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="leave-request-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="leave-request-attachments">{{ t$('ocmmsApp.leaveRequest.attachments') }}</label>
            <input
              type="text"
              class="form-control"
              name="attachments"
              id="leave-request-attachments"
              data-cy="attachments"
              :class="{ valid: !v$.attachments.$invalid, invalid: v$.attachments.$invalid }"
              v-model="v$.attachments.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="leave-request-status">{{ t$('ocmmsApp.leaveRequest.status') }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="leave-request-status"
              data-cy="status"
              required
            >
              <option
                v-for="leaveRequestStatus in leaveRequestStatusValues"
                :key="leaveRequestStatus"
                :value="leaveRequestStatus"
                :label="t$('ocmmsApp.LeaveRequestStatus.' + leaveRequestStatus)"
              >
                {{ leaveRequestStatus }}
              </option>
            </select>
            <div v-if="v$.status.$anyDirty && v$.status.$invalid">
              <small class="form-text text-danger" v-for="error of v$.status.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="leave-request-submittedAt">{{ t$('ocmmsApp.leaveRequest.submittedAt') }}</label>
            <div class="d-flex">
              <input
                id="leave-request-submittedAt"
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
            <label class="form-control-label" for="leave-request-decisionComment">{{ t$('ocmmsApp.leaveRequest.decisionComment') }}</label>
            <input
              type="text"
              class="form-control"
              name="decisionComment"
              id="leave-request-decisionComment"
              data-cy="decisionComment"
              :class="{ valid: !v$.decisionComment.$invalid, invalid: v$.decisionComment.$invalid }"
              v-model="v$.decisionComment.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="leave-request-createdBy">{{ t$('ocmmsApp.leaveRequest.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="leave-request-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="leave-request-createdDate">{{ t$('ocmmsApp.leaveRequest.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="leave-request-createdDate"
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
            <label class="form-control-label" for="leave-request-lastModifiedBy">{{ t$('ocmmsApp.leaveRequest.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="leave-request-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="leave-request-lastModifiedDate">{{
              t$('ocmmsApp.leaveRequest.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="leave-request-lastModifiedDate"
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
            <label class="form-control-label" for="leave-request">{{ t$('ocmmsApp.leaveRequest.requestor') }}</label>
            <select class="form-select" id="leave-request-requestor" data-cy="requestor" name="requestor" v-model="leaveRequest.requestor">
              <option :value="null"></option>
              <option
                :value="
                  leaveRequest.requestor && organizationMemberOption.id === leaveRequest.requestor.id
                    ? leaveRequest.requestor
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
            <label class="form-control-label" for="leave-request">{{ t$('ocmmsApp.leaveRequest.approver') }}</label>
            <select class="form-select" id="leave-request-approver" data-cy="approver" name="approver" v-model="leaveRequest.approver">
              <option :value="null"></option>
              <option
                :value="
                  leaveRequest.approver && organizationMemberOption.id === leaveRequest.approver.id
                    ? leaveRequest.approver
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
<script lang="ts" src="./leave-request-update.component.ts"></script>
