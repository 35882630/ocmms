<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.attendanceRecord.home.createOrEditLabel" data-cy="AttendanceRecordCreateUpdateHeading">
          {{ t$('ocmmsApp.attendanceRecord.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="attendanceRecord.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="attendanceRecord.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="attendance-record-recordCode">{{ t$('ocmmsApp.attendanceRecord.recordCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="recordCode"
              id="attendance-record-recordCode"
              data-cy="recordCode"
              :class="{ valid: !v$.recordCode.$invalid, invalid: v$.recordCode.$invalid }"
              v-model="v$.recordCode.$model"
              required
            />
            <div v-if="v$.recordCode.$anyDirty && v$.recordCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.recordCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="attendance-record-workDate">{{ t$('ocmmsApp.attendanceRecord.workDate') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="attendance-record-workDate"
                  v-model="v$.workDate.$model"
                  name="workDate"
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
                id="attendance-record-workDate"
                data-cy="workDate"
                type="text"
                class="form-control"
                name="workDate"
                :class="{ valid: !v$.workDate.$invalid, invalid: v$.workDate.$invalid }"
                v-model="v$.workDate.$model"
                required
              />
            </b-input-group>
            <div v-if="v$.workDate.$anyDirty && v$.workDate.$invalid">
              <small class="form-text text-danger" v-for="error of v$.workDate.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="attendance-record-checkInAt">{{ t$('ocmmsApp.attendanceRecord.checkInAt') }}</label>
            <div class="d-flex">
              <input
                id="attendance-record-checkInAt"
                data-cy="checkInAt"
                type="datetime-local"
                class="form-control"
                name="checkInAt"
                :class="{ valid: !v$.checkInAt.$invalid, invalid: v$.checkInAt.$invalid }"
                :value="convertDateTimeFromServer(v$.checkInAt.$model)"
                @change="updateZonedDateTimeField('checkInAt', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="attendance-record-checkOutAt">{{ t$('ocmmsApp.attendanceRecord.checkOutAt') }}</label>
            <div class="d-flex">
              <input
                id="attendance-record-checkOutAt"
                data-cy="checkOutAt"
                type="datetime-local"
                class="form-control"
                name="checkOutAt"
                :class="{ valid: !v$.checkOutAt.$invalid, invalid: v$.checkOutAt.$invalid }"
                :value="convertDateTimeFromServer(v$.checkOutAt.$model)"
                @change="updateZonedDateTimeField('checkOutAt', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="attendance-record-breakMinutes">{{
              t$('ocmmsApp.attendanceRecord.breakMinutes')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="breakMinutes"
              id="attendance-record-breakMinutes"
              data-cy="breakMinutes"
              :class="{ valid: !v$.breakMinutes.$invalid, invalid: v$.breakMinutes.$invalid }"
              v-model.number="v$.breakMinutes.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="attendance-record-workedMinutes">{{
              t$('ocmmsApp.attendanceRecord.workedMinutes')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="workedMinutes"
              id="attendance-record-workedMinutes"
              data-cy="workedMinutes"
              :class="{ valid: !v$.workedMinutes.$invalid, invalid: v$.workedMinutes.$invalid }"
              v-model.number="v$.workedMinutes.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="attendance-record-overtimeMinutes">{{
              t$('ocmmsApp.attendanceRecord.overtimeMinutes')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="overtimeMinutes"
              id="attendance-record-overtimeMinutes"
              data-cy="overtimeMinutes"
              :class="{ valid: !v$.overtimeMinutes.$invalid, invalid: v$.overtimeMinutes.$invalid }"
              v-model.number="v$.overtimeMinutes.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="attendance-record-lateMinutes">{{ t$('ocmmsApp.attendanceRecord.lateMinutes') }}</label>
            <input
              type="number"
              class="form-control"
              name="lateMinutes"
              id="attendance-record-lateMinutes"
              data-cy="lateMinutes"
              :class="{ valid: !v$.lateMinutes.$invalid, invalid: v$.lateMinutes.$invalid }"
              v-model.number="v$.lateMinutes.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="attendance-record-earlyLeaveMinutes">{{
              t$('ocmmsApp.attendanceRecord.earlyLeaveMinutes')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="earlyLeaveMinutes"
              id="attendance-record-earlyLeaveMinutes"
              data-cy="earlyLeaveMinutes"
              :class="{ valid: !v$.earlyLeaveMinutes.$invalid, invalid: v$.earlyLeaveMinutes.$invalid }"
              v-model.number="v$.earlyLeaveMinutes.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="attendance-record-status">{{ t$('ocmmsApp.attendanceRecord.status') }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="attendance-record-status"
              data-cy="status"
              required
            >
              <option
                v-for="attendanceStatus in attendanceStatusValues"
                :key="attendanceStatus"
                :value="attendanceStatus"
                :label="t$('ocmmsApp.AttendanceStatus.' + attendanceStatus)"
              >
                {{ attendanceStatus }}
              </option>
            </select>
            <div v-if="v$.status.$anyDirty && v$.status.$invalid">
              <small class="form-text text-danger" v-for="error of v$.status.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="attendance-record-source">{{ t$('ocmmsApp.attendanceRecord.source') }}</label>
            <select
              class="form-select"
              name="source"
              :class="{ valid: !v$.source.$invalid, invalid: v$.source.$invalid }"
              v-model="v$.source.$model"
              id="attendance-record-source"
              data-cy="source"
              required
            >
              <option
                v-for="attendanceSource in attendanceSourceValues"
                :key="attendanceSource"
                :value="attendanceSource"
                :label="t$('ocmmsApp.AttendanceSource.' + attendanceSource)"
              >
                {{ attendanceSource }}
              </option>
            </select>
            <div v-if="v$.source.$anyDirty && v$.source.$invalid">
              <small class="form-text text-danger" v-for="error of v$.source.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="attendance-record-correctionReason">{{
              t$('ocmmsApp.attendanceRecord.correctionReason')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="correctionReason"
              id="attendance-record-correctionReason"
              data-cy="correctionReason"
              :class="{ valid: !v$.correctionReason.$invalid, invalid: v$.correctionReason.$invalid }"
              v-model="v$.correctionReason.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="attendance-record-createdBy">{{ t$('ocmmsApp.attendanceRecord.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="attendance-record-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="attendance-record-createdDate">{{ t$('ocmmsApp.attendanceRecord.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="attendance-record-createdDate"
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
            <label class="form-control-label" for="attendance-record-lastModifiedBy">{{
              t$('ocmmsApp.attendanceRecord.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="attendance-record-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="attendance-record-lastModifiedDate">{{
              t$('ocmmsApp.attendanceRecord.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="attendance-record-lastModifiedDate"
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
            <label class="form-control-label" for="attendance-record">{{ t$('ocmmsApp.attendanceRecord.member') }}</label>
            <select
              class="form-select"
              id="attendance-record-member"
              data-cy="member"
              name="member"
              v-model="attendanceRecord.member"
              required
            >
              <option v-if="!attendanceRecord.member" :value="null" selected></option>
              <option
                :value="
                  attendanceRecord.member && organizationMemberOption.id === attendanceRecord.member.id
                    ? attendanceRecord.member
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
            <label class="form-control-label" for="attendance-record">{{ t$('ocmmsApp.attendanceRecord.shiftAssignment') }}</label>
            <select
              class="form-select"
              id="attendance-record-shiftAssignment"
              data-cy="shiftAssignment"
              name="shiftAssignment"
              v-model="attendanceRecord.shiftAssignment"
            >
              <option :value="null"></option>
              <option
                :value="
                  attendanceRecord.shiftAssignment && shiftAssignmentOption.id === attendanceRecord.shiftAssignment.id
                    ? attendanceRecord.shiftAssignment
                    : shiftAssignmentOption
                "
                v-for="shiftAssignmentOption in shiftAssignments"
                :key="shiftAssignmentOption.id"
              >
                {{ shiftAssignmentOption.assignmentCode }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="attendance-record">{{ t$('ocmmsApp.attendanceRecord.leaveRequest') }}</label>
            <select
              class="form-select"
              id="attendance-record-leaveRequest"
              data-cy="leaveRequest"
              name="leaveRequest"
              v-model="attendanceRecord.leaveRequest"
            >
              <option :value="null"></option>
              <option
                :value="
                  attendanceRecord.leaveRequest && leaveRequestOption.id === attendanceRecord.leaveRequest.id
                    ? attendanceRecord.leaveRequest
                    : leaveRequestOption
                "
                v-for="leaveRequestOption in leaveRequests"
                :key="leaveRequestOption.id"
              >
                {{ leaveRequestOption.requestCode }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="attendance-record">{{ t$('ocmmsApp.attendanceRecord.checkInRead') }}</label>
            <select
              class="form-select"
              id="attendance-record-checkInRead"
              data-cy="checkInRead"
              name="checkInRead"
              v-model="attendanceRecord.checkInRead"
            >
              <option :value="null"></option>
              <option
                :value="
                  attendanceRecord.checkInRead && rfidReadRecordOption.id === attendanceRecord.checkInRead.id
                    ? attendanceRecord.checkInRead
                    : rfidReadRecordOption
                "
                v-for="rfidReadRecordOption in rfidReadRecords"
                :key="rfidReadRecordOption.id"
              >
                {{ rfidReadRecordOption.readAt }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="attendance-record">{{ t$('ocmmsApp.attendanceRecord.checkOutRead') }}</label>
            <select
              class="form-select"
              id="attendance-record-checkOutRead"
              data-cy="checkOutRead"
              name="checkOutRead"
              v-model="attendanceRecord.checkOutRead"
            >
              <option :value="null"></option>
              <option
                :value="
                  attendanceRecord.checkOutRead && rfidReadRecordOption.id === attendanceRecord.checkOutRead.id
                    ? attendanceRecord.checkOutRead
                    : rfidReadRecordOption
                "
                v-for="rfidReadRecordOption in rfidReadRecords"
                :key="rfidReadRecordOption.id"
              >
                {{ rfidReadRecordOption.readAt }}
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
<script lang="ts" src="./attendance-record-update.component.ts"></script>
