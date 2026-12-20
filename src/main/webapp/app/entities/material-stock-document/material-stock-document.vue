<template>
  <div>
    <h2 id="page-heading" data-cy="MaterialStockDocumentHeading">
      <span id="material-stock-document">{{ t$('ocmmsApp.materialStockDocument.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.materialStockDocument.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'MaterialStockDocumentCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-material-stock-document"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.materialStockDocument.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && materialStockDocuments?.length === 0">
      <span>{{ t$('ocmmsApp.materialStockDocument.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="materialStockDocuments?.length > 0">
      <table class="table table-striped" aria-describedby="materialStockDocuments">
        <thead>
          <tr>
            <th scope="col">
              <span>{{ t$('global.field.id') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockDocument.kind') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockDocument.status') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockDocument.createdBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockDocument.createdDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockDocument.lastModifiedBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockDocument.lastModifiedDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockDocument.originalDocument') }}</span>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="materialStockDocument in materialStockDocuments" :key="materialStockDocument.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'MaterialStockDocumentView', params: { materialStockDocumentId: materialStockDocument.id } }">{{
                materialStockDocument.id
              }}</router-link>
            </td>
            <td>{{ materialStockDocument.kind }}</td>
            <td>{{ materialStockDocument.status }}</td>
            <td>{{ materialStockDocument.createdBy }}</td>
            <td>{{ formatDateShort(materialStockDocument.createdDate) || '' }}</td>
            <td>{{ materialStockDocument.lastModifiedBy }}</td>
            <td>{{ formatDateShort(materialStockDocument.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="materialStockDocument.originalDocument">
                <router-link
                  :to="{
                    name: 'MaterialStockDocumentView',
                    params: { materialStockDocumentId: materialStockDocument.originalDocument.id },
                  }"
                  >{{ materialStockDocument.originalDocument.id }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'MaterialStockDocumentView', params: { materialStockDocumentId: materialStockDocument.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'MaterialStockDocumentEdit', params: { materialStockDocumentId: materialStockDocument.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(materialStockDocument)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.materialStockDocument.delete.question" data-cy="materialStockDocumentDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-materialStockDocument-heading">{{ t$('ocmmsApp.materialStockDocument.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-materialStockDocument"
            data-cy="entityConfirmDeleteButton"
            @click="removeMaterialStockDocument"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
  </div>
</template>

<script lang="ts" src="./material-stock-document.component.ts"></script>
