<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="dashboardPeriodType">
        <h2 class="jh-entity-heading" data-cy="dashboardPeriodTypeDetailsHeading">
          <span>{{ t$('ocmmsApp.dashboardPeriodType.detail.title') }}</span> {{ dashboardPeriodType.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.dashboardPeriodType.code') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardPeriodType.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardPeriodType.description') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardPeriodType.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardPeriodType.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardPeriodType.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardPeriodType.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="dashboardPeriodType.createdDate">{{ formatDateLong(dashboardPeriodType.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardPeriodType.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardPeriodType.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardPeriodType.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="dashboardPeriodType.lastModifiedDate">{{ formatDateLong(dashboardPeriodType.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="dashboardPeriodType.id"
          :to="{ name: 'DashboardPeriodTypeEdit', params: { dashboardPeriodTypeId: dashboardPeriodType.id } }"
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

<script lang="ts" src="./dashboard-period-type-details.component.ts"></script>
