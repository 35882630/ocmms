<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="solarPowerStation">
        <h2 class="jh-entity-heading" data-cy="solarPowerStationDetailsHeading">
          <span>{{ t$('ocmmsApp.solarPowerStation.detail.title') }}</span> {{ solarPowerStation.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.solarPowerStation.stationCode') }}</span>
          </dt>
          <dd>
            <span>{{ solarPowerStation.stationCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPowerStation.name') }}</span>
          </dt>
          <dd>
            <span>{{ solarPowerStation.name }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPowerStation.location') }}</span>
          </dt>
          <dd>
            <span>{{ solarPowerStation.location }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPowerStation.latitude') }}</span>
          </dt>
          <dd>
            <span>{{ solarPowerStation.latitude }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPowerStation.longitude') }}</span>
          </dt>
          <dd>
            <span>{{ solarPowerStation.longitude }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPowerStation.ratedAcCapacityKw') }}</span>
          </dt>
          <dd>
            <span>{{ solarPowerStation.ratedAcCapacityKw }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPowerStation.installedDcCapacityKw') }}</span>
          </dt>
          <dd>
            <span>{{ solarPowerStation.installedDcCapacityKw }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPowerStation.commissionedAt') }}</span>
          </dt>
          <dd>
            <span>{{ solarPowerStation.commissionedAt }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPowerStation.timezone') }}</span>
          </dt>
          <dd>
            <span>{{ solarPowerStation.timezone }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPowerStation.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.SolarStationStatus.' + solarPowerStation.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPowerStation.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ solarPowerStation.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPowerStation.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="solarPowerStation.createdDate">{{ formatDateLong(solarPowerStation.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPowerStation.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ solarPowerStation.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPowerStation.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="solarPowerStation.lastModifiedDate">{{ formatDateLong(solarPowerStation.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="solarPowerStation.id"
          :to="{ name: 'SolarPowerStationEdit', params: { solarPowerStationId: solarPowerStation.id } }"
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

<script lang="ts" src="./solar-power-station-details.component.ts"></script>
