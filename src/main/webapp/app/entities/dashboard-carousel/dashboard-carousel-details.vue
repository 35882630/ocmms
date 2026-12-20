<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="dashboardCarousel">
        <h2 class="jh-entity-heading" data-cy="dashboardCarouselDetailsHeading">
          <span>{{ t$('ocmmsApp.dashboardCarousel.detail.title') }}</span> {{ dashboardCarousel.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.dashboardCarousel.intervalSeconds') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardCarousel.intervalSeconds }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardCarousel.itemOrder') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardCarousel.itemOrder }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardCarousel.route') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardCarousel.route }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardCarousel.cronExpression') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardCarousel.cronExpression }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardCarousel.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardCarousel.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardCarousel.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="dashboardCarousel.createdDate">{{ formatDateLong(dashboardCarousel.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardCarousel.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardCarousel.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardCarousel.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="dashboardCarousel.lastModifiedDate">{{ formatDateLong(dashboardCarousel.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="dashboardCarousel.id"
          :to="{ name: 'DashboardCarouselEdit', params: { dashboardCarouselId: dashboardCarousel.id } }"
          custom
          v-slot="{ navigate }"
        >
          <button @click="navigate" class="btn btn-primary">
            <font-awesome-icon icon="pencil-alt"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.edit') }}</span>
          </button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./dashboard-carousel-details.component.ts"></script>
