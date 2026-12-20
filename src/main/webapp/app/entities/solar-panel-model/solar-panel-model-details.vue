<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="solarPanelModel">
        <h2 class="jh-entity-heading" data-cy="solarPanelModelDetailsHeading">
          <span>{{ t$('ocmmsApp.solarPanelModel.detail.title') }}</span> {{ solarPanelModel.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.solarPanelModel.modelCode') }}</span>
          </dt>
          <dd>
            <span>{{ solarPanelModel.modelCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPanelModel.manufacturer') }}</span>
          </dt>
          <dd>
            <span>{{ solarPanelModel.manufacturer }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPanelModel.model') }}</span>
          </dt>
          <dd>
            <span>{{ solarPanelModel.model }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPanelModel.ratedPowerW') }}</span>
          </dt>
          <dd>
            <span>{{ solarPanelModel.ratedPowerW }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPanelModel.moduleEfficiencyPct') }}</span>
          </dt>
          <dd>
            <span>{{ solarPanelModel.moduleEfficiencyPct }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPanelModel.openCircuitVoltageV') }}</span>
          </dt>
          <dd>
            <span>{{ solarPanelModel.openCircuitVoltageV }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPanelModel.shortCircuitCurrentA') }}</span>
          </dt>
          <dd>
            <span>{{ solarPanelModel.shortCircuitCurrentA }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPanelModel.maxPowerVoltageV') }}</span>
          </dt>
          <dd>
            <span>{{ solarPanelModel.maxPowerVoltageV }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPanelModel.maxPowerCurrentA') }}</span>
          </dt>
          <dd>
            <span>{{ solarPanelModel.maxPowerCurrentA }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPanelModel.powerTemperatureCoefficientPctPerC') }}</span>
          </dt>
          <dd>
            <span>{{ solarPanelModel.powerTemperatureCoefficientPctPerC }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPanelModel.warrantyYears') }}</span>
          </dt>
          <dd>
            <span>{{ solarPanelModel.warrantyYears }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPanelModel.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ solarPanelModel.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPanelModel.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="solarPanelModel.createdDate">{{ formatDateLong(solarPanelModel.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPanelModel.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ solarPanelModel.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarPanelModel.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="solarPanelModel.lastModifiedDate">{{ formatDateLong(solarPanelModel.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="solarPanelModel.id"
          :to="{ name: 'SolarPanelModelEdit', params: { solarPanelModelId: solarPanelModel.id } }"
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

<script lang="ts" src="./solar-panel-model-details.component.ts"></script>
