<template>
  <div>
    <h2 id="page-heading" data-cy="ReportTemplateHeading">
      <span id="report-template">{{ t$('ocmmsApp.reportTemplate.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.reportTemplate.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ReportTemplateCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-report-template"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.reportTemplate.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && reportTemplates?.length === 0">
      <span>{{ t$('ocmmsApp.reportTemplate.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="reportTemplates?.length > 0">
      <table class="table table-striped" aria-describedby="reportTemplates">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('entityName')">
              <span>{{ t$('ocmmsApp.reportTemplate.entityName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="entityName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.reportTemplate.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('parameters')">
              <span>{{ t$('ocmmsApp.reportTemplate.parameters') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="parameters"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('sqlQuery')">
              <span>{{ t$('ocmmsApp.reportTemplate.sqlQuery') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="sqlQuery"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('reportTemplate')">
              <span>{{ t$('ocmmsApp.reportTemplate.reportTemplate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="reportTemplate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('title')">
              <span>{{ t$('ocmmsApp.reportTemplate.title') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="title"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('subReport')">
              <span>{{ t$('ocmmsApp.reportTemplate.subReport') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="subReport"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('subReportEntityName')">
              <span>{{ t$('ocmmsApp.reportTemplate.subReportEntityName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="subReportEntityName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.reportTemplate.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.reportTemplate.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.reportTemplate.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.reportTemplate.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="reportTemplate in reportTemplates" :key="reportTemplate.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ReportTemplateView', params: { reportTemplateId: reportTemplate.id } }">{{
                reportTemplate.id
              }}</router-link>
            </td>
            <td>{{ reportTemplate.entityName }}</td>
            <td>{{ reportTemplate.description }}</td>
            <td>{{ reportTemplate.parameters }}</td>
            <td>{{ reportTemplate.sqlQuery }}</td>
            <td>{{ reportTemplate.reportTemplate }}</td>
            <td>{{ reportTemplate.title }}</td>
            <td>{{ reportTemplate.subReport }}</td>
            <td>{{ reportTemplate.subReportEntityName }}</td>
            <td>{{ reportTemplate.createdBy }}</td>
            <td>{{ formatDateShort(reportTemplate.createdDate) || '' }}</td>
            <td>{{ reportTemplate.lastModifiedBy }}</td>
            <td>{{ formatDateShort(reportTemplate.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'ReportTemplateView', params: { reportTemplateId: reportTemplate.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'ReportTemplateEdit', params: { reportTemplateId: reportTemplate.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(reportTemplate)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.reportTemplate.delete.question" data-cy="reportTemplateDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-reportTemplate-heading">{{ t$('ocmmsApp.reportTemplate.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-reportTemplate"
            data-cy="entityConfirmDeleteButton"
            @click="removeReportTemplate"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="reportTemplates?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./report-template.component.ts"></script>
