<template>
  <div>
    <h2 id="page-heading" data-cy="StockLocationHeading">
      <span id="stock-location">{{ t$('ocmmsApp.stockLocation.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.stockLocation.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'StockLocationCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-stock-location"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.stockLocation.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && stockLocations?.length === 0">
      <span>{{ t$('ocmmsApp.stockLocation.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="stockLocations?.length > 0">
      <table class="table table-striped" aria-describedby="stockLocations">
        <thead>
          <tr>
            <th scope="col">
              <span>{{ t$('global.field.id') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.stockLocation.code') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.stockLocation.description') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.stockLocation.createdBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.stockLocation.createdDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.stockLocation.lastModifiedBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.stockLocation.lastModifiedDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.stockLocation.warehouse') }}</span>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="stockLocation in stockLocations" :key="stockLocation.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'StockLocationView', params: { stockLocationId: stockLocation.id } }">{{
                stockLocation.id
              }}</router-link>
            </td>
            <td>{{ stockLocation.code }}</td>
            <td>{{ stockLocation.description }}</td>
            <td>{{ stockLocation.createdBy }}</td>
            <td>{{ formatDateShort(stockLocation.createdDate) || '' }}</td>
            <td>{{ stockLocation.lastModifiedBy }}</td>
            <td>{{ formatDateShort(stockLocation.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="stockLocation.warehouse">
                <router-link :to="{ name: 'WarehouseView', params: { warehouseId: stockLocation.warehouse.id } }">{{
                  stockLocation.warehouse.code
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'StockLocationView', params: { stockLocationId: stockLocation.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'StockLocationEdit', params: { stockLocationId: stockLocation.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(stockLocation)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.stockLocation.delete.question" data-cy="stockLocationDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-stockLocation-heading">{{ t$('ocmmsApp.stockLocation.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-stockLocation"
            data-cy="entityConfirmDeleteButton"
            @click="removeStockLocation"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
  </div>
</template>

<script lang="ts" src="./stock-location.component.ts"></script>
