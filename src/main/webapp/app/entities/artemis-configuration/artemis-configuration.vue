<template>
  <div>
    <h2 id="page-heading" data-cy="ArtemisConfigurationHeading">
      <span id="artemis-configuration">{{ t$('ocmmsApp.artemisConfiguration.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.artemisConfiguration.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ArtemisConfigurationCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-artemis-configuration"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.artemisConfiguration.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && artemisConfigurations?.length === 0">
      <span>{{ t$('ocmmsApp.artemisConfiguration.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="artemisConfigurations?.length > 0">
      <table class="table table-striped" aria-describedby="artemisConfigurations">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('path')">
              <span>{{ t$('ocmmsApp.artemisConfiguration.path') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="path"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('host')">
              <span>{{ t$('ocmmsApp.artemisConfiguration.host') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="host"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('appKey')">
              <span>{{ t$('ocmmsApp.artemisConfiguration.appKey') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="appKey"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('appSecret')">
              <span>{{ t$('ocmmsApp.artemisConfiguration.appSecret') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="appSecret"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('pageSize')">
              <span>{{ t$('ocmmsApp.artemisConfiguration.pageSize') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="pageSize"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('enabled')">
              <span>{{ t$('ocmmsApp.artemisConfiguration.enabled') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="enabled"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.artemisConfiguration.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.artemisConfiguration.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.artemisConfiguration.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.artemisConfiguration.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="artemisConfiguration in artemisConfigurations" :key="artemisConfiguration.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ArtemisConfigurationView', params: { artemisConfigurationId: artemisConfiguration.id } }">{{
                artemisConfiguration.id
              }}</router-link>
            </td>
            <td>{{ artemisConfiguration.path }}</td>
            <td>{{ artemisConfiguration.host }}</td>
            <td>{{ artemisConfiguration.appKey }}</td>
            <td>{{ artemisConfiguration.appSecret }}</td>
            <td>{{ artemisConfiguration.pageSize }}</td>
            <td>{{ artemisConfiguration.enabled }}</td>
            <td>{{ artemisConfiguration.createdBy }}</td>
            <td>{{ formatDateShort(artemisConfiguration.createdDate) || '' }}</td>
            <td>{{ artemisConfiguration.lastModifiedBy }}</td>
            <td>{{ formatDateShort(artemisConfiguration.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'ArtemisConfigurationView', params: { artemisConfigurationId: artemisConfiguration.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'ArtemisConfigurationEdit', params: { artemisConfigurationId: artemisConfiguration.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(artemisConfiguration)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.artemisConfiguration.delete.question" data-cy="artemisConfigurationDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-artemisConfiguration-heading">{{ t$('ocmmsApp.artemisConfiguration.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-artemisConfiguration"
            data-cy="entityConfirmDeleteButton"
            @click="removeArtemisConfiguration"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="artemisConfigurations?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./artemis-configuration.component.ts"></script>
