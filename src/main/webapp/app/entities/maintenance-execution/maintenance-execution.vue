<template>
  <div>
    <h2 id="page-heading" data-cy="MaintenanceExecutionHeading">
      <span id="maintenance-execution">{{ t$('ocmmsApp.maintenanceExecution.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.maintenanceExecution.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'MaintenanceExecutionCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-maintenance-execution"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.maintenanceExecution.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && maintenanceExecutions?.length === 0">
      <span>{{ t$('ocmmsApp.maintenanceExecution.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="maintenanceExecutions?.length > 0">
      <table class="table table-striped" aria-describedby="maintenanceExecutions">
        <thead>
          <tr>
            <th scope="col">
              <span>{{ t$('global.field.id') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecution.executionCode') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecution.status') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecution.result') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecution.actualStart') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecution.actualFinish') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecution.findings') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecution.workPerformed') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecution.downtimeMinutes') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecution.laborHours') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecution.totalCost') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecution.followUpRequired') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecution.followUpDescription') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecution.signoffNotes') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecution.createdBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecution.createdDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecution.lastModifiedBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecution.lastModifiedDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecution.plan') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecution.executedBy') }}</span>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="maintenanceExecution in maintenanceExecutions" :key="maintenanceExecution.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'MaintenanceExecutionView', params: { maintenanceExecutionId: maintenanceExecution.id } }">{{
                maintenanceExecution.id
              }}</router-link>
            </td>
            <td>{{ maintenanceExecution.executionCode }}</td>
            <td>{{ t$('ocmmsApp.MaintenanceExecutionStatus.' + maintenanceExecution.status) }}</td>
            <td>{{ t$('ocmmsApp.MaintenanceResultStatus.' + maintenanceExecution.result) }}</td>
            <td>{{ formatDateShort(maintenanceExecution.actualStart) || '' }}</td>
            <td>{{ formatDateShort(maintenanceExecution.actualFinish) || '' }}</td>
            <td>{{ maintenanceExecution.findings }}</td>
            <td>{{ maintenanceExecution.workPerformed }}</td>
            <td>{{ maintenanceExecution.downtimeMinutes }}</td>
            <td>{{ maintenanceExecution.laborHours }}</td>
            <td>{{ maintenanceExecution.totalCost }}</td>
            <td>{{ maintenanceExecution.followUpRequired }}</td>
            <td>{{ maintenanceExecution.followUpDescription }}</td>
            <td>{{ maintenanceExecution.signoffNotes }}</td>
            <td>{{ maintenanceExecution.createdBy }}</td>
            <td>{{ formatDateShort(maintenanceExecution.createdDate) || '' }}</td>
            <td>{{ maintenanceExecution.lastModifiedBy }}</td>
            <td>{{ formatDateShort(maintenanceExecution.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="maintenanceExecution.plan">
                <router-link
                  :to="{ name: 'EquipmentMaintenancePlanView', params: { equipmentMaintenancePlanId: maintenanceExecution.plan.id } }"
                  >{{ maintenanceExecution.plan.planCode }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="maintenanceExecution.executedBy">
                <router-link
                  :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: maintenanceExecution.executedBy.id } }"
                  >{{ maintenanceExecution.executedBy.fullName }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'MaintenanceExecutionView', params: { maintenanceExecutionId: maintenanceExecution.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'MaintenanceExecutionEdit', params: { maintenanceExecutionId: maintenanceExecution.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(maintenanceExecution)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
                  <font-awesome-icon icon="trash"></font-awesome-icon>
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
        <span id="ocmmsApp.maintenanceExecution.delete.question" data-cy="maintenanceExecutionDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-maintenanceExecution-heading">{{ t$('ocmmsApp.maintenanceExecution.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-maintenanceExecution"
            data-cy="entityConfirmDeleteButton"
            @click="removeMaintenanceExecution"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
  </div>
</template>

<script lang="ts" src="./maintenance-execution.component.ts"></script>
