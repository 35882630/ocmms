<template>
  <div>
    <h2 id="page-heading" data-cy="OtDataSourceHeading">
      <span id="ot-data-source">{{ t$('ocmmsApp.otDataSource.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.otDataSource.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'OtDataSourceCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-ot-data-source"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.otDataSource.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && otDataSources?.length === 0">
      <span>{{ t$('ocmmsApp.otDataSource.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="otDataSources?.length > 0">
      <table class="table table-striped" aria-describedby="otDataSources">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('name')">
              <span>{{ t$('ocmmsApp.otDataSource.name') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="name"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('connectionString')">
              <span>{{ t$('ocmmsApp.otDataSource.connectionString') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="connectionString"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.otDataSource.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.otDataSource.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.otDataSource.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.otDataSource.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.otDataSource.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('otDevice.name')">
              <span>{{ t$('ocmmsApp.otDataSource.otDevice') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="otDevice.name"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="otDataSource in otDataSources" :key="otDataSource.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'OtDataSourceView', params: { otDataSourceId: otDataSource.id } }">{{
                otDataSource.id
              }}</router-link>
            </td>
            <td>{{ otDataSource.name }}</td>
            <td>{{ otDataSource.connectionString }}</td>
            <td>{{ otDataSource.description }}</td>
            <td>{{ otDataSource.createdBy }}</td>
            <td>{{ formatDateShort(otDataSource.createdDate) || '' }}</td>
            <td>{{ otDataSource.lastModifiedBy }}</td>
            <td>{{ formatDateShort(otDataSource.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="otDataSource.otDevice">
                <router-link :to="{ name: 'OtDeviceView', params: { otDeviceId: otDataSource.otDevice.id } }">{{
                  otDataSource.otDevice.name
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'OtDataSourceView', params: { otDataSourceId: otDataSource.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'OtDataSourceEdit', params: { otDataSourceId: otDataSource.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(otDataSource)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.otDataSource.delete.question" data-cy="otDataSourceDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-otDataSource-heading">{{ t$('ocmmsApp.otDataSource.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-otDataSource"
            data-cy="entityConfirmDeleteButton"
            @click="removeOtDataSource"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="otDataSources?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./ot-data-source.component.ts"></script>
