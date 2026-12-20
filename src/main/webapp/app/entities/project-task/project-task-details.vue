<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="projectTask">
        <h2 class="jh-entity-heading" data-cy="projectTaskDetailsHeading">
          <span>{{ t$('ocmmsApp.projectTask.detail.title') }}</span> {{ projectTask.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.taskCode') }}</span>
          </dt>
          <dd>
            <span>{{ projectTask.taskCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.wbsCode') }}</span>
          </dt>
          <dd>
            <span>{{ projectTask.wbsCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.name') }}</span>
          </dt>
          <dd>
            <span>{{ projectTask.name }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.description') }}</span>
          </dt>
          <dd>
            <span>{{ projectTask.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.taskType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.ProjectTaskType.' + projectTask.taskType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.ProjectTaskStatus.' + projectTask.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.priority') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.ProjectPriority.' + projectTask.priority) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.sortOrder') }}</span>
          </dt>
          <dd>
            <span>{{ projectTask.sortOrder }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.plannedStart') }}</span>
          </dt>
          <dd>
            <span>{{ projectTask.plannedStart }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.plannedFinish') }}</span>
          </dt>
          <dd>
            <span>{{ projectTask.plannedFinish }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.baselineStart') }}</span>
          </dt>
          <dd>
            <span>{{ projectTask.baselineStart }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.baselineFinish') }}</span>
          </dt>
          <dd>
            <span>{{ projectTask.baselineFinish }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.actualStart') }}</span>
          </dt>
          <dd>
            <span>{{ projectTask.actualStart }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.actualFinish') }}</span>
          </dt>
          <dd>
            <span>{{ projectTask.actualFinish }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.progressPct') }}</span>
          </dt>
          <dd>
            <span>{{ projectTask.progressPct }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.estimatedHours') }}</span>
          </dt>
          <dd>
            <span>{{ projectTask.estimatedHours }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.actualHours') }}</span>
          </dt>
          <dd>
            <span>{{ projectTask.actualHours }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.plannedCost') }}</span>
          </dt>
          <dd>
            <span>{{ projectTask.plannedCost }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.actualCost') }}</span>
          </dt>
          <dd>
            <span>{{ projectTask.actualCost }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ projectTask.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="projectTask.createdDate">{{ formatDateLong(projectTask.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ projectTask.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="projectTask.lastModifiedDate">{{ formatDateLong(projectTask.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.project') }}</span>
          </dt>
          <dd>
            <div v-if="projectTask.project">
              <router-link :to="{ name: 'ProjectView', params: { projectId: projectTask.project.id } }">{{
                projectTask.project.projectCode
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.plan') }}</span>
          </dt>
          <dd>
            <div v-if="projectTask.plan">
              <router-link :to="{ name: 'ProjectPlanView', params: { projectPlanId: projectTask.plan.id } }">{{
                projectTask.plan.planCode
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.parent') }}</span>
          </dt>
          <dd>
            <div v-if="projectTask.parent">
              <router-link :to="{ name: 'ProjectTaskView', params: { projectTaskId: projectTask.parent.id } }">{{
                projectTask.parent.wbsCode
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectTask.assignee') }}</span>
          </dt>
          <dd>
            <div v-if="projectTask.assignee">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: projectTask.assignee.id } }">{{
                projectTask.assignee.fullName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="projectTask.id"
          :to="{ name: 'ProjectTaskEdit', params: { projectTaskId: projectTask.id } }"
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

<script lang="ts" src="./project-task-details.component.ts"></script>
