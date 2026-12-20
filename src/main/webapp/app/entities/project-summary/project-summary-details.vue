<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="projectSummary">
        <h2 class="jh-entity-heading" data-cy="projectSummaryDetailsHeading">
          <span>{{ t$('ocmmsApp.projectSummary.detail.title') }}</span> {{ projectSummary.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.projectSummary.summaryCode') }}</span>
          </dt>
          <dd>
            <span>{{ projectSummary.summaryCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectSummary.summaryType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.ProjectSummaryType.' + projectSummary.summaryType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectSummary.periodStart') }}</span>
          </dt>
          <dd>
            <span>{{ projectSummary.periodStart }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectSummary.periodEnd') }}</span>
          </dt>
          <dd>
            <span>{{ projectSummary.periodEnd }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectSummary.overallStatus') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.ProjectStatus.' + projectSummary.overallStatus) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectSummary.executiveSummary') }}</span>
          </dt>
          <dd>
            <span>{{ projectSummary.executiveSummary }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectSummary.completedMilestones') }}</span>
          </dt>
          <dd>
            <span>{{ projectSummary.completedMilestones }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectSummary.risksAndIssues') }}</span>
          </dt>
          <dd>
            <span>{{ projectSummary.risksAndIssues }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectSummary.lessonsLearned') }}</span>
          </dt>
          <dd>
            <span>{{ projectSummary.lessonsLearned }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectSummary.nextSteps') }}</span>
          </dt>
          <dd>
            <span>{{ projectSummary.nextSteps }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectSummary.finalCost') }}</span>
          </dt>
          <dd>
            <span>{{ projectSummary.finalCost }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectSummary.reportedAt') }}</span>
          </dt>
          <dd>
            <span v-if="projectSummary.reportedAt">{{ formatDateLong(projectSummary.reportedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectSummary.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ projectSummary.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectSummary.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="projectSummary.createdDate">{{ formatDateLong(projectSummary.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectSummary.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ projectSummary.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectSummary.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="projectSummary.lastModifiedDate">{{ formatDateLong(projectSummary.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectSummary.project') }}</span>
          </dt>
          <dd>
            <div v-if="projectSummary.project">
              <router-link :to="{ name: 'ProjectView', params: { projectId: projectSummary.project.id } }">{{
                projectSummary.project.projectCode
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectSummary.reportedBy') }}</span>
          </dt>
          <dd>
            <div v-if="projectSummary.reportedBy">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: projectSummary.reportedBy.id } }">{{
                projectSummary.reportedBy.fullName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="projectSummary.id"
          :to="{ name: 'ProjectSummaryEdit', params: { projectSummaryId: projectSummary.id } }"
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

<script lang="ts" src="./project-summary-details.component.ts"></script>
