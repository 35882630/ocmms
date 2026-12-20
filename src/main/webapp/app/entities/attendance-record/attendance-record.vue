<template>
  <div>
    <h2 id="page-heading" data-cy="AttendanceRecordHeading">
      <span id="attendance-record">{{ t$('ocmmsApp.attendanceRecord.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.attendanceRecord.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'AttendanceRecordCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-attendance-record"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.attendanceRecord.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && attendanceRecords?.length === 0">
      <span>{{ t$('ocmmsApp.attendanceRecord.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="attendanceRecords?.length > 0">
      <table class="table table-striped" aria-describedby="attendanceRecords">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('recordCode')">
              <span>{{ t$('ocmmsApp.attendanceRecord.recordCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="recordCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('workDate')">
              <span>{{ t$('ocmmsApp.attendanceRecord.workDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="workDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('checkInAt')">
              <span>{{ t$('ocmmsApp.attendanceRecord.checkInAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="checkInAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('checkOutAt')">
              <span>{{ t$('ocmmsApp.attendanceRecord.checkOutAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="checkOutAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('breakMinutes')">
              <span>{{ t$('ocmmsApp.attendanceRecord.breakMinutes') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="breakMinutes"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('workedMinutes')">
              <span>{{ t$('ocmmsApp.attendanceRecord.workedMinutes') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="workedMinutes"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('overtimeMinutes')">
              <span>{{ t$('ocmmsApp.attendanceRecord.overtimeMinutes') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="overtimeMinutes"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lateMinutes')">
              <span>{{ t$('ocmmsApp.attendanceRecord.lateMinutes') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lateMinutes"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('earlyLeaveMinutes')">
              <span>{{ t$('ocmmsApp.attendanceRecord.earlyLeaveMinutes') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="earlyLeaveMinutes"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('status')">
              <span>{{ t$('ocmmsApp.attendanceRecord.status') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="status"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('source')">
              <span>{{ t$('ocmmsApp.attendanceRecord.source') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="source"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('correctionReason')">
              <span>{{ t$('ocmmsApp.attendanceRecord.correctionReason') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="correctionReason"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.attendanceRecord.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.attendanceRecord.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.attendanceRecord.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.attendanceRecord.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('member.fullName')">
              <span>{{ t$('ocmmsApp.attendanceRecord.member') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="member.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('shiftAssignment.assignmentCode')">
              <span>{{ t$('ocmmsApp.attendanceRecord.shiftAssignment') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="shiftAssignment.assignmentCode"
              ></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('leaveRequest.requestCode')">
              <span>{{ t$('ocmmsApp.attendanceRecord.leaveRequest') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="leaveRequest.requestCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('checkInRead.readAt')">
              <span>{{ t$('ocmmsApp.attendanceRecord.checkInRead') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="checkInRead.readAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('checkOutRead.readAt')">
              <span>{{ t$('ocmmsApp.attendanceRecord.checkOutRead') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="checkOutRead.readAt"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="attendanceRecord in attendanceRecords" :key="attendanceRecord.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'AttendanceRecordView', params: { attendanceRecordId: attendanceRecord.id } }">{{
                attendanceRecord.id
              }}</router-link>
            </td>
            <td>{{ attendanceRecord.recordCode }}</td>
            <td>{{ attendanceRecord.workDate }}</td>
            <td>{{ formatDateShort(attendanceRecord.checkInAt) || '' }}</td>
            <td>{{ formatDateShort(attendanceRecord.checkOutAt) || '' }}</td>
            <td>{{ attendanceRecord.breakMinutes }}</td>
            <td>{{ attendanceRecord.workedMinutes }}</td>
            <td>{{ attendanceRecord.overtimeMinutes }}</td>
            <td>{{ attendanceRecord.lateMinutes }}</td>
            <td>{{ attendanceRecord.earlyLeaveMinutes }}</td>
            <td>{{ t$('ocmmsApp.AttendanceStatus.' + attendanceRecord.status) }}</td>
            <td>{{ t$('ocmmsApp.AttendanceSource.' + attendanceRecord.source) }}</td>
            <td>{{ attendanceRecord.correctionReason }}</td>
            <td>{{ attendanceRecord.createdBy }}</td>
            <td>{{ formatDateShort(attendanceRecord.createdDate) || '' }}</td>
            <td>{{ attendanceRecord.lastModifiedBy }}</td>
            <td>{{ formatDateShort(attendanceRecord.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="attendanceRecord.member">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: attendanceRecord.member.id } }">{{
                  attendanceRecord.member.fullName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="attendanceRecord.shiftAssignment">
                <router-link :to="{ name: 'ShiftAssignmentView', params: { shiftAssignmentId: attendanceRecord.shiftAssignment.id } }">{{
                  attendanceRecord.shiftAssignment.assignmentCode
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="attendanceRecord.leaveRequest">
                <router-link :to="{ name: 'LeaveRequestView', params: { leaveRequestId: attendanceRecord.leaveRequest.id } }">{{
                  attendanceRecord.leaveRequest.requestCode
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="attendanceRecord.checkInRead">
                <router-link :to="{ name: 'RfidReadRecordView', params: { rfidReadRecordId: attendanceRecord.checkInRead.id } }">{{
                  attendanceRecord.checkInRead.readAt
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="attendanceRecord.checkOutRead">
                <router-link :to="{ name: 'RfidReadRecordView', params: { rfidReadRecordId: attendanceRecord.checkOutRead.id } }">{{
                  attendanceRecord.checkOutRead.readAt
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'AttendanceRecordView', params: { attendanceRecordId: attendanceRecord.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'AttendanceRecordEdit', params: { attendanceRecordId: attendanceRecord.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(attendanceRecord)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
                  <font-awesome-icon icon="trash"></font-awesome-icon>
                  <span class="d-none d-md-inline">{{ t$('entity.action.delete') }}</span>
                </b-button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
    <b-modal ref="removeEntity" id="removeEntity">
      <template #title>
        <span id="ocmmsApp.attendanceRecord.delete.question" data-cy="attendanceRecordDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-attendanceRecord-heading">{{ t$('ocmmsApp.attendanceRecord.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-attendanceRecord"
            data-cy="entityConfirmDeleteButton"
            @click="removeAttendanceRecord"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="attendanceRecords?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./attendance-record.component.ts"></script>
