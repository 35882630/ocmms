<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="solarFaultDiagnosis">
        <h2 class="jh-entity-heading" data-cy="solarFaultDiagnosisDetailsHeading">
          <span>{{ t$('ocmmsApp.solarFaultDiagnosis.detail.title') }}</span> {{ solarFaultDiagnosis.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.solarFaultDiagnosis.diagnosisType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.SolarDiagnosisType.' + solarFaultDiagnosis.diagnosisType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarFaultDiagnosis.severity') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.SolarAlarmSeverity.' + solarFaultDiagnosis.severity) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarFaultDiagnosis.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.SolarDiagnosisStatus.' + solarFaultDiagnosis.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarFaultDiagnosis.detectedAt') }}</span>
          </dt>
          <dd>
            <span v-if="solarFaultDiagnosis.detectedAt">{{ formatDateLong(solarFaultDiagnosis.detectedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarFaultDiagnosis.lastDetectedAt') }}</span>
          </dt>
          <dd>
            <span v-if="solarFaultDiagnosis.lastDetectedAt">{{ formatDateLong(solarFaultDiagnosis.lastDetectedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarFaultDiagnosis.resolvedAt') }}</span>
          </dt>
          <dd>
            <span v-if="solarFaultDiagnosis.resolvedAt">{{ formatDateLong(solarFaultDiagnosis.resolvedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarFaultDiagnosis.expectedPowerKw') }}</span>
          </dt>
          <dd>
            <span>{{ solarFaultDiagnosis.expectedPowerKw }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarFaultDiagnosis.measuredPowerKw') }}</span>
          </dt>
          <dd>
            <span>{{ solarFaultDiagnosis.measuredPowerKw }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarFaultDiagnosis.deviationPct') }}</span>
          </dt>
          <dd>
            <span>{{ solarFaultDiagnosis.deviationPct }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarFaultDiagnosis.baselinePerformanceRatioPct') }}</span>
          </dt>
          <dd>
            <span>{{ solarFaultDiagnosis.baselinePerformanceRatioPct }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarFaultDiagnosis.observedPerformanceRatioPct') }}</span>
          </dt>
          <dd>
            <span>{{ solarFaultDiagnosis.observedPerformanceRatioPct }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarFaultDiagnosis.confidencePct') }}</span>
          </dt>
          <dd>
            <span>{{ solarFaultDiagnosis.confidencePct }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarFaultDiagnosis.summary') }}</span>
          </dt>
          <dd>
            <span>{{ solarFaultDiagnosis.summary }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarFaultDiagnosis.recommendation') }}</span>
          </dt>
          <dd>
            <span>{{ solarFaultDiagnosis.recommendation }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarFaultDiagnosis.evidence') }}</span>
          </dt>
          <dd>
            <span>{{ solarFaultDiagnosis.evidence }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarFaultDiagnosis.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ solarFaultDiagnosis.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarFaultDiagnosis.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="solarFaultDiagnosis.createdDate">{{ formatDateLong(solarFaultDiagnosis.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarFaultDiagnosis.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ solarFaultDiagnosis.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarFaultDiagnosis.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="solarFaultDiagnosis.lastModifiedDate">{{ formatDateLong(solarFaultDiagnosis.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarFaultDiagnosis.inverter') }}</span>
          </dt>
          <dd>
            <div v-if="solarFaultDiagnosis.inverter">
              <router-link :to="{ name: 'SolarInverterView', params: { solarInverterId: solarFaultDiagnosis.inverter.id } }">{{
                solarFaultDiagnosis.inverter.inverterCode
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarFaultDiagnosis.dcArray') }}</span>
          </dt>
          <dd>
            <div v-if="solarFaultDiagnosis.dcArray">
              <router-link :to="{ name: 'SolarDcArrayView', params: { solarDcArrayId: solarFaultDiagnosis.dcArray.id } }">{{
                solarFaultDiagnosis.dcArray.arrayCode
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="solarFaultDiagnosis.id"
          :to="{ name: 'SolarFaultDiagnosisEdit', params: { solarFaultDiagnosisId: solarFaultDiagnosis.id } }"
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

<script lang="ts" src="./solar-fault-diagnosis-details.component.ts"></script>
