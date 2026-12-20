<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.solarFaultDiagnosis.home.createOrEditLabel" data-cy="SolarFaultDiagnosisCreateUpdateHeading">
          {{ t$('ocmmsApp.solarFaultDiagnosis.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="solarFaultDiagnosis.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="solarFaultDiagnosis.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-fault-diagnosis-diagnosisType">{{
              t$('ocmmsApp.solarFaultDiagnosis.diagnosisType')
            }}</label>
            <select
              class="form-select"
              name="diagnosisType"
              :class="{ valid: !v$.diagnosisType.$invalid, invalid: v$.diagnosisType.$invalid }"
              v-model="v$.diagnosisType.$model"
              id="solar-fault-diagnosis-diagnosisType"
              data-cy="diagnosisType"
              required
            >
              <option
                v-for="solarDiagnosisType in solarDiagnosisTypeValues"
                :key="solarDiagnosisType"
                :value="solarDiagnosisType"
                :label="t$('ocmmsApp.SolarDiagnosisType.' + solarDiagnosisType)"
              >
                {{ solarDiagnosisType }}
              </option>
            </select>
            <div v-if="v$.diagnosisType.$anyDirty && v$.diagnosisType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.diagnosisType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-fault-diagnosis-severity">{{ t$('ocmmsApp.solarFaultDiagnosis.severity') }}</label>
            <select
              class="form-select"
              name="severity"
              :class="{ valid: !v$.severity.$invalid, invalid: v$.severity.$invalid }"
              v-model="v$.severity.$model"
              id="solar-fault-diagnosis-severity"
              data-cy="severity"
              required
            >
              <option
                v-for="solarAlarmSeverity in solarAlarmSeverityValues"
                :key="solarAlarmSeverity"
                :value="solarAlarmSeverity"
                :label="t$('ocmmsApp.SolarAlarmSeverity.' + solarAlarmSeverity)"
              >
                {{ solarAlarmSeverity }}
              </option>
            </select>
            <div v-if="v$.severity.$anyDirty && v$.severity.$invalid">
              <small class="form-text text-danger" v-for="error of v$.severity.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-fault-diagnosis-status">{{ t$('ocmmsApp.solarFaultDiagnosis.status') }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="solar-fault-diagnosis-status"
              data-cy="status"
              required
            >
              <option
                v-for="solarDiagnosisStatus in solarDiagnosisStatusValues"
                :key="solarDiagnosisStatus"
                :value="solarDiagnosisStatus"
                :label="t$('ocmmsApp.SolarDiagnosisStatus.' + solarDiagnosisStatus)"
              >
                {{ solarDiagnosisStatus }}
              </option>
            </select>
            <div v-if="v$.status.$anyDirty && v$.status.$invalid">
              <small class="form-text text-danger" v-for="error of v$.status.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-fault-diagnosis-detectedAt">{{
              t$('ocmmsApp.solarFaultDiagnosis.detectedAt')
            }}</label>
            <div class="d-flex">
              <input
                id="solar-fault-diagnosis-detectedAt"
                data-cy="detectedAt"
                type="datetime-local"
                class="form-control"
                name="detectedAt"
                :class="{ valid: !v$.detectedAt.$invalid, invalid: v$.detectedAt.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.detectedAt.$model)"
                @change="updateZonedDateTimeField('detectedAt', $event)"
              />
            </div>
            <div v-if="v$.detectedAt.$anyDirty && v$.detectedAt.$invalid">
              <small class="form-text text-danger" v-for="error of v$.detectedAt.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-fault-diagnosis-lastDetectedAt">{{
              t$('ocmmsApp.solarFaultDiagnosis.lastDetectedAt')
            }}</label>
            <div class="d-flex">
              <input
                id="solar-fault-diagnosis-lastDetectedAt"
                data-cy="lastDetectedAt"
                type="datetime-local"
                class="form-control"
                name="lastDetectedAt"
                :class="{ valid: !v$.lastDetectedAt.$invalid, invalid: v$.lastDetectedAt.$invalid }"
                :value="convertDateTimeFromServer(v$.lastDetectedAt.$model)"
                @change="updateZonedDateTimeField('lastDetectedAt', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-fault-diagnosis-resolvedAt">{{
              t$('ocmmsApp.solarFaultDiagnosis.resolvedAt')
            }}</label>
            <div class="d-flex">
              <input
                id="solar-fault-diagnosis-resolvedAt"
                data-cy="resolvedAt"
                type="datetime-local"
                class="form-control"
                name="resolvedAt"
                :class="{ valid: !v$.resolvedAt.$invalid, invalid: v$.resolvedAt.$invalid }"
                :value="convertDateTimeFromServer(v$.resolvedAt.$model)"
                @change="updateZonedDateTimeField('resolvedAt', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-fault-diagnosis-expectedPowerKw">{{
              t$('ocmmsApp.solarFaultDiagnosis.expectedPowerKw')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="expectedPowerKw"
              id="solar-fault-diagnosis-expectedPowerKw"
              data-cy="expectedPowerKw"
              :class="{ valid: !v$.expectedPowerKw.$invalid, invalid: v$.expectedPowerKw.$invalid }"
              v-model.number="v$.expectedPowerKw.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-fault-diagnosis-measuredPowerKw">{{
              t$('ocmmsApp.solarFaultDiagnosis.measuredPowerKw')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="measuredPowerKw"
              id="solar-fault-diagnosis-measuredPowerKw"
              data-cy="measuredPowerKw"
              :class="{ valid: !v$.measuredPowerKw.$invalid, invalid: v$.measuredPowerKw.$invalid }"
              v-model.number="v$.measuredPowerKw.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-fault-diagnosis-deviationPct">{{
              t$('ocmmsApp.solarFaultDiagnosis.deviationPct')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="deviationPct"
              id="solar-fault-diagnosis-deviationPct"
              data-cy="deviationPct"
              :class="{ valid: !v$.deviationPct.$invalid, invalid: v$.deviationPct.$invalid }"
              v-model.number="v$.deviationPct.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-fault-diagnosis-baselinePerformanceRatioPct">{{
              t$('ocmmsApp.solarFaultDiagnosis.baselinePerformanceRatioPct')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="baselinePerformanceRatioPct"
              id="solar-fault-diagnosis-baselinePerformanceRatioPct"
              data-cy="baselinePerformanceRatioPct"
              :class="{ valid: !v$.baselinePerformanceRatioPct.$invalid, invalid: v$.baselinePerformanceRatioPct.$invalid }"
              v-model.number="v$.baselinePerformanceRatioPct.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-fault-diagnosis-observedPerformanceRatioPct">{{
              t$('ocmmsApp.solarFaultDiagnosis.observedPerformanceRatioPct')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="observedPerformanceRatioPct"
              id="solar-fault-diagnosis-observedPerformanceRatioPct"
              data-cy="observedPerformanceRatioPct"
              :class="{ valid: !v$.observedPerformanceRatioPct.$invalid, invalid: v$.observedPerformanceRatioPct.$invalid }"
              v-model.number="v$.observedPerformanceRatioPct.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-fault-diagnosis-confidencePct">{{
              t$('ocmmsApp.solarFaultDiagnosis.confidencePct')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="confidencePct"
              id="solar-fault-diagnosis-confidencePct"
              data-cy="confidencePct"
              :class="{ valid: !v$.confidencePct.$invalid, invalid: v$.confidencePct.$invalid }"
              v-model.number="v$.confidencePct.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-fault-diagnosis-summary">{{ t$('ocmmsApp.solarFaultDiagnosis.summary') }}</label>
            <input
              type="text"
              class="form-control"
              name="summary"
              id="solar-fault-diagnosis-summary"
              data-cy="summary"
              :class="{ valid: !v$.summary.$invalid, invalid: v$.summary.$invalid }"
              v-model="v$.summary.$model"
              required
            />
            <div v-if="v$.summary.$anyDirty && v$.summary.$invalid">
              <small class="form-text text-danger" v-for="error of v$.summary.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-fault-diagnosis-recommendation">{{
              t$('ocmmsApp.solarFaultDiagnosis.recommendation')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="recommendation"
              id="solar-fault-diagnosis-recommendation"
              data-cy="recommendation"
              :class="{ valid: !v$.recommendation.$invalid, invalid: v$.recommendation.$invalid }"
              v-model="v$.recommendation.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-fault-diagnosis-evidence">{{ t$('ocmmsApp.solarFaultDiagnosis.evidence') }}</label>
            <textarea
              class="form-control"
              name="evidence"
              id="solar-fault-diagnosis-evidence"
              data-cy="evidence"
              :class="{ valid: !v$.evidence.$invalid, invalid: v$.evidence.$invalid }"
              v-model="v$.evidence.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-fault-diagnosis-createdBy">{{
              t$('ocmmsApp.solarFaultDiagnosis.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="solar-fault-diagnosis-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-fault-diagnosis-createdDate">{{
              t$('ocmmsApp.solarFaultDiagnosis.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="solar-fault-diagnosis-createdDate"
                data-cy="createdDate"
                type="datetime-local"
                class="form-control"
                name="createdDate"
                :class="{ valid: !v$.createdDate.$invalid, invalid: v$.createdDate.$invalid }"
                :value="convertDateTimeFromServer(v$.createdDate.$model)"
                @change="updateInstantField('createdDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-fault-diagnosis-lastModifiedBy">{{
              t$('ocmmsApp.solarFaultDiagnosis.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="solar-fault-diagnosis-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-fault-diagnosis-lastModifiedDate">{{
              t$('ocmmsApp.solarFaultDiagnosis.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="solar-fault-diagnosis-lastModifiedDate"
                data-cy="lastModifiedDate"
                type="datetime-local"
                class="form-control"
                name="lastModifiedDate"
                :class="{ valid: !v$.lastModifiedDate.$invalid, invalid: v$.lastModifiedDate.$invalid }"
                :value="convertDateTimeFromServer(v$.lastModifiedDate.$model)"
                @change="updateInstantField('lastModifiedDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-fault-diagnosis">{{ t$('ocmmsApp.solarFaultDiagnosis.inverter') }}</label>
            <select
              class="form-select"
              id="solar-fault-diagnosis-inverter"
              data-cy="inverter"
              name="inverter"
              v-model="solarFaultDiagnosis.inverter"
              required
            >
              <option v-if="!solarFaultDiagnosis.inverter" :value="null" selected></option>
              <option
                :value="
                  solarFaultDiagnosis.inverter && solarInverterOption.id === solarFaultDiagnosis.inverter.id
                    ? solarFaultDiagnosis.inverter
                    : solarInverterOption
                "
                v-for="solarInverterOption in solarInverters"
                :key="solarInverterOption.id"
              >
                {{ solarInverterOption.inverterCode }}
              </option>
            </select>
          </div>
          <div v-if="v$.inverter.$anyDirty && v$.inverter.$invalid">
            <small class="form-text text-danger" v-for="error of v$.inverter.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-fault-diagnosis">{{ t$('ocmmsApp.solarFaultDiagnosis.dcArray') }}</label>
            <select
              class="form-select"
              id="solar-fault-diagnosis-dcArray"
              data-cy="dcArray"
              name="dcArray"
              v-model="solarFaultDiagnosis.dcArray"
            >
              <option :value="null"></option>
              <option
                :value="
                  solarFaultDiagnosis.dcArray && solarDcArrayOption.id === solarFaultDiagnosis.dcArray.id
                    ? solarFaultDiagnosis.dcArray
                    : solarDcArrayOption
                "
                v-for="solarDcArrayOption in solarDcArrays"
                :key="solarDcArrayOption.id"
              >
                {{ solarDcArrayOption.arrayCode }}
              </option>
            </select>
          </div>
        </div>
        <div>
          <button type="button" id="cancel-save" data-cy="entityCreateCancelButton" class="btn btn-info" @click="previousState()">
            <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
          </button>
          <button
            type="submit"
            id="save-entity"
            data-cy="entityCreateSaveButton"
            :disabled="v$.$invalid || isSaving"
            class="btn btn-primary"
          >
            <font-awesome-icon icon="save"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.save') }}</span>
          </button>
        </div>
      </form>
    </div>
  </div>
</template>
<script lang="ts" src="./solar-fault-diagnosis-update.component.ts"></script>
