<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="attendanceRecord">
        <h2 class="jh-entity-heading" data-cy="attendanceRecordDetailsHeading">
          <span>{{ t$('ocmmsApp.attendanceRecord.detail.title') }}</span> {{ attendanceRecord.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.attendanceRecord.recordCode') }}</span>
          </dt>
          <dd>
            <span>{{ attendanceRecord.recordCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.attendanceRecord.workDate') }}</span>
          </dt>
          <dd>
            <span>{{ attendanceRecord.workDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.attendanceRecord.checkInAt') }}</span>
          </dt>
          <dd>
            <span v-if="attendanceRecord.checkInAt">{{ formatDateLong(attendanceRecord.checkInAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.attendanceRecord.checkOutAt') }}</span>
          </dt>
          <dd>
            <span v-if="attendanceRecord.checkOutAt">{{ formatDateLong(attendanceRecord.checkOutAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.attendanceRecord.breakMinutes') }}</span>
          </dt>
          <dd>
            <span>{{ attendanceRecord.breakMinutes }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.attendanceRecord.workedMinutes') }}</span>
          </dt>
          <dd>
            <span>{{ attendanceRecord.workedMinutes }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.attendanceRecord.overtimeMinutes') }}</span>
          </dt>
          <dd>
            <span>{{ attendanceRecord.overtimeMinutes }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.attendanceRecord.lateMinutes') }}</span>
          </dt>
          <dd>
            <span>{{ attendanceRecord.lateMinutes }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.attendanceRecord.earlyLeaveMinutes') }}</span>
          </dt>
          <dd>
            <span>{{ attendanceRecord.earlyLeaveMinutes }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.attendanceRecord.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.AttendanceStatus.' + attendanceRecord.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.attendanceRecord.source') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.AttendanceSource.' + attendanceRecord.source) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.attendanceRecord.correctionReason') }}</span>
          </dt>
          <dd>
            <span>{{ attendanceRecord.correctionReason }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.attendanceRecord.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ attendanceRecord.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.attendanceRecord.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="attendanceRecord.createdDate">{{ formatDateLong(attendanceRecord.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.attendanceRecord.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ attendanceRecord.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.attendanceRecord.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="attendanceRecord.lastModifiedDate">{{ formatDateLong(attendanceRecord.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.attendanceRecord.member') }}</span>
          </dt>
          <dd>
            <div v-if="attendanceRecord.member">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: attendanceRecord.member.id } }">{{
                attendanceRecord.member.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.attendanceRecord.shiftAssignment') }}</span>
          </dt>
          <dd>
            <div v-if="attendanceRecord.shiftAssignment">
              <router-link :to="{ name: 'ShiftAssignmentView', params: { shiftAssignmentId: attendanceRecord.shiftAssignment.id } }">{{
                attendanceRecord.shiftAssignment.assignmentCode
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.attendanceRecord.leaveRequest') }}</span>
          </dt>
          <dd>
            <div v-if="attendanceRecord.leaveRequest">
              <router-link :to="{ name: 'LeaveRequestView', params: { leaveRequestId: attendanceRecord.leaveRequest.id } }">{{
                attendanceRecord.leaveRequest.requestCode
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.attendanceRecord.checkInRead') }}</span>
          </dt>
          <dd>
            <div v-if="attendanceRecord.checkInRead">
              <router-link :to="{ name: 'RfidReadRecordView', params: { rfidReadRecordId: attendanceRecord.checkInRead.id } }">{{
                attendanceRecord.checkInRead.readAt
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.attendanceRecord.checkOutRead') }}</span>
          </dt>
          <dd>
            <div v-if="attendanceRecord.checkOutRead">
              <router-link :to="{ name: 'RfidReadRecordView', params: { rfidReadRecordId: attendanceRecord.checkOutRead.id } }">{{
                attendanceRecord.checkOutRead.readAt
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="attendanceRecord.id"
          :to="{ name: 'AttendanceRecordEdit', params: { attendanceRecordId: attendanceRecord.id } }"
          custom
          v-slot="{ navigate }"
        >
          <button @click="navigate" class="btn btn-primary">
            <font-awesome-icon icon="pencil-alt"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.edit') }}</span>
          </button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./attendance-record-details.component.ts"></script>
