<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="workHourSummary">
        <h2 class="jh-entity-heading" data-cy="workHourSummaryDetailsHeading">
          <span>{{ t$('ocmmsApp.workHourSummary.detail.title') }}</span> {{ workHourSummary.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.workHourSummary.periodType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.WorkHourPeriodType.' + workHourSummary.periodType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workHourSummary.periodStart') }}</span>
          </dt>
          <dd>
            <span>{{ workHourSummary.periodStart }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workHourSummary.periodEnd') }}</span>
          </dt>
          <dd>
            <span>{{ workHourSummary.periodEnd }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workHourSummary.scheduledHours') }}</span>
          </dt>
          <dd>
            <span>{{ workHourSummary.scheduledHours }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workHourSummary.actualHours') }}</span>
          </dt>
          <dd>
            <span>{{ workHourSummary.actualHours }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workHourSummary.regularHours') }}</span>
          </dt>
          <dd>
            <span>{{ workHourSummary.regularHours }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workHourSummary.overtimeHours') }}</span>
          </dt>
          <dd>
            <span>{{ workHourSummary.overtimeHours }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workHourSummary.approvedOvertimeHours') }}</span>
          </dt>
          <dd>
            <span>{{ workHourSummary.approvedOvertimeHours }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workHourSummary.leaveHours') }}</span>
          </dt>
          <dd>
            <span>{{ workHourSummary.leaveHours }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workHourSummary.absenceHours') }}</span>
          </dt>
          <dd>
            <span>{{ workHourSummary.absenceHours }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workHourSummary.lateCount') }}</span>
          </dt>
          <dd>
            <span>{{ workHourSummary.lateCount }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workHourSummary.calculatedAt') }}</span>
          </dt>
          <dd>
            <span v-if="workHourSummary.calculatedAt">{{ formatDateLong(workHourSummary.calculatedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workHourSummary.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ workHourSummary.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workHourSummary.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="workHourSummary.createdDate">{{ formatDateLong(workHourSummary.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workHourSummary.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ workHourSummary.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workHourSummary.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="workHourSummary.lastModifiedDate">{{ formatDateLong(workHourSummary.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workHourSummary.member') }}</span>
          </dt>
          <dd>
            <div v-if="workHourSummary.member">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: workHourSummary.member.id } }">{{
                workHourSummary.member.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workHourSummary.plantSection') }}</span>
          </dt>
          <dd>
            <div v-if="workHourSummary.plantSection">
              <router-link :to="{ name: 'PlantSectionView', params: { plantSectionId: workHourSummary.plantSection.id } }">{{
                workHourSummary.plantSection.code
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="workHourSummary.id"
          :to="{ name: 'WorkHourSummaryEdit', params: { workHourSummaryId: workHourSummary.id } }"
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

<script lang="ts" src="./work-hour-summary-details.component.ts"></script>
