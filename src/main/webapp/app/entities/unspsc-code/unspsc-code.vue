<template>
  <div>
    <h2 id="page-heading" data-cy="UnspscCodeHeading">
      <span id="unspsc-code">{{ t$('ocmmsApp.unspscCode.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.unspscCode.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'UnspscCodeCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-unspsc-code"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.unspscCode.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && unspscCodes?.length === 0">
      <span>{{ t$('ocmmsApp.unspscCode.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="unspscCodes?.length > 0">
      <table class="table table-striped" aria-describedby="unspscCodes">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('code')">
              <span>{{ t$('ocmmsApp.unspscCode.code') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('chineseDescription')">
              <span>{{ t$('ocmmsApp.unspscCode.chineseDescription') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="chineseDescription"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('englishDescription')">
              <span>{{ t$('ocmmsApp.unspscCode.englishDescription') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="englishDescription"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.unspscCode.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('root')">
              <span>{{ t$('ocmmsApp.unspscCode.root') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="root"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.unspscCode.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.unspscCode.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.unspscCode.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.unspscCode.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="unspscCode in unspscCodes" :key="unspscCode.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'UnspscCodeView', params: { unspscCodeId: unspscCode.id } }">{{ unspscCode.id }}</router-link>
            </td>
            <td>{{ unspscCode.code }}</td>
            <td>{{ unspscCode.chineseDescription }}</td>
            <td>{{ unspscCode.englishDescription }}</td>
            <td>{{ unspscCode.memo }}</td>
            <td>{{ unspscCode.root }}</td>
            <td>{{ unspscCode.createdBy }}</td>
            <td>{{ formatDateShort(unspscCode.createdDate) || '' }}</td>
            <td>{{ unspscCode.lastModifiedBy }}</td>
            <td>{{ formatDateShort(unspscCode.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'UnspscCodeView', params: { unspscCodeId: unspscCode.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'UnspscCodeEdit', params: { unspscCodeId: unspscCode.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(unspscCode)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.unspscCode.delete.question" data-cy="unspscCodeDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-unspscCode-heading">{{ t$('ocmmsApp.unspscCode.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-unspscCode"
            data-cy="entityConfirmDeleteButton"
            @click="removeUnspscCode"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="unspscCodes?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./unspsc-code.component.ts"></script>
