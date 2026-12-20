<template>
  <div>
    <h2 id="page-heading" data-cy="MaintenanceStandardItemHeading">
      <span id="maintenance-standard-item">{{ t$('ocmmsApp.maintenanceStandardItem.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.maintenanceStandardItem.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'MaintenanceStandardItemCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-maintenance-standard-item"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.maintenanceStandardItem.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && maintenanceStandardItems?.length === 0">
      <span>{{ t$('ocmmsApp.maintenanceStandardItem.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="maintenanceStandardItems?.length > 0">
      <table class="table table-striped" aria-describedby="maintenanceStandardItems">
        <thead>
          <tr>
            <th scope="col">
              <span>{{ t$('global.field.id') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandardItem.itemCode') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandardItem.sequenceNumber') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandardItem.action') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandardItem.acceptanceCriteria') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandardItem.mandatory') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandardItem.estimatedDurationHours') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandardItem.createdBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandardItem.createdDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandardItem.lastModifiedBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandardItem.lastModifiedDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandardItem.standard') }}</span>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="maintenanceStandardItem in maintenanceStandardItems" :key="maintenanceStandardItem.id" data-cy="entityTable">
            <td>
              <router-link
                :to="{ name: 'MaintenanceStandardItemView', params: { maintenanceStandardItemId: maintenanceStandardItem.id } }"
                >{{ maintenanceStandardItem.id }}</router-link
              >
            </td>
            <td>{{ maintenanceStandardItem.itemCode }}</td>
            <td>{{ maintenanceStandardItem.sequenceNumber }}</td>
            <td>{{ maintenanceStandardItem.action }}</td>
            <td>{{ maintenanceStandardItem.acceptanceCriteria }}</td>
            <td>{{ maintenanceStandardItem.mandatory }}</td>
            <td>{{ maintenanceStandardItem.estimatedDurationHours }}</td>
            <td>{{ maintenanceStandardItem.createdBy }}</td>
            <td>{{ formatDateShort(maintenanceStandardItem.createdDate) || '' }}</td>
            <td>{{ maintenanceStandardItem.lastModifiedBy }}</td>
            <td>{{ formatDateShort(maintenanceStandardItem.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="maintenanceStandardItem.standard">
                <router-link
                  :to="{ name: 'MaintenanceStandardView', params: { maintenanceStandardId: maintenanceStandardItem.standard.id } }"
                  >{{ maintenanceStandardItem.standard.standardCode }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'MaintenanceStandardItemView', params: { maintenanceStandardItemId: maintenanceStandardItem.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'MaintenanceStandardItemEdit', params: { maintenanceStandardItemId: maintenanceStandardItem.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(maintenanceStandardItem)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.maintenanceStandardItem.delete.question" data-cy="maintenanceStandardItemDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-maintenanceStandardItem-heading">
          {{ t$('ocmmsApp.maintenanceStandardItem.delete.question', { id: removeId }) }}
        </p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-maintenanceStandardItem"
            data-cy="entityConfirmDeleteButton"
            @click="removeMaintenanceStandardItem"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
  </div>
</template>

<script lang="ts" src="./maintenance-standard-item.component.ts"></script>
