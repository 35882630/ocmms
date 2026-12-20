<template>
  <div>
    <h2 id="page-heading" data-cy="OtTagConfigurationHeading">
      <span id="ot-tag-configuration">{{ t$('ocmmsApp.otTagConfiguration.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.otTagConfiguration.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'OtTagConfigurationCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-ot-tag-configuration"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.otTagConfiguration.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && otTagConfigurations?.length === 0">
      <span>{{ t$('ocmmsApp.otTagConfiguration.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="otTagConfigurations?.length > 0">
      <table class="table table-striped" aria-describedby="otTagConfigurations">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('tagName')">
              <span>{{ t$('ocmmsApp.otTagConfiguration.tagName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="tagName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('tagAddress')">
              <span>{{ t$('ocmmsApp.otTagConfiguration.tagAddress') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="tagAddress"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('tagType')">
              <span>{{ t$('ocmmsApp.otTagConfiguration.tagType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="tagType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('unit')">
              <span>{{ t$('ocmmsApp.otTagConfiguration.unit') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="unit"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('gain')">
              <span>{{ t$('ocmmsApp.otTagConfiguration.gain') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="gain"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('quantity')">
              <span>{{ t$('ocmmsApp.otTagConfiguration.quantity') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="quantity"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('valueRange')">
              <span>{{ t$('ocmmsApp.otTagConfiguration.valueRange') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="valueRange"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.otTagConfiguration.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('singleValue')">
              <span>{{ t$('ocmmsApp.otTagConfiguration.singleValue') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="singleValue"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('capacity')">
              <span>{{ t$('ocmmsApp.otTagConfiguration.capacity') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="capacity"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dataType')">
              <span>{{ t$('ocmmsApp.otTagConfiguration.dataType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="dataType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.otTagConfiguration.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.otTagConfiguration.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.otTagConfiguration.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.otTagConfiguration.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dataSource.name')">
              <span>{{ t$('ocmmsApp.otTagConfiguration.dataSource') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="dataSource.name"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="otTagConfiguration in otTagConfigurations" :key="otTagConfiguration.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'OtTagConfigurationView', params: { otTagConfigurationId: otTagConfiguration.id } }">{{
                otTagConfiguration.id
              }}</router-link>
            </td>
            <td>{{ otTagConfiguration.tagName }}</td>
            <td>{{ otTagConfiguration.tagAddress }}</td>
            <td>{{ t$('ocmmsApp.OtTagType.' + otTagConfiguration.tagType) }}</td>
            <td>{{ otTagConfiguration.unit }}</td>
            <td>{{ otTagConfiguration.gain }}</td>
            <td>{{ otTagConfiguration.quantity }}</td>
            <td>{{ otTagConfiguration.valueRange }}</td>
            <td>{{ otTagConfiguration.description }}</td>
            <td>{{ otTagConfiguration.singleValue }}</td>
            <td>{{ otTagConfiguration.capacity }}</td>
            <td>{{ otTagConfiguration.dataType }}</td>
            <td>{{ otTagConfiguration.createdBy }}</td>
            <td>{{ formatDateShort(otTagConfiguration.createdDate) || '' }}</td>
            <td>{{ otTagConfiguration.lastModifiedBy }}</td>
            <td>{{ formatDateShort(otTagConfiguration.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="otTagConfiguration.dataSource">
                <router-link :to="{ name: 'OtDataSourceView', params: { otDataSourceId: otTagConfiguration.dataSource.id } }">{{
                  otTagConfiguration.dataSource.name
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'OtTagConfigurationView', params: { otTagConfigurationId: otTagConfiguration.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'OtTagConfigurationEdit', params: { otTagConfigurationId: otTagConfiguration.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(otTagConfiguration)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.otTagConfiguration.delete.question" data-cy="otTagConfigurationDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-otTagConfiguration-heading">{{ t$('ocmmsApp.otTagConfiguration.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-otTagConfiguration"
            data-cy="entityConfirmDeleteButton"
            @click="removeOtTagConfiguration"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="otTagConfigurations?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./ot-tag-configuration.component.ts"></script>
