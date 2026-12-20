<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="projectPlan">
        <h2 class="jh-entity-heading" data-cy="projectPlanDetailsHeading">
          <span>{{ t$('ocmmsApp.projectPlan.detail.title') }}</span> {{ projectPlan.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.projectPlan.planCode') }}</span>
          </dt>
          <dd>
            <span>{{ projectPlan.planCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectPlan.versionNumber') }}</span>
          </dt>
          <dd>
            <span>{{ projectPlan.versionNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectPlan.planType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.ProjectPlanType.' + projectPlan.planType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectPlan.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.ProjectPlanStatus.' + projectPlan.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectPlan.plannedStart') }}</span>
          </dt>
          <dd>
            <span>{{ projectPlan.plannedStart }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectPlan.plannedFinish') }}</span>
          </dt>
          <dd>
            <span>{{ projectPlan.plannedFinish }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectPlan.baselineStart') }}</span>
          </dt>
          <dd>
            <span>{{ projectPlan.baselineStart }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectPlan.baselineFinish') }}</span>
          </dt>
          <dd>
            <span>{{ projectPlan.baselineFinish }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectPlan.budgetBaseline') }}</span>
          </dt>
          <dd>
            <span>{{ projectPlan.budgetBaseline }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectPlan.approvedAt') }}</span>
          </dt>
          <dd>
            <span v-if="projectPlan.approvedAt">{{ formatDateLong(projectPlan.approvedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectPlan.changeSummary') }}</span>
          </dt>
          <dd>
            <span>{{ projectPlan.changeSummary }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectPlan.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ projectPlan.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectPlan.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="projectPlan.createdDate">{{ formatDateLong(projectPlan.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectPlan.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ projectPlan.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectPlan.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="projectPlan.lastModifiedDate">{{ formatDateLong(projectPlan.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectPlan.project') }}</span>
          </dt>
          <dd>
            <div v-if="projectPlan.project">
              <router-link :to="{ name: 'ProjectView', params: { projectId: projectPlan.project.id } }">{{
                projectPlan.project.projectCode
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectPlan.approvedBy') }}</span>
          </dt>
          <dd>
            <div v-if="projectPlan.approvedBy">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: projectPlan.approvedBy.id } }">{{
                projectPlan.approvedBy.fullName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="projectPlan.id"
          :to="{ name: 'ProjectPlanEdit', params: { projectPlanId: projectPlan.id } }"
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

<script lang="ts" src="./project-plan-details.component.ts"></script>
