<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="dashboardSubTopic">
        <h2 class="jh-entity-heading" data-cy="dashboardSubTopicDetailsHeading">
          <span>{{ t$('ocmmsApp.dashboardSubTopic.detail.title') }}</span> {{ dashboardSubTopic.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.dashboardSubTopic.department') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardSubTopic.department }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardSubTopic.title') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardSubTopic.title }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardSubTopic.subTopic') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardSubTopic.subTopic }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardSubTopic.description') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardSubTopic.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardSubTopic.sequence') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardSubTopic.sequence }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardSubTopic.periodCount') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardSubTopic.periodCount }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardSubTopic.uom') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardSubTopic.uom }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardSubTopic.format') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardSubTopic.format }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardSubTopic.legend') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardSubTopic.legend }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardSubTopic.enabled') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardSubTopic.enabled }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardSubTopic.serviceClass') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardSubTopic.serviceClass }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardSubTopic.periodType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.PeriodType.' + dashboardSubTopic.periodType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardSubTopic.chartType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.ChartType.' + dashboardSubTopic.chartType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardSubTopic.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardSubTopic.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardSubTopic.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="dashboardSubTopic.createdDate">{{ formatDateLong(dashboardSubTopic.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardSubTopic.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ dashboardSubTopic.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardSubTopic.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="dashboardSubTopic.lastModifiedDate">{{ formatDateLong(dashboardSubTopic.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardSubTopic.dashboardTopic') }}</span>
          </dt>
          <dd>
            <div v-if="dashboardSubTopic.dashboardTopic">
              <router-link :to="{ name: 'DashboardTopicView', params: { dashboardTopicId: dashboardSubTopic.dashboardTopic.id } }">{{
                dashboardSubTopic.dashboardTopic.topic
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardSubTopic.owner') }}</span>
          </dt>
          <dd>
            <div v-if="dashboardSubTopic.owner">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: dashboardSubTopic.owner.id } }">{{
                dashboardSubTopic.owner.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.dashboardSubTopic.otTagName') }}</span>
          </dt>
          <dd>
            <div v-if="dashboardSubTopic.otTagName">
              <router-link :to="{ name: 'OtTagConfigurationView', params: { otTagConfigurationId: dashboardSubTopic.otTagName.id } }">{{
                dashboardSubTopic.otTagName.tagName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="dashboardSubTopic.id"
          :to="{ name: 'DashboardSubTopicEdit', params: { dashboardSubTopicId: dashboardSubTopic.id } }"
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

<script lang="ts" src="./dashboard-sub-topic-details.component.ts"></script>
