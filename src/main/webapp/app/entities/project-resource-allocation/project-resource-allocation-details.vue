<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="projectResourceAllocation">
        <h2 class="jh-entity-heading" data-cy="projectResourceAllocationDetailsHeading">
          <span>{{ t$('ocmmsApp.projectResourceAllocation.detail.title') }}</span> {{ projectResourceAllocation.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.projectResourceAllocation.allocationCode') }}</span>
          </dt>
          <dd>
            <span>{{ projectResourceAllocation.allocationCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectResourceAllocation.resourceType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.ProjectResourceType.' + projectResourceAllocation.resourceType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectResourceAllocation.resourceName') }}</span>
          </dt>
          <dd>
            <span>{{ projectResourceAllocation.resourceName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectResourceAllocation.plannedQuantity') }}</span>
          </dt>
          <dd>
            <span>{{ projectResourceAllocation.plannedQuantity }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectResourceAllocation.actualQuantity') }}</span>
          </dt>
          <dd>
            <span>{{ projectResourceAllocation.actualQuantity }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectResourceAllocation.unit') }}</span>
          </dt>
          <dd>
            <span>{{ projectResourceAllocation.unit }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectResourceAllocation.plannedHours') }}</span>
          </dt>
          <dd>
            <span>{{ projectResourceAllocation.plannedHours }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectResourceAllocation.actualHours') }}</span>
          </dt>
          <dd>
            <span>{{ projectResourceAllocation.actualHours }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectResourceAllocation.plannedCost') }}</span>
          </dt>
          <dd>
            <span>{{ projectResourceAllocation.plannedCost }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectResourceAllocation.actualCost') }}</span>
          </dt>
          <dd>
            <span>{{ projectResourceAllocation.actualCost }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectResourceAllocation.assignedFrom') }}</span>
          </dt>
          <dd>
            <span>{{ projectResourceAllocation.assignedFrom }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectResourceAllocation.assignedTo') }}</span>
          </dt>
          <dd>
            <span>{{ projectResourceAllocation.assignedTo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectResourceAllocation.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.ProjectResourceStatus.' + projectResourceAllocation.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectResourceAllocation.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ projectResourceAllocation.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectResourceAllocation.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="projectResourceAllocation.createdDate">{{ formatDateLong(projectResourceAllocation.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectResourceAllocation.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ projectResourceAllocation.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectResourceAllocation.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="projectResourceAllocation.lastModifiedDate">{{ formatDateLong(projectResourceAllocation.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectResourceAllocation.project') }}</span>
          </dt>
          <dd>
            <div v-if="projectResourceAllocation.project">
              <router-link :to="{ name: 'ProjectView', params: { projectId: projectResourceAllocation.project.id } }">{{
                projectResourceAllocation.project.projectCode
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectResourceAllocation.projectTask') }}</span>
          </dt>
          <dd>
            <div v-if="projectResourceAllocation.projectTask">
              <router-link :to="{ name: 'ProjectTaskView', params: { projectTaskId: projectResourceAllocation.projectTask.id } }">{{
                projectResourceAllocation.projectTask.taskCode
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectResourceAllocation.member') }}</span>
          </dt>
          <dd>
            <div v-if="projectResourceAllocation.member">
              <router-link
                :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: projectResourceAllocation.member.id } }"
                >{{ projectResourceAllocation.member.fullName }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectResourceAllocation.equipment') }}</span>
          </dt>
          <dd>
            <div v-if="projectResourceAllocation.equipment">
              <router-link :to="{ name: 'EquipmentView', params: { equipmentId: projectResourceAllocation.equipment.id } }">{{
                projectResourceAllocation.equipment.tag
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.projectResourceAllocation.materialInventory') }}</span>
          </dt>
          <dd>
            <div v-if="projectResourceAllocation.materialInventory">
              <router-link
                :to="{ name: 'MaterialInventoryView', params: { materialInventoryId: projectResourceAllocation.materialInventory.id } }"
                >{{ projectResourceAllocation.materialInventory.code }}</router-link
              >
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="projectResourceAllocation.id"
          :to="{ name: 'ProjectResourceAllocationEdit', params: { projectResourceAllocationId: projectResourceAllocation.id } }"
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

<script lang="ts" src="./project-resource-allocation-details.component.ts"></script>
