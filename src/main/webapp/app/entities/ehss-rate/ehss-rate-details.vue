<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="ehssRate">
        <h2 class="jh-entity-heading" data-cy="ehssRateDetailsHeading">
          <span>{{ t$('ocmmsApp.ehssRate.detail.title') }}</span> {{ ehssRate.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.ehssRate.dataRecordTime') }}</span>
          </dt>
          <dd>
            <span v-if="ehssRate.dataRecordTime">{{ formatDateLong(ehssRate.dataRecordTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ehssRate.resultValue') }}</span>
          </dt>
          <dd>
            <span>{{ ehssRate.resultValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ehssRate.memo') }}</span>
          </dt>
          <dd>
            <span>{{ ehssRate.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ehssRate.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ ehssRate.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ehssRate.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="ehssRate.createdDate">{{ formatDateLong(ehssRate.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ehssRate.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ ehssRate.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ehssRate.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="ehssRate.lastModifiedDate">{{ formatDateLong(ehssRate.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ehssRate.uom') }}</span>
          </dt>
          <dd>
            <div v-if="ehssRate.uom">
              <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: ehssRate.uom.id } }">{{
                ehssRate.uom.measurement
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ehssRate.dashboardSubTopic') }}</span>
          </dt>
          <dd>
            <div v-if="ehssRate.dashboardSubTopic">
              <router-link :to="{ name: 'DashboardSubTopicView', params: { dashboardSubTopicId: ehssRate.dashboardSubTopic.id } }">{{
                ehssRate.dashboardSubTopic.subTopic
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link v-if="ehssRate.id" :to="{ name: 'EhssRateEdit', params: { ehssRateId: ehssRate.id } }" custom v-slot="{ navigate }">
          <button @click="navigate" class="btn btn-primary">
            <font-awesome-icon icon="pencil-alt"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.edit') }}</span>
          </button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./ehss-rate-details.component.ts"></script>
