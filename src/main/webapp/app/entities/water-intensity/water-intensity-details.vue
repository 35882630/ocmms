<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="waterIntensity">
        <h2 class="jh-entity-heading" data-cy="waterIntensityDetailsHeading">
          <span>{{ t$('ocmmsApp.waterIntensity.detail.title') }}</span> {{ waterIntensity.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.waterIntensity.resultValue') }}</span>
          </dt>
          <dd>
            <span>{{ waterIntensity.resultValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterIntensity.dataRecordTime') }}</span>
          </dt>
          <dd>
            <span v-if="waterIntensity.dataRecordTime">{{ formatDateLong(waterIntensity.dataRecordTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterIntensity.memo') }}</span>
          </dt>
          <dd>
            <span>{{ waterIntensity.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterIntensity.periodStart') }}</span>
          </dt>
          <dd>
            <span v-if="waterIntensity.periodStart">{{ formatDateLong(waterIntensity.periodStart) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterIntensity.periodEnd') }}</span>
          </dt>
          <dd>
            <span v-if="waterIntensity.periodEnd">{{ formatDateLong(waterIntensity.periodEnd) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterIntensity.consumptionM3') }}</span>
          </dt>
          <dd>
            <span>{{ waterIntensity.consumptionM3 }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterIntensity.productionQuantity') }}</span>
          </dt>
          <dd>
            <span>{{ waterIntensity.productionQuantity }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterIntensity.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ waterIntensity.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterIntensity.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="waterIntensity.createdDate">{{ formatDateLong(waterIntensity.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterIntensity.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ waterIntensity.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterIntensity.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="waterIntensity.lastModifiedDate">{{ formatDateLong(waterIntensity.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterIntensity.plantSection') }}</span>
          </dt>
          <dd>
            <div v-if="waterIntensity.plantSection">
              <router-link :to="{ name: 'PlantSectionView', params: { plantSectionId: waterIntensity.plantSection.id } }">{{
                waterIntensity.plantSection.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterIntensity.uom') }}</span>
          </dt>
          <dd>
            <div v-if="waterIntensity.uom">
              <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: waterIntensity.uom.id } }">{{
                waterIntensity.uom.measurement
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterIntensity.dashboardSubTopic') }}</span>
          </dt>
          <dd>
            <div v-if="waterIntensity.dashboardSubTopic">
              <router-link :to="{ name: 'DashboardSubTopicView', params: { dashboardSubTopicId: waterIntensity.dashboardSubTopic.id } }">{{
                waterIntensity.dashboardSubTopic.subTopic
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="waterIntensity.id"
          :to="{ name: 'WaterIntensityEdit', params: { waterIntensityId: waterIntensity.id } }"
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

<script lang="ts" src="./water-intensity-details.component.ts"></script>
