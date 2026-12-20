<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="solarInverter">
        <h2 class="jh-entity-heading" data-cy="solarInverterDetailsHeading">
          <span>{{ t$('ocmmsApp.solarInverter.detail.title') }}</span> {{ solarInverter.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.solarInverter.inverterCode') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverter.inverterCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverter.serialNumber') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverter.serialNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverter.manufacturer') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverter.manufacturer }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverter.model') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverter.model }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverter.ratedAcPowerKw') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverter.ratedAcPowerKw }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverter.maxDcInputPowerKw') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverter.maxDcInputPowerKw }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverter.ratedEfficiencyPct') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverter.ratedEfficiencyPct }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverter.mpptCount') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverter.mpptCount }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverter.commissionedAt') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverter.commissionedAt }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverter.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.SolarInverterStatus.' + solarInverter.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverter.lastCommunicationAt') }}</span>
          </dt>
          <dd>
            <span v-if="solarInverter.lastCommunicationAt">{{ formatDateLong(solarInverter.lastCommunicationAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverter.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverter.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverter.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="solarInverter.createdDate">{{ formatDateLong(solarInverter.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverter.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ solarInverter.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverter.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="solarInverter.lastModifiedDate">{{ formatDateLong(solarInverter.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarInverter.station') }}</span>
          </dt>
          <dd>
            <div v-if="solarInverter.station">
              <router-link :to="{ name: 'SolarPowerStationView', params: { solarPowerStationId: solarInverter.station.id } }">{{
                solarInverter.station.stationCode
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="solarInverter.id"
          :to="{ name: 'SolarInverterEdit', params: { solarInverterId: solarInverter.id } }"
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

<script lang="ts" src="./solar-inverter-details.component.ts"></script>
