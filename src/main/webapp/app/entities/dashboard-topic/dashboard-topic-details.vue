<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="dashboardTopic">
        <h2 class="jh-entity-heading" data-cy="dashboardTopicDetailsHeading">
          <span>{{ t$('ocmmsApp.dashboardTopic.detail.title') }}</span> {{ dashboardTopic.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.dashboardTopic.title') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardTopic.title }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardTopic.department') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardTopic.department }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardTopic.description') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardTopic.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardTopic.topic') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.Topic.' + dashboardTopic.topic) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardTopic.enabled') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardTopic.enabled }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardTopic.cronExpression') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardTopic.cronExpression }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardTopic.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardTopic.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardTopic.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="dashboardTopic.createdDate">{{ formatDateLong(dashboardTopic.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardTopic.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardTopic.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardTopic.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="dashboardTopic.lastModifiedDate">{{ formatDateLong(dashboardTopic.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="dashboardTopic.id"
          :to="{ name: 'DashboardTopicEdit', params: { dashboardTopicId: dashboardTopic.id } }"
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

<script lang="ts" src="./dashboard-topic-details.component.ts"></script>
