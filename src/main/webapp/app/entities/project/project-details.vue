<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="project">
        <h2 class="jh-entity-heading" data-cy="projectDetailsHeading">
          <span>{{ t$('ocmmsApp.project.detail.title') }}</span> {{ project.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.project.projectCode') }}</span>
          </dt>
          <dd>
            <span>{{ project.projectCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.project.name') }}</span>
          </dt>
          <dd>
            <span>{{ project.name }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.project.projectType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.ProjectType.' + project.projectType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.project.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.ProjectStatus.' + project.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.project.priority') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.ProjectPriority.' + project.priority) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.project.description') }}</span>
          </dt>
          <dd>
            <span>{{ project.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.project.plannedStart') }}</span>
          </dt>
          <dd>
            <span>{{ project.plannedStart }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.project.plannedFinish') }}</span>
          </dt>
          <dd>
            <span>{{ project.plannedFinish }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.project.actualStart') }}</span>
          </dt>
          <dd>
            <span>{{ project.actualStart }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.project.actualFinish') }}</span>
          </dt>
          <dd>
            <span>{{ project.actualFinish }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.project.approvedBudget') }}</span>
          </dt>
          <dd>
            <span>{{ project.approvedBudget }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.project.forecastCost') }}</span>
          </dt>
          <dd>
            <span>{{ project.forecastCost }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.project.actualCost') }}</span>
          </dt>
          <dd>
            <span>{{ project.actualCost }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.project.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ project.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.project.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="project.createdDate">{{ formatDateLong(project.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.project.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ project.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.project.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="project.lastModifiedDate">{{ formatDateLong(project.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.project.manager') }}</span>
          </dt>
          <dd>
            <div v-if="project.manager">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: project.manager.id } }">{{
                project.manager.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.project.sponsor') }}</span>
          </dt>
          <dd>
            <div v-if="project.sponsor">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: project.sponsor.id } }">{{
                project.sponsor.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.project.customer') }}</span>
          </dt>
          <dd>
            <div v-if="project.customer">
              <router-link :to="{ name: 'OrganizationView', params: { organizationId: project.customer.id } }">{{
                project.customer.orgName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link v-if="project.id" :to="{ name: 'ProjectEdit', params: { projectId: project.id } }" custom v-slot="{ navigate }">
          <button @click="navigate" class="btn btn-primary">
            <font-awesome-icon icon="pencil-alt"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.edit') }}</span>
          </button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./project-details.component.ts"></script>
