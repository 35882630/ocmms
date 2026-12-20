<template>
  <div>
    <h2 id="page-heading" data-cy="DashboardSubTopicHeading">
      <span id="dashboard-sub-topic">{{ t$('ocmmsApp.dashboardSubTopic.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.dashboardSubTopic.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'DashboardSubTopicCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-dashboard-sub-topic"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.dashboardSubTopic.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && dashboardSubTopics?.length === 0">
      <span>{{ t$('ocmmsApp.dashboardSubTopic.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="dashboardSubTopics?.length > 0">
      <table class="table table-striped" aria-describedby="dashboardSubTopics">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('department')">
              <span>{{ t$('ocmmsApp.dashboardSubTopic.department') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="department"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('title')">
              <span>{{ t$('ocmmsApp.dashboardSubTopic.title') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="title"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('subTopic')">
              <span>{{ t$('ocmmsApp.dashboardSubTopic.subTopic') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="subTopic"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.dashboardSubTopic.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('sequence')">
              <span>{{ t$('ocmmsApp.dashboardSubTopic.sequence') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="sequence"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('periodCount')">
              <span>{{ t$('ocmmsApp.dashboardSubTopic.periodCount') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="periodCount"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('uom')">
              <span>{{ t$('ocmmsApp.dashboardSubTopic.uom') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="uom"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('format')">
              <span>{{ t$('ocmmsApp.dashboardSubTopic.format') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="format"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('legend')">
              <span>{{ t$('ocmmsApp.dashboardSubTopic.legend') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="legend"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('enabled')">
              <span>{{ t$('ocmmsApp.dashboardSubTopic.enabled') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="enabled"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('serviceClass')">
              <span>{{ t$('ocmmsApp.dashboardSubTopic.serviceClass') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="serviceClass"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('periodType')">
              <span>{{ t$('ocmmsApp.dashboardSubTopic.periodType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="periodType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('chartType')">
              <span>{{ t$('ocmmsApp.dashboardSubTopic.chartType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="chartType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.dashboardSubTopic.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.dashboardSubTopic.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.dashboardSubTopic.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.dashboardSubTopic.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dashboardTopic.topic')">
              <span>{{ t$('ocmmsApp.dashboardSubTopic.dashboardTopic') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="dashboardTopic.topic"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('owner.fullName')">
              <span>{{ t$('ocmmsApp.dashboardSubTopic.owner') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="owner.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('otTagName.tagName')">
              <span>{{ t$('ocmmsApp.dashboardSubTopic.otTagName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="otTagName.tagName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="dashboardSubTopic in dashboardSubTopics" :key="dashboardSubTopic.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'DashboardSubTopicView', params: { dashboardSubTopicId: dashboardSubTopic.id } }">{{
                dashboardSubTopic.id
              }}</router-link>
            </td>
            <td>{{ dashboardSubTopic.department }}</td>
            <td>{{ dashboardSubTopic.title }}</td>
            <td>{{ dashboardSubTopic.subTopic }}</td>
            <td>{{ dashboardSubTopic.description }}</td>
            <td>{{ dashboardSubTopic.sequence }}</td>
            <td>{{ dashboardSubTopic.periodCount }}</td>
            <td>{{ dashboardSubTopic.uom }}</td>
            <td>{{ dashboardSubTopic.format }}</td>
            <td>{{ dashboardSubTopic.legend }}</td>
            <td>{{ dashboardSubTopic.enabled }}</td>
            <td>{{ dashboardSubTopic.serviceClass }}</td>
            <td>{{ t$('ocmmsApp.PeriodType.' + dashboardSubTopic.periodType) }}</td>
            <td>{{ t$('ocmmsApp.ChartType.' + dashboardSubTopic.chartType) }}</td>
            <td>{{ dashboardSubTopic.createdBy }}</td>
            <td>{{ formatDateShort(dashboardSubTopic.createdDate) || '' }}</td>
            <td>{{ dashboardSubTopic.lastModifiedBy }}</td>
            <td>{{ formatDateShort(dashboardSubTopic.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="dashboardSubTopic.dashboardTopic">
                <router-link :to="{ name: 'DashboardTopicView', params: { dashboardTopicId: dashboardSubTopic.dashboardTopic.id } }">{{
                  dashboardSubTopic.dashboardTopic.topic
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="dashboardSubTopic.owner">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: dashboardSubTopic.owner.id } }">{{
                  dashboardSubTopic.owner.fullName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="dashboardSubTopic.otTagName">
                <router-link :to="{ name: 'OtTagConfigurationView', params: { otTagConfigurationId: dashboardSubTopic.otTagName.id } }">{{
                  dashboardSubTopic.otTagName.tagName
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'DashboardSubTopicView', params: { dashboardSubTopicId: dashboardSubTopic.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'DashboardSubTopicEdit', params: { dashboardSubTopicId: dashboardSubTopic.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(dashboardSubTopic)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.dashboardSubTopic.delete.question" data-cy="dashboardSubTopicDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-dashboardSubTopic-heading">{{ t$('ocmmsApp.dashboardSubTopic.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-dashboardSubTopic"
            data-cy="entityConfirmDeleteButton"
            @click="removeDashboardSubTopic"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="dashboardSubTopics?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./dashboard-sub-topic.component.ts"></script>
