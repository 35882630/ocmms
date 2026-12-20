<template>
  <div>
    <h2 id="page-heading" data-cy="WorkTaskHeading">
      <span id="work-task">{{ t$('ocmmsApp.workTask.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.workTask.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'WorkTaskCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-work-task"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.workTask.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && workTasks?.length === 0">
      <span>{{ t$('ocmmsApp.workTask.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="workTasks?.length > 0">
      <table class="table table-striped" aria-describedby="workTasks">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('taskNumber')">
              <span>{{ t$('ocmmsApp.workTask.taskNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="taskNumber"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.workTask.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.workTask.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plannedCompletionDate')">
              <span>{{ t$('ocmmsApp.workTask.plannedCompletionDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plannedCompletionDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('actualCompletionDate')">
              <span>{{ t$('ocmmsApp.workTask.actualCompletionDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="actualCompletionDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.workTask.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.workTask.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.workTask.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.workTask.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('observationHazardous.description')">
              <span>{{ t$('ocmmsApp.workTask.observationHazardous') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="observationHazardous.description"
              ></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('workTaskPriority.priority')">
              <span>{{ t$('ocmmsApp.workTask.workTaskPriority') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="workTaskPriority.priority"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('owner.fullName')">
              <span>{{ t$('ocmmsApp.workTask.owner') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="owner.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('observationStatus.code')">
              <span>{{ t$('ocmmsApp.workTask.observationStatus') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="observationStatus.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('approver.fullName')">
              <span>{{ t$('ocmmsApp.workTask.approver') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="approver.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="workTask in workTasks" :key="workTask.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'WorkTaskView', params: { workTaskId: workTask.id } }">{{ workTask.id }}</router-link>
            </td>
            <td>{{ workTask.taskNumber }}</td>
            <td>{{ workTask.description }}</td>
            <td>{{ workTask.memo }}</td>
            <td>{{ formatDateShort(workTask.plannedCompletionDate) || '' }}</td>
            <td>{{ formatDateShort(workTask.actualCompletionDate) || '' }}</td>
            <td>{{ workTask.createdBy }}</td>
            <td>{{ formatDateShort(workTask.createdDate) || '' }}</td>
            <td>{{ workTask.lastModifiedBy }}</td>
            <td>{{ formatDateShort(workTask.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="workTask.observationHazardous">
                <router-link
                  :to="{ name: 'ObservationHazardousView', params: { observationHazardousId: workTask.observationHazardous.id } }"
                  >{{ workTask.observationHazardous.description }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="workTask.workTaskPriority">
                <router-link :to="{ name: 'WorkTaskPriorityView', params: { workTaskPriorityId: workTask.workTaskPriority.id } }">{{
                  workTask.workTaskPriority.priority
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="workTask.owner">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: workTask.owner.id } }">{{
                  workTask.owner.fullName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="workTask.observationStatus">
                <router-link :to="{ name: 'ObservationStatusView', params: { observationStatusId: workTask.observationStatus.id } }">{{
                  workTask.observationStatus.code
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="workTask.approver">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: workTask.approver.id } }">{{
                  workTask.approver.fullName
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'WorkTaskView', params: { workTaskId: workTask.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'WorkTaskEdit', params: { workTaskId: workTask.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(workTask)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.workTask.delete.question" data-cy="workTaskDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-workTask-heading">{{ t$('ocmmsApp.workTask.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-workTask"
            data-cy="entityConfirmDeleteButton"
            @click="removeWorkTask"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="workTasks?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./work-task.component.ts"></script>
