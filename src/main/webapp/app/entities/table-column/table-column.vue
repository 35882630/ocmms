<template>
  <div>
    <h2 id="page-heading" data-cy="TableColumnHeading">
      <span id="table-column">{{ t$('ocmmsApp.tableColumn.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.tableColumn.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'TableColumnCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-table-column"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.tableColumn.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && tableColumns?.length === 0">
      <span>{{ t$('ocmmsApp.tableColumn.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="tableColumns?.length > 0">
      <table class="table table-striped" aria-describedby="tableColumns">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('entityRoute')">
              <span>{{ t$('ocmmsApp.tableColumn.entityRoute') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="entityRoute"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('tableName')">
              <span>{{ t$('ocmmsApp.tableColumn.tableName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="tableName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('fieldName')">
              <span>{{ t$('ocmmsApp.tableColumn.fieldName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="fieldName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('displayField')">
              <span>{{ t$('ocmmsApp.tableColumn.displayField') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="displayField"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('sortField')">
              <span>{{ t$('ocmmsApp.tableColumn.sortField') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="sortField"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('labelKey')">
              <span>{{ t$('ocmmsApp.tableColumn.labelKey') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="labelKey"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('sortable')">
              <span>{{ t$('ocmmsApp.tableColumn.sortable') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="sortable"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('defaultVisible')">
              <span>{{ t$('ocmmsApp.tableColumn.defaultVisible') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="defaultVisible"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('width')">
              <span>{{ t$('ocmmsApp.tableColumn.width') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="width"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('displayOrder')">
              <span>{{ t$('ocmmsApp.tableColumn.displayOrder') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="displayOrder"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.tableColumn.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.tableColumn.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.tableColumn.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.tableColumn.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="tableColumn in tableColumns" :key="tableColumn.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'TableColumnView', params: { tableColumnId: tableColumn.id } }">{{ tableColumn.id }}</router-link>
            </td>
            <td>{{ tableColumn.entityRoute }}</td>
            <td>{{ tableColumn.tableName }}</td>
            <td>{{ tableColumn.fieldName }}</td>
            <td>{{ tableColumn.displayField }}</td>
            <td>{{ tableColumn.sortField }}</td>
            <td>{{ tableColumn.labelKey }}</td>
            <td>{{ tableColumn.sortable }}</td>
            <td>{{ tableColumn.defaultVisible }}</td>
            <td>{{ tableColumn.width }}</td>
            <td>{{ tableColumn.displayOrder }}</td>
            <td>{{ tableColumn.createdBy }}</td>
            <td>{{ formatDateShort(tableColumn.createdDate) || '' }}</td>
            <td>{{ tableColumn.lastModifiedBy }}</td>
            <td>{{ formatDateShort(tableColumn.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'TableColumnView', params: { tableColumnId: tableColumn.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'TableColumnEdit', params: { tableColumnId: tableColumn.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(tableColumn)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.tableColumn.delete.question" data-cy="tableColumnDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-tableColumn-heading">{{ t$('ocmmsApp.tableColumn.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-tableColumn"
            data-cy="entityConfirmDeleteButton"
            @click="removeTableColumn"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="tableColumns?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./table-column.component.ts"></script>
