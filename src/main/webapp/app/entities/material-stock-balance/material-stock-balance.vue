<template>
  <div>
    <h2 id="page-heading" data-cy="MaterialStockBalanceHeading">
      <span id="material-stock-balance">{{ t$('ocmmsApp.materialStockBalance.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.materialStockBalance.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'MaterialStockBalanceCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-material-stock-balance"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.materialStockBalance.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && materialStockBalances?.length === 0">
      <span>{{ t$('ocmmsApp.materialStockBalance.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="materialStockBalances?.length > 0">
      <table class="table table-striped" aria-describedby="materialStockBalances">
        <thead>
          <tr>
            <th scope="col">
              <span>{{ t$('global.field.id') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockBalance.quantity') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockBalance.revision') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockBalance.createdBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockBalance.createdDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockBalance.lastModifiedBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockBalance.lastModifiedDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockBalance.material') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockBalance.location') }}</span>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="materialStockBalance in materialStockBalances" :key="materialStockBalance.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'MaterialStockBalanceView', params: { materialStockBalanceId: materialStockBalance.id } }">{{
                materialStockBalance.id
              }}</router-link>
            </td>
            <td>{{ materialStockBalance.quantity }}</td>
            <td>{{ materialStockBalance.revision }}</td>
            <td>{{ materialStockBalance.createdBy }}</td>
            <td>{{ formatDateShort(materialStockBalance.createdDate) || '' }}</td>
            <td>{{ materialStockBalance.lastModifiedBy }}</td>
            <td>{{ formatDateShort(materialStockBalance.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="materialStockBalance.material">
                <router-link :to="{ name: 'MaterialInventoryView', params: { materialInventoryId: materialStockBalance.material.id } }">{{
                  materialStockBalance.material.code
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="materialStockBalance.location">
                <router-link :to="{ name: 'StockLocationView', params: { stockLocationId: materialStockBalance.location.id } }">{{
                  materialStockBalance.location.code
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'MaterialStockBalanceView', params: { materialStockBalanceId: materialStockBalance.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'MaterialStockBalanceEdit', params: { materialStockBalanceId: materialStockBalance.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(materialStockBalance)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.materialStockBalance.delete.question" data-cy="materialStockBalanceDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-materialStockBalance-heading">{{ t$('ocmmsApp.materialStockBalance.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-materialStockBalance"
            data-cy="entityConfirmDeleteButton"
            @click="removeMaterialStockBalance"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
  </div>
</template>

<script lang="ts" src="./material-stock-balance.component.ts"></script>
