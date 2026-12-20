<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="shiftAssignment">
        <h2 class="jh-entity-heading" data-cy="shiftAssignmentDetailsHeading">
          <span>{{ t$('ocmmsApp.shiftAssignment.detail.title') }}</span> {{ shiftAssignment.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.shiftAssignment.assignmentCode') }}</span>
          </dt>
          <dd>
            <span>{{ shiftAssignment.assignmentCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.shiftAssignment.assignmentRole') }}</span>
          </dt>
          <dd>
            <span>{{ shiftAssignment.assignmentRole }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.shiftAssignment.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.ShiftAssignmentStatus.' + shiftAssignment.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.shiftAssignment.assignedAt') }}</span>
          </dt>
          <dd>
            <span v-if="shiftAssignment.assignedAt">{{ formatDateLong(shiftAssignment.assignedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.shiftAssignment.memo') }}</span>
          </dt>
          <dd>
            <span>{{ shiftAssignment.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.shiftAssignment.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ shiftAssignment.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.shiftAssignment.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="shiftAssignment.createdDate">{{ formatDateLong(shiftAssignment.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.shiftAssignment.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ shiftAssignment.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.shiftAssignment.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="shiftAssignment.lastModifiedDate">{{ formatDateLong(shiftAssignment.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.shiftAssignment.schedule') }}</span>
          </dt>
          <dd>
            <div v-if="shiftAssignment.schedule">
              <router-link
                :to="{ name: 'ProductionShiftScheduleView', params: { productionShiftScheduleId: shiftAssignment.schedule.id } }"
                >{{ shiftAssignment.schedule.scheduleCode }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.shiftAssignment.member') }}</span>
          </dt>
          <dd>
            <div v-if="shiftAssignment.member">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: shiftAssignment.member.id } }">{{
                shiftAssignment.member.fullName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="shiftAssignment.id"
          :to="{ name: 'ShiftAssignmentEdit', params: { shiftAssignmentId: shiftAssignment.id } }"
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

<script lang="ts" src="./shift-assignment-details.component.ts"></script>
