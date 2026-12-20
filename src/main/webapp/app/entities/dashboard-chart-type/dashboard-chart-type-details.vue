<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="dashboardChartType">
        <h2 class="jh-entity-heading" data-cy="dashboardChartTypeDetailsHeading">
          <span>{{ t$('ocmmsApp.dashboardChartType.detail.title') }}</span> {{ dashboardChartType.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.dashboardChartType.code') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardChartType.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardChartType.description') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardChartType.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardChartType.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardChartType.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardChartType.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="dashboardChartType.createdDate">{{ formatDateLong(dashboardChartType.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardChartType.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardChartType.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardChartType.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="dashboardChartType.lastModifiedDate">{{ formatDateLong(dashboardChartType.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="dashboardChartType.id"
          :to="{ name: 'DashboardChartTypeEdit', params: { dashboardChartTypeId: dashboardChartType.id } }"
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

<script lang="ts" src="./dashboard-chart-type-details.component.ts"></script>
