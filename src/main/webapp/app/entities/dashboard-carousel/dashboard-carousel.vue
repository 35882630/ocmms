<template>
  <div>
    <h2 id="page-heading" data-cy="DashboardCarouselHeading">
      <span id="dashboard-carousel">{{ t$('ocmmsApp.dashboardCarousel.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.dashboardCarousel.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'DashboardCarouselCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-dashboard-carousel"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.dashboardCarousel.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && dashboardCarousels?.length === 0">
      <span>{{ t$('ocmmsApp.dashboardCarousel.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="dashboardCarousels?.length > 0">
      <table class="table table-striped" aria-describedby="dashboardCarousels">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('intervalSeconds')">
              <span>{{ t$('ocmmsApp.dashboardCarousel.intervalSeconds') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="intervalSeconds"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('itemOrder')">
              <span>{{ t$('ocmmsApp.dashboardCarousel.itemOrder') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="itemOrder"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('route')">
              <span>{{ t$('ocmmsApp.dashboardCarousel.route') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="route"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('cronExpression')">
              <span>{{ t$('ocmmsApp.dashboardCarousel.cronExpression') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="cronExpression"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.dashboardCarousel.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.dashboardCarousel.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.dashboardCarousel.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.dashboardCarousel.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="dashboardCarousel in dashboardCarousels" :key="dashboardCarousel.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'DashboardCarouselView', params: { dashboardCarouselId: dashboardCarousel.id } }">{{
                dashboardCarousel.id
              }}</router-link>
            </td>
            <td>{{ dashboardCarousel.intervalSeconds }}</td>
            <td>{{ dashboardCarousel.itemOrder }}</td>
            <td>{{ dashboardCarousel.route }}</td>
            <td>{{ dashboardCarousel.cronExpression }}</td>
            <td>{{ dashboardCarousel.createdBy }}</td>
            <td>{{ formatDateShort(dashboardCarousel.createdDate) || '' }}</td>
            <td>{{ dashboardCarousel.lastModifiedBy }}</td>
            <td>{{ formatDateShort(dashboardCarousel.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'DashboardCarouselView', params: { dashboardCarouselId: dashboardCarousel.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'DashboardCarouselEdit', params: { dashboardCarouselId: dashboardCarousel.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(dashboardCarousel)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.dashboardCarousel.delete.question" data-cy="dashboardCarouselDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-dashboardCarousel-heading">{{ t$('ocmmsApp.dashboardCarousel.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-dashboardCarousel"
            data-cy="entityConfirmDeleteButton"
            @click="removeDashboardCarousel"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="dashboardCarousels?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./dashboard-carousel.component.ts"></script>
