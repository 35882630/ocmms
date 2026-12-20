<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="electricityConsumption">
        <h2 class="jh-entity-heading" data-cy="electricityConsumptionDetailsHeading">
          <span>{{ t$('ocmmsApp.electricityConsumption.detail.title') }}</span> {{ electricityConsumption.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.electricityConsumption.dataRecordTime') }}</span>
          </dt>
          <dd>
            <span v-if="electricityConsumption.dataRecordTime">{{ formatDateLong(electricityConsumption.dataRecordTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityConsumption.resultValue') }}</span>
          </dt>
          <dd>
            <span>{{ electricityConsumption.resultValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityConsumption.memo') }}</span>
          </dt>
          <dd>
            <span>{{ electricityConsumption.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityConsumption.electricityType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.ElectricityType.' + electricityConsumption.electricityType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityConsumption.periodStart') }}</span>
          </dt>
          <dd>
            <span v-if="electricityConsumption.periodStart">{{ formatDateLong(electricityConsumption.periodStart) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityConsumption.periodEnd') }}</span>
          </dt>
          <dd>
            <span v-if="electricityConsumption.periodEnd">{{ formatDateLong(electricityConsumption.periodEnd) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityConsumption.previousReading') }}</span>
          </dt>
          <dd>
            <span>{{ electricityConsumption.previousReading }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityConsumption.currentReading') }}</span>
          </dt>
          <dd>
            <span>{{ electricityConsumption.currentReading }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityConsumption.consumptionKwh') }}</span>
          </dt>
          <dd>
            <span>{{ electricityConsumption.consumptionKwh }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityConsumption.recordQuality') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.ConsumptionRecordQuality.' + electricityConsumption.recordQuality) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityConsumption.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ electricityConsumption.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityConsumption.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="electricityConsumption.createdDate">{{ formatDateLong(electricityConsumption.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityConsumption.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ electricityConsumption.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityConsumption.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="electricityConsumption.lastModifiedDate">{{ formatDateLong(electricityConsumption.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityConsumption.meter') }}</span>
          </dt>
          <dd>
            <div v-if="electricityConsumption.meter">
              <router-link :to="{ name: 'UtilityMeterView', params: { utilityMeterId: electricityConsumption.meter.id } }">{{
                electricityConsumption.meter.meterCode
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityConsumption.plantSection') }}</span>
          </dt>
          <dd>
            <div v-if="electricityConsumption.plantSection">
              <router-link :to="{ name: 'PlantSectionView', params: { plantSectionId: electricityConsumption.plantSection.id } }">{{
                electricityConsumption.plantSection.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityConsumption.uom') }}</span>
          </dt>
          <dd>
            <div v-if="electricityConsumption.uom">
              <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: electricityConsumption.uom.id } }">{{
                electricityConsumption.uom.measurement
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityConsumption.dashboardSubTopic') }}</span>
          </dt>
          <dd>
            <div v-if="electricityConsumption.dashboardSubTopic">
              <router-link
                :to="{ name: 'DashboardSubTopicView', params: { dashboardSubTopicId: electricityConsumption.dashboardSubTopic.id } }"
                >{{ electricityConsumption.dashboardSubTopic.subTopic }}</router-link
              >
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="electricityConsumption.id"
          :to="{ name: 'ElectricityConsumptionEdit', params: { electricityConsumptionId: electricityConsumption.id } }"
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

<script lang="ts" src="./electricity-consumption-details.component.ts"></script>
