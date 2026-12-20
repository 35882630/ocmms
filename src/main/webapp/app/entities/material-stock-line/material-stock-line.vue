<template>
  <div>
    <h2 id="page-heading" data-cy="MaterialStockLineHeading">
      <span id="material-stock-line">{{ t$('ocmmsApp.materialStockLine.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.materialStockLine.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'MaterialStockLineCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-material-stock-line"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.materialStockLine.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && materialStockLines?.length === 0">
      <span>{{ t$('ocmmsApp.materialStockLine.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="materialStockLines?.length > 0">
      <table class="table table-striped" aria-describedby="materialStockLines">
        <thead>
          <tr>
            <th scope="col">
              <span>{{ t$('global.field.id') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockLine.quantity') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockLine.snapshotQuantity') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockLine.snapshotRevision') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockLine.postedDelta') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockLine.createdBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockLine.createdDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockLine.lastModifiedBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockLine.lastModifiedDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockLine.document') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockLine.material') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockLine.location') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockLine.procurement') }}</span>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="materialStockLine in materialStockLines" :key="materialStockLine.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'MaterialStockLineView', params: { materialStockLineId: materialStockLine.id } }">{{
                materialStockLine.id
              }}</router-link>
            </td>
            <td>{{ materialStockLine.quantity }}</td>
            <td>{{ materialStockLine.snapshotQuantity }}</td>
            <td>{{ materialStockLine.snapshotRevision }}</td>
            <td>{{ materialStockLine.postedDelta }}</td>
            <td>{{ materialStockLine.createdBy }}</td>
            <td>{{ formatDateShort(materialStockLine.createdDate) || '' }}</td>
            <td>{{ materialStockLine.lastModifiedBy }}</td>
            <td>{{ formatDateShort(materialStockLine.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="materialStockLine.document">
                <router-link
                  :to="{ name: 'MaterialStockDocumentView', params: { materialStockDocumentId: materialStockLine.document.id } }"
                  >{{ materialStockLine.document.id }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="materialStockLine.material">
                <router-link :to="{ name: 'MaterialInventoryView', params: { materialInventoryId: materialStockLine.material.id } }">{{
                  materialStockLine.material.code
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="materialStockLine.location">
                <router-link :to="{ name: 'StockLocationView', params: { stockLocationId: materialStockLine.location.id } }">{{
                  materialStockLine.location.code
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="materialStockLine.procurement">
                <router-link
                  :to="{ name: 'ProcurementInformationView', params: { procurementInformationId: materialStockLine.procurement.id } }"
                  >{{ materialStockLine.procurement.requisition }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'MaterialStockLineView', params: { materialStockLineId: materialStockLine.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'MaterialStockLineEdit', params: { materialStockLineId: materialStockLine.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(materialStockLine)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.materialStockLine.delete.question" data-cy="materialStockLineDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-materialStockLine-heading">{{ t$('ocmmsApp.materialStockLine.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-materialStockLine"
            data-cy="entityConfirmDeleteButton"
            @click="removeMaterialStockLine"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
  </div>
</template>

<script lang="ts" src="./material-stock-line.component.ts"></script>
