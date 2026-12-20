<template>
  <div>
    <h2 id="page-heading" data-cy="DashboardTopicHeading">
      <span id="dashboard-topic">{{ t$('ocmmsApp.dashboardTopic.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.dashboardTopic.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'DashboardTopicCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-dashboard-topic"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.dashboardTopic.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && dashboardTopics?.length === 0">
      <span>{{ t$('ocmmsApp.dashboardTopic.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="dashboardTopics?.length > 0">
      <table class="table table-striped" aria-describedby="dashboardTopics">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('title')">
              <span>{{ t$('ocmmsApp.dashboardTopic.title') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="title"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('department')">
              <span>{{ t$('ocmmsApp.dashboardTopic.department') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="department"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.dashboardTopic.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('topic')">
              <span>{{ t$('ocmmsApp.dashboardTopic.topic') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="topic"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('enabled')">
              <span>{{ t$('ocmmsApp.dashboardTopic.enabled') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="enabled"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('cronExpression')">
              <span>{{ t$('ocmmsApp.dashboardTopic.cronExpression') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="cronExpression"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.dashboardTopic.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.dashboardTopic.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.dashboardTopic.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.dashboardTopic.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="dashboardTopic in dashboardTopics" :key="dashboardTopic.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'DashboardTopicView', params: { dashboardTopicId: dashboardTopic.id } }">{{
                dashboardTopic.id
              }}</router-link>
            </td>
            <td>{{ dashboardTopic.title }}</td>
            <td>{{ dashboardTopic.department }}</td>
            <td>{{ dashboardTopic.description }}</td>
            <td>{{ t$('ocmmsApp.Topic.' + dashboardTopic.topic) }}</td>
            <td>{{ dashboardTopic.enabled }}</td>
            <td>{{ dashboardTopic.cronExpression }}</td>
            <td>{{ dashboardTopic.createdBy }}</td>
            <td>{{ formatDateShort(dashboardTopic.createdDate) || '' }}</td>
            <td>{{ dashboardTopic.lastModifiedBy }}</td>
            <td>{{ formatDateShort(dashboardTopic.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'DashboardTopicView', params: { dashboardTopicId: dashboardTopic.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'DashboardTopicEdit', params: { dashboardTopicId: dashboardTopic.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(dashboardTopic)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.dashboardTopic.delete.question" data-cy="dashboardTopicDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-dashboardTopic-heading">{{ t$('ocmmsApp.dashboardTopic.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-dashboardTopic"
            data-cy="entityConfirmDeleteButton"
            @click="removeDashboardTopic"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="dashboardTopics?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./dashboard-topic.component.ts"></script>
