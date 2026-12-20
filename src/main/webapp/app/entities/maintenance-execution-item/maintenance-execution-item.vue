<template>
  <div>
    <h2 id="page-heading" data-cy="MaintenanceExecutionItemHeading">
      <span id="maintenance-execution-item">{{ t$('ocmmsApp.maintenanceExecutionItem.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.maintenanceExecutionItem.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'MaintenanceExecutionItemCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-maintenance-execution-item"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.maintenanceExecutionItem.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && maintenanceExecutionItems?.length === 0">
      <span>{{ t$('ocmmsApp.maintenanceExecutionItem.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="maintenanceExecutionItems?.length > 0">
      <table class="table table-striped" aria-describedby="maintenanceExecutionItems">
        <thead>
          <tr>
            <th scope="col">
              <span>{{ t$('global.field.id') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecutionItem.sequenceNumber') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecutionItem.itemName') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecutionItem.expectedCriteria') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecutionItem.measuredValue') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecutionItem.measuredText') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecutionItem.actualResult') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecutionItem.resultStatus') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecutionItem.notes') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecutionItem.createdBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecutionItem.createdDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecutionItem.lastModifiedBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecutionItem.lastModifiedDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecutionItem.execution') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecutionItem.inspectionStandardItem') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecutionItem.maintenanceStandardItem') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceExecutionItem.overhaulStandardStep') }}</span>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="maintenanceExecutionItem in maintenanceExecutionItems" :key="maintenanceExecutionItem.id" data-cy="entityTable">
            <td>
              <router-link
                :to="{ name: 'MaintenanceExecutionItemView', params: { maintenanceExecutionItemId: maintenanceExecutionItem.id } }"
                >{{ maintenanceExecutionItem.id }}</router-link
              >
            </td>
            <td>{{ maintenanceExecutionItem.sequenceNumber }}</td>
            <td>{{ maintenanceExecutionItem.itemName }}</td>
            <td>{{ maintenanceExecutionItem.expectedCriteria }}</td>
            <td>{{ maintenanceExecutionItem.measuredValue }}</td>
            <td>{{ maintenanceExecutionItem.measuredText }}</td>
            <td>{{ maintenanceExecutionItem.actualResult }}</td>
            <td>{{ t$('ocmmsApp.MaintenanceResultStatus.' + maintenanceExecutionItem.resultStatus) }}</td>
            <td>{{ maintenanceExecutionItem.notes }}</td>
            <td>{{ maintenanceExecutionItem.createdBy }}</td>
            <td>{{ formatDateShort(maintenanceExecutionItem.createdDate) || '' }}</td>
            <td>{{ maintenanceExecutionItem.lastModifiedBy }}</td>
            <td>{{ formatDateShort(maintenanceExecutionItem.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="maintenanceExecutionItem.execution">
                <router-link
                  :to="{ name: 'MaintenanceExecutionView', params: { maintenanceExecutionId: maintenanceExecutionItem.execution.id } }"
                  >{{ maintenanceExecutionItem.execution.executionCode }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="maintenanceExecutionItem.inspectionStandardItem">
                <router-link
                  :to="{
                    name: 'InspectionStandardItemView',
                    params: { inspectionStandardItemId: maintenanceExecutionItem.inspectionStandardItem.id },
                  }"
                  >{{ maintenanceExecutionItem.inspectionStandardItem.itemCode }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="maintenanceExecutionItem.maintenanceStandardItem">
                <router-link
                  :to="{
                    name: 'MaintenanceStandardItemView',
                    params: { maintenanceStandardItemId: maintenanceExecutionItem.maintenanceStandardItem.id },
                  }"
                  >{{ maintenanceExecutionItem.maintenanceStandardItem.itemCode }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="maintenanceExecutionItem.overhaulStandardStep">
                <router-link
                  :to="{
                    name: 'OverhaulStandardStepView',
                    params: { overhaulStandardStepId: maintenanceExecutionItem.overhaulStandardStep.id },
                  }"
                  >{{ maintenanceExecutionItem.overhaulStandardStep.stepCode }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'MaintenanceExecutionItemView', params: { maintenanceExecutionItemId: maintenanceExecutionItem.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'MaintenanceExecutionItemEdit', params: { maintenanceExecutionItemId: maintenanceExecutionItem.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(maintenanceExecutionItem)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.maintenanceExecutionItem.delete.question" data-cy="maintenanceExecutionItemDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-maintenanceExecutionItem-heading">
          {{ t$('ocmmsApp.maintenanceExecutionItem.delete.question', { id: removeId }) }}
        </p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-maintenanceExecutionItem"
            data-cy="entityConfirmDeleteButton"
            @click="removeMaintenanceExecutionItem"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
  </div>
</template>

<script lang="ts" src="./maintenance-execution-item.component.ts"></script>
