<template>
  <div>
    <h2 id="page-heading" data-cy="ProjectResourceAllocationHeading">
      <span id="project-resource-allocation">{{ t$('ocmmsApp.projectResourceAllocation.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.projectResourceAllocation.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ProjectResourceAllocationCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-project-resource-allocation"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.projectResourceAllocation.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && projectResourceAllocations?.length === 0">
      <span>{{ t$('ocmmsApp.projectResourceAllocation.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="projectResourceAllocations?.length > 0">
      <table class="table table-striped" aria-describedby="projectResourceAllocations">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('allocationCode')">
              <span>{{ t$('ocmmsApp.projectResourceAllocation.allocationCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="allocationCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('resourceType')">
              <span>{{ t$('ocmmsApp.projectResourceAllocation.resourceType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="resourceType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('resourceName')">
              <span>{{ t$('ocmmsApp.projectResourceAllocation.resourceName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="resourceName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plannedQuantity')">
              <span>{{ t$('ocmmsApp.projectResourceAllocation.plannedQuantity') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plannedQuantity"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('actualQuantity')">
              <span>{{ t$('ocmmsApp.projectResourceAllocation.actualQuantity') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="actualQuantity"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('unit')">
              <span>{{ t$('ocmmsApp.projectResourceAllocation.unit') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="unit"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plannedHours')">
              <span>{{ t$('ocmmsApp.projectResourceAllocation.plannedHours') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plannedHours"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('actualHours')">
              <span>{{ t$('ocmmsApp.projectResourceAllocation.actualHours') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="actualHours"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plannedCost')">
              <span>{{ t$('ocmmsApp.projectResourceAllocation.plannedCost') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plannedCost"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('actualCost')">
              <span>{{ t$('ocmmsApp.projectResourceAllocation.actualCost') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="actualCost"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('assignedFrom')">
              <span>{{ t$('ocmmsApp.projectResourceAllocation.assignedFrom') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="assignedFrom"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('assignedTo')">
              <span>{{ t$('ocmmsApp.projectResourceAllocation.assignedTo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="assignedTo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('status')">
              <span>{{ t$('ocmmsApp.projectResourceAllocation.status') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="status"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.projectResourceAllocation.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.projectResourceAllocation.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.projectResourceAllocation.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.projectResourceAllocation.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('project.projectCode')">
              <span>{{ t$('ocmmsApp.projectResourceAllocation.project') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="project.projectCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('projectTask.taskCode')">
              <span>{{ t$('ocmmsApp.projectResourceAllocation.projectTask') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="projectTask.taskCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('member.fullName')">
              <span>{{ t$('ocmmsApp.projectResourceAllocation.member') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="member.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('equipment.tag')">
              <span>{{ t$('ocmmsApp.projectResourceAllocation.equipment') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="equipment.tag"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('materialInventory.code')">
              <span>{{ t$('ocmmsApp.projectResourceAllocation.materialInventory') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="materialInventory.code"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="projectResourceAllocation in projectResourceAllocations" :key="projectResourceAllocation.id" data-cy="entityTable">
            <td>
              <router-link
                :to="{ name: 'ProjectResourceAllocationView', params: { projectResourceAllocationId: projectResourceAllocation.id } }"
                >{{ projectResourceAllocation.id }}</router-link
              >
            </td>
            <td>{{ projectResourceAllocation.allocationCode }}</td>
            <td>{{ t$('ocmmsApp.ProjectResourceType.' + projectResourceAllocation.resourceType) }}</td>
            <td>{{ projectResourceAllocation.resourceName }}</td>
            <td>{{ projectResourceAllocation.plannedQuantity }}</td>
            <td>{{ projectResourceAllocation.actualQuantity }}</td>
            <td>{{ projectResourceAllocation.unit }}</td>
            <td>{{ projectResourceAllocation.plannedHours }}</td>
            <td>{{ projectResourceAllocation.actualHours }}</td>
            <td>{{ projectResourceAllocation.plannedCost }}</td>
            <td>{{ projectResourceAllocation.actualCost }}</td>
            <td>{{ projectResourceAllocation.assignedFrom }}</td>
            <td>{{ projectResourceAllocation.assignedTo }}</td>
            <td>{{ t$('ocmmsApp.ProjectResourceStatus.' + projectResourceAllocation.status) }}</td>
            <td>{{ projectResourceAllocation.createdBy }}</td>
            <td>{{ formatDateShort(projectResourceAllocation.createdDate) || '' }}</td>
            <td>{{ projectResourceAllocation.lastModifiedBy }}</td>
            <td>{{ formatDateShort(projectResourceAllocation.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="projectResourceAllocation.project">
                <router-link :to="{ name: 'ProjectView', params: { projectId: projectResourceAllocation.project.id } }">{{
                  projectResourceAllocation.project.projectCode
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="projectResourceAllocation.projectTask">
                <router-link :to="{ name: 'ProjectTaskView', params: { projectTaskId: projectResourceAllocation.projectTask.id } }">{{
                  projectResourceAllocation.projectTask.taskCode
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="projectResourceAllocation.member">
                <router-link
                  :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: projectResourceAllocation.member.id } }"
                  >{{ projectResourceAllocation.member.fullName }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="projectResourceAllocation.equipment">
                <router-link :to="{ name: 'EquipmentView', params: { equipmentId: projectResourceAllocation.equipment.id } }">{{
                  projectResourceAllocation.equipment.tag
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="projectResourceAllocation.materialInventory">
                <router-link
                  :to="{ name: 'MaterialInventoryView', params: { materialInventoryId: projectResourceAllocation.materialInventory.id } }"
                  >{{ projectResourceAllocation.materialInventory.code }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'ProjectResourceAllocationView', params: { projectResourceAllocationId: projectResourceAllocation.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'ProjectResourceAllocationEdit', params: { projectResourceAllocationId: projectResourceAllocation.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(projectResourceAllocation)"
                  variant="danger"
                  class="btn btn-sm"
                  data-cy="entityDeleteButton"
                >
                  <font-awesome-icon icon="times"></font-awesome-icon>
                  <span class="d-none d-md-inline">{{ t$('entity.action.delete') }}</span>
                </b-button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
    <b-modal ref="removeEntity" id="removeEntity">
      <template #title>
        <span id="ocmmsApp.projectResourceAllocation.delete.question" data-cy="projectResourceAllocationDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-projectResourceAllocation-heading">
          {{ t$('ocmmsApp.projectResourceAllocation.delete.question', { id: removeId }) }}
        </p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-projectResourceAllocation"
            data-cy="entityConfirmDeleteButton"
            @click="removeProjectResourceAllocation"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="projectResourceAllocations?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./project-resource-allocation.component.ts"></script>
