<template>
  <div>
    <h2 id="page-heading" data-cy="AssetStatusHeading">
      <span id="asset-status">{{ t$('ocmmsApp.assetStatus.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.assetStatus.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'AssetStatusCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-asset-status"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.assetStatus.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && assetStatuses?.length === 0">
      <span>{{ t$('ocmmsApp.assetStatus.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="assetStatuses?.length > 0">
      <table class="table table-striped" aria-describedby="assetStatuses">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('code')">
              <span>{{ t$('ocmmsApp.assetStatus.code') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.assetStatus.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.assetStatus.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.assetStatus.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.assetStatus.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.assetStatus.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="assetStatus in assetStatuses" :key="assetStatus.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'AssetStatusView', params: { assetStatusId: assetStatus.id } }">{{ assetStatus.id }}</router-link>
            </td>
            <td>{{ assetStatus.code }}</td>
            <td>{{ assetStatus.description }}</td>
            <td>{{ assetStatus.createdBy }}</td>
            <td>{{ formatDateShort(assetStatus.createdDate) || '' }}</td>
            <td>{{ assetStatus.lastModifiedBy }}</td>
            <td>{{ formatDateShort(assetStatus.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'AssetStatusView', params: { assetStatusId: assetStatus.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'AssetStatusEdit', params: { assetStatusId: assetStatus.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(assetStatus)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.assetStatus.delete.question" data-cy="assetStatusDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-assetStatus-heading">{{ t$('ocmmsApp.assetStatus.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-assetStatus"
            data-cy="entityConfirmDeleteButton"
            @click="removeAssetStatus"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="assetStatuses?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./asset-status.component.ts"></script>
