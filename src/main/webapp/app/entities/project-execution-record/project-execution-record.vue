<template>
  <div>
    <h2 id="page-heading" data-cy="ProjectExecutionRecordHeading">
      <span id="project-execution-record">{{ t$('ocmmsApp.projectExecutionRecord.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.projectExecutionRecord.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ProjectExecutionRecordCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-project-execution-record"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.projectExecutionRecord.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && projectExecutionRecords?.length === 0">
      <span>{{ t$('ocmmsApp.projectExecutionRecord.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="projectExecutionRecords?.length > 0">
      <table class="table table-striped" aria-describedby="projectExecutionRecords">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('executionDate')">
              <span>{{ t$('ocmmsApp.projectExecutionRecord.executionDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="executionDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('progressPct')">
              <span>{{ t$('ocmmsApp.projectExecutionRecord.progressPct') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="progressPct"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('workedHours')">
              <span>{{ t$('ocmmsApp.projectExecutionRecord.workedHours') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="workedHours"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('completedWork')">
              <span>{{ t$('ocmmsApp.projectExecutionRecord.completedWork') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="completedWork"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('issues')">
              <span>{{ t$('ocmmsApp.projectExecutionRecord.issues') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="issues"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('nextSteps')">
              <span>{{ t$('ocmmsApp.projectExecutionRecord.nextSteps') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="nextSteps"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('status')">
              <span>{{ t$('ocmmsApp.projectExecutionRecord.status') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="status"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('recordedAt')">
              <span>{{ t$('ocmmsApp.projectExecutionRecord.recordedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="recordedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.projectExecutionRecord.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.projectExecutionRecord.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.projectExecutionRecord.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.projectExecutionRecord.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('projectTask.taskCode')">
              <span>{{ t$('ocmmsApp.projectExecutionRecord.projectTask') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="projectTask.taskCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('recordedBy.fullName')">
              <span>{{ t$('ocmmsApp.projectExecutionRecord.recordedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="recordedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="projectExecutionRecord in projectExecutionRecords" :key="projectExecutionRecord.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ProjectExecutionRecordView', params: { projectExecutionRecordId: projectExecutionRecord.id } }">{{
                projectExecutionRecord.id
              }}</router-link>
            </td>
            <td>{{ projectExecutionRecord.executionDate }}</td>
            <td>{{ projectExecutionRecord.progressPct }}</td>
            <td>{{ projectExecutionRecord.workedHours }}</td>
            <td>{{ projectExecutionRecord.completedWork }}</td>
            <td>{{ projectExecutionRecord.issues }}</td>
            <td>{{ projectExecutionRecord.nextSteps }}</td>
            <td>{{ t$('ocmmsApp.ProjectExecutionStatus.' + projectExecutionRecord.status) }}</td>
            <td>{{ formatDateShort(projectExecutionRecord.recordedAt) || '' }}</td>
            <td>{{ projectExecutionRecord.createdBy }}</td>
            <td>{{ formatDateShort(projectExecutionRecord.createdDate) || '' }}</td>
            <td>{{ projectExecutionRecord.lastModifiedBy }}</td>
            <td>{{ formatDateShort(projectExecutionRecord.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="projectExecutionRecord.projectTask">
                <router-link :to="{ name: 'ProjectTaskView', params: { projectTaskId: projectExecutionRecord.projectTask.id } }">{{
                  projectExecutionRecord.projectTask.taskCode
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="projectExecutionRecord.recordedBy">
                <router-link
                  :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: projectExecutionRecord.recordedBy.id } }"
                  >{{ projectExecutionRecord.recordedBy.fullName }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'ProjectExecutionRecordView', params: { projectExecutionRecordId: projectExecutionRecord.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'ProjectExecutionRecordEdit', params: { projectExecutionRecordId: projectExecutionRecord.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(projectExecutionRecord)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.projectExecutionRecord.delete.question" data-cy="projectExecutionRecordDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-projectExecutionRecord-heading">{{ t$('ocmmsApp.projectExecutionRecord.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-projectExecutionRecord"
            data-cy="entityConfirmDeleteButton"
            @click="removeProjectExecutionRecord"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="projectExecutionRecords?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./project-execution-record.component.ts"></script>
