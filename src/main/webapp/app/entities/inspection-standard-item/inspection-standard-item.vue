<template>
  <div>
    <h2 id="page-heading" data-cy="InspectionStandardItemHeading">
      <span id="inspection-standard-item">{{ t$('ocmmsApp.inspectionStandardItem.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.inspectionStandardItem.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'InspectionStandardItemCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-inspection-standard-item"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.inspectionStandardItem.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && inspectionStandardItems?.length === 0">
      <span>{{ t$('ocmmsApp.inspectionStandardItem.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="inspectionStandardItems?.length > 0">
      <table class="table table-striped" aria-describedby="inspectionStandardItems">
        <thead>
          <tr>
            <th scope="col">
              <span>{{ t$('global.field.id') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandardItem.itemCode') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandardItem.itemName') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandardItem.inspectionPoint') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandardItem.inspectionMethod') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandardItem.acceptanceCriteria') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandardItem.unit') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandardItem.lowerLimit') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandardItem.upperLimit') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandardItem.sequenceNumber') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandardItem.mandatory') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandardItem.createdBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandardItem.createdDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandardItem.lastModifiedBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandardItem.lastModifiedDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandardItem.standard') }}</span>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="inspectionStandardItem in inspectionStandardItems" :key="inspectionStandardItem.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'InspectionStandardItemView', params: { inspectionStandardItemId: inspectionStandardItem.id } }">{{
                inspectionStandardItem.id
              }}</router-link>
            </td>
            <td>{{ inspectionStandardItem.itemCode }}</td>
            <td>{{ inspectionStandardItem.itemName }}</td>
            <td>{{ inspectionStandardItem.inspectionPoint }}</td>
            <td>{{ t$('ocmmsApp.InspectionMethod.' + inspectionStandardItem.inspectionMethod) }}</td>
            <td>{{ inspectionStandardItem.acceptanceCriteria }}</td>
            <td>{{ inspectionStandardItem.unit }}</td>
            <td>{{ inspectionStandardItem.lowerLimit }}</td>
            <td>{{ inspectionStandardItem.upperLimit }}</td>
            <td>{{ inspectionStandardItem.sequenceNumber }}</td>
            <td>{{ inspectionStandardItem.mandatory }}</td>
            <td>{{ inspectionStandardItem.createdBy }}</td>
            <td>{{ formatDateShort(inspectionStandardItem.createdDate) || '' }}</td>
            <td>{{ inspectionStandardItem.lastModifiedBy }}</td>
            <td>{{ formatDateShort(inspectionStandardItem.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="inspectionStandardItem.standard">
                <router-link
                  :to="{ name: 'InspectionStandardView', params: { inspectionStandardId: inspectionStandardItem.standard.id } }"
                  >{{ inspectionStandardItem.standard.standardCode }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'InspectionStandardItemView', params: { inspectionStandardItemId: inspectionStandardItem.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'InspectionStandardItemEdit', params: { inspectionStandardItemId: inspectionStandardItem.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(inspectionStandardItem)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.inspectionStandardItem.delete.question" data-cy="inspectionStandardItemDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-inspectionStandardItem-heading">{{ t$('ocmmsApp.inspectionStandardItem.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-inspectionStandardItem"
            data-cy="entityConfirmDeleteButton"
            @click="removeInspectionStandardItem"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
  </div>
</template>

<script lang="ts" src="./inspection-standard-item.component.ts"></script>
