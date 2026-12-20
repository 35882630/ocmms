<template>
  <div>
    <h2 id="page-heading" data-cy="EhssCriticalTypeHeading">
      <span id="ehss-critical-type">{{ t$('ocmmsApp.ehssCriticalType.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.ehssCriticalType.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'EhssCriticalTypeCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-ehss-critical-type"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.ehssCriticalType.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && ehssCriticalTypes?.length === 0">
      <span>{{ t$('ocmmsApp.ehssCriticalType.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="ehssCriticalTypes?.length > 0">
      <table class="table table-striped" aria-describedby="ehssCriticalTypes">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('code')">
              <span>{{ t$('ocmmsApp.ehssCriticalType.code') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('root')">
              <span>{{ t$('ocmmsApp.ehssCriticalType.root') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="root"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.ehssCriticalType.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('riskMatrix')">
              <span>{{ t$('ocmmsApp.ehssCriticalType.riskMatrix') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="riskMatrix"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.ehssCriticalType.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.ehssCriticalType.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.ehssCriticalType.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.ehssCriticalType.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.ehssCriticalType.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('parentCriticalType.description')">
              <span>{{ t$('ocmmsApp.ehssCriticalType.parentCriticalType') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="parentCriticalType.description"
              ></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="ehssCriticalType in ehssCriticalTypes" :key="ehssCriticalType.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'EhssCriticalTypeView', params: { ehssCriticalTypeId: ehssCriticalType.id } }">{{
                ehssCriticalType.id
              }}</router-link>
            </td>
            <td>{{ ehssCriticalType.code }}</td>
            <td>{{ ehssCriticalType.root }}</td>
            <td>{{ ehssCriticalType.description }}</td>
            <td>{{ ehssCriticalType.riskMatrix }}</td>
            <td>{{ ehssCriticalType.memo }}</td>
            <td>{{ ehssCriticalType.createdBy }}</td>
            <td>{{ formatDateShort(ehssCriticalType.createdDate) || '' }}</td>
            <td>{{ ehssCriticalType.lastModifiedBy }}</td>
            <td>{{ formatDateShort(ehssCriticalType.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="ehssCriticalType.parentCriticalType">
                <router-link
                  :to="{ name: 'EhssCriticalTypeView', params: { ehssCriticalTypeId: ehssCriticalType.parentCriticalType.id } }"
                  >{{ ehssCriticalType.parentCriticalType.description }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'EhssCriticalTypeView', params: { ehssCriticalTypeId: ehssCriticalType.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'EhssCriticalTypeEdit', params: { ehssCriticalTypeId: ehssCriticalType.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(ehssCriticalType)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.ehssCriticalType.delete.question" data-cy="ehssCriticalTypeDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-ehssCriticalType-heading">{{ t$('ocmmsApp.ehssCriticalType.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-ehssCriticalType"
            data-cy="entityConfirmDeleteButton"
            @click="removeEhssCriticalType"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="ehssCriticalTypes?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./ehss-critical-type.component.ts"></script>
