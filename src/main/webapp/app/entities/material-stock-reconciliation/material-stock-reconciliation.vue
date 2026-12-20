<template>
  <div>
    <h2 id="page-heading" data-cy="MaterialStockReconciliationHeading">
      <span id="material-stock-reconciliation">{{ t$('ocmmsApp.materialStockReconciliation.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.materialStockReconciliation.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'MaterialStockReconciliationCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-material-stock-reconciliation"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.materialStockReconciliation.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && materialStockReconciliations?.length === 0">
      <span>{{ t$('ocmmsApp.materialStockReconciliation.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="materialStockReconciliations?.length > 0">
      <table class="table table-striped" aria-describedby="materialStockReconciliations">
        <thead>
          <tr>
            <th scope="col">
              <span>{{ t$('global.field.id') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockReconciliation.entityType') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockReconciliation.entityId') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockReconciliation.previousValueKnown') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockReconciliation.previousQuantity') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockReconciliation.quantity') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockReconciliation.reconciledBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockReconciliation.reconciledAt') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockReconciliation.createdBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockReconciliation.createdDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockReconciliation.lastModifiedBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.materialStockReconciliation.lastModifiedDate') }}</span>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr
            v-for="materialStockReconciliation in materialStockReconciliations"
            :key="materialStockReconciliation.id"
            data-cy="entityTable"
          >
            <td>
              <router-link
                :to="{ name: 'MaterialStockReconciliationView', params: { materialStockReconciliationId: materialStockReconciliation.id } }"
                >{{ materialStockReconciliation.id }}</router-link
              >
            </td>
            <td>{{ materialStockReconciliation.entityType }}</td>
            <td>{{ materialStockReconciliation.entityId }}</td>
            <td>{{ materialStockReconciliation.previousValueKnown }}</td>
            <td>{{ materialStockReconciliation.previousQuantity }}</td>
            <td>{{ materialStockReconciliation.quantity }}</td>
            <td>{{ materialStockReconciliation.reconciledBy }}</td>
            <td>{{ formatDateShort(materialStockReconciliation.reconciledAt) || '' }}</td>
            <td>{{ materialStockReconciliation.createdBy }}</td>
            <td>{{ formatDateShort(materialStockReconciliation.createdDate) || '' }}</td>
            <td>{{ materialStockReconciliation.lastModifiedBy }}</td>
            <td>{{ formatDateShort(materialStockReconciliation.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{
                    name: 'MaterialStockReconciliationView',
                    params: { materialStockReconciliationId: materialStockReconciliation.id },
                  }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{
                    name: 'MaterialStockReconciliationEdit',
                    params: { materialStockReconciliationId: materialStockReconciliation.id },
                  }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(materialStockReconciliation)"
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
        <span id="ocmmsApp.materialStockReconciliation.delete.question" data-cy="materialStockReconciliationDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-materialStockReconciliation-heading">
          {{ t$('ocmmsApp.materialStockReconciliation.delete.question', { id: removeId }) }}
        </p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-materialStockReconciliation"
            data-cy="entityConfirmDeleteButton"
            @click="removeMaterialStockReconciliation"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
  </div>
</template>

<script lang="ts" src="./material-stock-reconciliation.component.ts"></script>
