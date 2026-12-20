<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="projectCostRecord">
        <h2 class="jh-entity-heading" data-cy="projectCostRecordDetailsHeading">
          <span>{{ t$('ocmmsApp.projectCostRecord.detail.title') }}</span> {{ projectCostRecord.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.projectCostRecord.costCode') }}</span>
          </dt>
          <dd>
            <span>{{ projectCostRecord.costCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectCostRecord.costType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.ProjectCostType.' + projectCostRecord.costType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectCostRecord.incurredAt') }}</span>
          </dt>
          <dd>
            <span>{{ projectCostRecord.incurredAt }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectCostRecord.amount') }}</span>
          </dt>
          <dd>
            <span>{{ projectCostRecord.amount }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectCostRecord.taxAmount') }}</span>
          </dt>
          <dd>
            <span>{{ projectCostRecord.taxAmount }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectCostRecord.invoiceNumber') }}</span>
          </dt>
          <dd>
            <span>{{ projectCostRecord.invoiceNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectCostRecord.vendorName') }}</span>
          </dt>
          <dd>
            <span>{{ projectCostRecord.vendorName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectCostRecord.description') }}</span>
          </dt>
          <dd>
            <span>{{ projectCostRecord.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectCostRecord.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.ProjectCostStatus.' + projectCostRecord.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectCostRecord.recordedAt') }}</span>
          </dt>
          <dd>
            <span v-if="projectCostRecord.recordedAt">{{ formatDateLong(projectCostRecord.recordedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectCostRecord.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ projectCostRecord.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectCostRecord.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="projectCostRecord.createdDate">{{ formatDateLong(projectCostRecord.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectCostRecord.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ projectCostRecord.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectCostRecord.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="projectCostRecord.lastModifiedDate">{{ formatDateLong(projectCostRecord.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectCostRecord.project') }}</span>
          </dt>
          <dd>
            <div v-if="projectCostRecord.project">
              <router-link :to="{ name: 'ProjectView', params: { projectId: projectCostRecord.project.id } }">{{
                projectCostRecord.project.projectCode
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectCostRecord.projectTask') }}</span>
          </dt>
          <dd>
            <div v-if="projectCostRecord.projectTask">
              <router-link :to="{ name: 'ProjectTaskView', params: { projectTaskId: projectCostRecord.projectTask.id } }">{{
                projectCostRecord.projectTask.taskCode
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectCostRecord.resourceAllocation') }}</span>
          </dt>
          <dd>
            <div v-if="projectCostRecord.resourceAllocation">
              <router-link
                :to="{
                  name: 'ProjectResourceAllocationView',
                  params: { projectResourceAllocationId: projectCostRecord.resourceAllocation.id },
                }"
                >{{ projectCostRecord.resourceAllocation.allocationCode }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectCostRecord.currency') }}</span>
          </dt>
          <dd>
            <div v-if="projectCostRecord.currency">
              <router-link :to="{ name: 'CurrencyView', params: { currencyId: projectCostRecord.currency.id } }">{{
                projectCostRecord.currency.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectCostRecord.approvedBy') }}</span>
          </dt>
          <dd>
            <div v-if="projectCostRecord.approvedBy">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: projectCostRecord.approvedBy.id } }">{{
                projectCostRecord.approvedBy.fullName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="projectCostRecord.id"
          :to="{ name: 'ProjectCostRecordEdit', params: { projectCostRecordId: projectCostRecord.id } }"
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

<script lang="ts" src="./project-cost-record-details.component.ts"></script>
