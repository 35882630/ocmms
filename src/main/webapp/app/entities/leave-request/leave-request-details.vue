<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="leaveRequest">
        <h2 class="jh-entity-heading" data-cy="leaveRequestDetailsHeading">
          <span>{{ t$('ocmmsApp.leaveRequest.detail.title') }}</span> {{ leaveRequest.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.leaveRequest.requestCode') }}</span>
          </dt>
          <dd>
            <span>{{ leaveRequest.requestCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.leaveRequest.leaveType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.LeaveType.' + leaveRequest.leaveType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.leaveRequest.startDateTime') }}</span>
          </dt>
          <dd>
            <span v-if="leaveRequest.startDateTime">{{ formatDateLong(leaveRequest.startDateTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.leaveRequest.endDateTime') }}</span>
          </dt>
          <dd>
            <span v-if="leaveRequest.endDateTime">{{ formatDateLong(leaveRequest.endDateTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.leaveRequest.approveDateTime') }}</span>
          </dt>
          <dd>
            <span v-if="leaveRequest.approveDateTime">{{ formatDateLong(leaveRequest.approveDateTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.leaveRequest.requestDate') }}</span>
          </dt>
          <dd>
            <span>{{ leaveRequest.requestDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.leaveRequest.durationHours') }}</span>
          </dt>
          <dd>
            <span>{{ leaveRequest.durationHours }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.leaveRequest.description') }}</span>
          </dt>
          <dd>
            <span>{{ leaveRequest.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.leaveRequest.attachments') }}</span>
          </dt>
          <dd>
            <span>{{ leaveRequest.attachments }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.leaveRequest.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.LeaveRequestStatus.' + leaveRequest.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.leaveRequest.submittedAt') }}</span>
          </dt>
          <dd>
            <span v-if="leaveRequest.submittedAt">{{ formatDateLong(leaveRequest.submittedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.leaveRequest.decisionComment') }}</span>
          </dt>
          <dd>
            <span>{{ leaveRequest.decisionComment }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.leaveRequest.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ leaveRequest.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.leaveRequest.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="leaveRequest.createdDate">{{ formatDateLong(leaveRequest.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.leaveRequest.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ leaveRequest.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.leaveRequest.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="leaveRequest.lastModifiedDate">{{ formatDateLong(leaveRequest.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.leaveRequest.requestor') }}</span>
          </dt>
          <dd>
            <div v-if="leaveRequest.requestor">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: leaveRequest.requestor.id } }">{{
                leaveRequest.requestor.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.leaveRequest.approver') }}</span>
          </dt>
          <dd>
            <div v-if="leaveRequest.approver">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: leaveRequest.approver.id } }">{{
                leaveRequest.approver.fullName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="leaveRequest.id"
          :to="{ name: 'LeaveRequestEdit', params: { leaveRequestId: leaveRequest.id } }"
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

<script lang="ts" src="./leave-request-details.component.ts"></script>
