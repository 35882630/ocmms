<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="solarInverterRealtimeData">
        <h2 class="jh-entity-heading" data-cy="solarInverterRealtimeDataDetailsHeading">
          <span>{{ t$('ocmmsApp.solarInverterRealtimeData.detail.title') }}</span> {{ solarInverterRealtimeData.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.solarInverterRealtimeData.sampledAt') }}</span>
          </dt>
          <dd>
            <span v-if="solarInverterRealtimeData.sampledAt">{{ formatDateLong(solarInverterRealtimeData.sampledAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverterRealtimeData.receivedAt') }}</span>
          </dt>
          <dd>
            <span v-if="solarInverterRealtimeData.receivedAt">{{ formatDateLong(solarInverterRealtimeData.receivedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverterRealtimeData.dcPowerKw') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverterRealtimeData.dcPowerKw }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverterRealtimeData.acPowerKw') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverterRealtimeData.acPowerKw }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverterRealtimeData.dailyEnergyKwh') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverterRealtimeData.dailyEnergyKwh }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverterRealtimeData.totalEnergyKwh') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverterRealtimeData.totalEnergyKwh }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverterRealtimeData.irradianceWm2') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverterRealtimeData.irradianceWm2 }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverterRealtimeData.moduleTemperatureC') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverterRealtimeData.moduleTemperatureC }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverterRealtimeData.ambientTemperatureC') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverterRealtimeData.ambientTemperatureC }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverterRealtimeData.gridVoltageV') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverterRealtimeData.gridVoltageV }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverterRealtimeData.gridFrequencyHz') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverterRealtimeData.gridFrequencyHz }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverterRealtimeData.powerFactor') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverterRealtimeData.powerFactor }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverterRealtimeData.conversionEfficiencyPct') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverterRealtimeData.conversionEfficiencyPct }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverterRealtimeData.performanceRatioPct') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverterRealtimeData.performanceRatioPct }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverterRealtimeData.installedDcCapacityKwSnapshot') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverterRealtimeData.installedDcCapacityKwSnapshot }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverterRealtimeData.operationState') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.SolarOperationState.' + solarInverterRealtimeData.operationState) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverterRealtimeData.communicationStatus') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.SolarCommunicationStatus.' + solarInverterRealtimeData.communicationStatus) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverterRealtimeData.faultCode') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverterRealtimeData.faultCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverterRealtimeData.dataQuality') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverterRealtimeData.dataQuality }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverterRealtimeData.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverterRealtimeData.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverterRealtimeData.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="solarInverterRealtimeData.createdDate">{{ formatDateLong(solarInverterRealtimeData.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverterRealtimeData.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverterRealtimeData.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverterRealtimeData.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="solarInverterRealtimeData.lastModifiedDate">{{ formatDateLong(solarInverterRealtimeData.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverterRealtimeData.inverter') }}</span>
          </dt>
          <dd>
            <div v-if="solarInverterRealtimeData.inverter">
              <router-link :to="{ name: 'SolarInverterView', params: { solarInverterId: solarInverterRealtimeData.inverter.id } }">{{
                solarInverterRealtimeData.inverter.inverterCode
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="solarInverterRealtimeData.id"
          :to="{ name: 'SolarInverterRealtimeDataEdit', params: { solarInverterRealtimeDataId: solarInverterRealtimeData.id } }"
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

<script lang="ts" src="./solar-inverter-realtime-data-details.component.ts"></script>
