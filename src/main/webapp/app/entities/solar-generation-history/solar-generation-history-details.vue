<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="solarGenerationHistory">
        <h2 class="jh-entity-heading" data-cy="solarGenerationHistoryDetailsHeading">
          <span>{{ t$('ocmmsApp.solarGenerationHistory.detail.title') }}</span> {{ solarGenerationHistory.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.solarGenerationHistory.periodType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.SolarGenerationPeriod.' + solarGenerationHistory.periodType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarGenerationHistory.periodStart') }}</span>
          </dt>
          <dd>
            <span v-if="solarGenerationHistory.periodStart">{{ formatDateLong(solarGenerationHistory.periodStart) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarGenerationHistory.periodEnd') }}</span>
          </dt>
          <dd>
            <span v-if="solarGenerationHistory.periodEnd">{{ formatDateLong(solarGenerationHistory.periodEnd) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarGenerationHistory.energyKwh') }}</span>
          </dt>
          <dd>
            <span>{{ solarGenerationHistory.energyKwh }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarGenerationHistory.maxPowerKw') }}</span>
          </dt>
          <dd>
            <span>{{ solarGenerationHistory.maxPowerKw }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarGenerationHistory.averagePowerKw') }}</span>
          </dt>
          <dd>
            <span>{{ solarGenerationHistory.averagePowerKw }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarGenerationHistory.installedDcCapacityKwSnapshot') }}</span>
          </dt>
          <dd>
            <span>{{ solarGenerationHistory.installedDcCapacityKwSnapshot }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarGenerationHistory.specificYieldKwhPerKw') }}</span>
          </dt>
          <dd>
            <span>{{ solarGenerationHistory.specificYieldKwhPerKw }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarGenerationHistory.performanceRatioPct') }}</span>
          </dt>
          <dd>
            <span>{{ solarGenerationHistory.performanceRatioPct }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarGenerationHistory.availabilityPct') }}</span>
          </dt>
          <dd>
            <span>{{ solarGenerationHistory.availabilityPct }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarGenerationHistory.faultCount') }}</span>
          </dt>
          <dd>
            <span>{{ solarGenerationHistory.faultCount }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarGenerationHistory.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ solarGenerationHistory.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarGenerationHistory.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="solarGenerationHistory.createdDate">{{ formatDateLong(solarGenerationHistory.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarGenerationHistory.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ solarGenerationHistory.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarGenerationHistory.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="solarGenerationHistory.lastModifiedDate">{{ formatDateLong(solarGenerationHistory.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarGenerationHistory.inverter') }}</span>
          </dt>
          <dd>
            <div v-if="solarGenerationHistory.inverter">
              <router-link :to="{ name: 'SolarInverterView', params: { solarInverterId: solarGenerationHistory.inverter.id } }">{{
                solarGenerationHistory.inverter.inverterCode
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="solarGenerationHistory.id"
          :to="{ name: 'SolarGenerationHistoryEdit', params: { solarGenerationHistoryId: solarGenerationHistory.id } }"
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

<script lang="ts" src="./solar-generation-history-details.component.ts"></script>
