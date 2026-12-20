<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="projectExecutionRecord">
        <h2 class="jh-entity-heading" data-cy="projectExecutionRecordDetailsHeading">
          <span>{{ t$('ocmmsApp.projectExecutionRecord.detail.title') }}</span> {{ projectExecutionRecord.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.projectExecutionRecord.executionDate') }}</span>
          </dt>
          <dd>
            <span>{{ projectExecutionRecord.executionDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectExecutionRecord.progressPct') }}</span>
          </dt>
          <dd>
            <span>{{ projectExecutionRecord.progressPct }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectExecutionRecord.workedHours') }}</span>
          </dt>
          <dd>
            <span>{{ projectExecutionRecord.workedHours }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectExecutionRecord.completedWork') }}</span>
          </dt>
          <dd>
            <span>{{ projectExecutionRecord.completedWork }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectExecutionRecord.issues') }}</span>
          </dt>
          <dd>
            <span>{{ projectExecutionRecord.issues }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectExecutionRecord.nextSteps') }}</span>
          </dt>
          <dd>
            <span>{{ projectExecutionRecord.nextSteps }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectExecutionRecord.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.ProjectExecutionStatus.' + projectExecutionRecord.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectExecutionRecord.recordedAt') }}</span>
          </dt>
          <dd>
            <span v-if="projectExecutionRecord.recordedAt">{{ formatDateLong(projectExecutionRecord.recordedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectExecutionRecord.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ projectExecutionRecord.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectExecutionRecord.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="projectExecutionRecord.createdDate">{{ formatDateLong(projectExecutionRecord.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectExecutionRecord.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ projectExecutionRecord.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectExecutionRecord.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="projectExecutionRecord.lastModifiedDate">{{ formatDateLong(projectExecutionRecord.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectExecutionRecord.projectTask') }}</span>
          </dt>
          <dd>
            <div v-if="projectExecutionRecord.projectTask">
              <router-link :to="{ name: 'ProjectTaskView', params: { projectTaskId: projectExecutionRecord.projectTask.id } }">{{
                projectExecutionRecord.projectTask.taskCode
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectExecutionRecord.recordedBy') }}</span>
          </dt>
          <dd>
            <div v-if="projectExecutionRecord.recordedBy">
              <router-link
                :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: projectExecutionRecord.recordedBy.id } }"
                >{{ projectExecutionRecord.recordedBy.fullName }}</router-link
              >
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="projectExecutionRecord.id"
          :to="{ name: 'ProjectExecutionRecordEdit', params: { projectExecutionRecordId: projectExecutionRecord.id } }"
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

<script lang="ts" src="./project-execution-record-details.component.ts"></script>
