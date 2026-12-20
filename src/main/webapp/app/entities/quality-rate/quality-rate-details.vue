<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="qualityRate">
        <h2 class="jh-entity-heading" data-cy="qualityRateDetailsHeading">
          <span>{{ t$('ocmmsApp.qualityRate.detail.title') }}</span> {{ qualityRate.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.qualityRate.dataRecordTime') }}</span>
          </dt>
          <dd>
            <span v-if="qualityRate.dataRecordTime">{{ formatDateLong(qualityRate.dataRecordTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.qualityRate.resultValue') }}</span>
          </dt>
          <dd>
            <span>{{ qualityRate.resultValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.qualityRate.memo') }}</span>
          </dt>
          <dd>
            <span>{{ qualityRate.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.qualityRate.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ qualityRate.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.qualityRate.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="qualityRate.createdDate">{{ formatDateLong(qualityRate.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.qualityRate.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ qualityRate.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.qualityRate.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="qualityRate.lastModifiedDate">{{ formatDateLong(qualityRate.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.qualityRate.uom') }}</span>
          </dt>
          <dd>
            <div v-if="qualityRate.uom">
              <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: qualityRate.uom.id } }">{{
                qualityRate.uom.measurement
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.qualityRate.dashboardSubTopic') }}</span>
          </dt>
          <dd>
            <div v-if="qualityRate.dashboardSubTopic">
              <router-link :to="{ name: 'DashboardSubTopicView', params: { dashboardSubTopicId: qualityRate.dashboardSubTopic.id } }">{{
                qualityRate.dashboardSubTopic.subTopic
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="qualityRate.id"
          :to="{ name: 'QualityRateEdit', params: { qualityRateId: qualityRate.id } }"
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

<script lang="ts" src="./quality-rate-details.component.ts"></script>
