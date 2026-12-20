<template>
  <div>
    <h2 id="page-heading" data-cy="WorkTaskPriorityHeading">
      <span id="work-task-priority">{{ t$('ocmmsApp.workTaskPriority.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.workTaskPriority.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'WorkTaskPriorityCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-work-task-priority"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.workTaskPriority.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && workTaskPriorities?.length === 0">
      <span>{{ t$('ocmmsApp.workTaskPriority.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="workTaskPriorities?.length > 0">
      <table class="table table-striped" aria-describedby="workTaskPriorities">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('priority')">
              <span>{{ t$('ocmmsApp.workTaskPriority.priority') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="priority"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('schedule')">
              <span>{{ t$('ocmmsApp.workTaskPriority.schedule') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="schedule"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('complete')">
              <span>{{ t$('ocmmsApp.workTaskPriority.complete') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="complete"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.workTaskPriority.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.workTaskPriority.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.workTaskPriority.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.workTaskPriority.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.workTaskPriority.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="workTaskPriority in workTaskPriorities" :key="workTaskPriority.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'WorkTaskPriorityView', params: { workTaskPriorityId: workTaskPriority.id } }">{{
                workTaskPriority.id
              }}</router-link>
            </td>
            <td>{{ workTaskPriority.priority }}</td>
            <td>{{ workTaskPriority.schedule }}</td>
            <td>{{ workTaskPriority.complete }}</td>
            <td>{{ workTaskPriority.description }}</td>
            <td>{{ workTaskPriority.createdBy }}</td>
            <td>{{ formatDateShort(workTaskPriority.createdDate) || '' }}</td>
            <td>{{ workTaskPriority.lastModifiedBy }}</td>
            <td>{{ formatDateShort(workTaskPriority.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'WorkTaskPriorityView', params: { workTaskPriorityId: workTaskPriority.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'WorkTaskPriorityEdit', params: { workTaskPriorityId: workTaskPriority.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(workTaskPriority)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.workTaskPriority.delete.question" data-cy="workTaskPriorityDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-workTaskPriority-heading">{{ t$('ocmmsApp.workTaskPriority.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-workTaskPriority"
            data-cy="entityConfirmDeleteButton"
            @click="removeWorkTaskPriority"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="workTaskPriorities?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./work-task-priority.component.ts"></script>
