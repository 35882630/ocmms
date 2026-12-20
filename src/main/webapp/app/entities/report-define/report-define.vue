<template>
  <div>
    <h2 id="page-heading" data-cy="ReportDefineHeading">
      <span id="report-define">{{ t$('ocmmsApp.reportDefine.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.reportDefine.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ReportDefineCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-report-define"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.reportDefine.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && reportDefines?.length === 0">
      <span>{{ t$('ocmmsApp.reportDefine.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="reportDefines?.length > 0">
      <table class="table table-striped" aria-describedby="reportDefines">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('name')">
              <span>{{ t$('ocmmsApp.reportDefine.name') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="name"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('parameters')">
              <span>{{ t$('ocmmsApp.reportDefine.parameters') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="parameters"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('title')">
              <span>{{ t$('ocmmsApp.reportDefine.title') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="title"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('entityName')">
              <span>{{ t$('ocmmsApp.reportDefine.entityName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="entityName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.reportDefine.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.reportDefine.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.reportDefine.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.reportDefine.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="reportDefine in reportDefines" :key="reportDefine.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ReportDefineView', params: { reportDefineId: reportDefine.id } }">{{
                reportDefine.id
              }}</router-link>
            </td>
            <td>{{ reportDefine.name }}</td>
            <td>{{ reportDefine.parameters }}</td>
            <td>{{ reportDefine.title }}</td>
            <td>{{ reportDefine.entityName }}</td>
            <td>{{ reportDefine.createdBy }}</td>
            <td>{{ formatDateShort(reportDefine.createdDate) || '' }}</td>
            <td>{{ reportDefine.lastModifiedBy }}</td>
            <td>{{ formatDateShort(reportDefine.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'ReportDefineView', params: { reportDefineId: reportDefine.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'ReportDefineEdit', params: { reportDefineId: reportDefine.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(reportDefine)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.reportDefine.delete.question" data-cy="reportDefineDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-reportDefine-heading">{{ t$('ocmmsApp.reportDefine.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-reportDefine"
            data-cy="entityConfirmDeleteButton"
            @click="removeReportDefine"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="reportDefines?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./report-define.component.ts"></script>
