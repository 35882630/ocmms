<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="solarDcArray">
        <h2 class="jh-entity-heading" data-cy="solarDcArrayDetailsHeading">
          <span>{{ t$('ocmmsApp.solarDcArray.detail.title') }}</span> {{ solarDcArray.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArray.arrayCode') }}</span>
          </dt>
          <dd>
            <span>{{ solarDcArray.arrayCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArray.stringCount') }}</span>
          </dt>
          <dd>
            <span>{{ solarDcArray.stringCount }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArray.modulesPerString') }}</span>
          </dt>
          <dd>
            <span>{{ solarDcArray.modulesPerString }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArray.ratedDcCapacityKw') }}</span>
          </dt>
          <dd>
            <span>{{ solarDcArray.ratedDcCapacityKw }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArray.azimuthDegrees') }}</span>
          </dt>
          <dd>
            <span>{{ solarDcArray.azimuthDegrees }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArray.tiltDegrees') }}</span>
          </dt>
          <dd>
            <span>{{ solarDcArray.tiltDegrees }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArray.validFrom') }}</span>
          </dt>
          <dd>
            <span>{{ solarDcArray.validFrom }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArray.validTo') }}</span>
          </dt>
          <dd>
            <span>{{ solarDcArray.validTo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArray.active') }}</span>
          </dt>
          <dd>
            <span>{{ solarDcArray.active }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArray.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ solarDcArray.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArray.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="solarDcArray.createdDate">{{ formatDateLong(solarDcArray.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArray.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ solarDcArray.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArray.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="solarDcArray.lastModifiedDate">{{ formatDateLong(solarDcArray.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArray.inverter') }}</span>
          </dt>
          <dd>
            <div v-if="solarDcArray.inverter">
              <router-link :to="{ name: 'SolarInverterView', params: { solarInverterId: solarDcArray.inverter.id } }">{{
                solarDcArray.inverter.inverterCode
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArray.panelModel') }}</span>
          </dt>
          <dd>
            <div v-if="solarDcArray.panelModel">
              <router-link :to="{ name: 'SolarPanelModelView', params: { solarPanelModelId: solarDcArray.panelModel.id } }">{{
                solarDcArray.panelModel.modelCode
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="solarDcArray.id"
          :to="{ name: 'SolarDcArrayEdit', params: { solarDcArrayId: solarDcArray.id } }"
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

<script lang="ts" src="./solar-dc-array-details.component.ts"></script>
