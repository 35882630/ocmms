<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="waterConsumption">
        <h2 class="jh-entity-heading" data-cy="waterConsumptionDetailsHeading">
          <span>{{ t$('ocmmsApp.waterConsumption.detail.title') }}</span> {{ waterConsumption.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.waterConsumption.dataRecordTime') }}</span>
          </dt>
          <dd>
            <span v-if="waterConsumption.dataRecordTime">{{ formatDateLong(waterConsumption.dataRecordTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterConsumption.periodStart') }}</span>
          </dt>
          <dd>
            <span v-if="waterConsumption.periodStart">{{ formatDateLong(waterConsumption.periodStart) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterConsumption.periodEnd') }}</span>
          </dt>
          <dd>
            <span v-if="waterConsumption.periodEnd">{{ formatDateLong(waterConsumption.periodEnd) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterConsumption.previousReading') }}</span>
          </dt>
          <dd>
            <span>{{ waterConsumption.previousReading }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterConsumption.currentReading') }}</span>
          </dt>
          <dd>
            <span>{{ waterConsumption.currentReading }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterConsumption.consumptionM3') }}</span>
          </dt>
          <dd>
            <span>{{ waterConsumption.consumptionM3 }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterConsumption.recordQuality') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.ConsumptionRecordQuality.' + waterConsumption.recordQuality) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterConsumption.memo') }}</span>
          </dt>
          <dd>
            <span>{{ waterConsumption.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterConsumption.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ waterConsumption.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterConsumption.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="waterConsumption.createdDate">{{ formatDateLong(waterConsumption.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterConsumption.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ waterConsumption.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterConsumption.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="waterConsumption.lastModifiedDate">{{ formatDateLong(waterConsumption.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterConsumption.meter') }}</span>
          </dt>
          <dd>
            <div v-if="waterConsumption.meter">
              <router-link :to="{ name: 'UtilityMeterView', params: { utilityMeterId: waterConsumption.meter.id } }">{{
                waterConsumption.meter.meterCode
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.waterConsumption.unit') }}</span>
          </dt>
          <dd>
            <div v-if="waterConsumption.unit">
              <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: waterConsumption.unit.id } }">{{
                waterConsumption.unit.measurement
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="waterConsumption.id"
          :to="{ name: 'WaterConsumptionEdit', params: { waterConsumptionId: waterConsumption.id } }"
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

<script lang="ts" src="./water-consumption-details.component.ts"></script>
