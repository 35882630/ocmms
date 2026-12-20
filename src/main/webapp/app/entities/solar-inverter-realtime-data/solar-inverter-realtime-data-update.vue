<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.solarInverterRealtimeData.home.createOrEditLabel" data-cy="SolarInverterRealtimeDataCreateUpdateHeading">
          {{ t$('ocmmsApp.solarInverterRealtimeData.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="solarInverterRealtimeData.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="solarInverterRealtimeData.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-realtime-data-sampledAt">{{
              t$('ocmmsApp.solarInverterRealtimeData.sampledAt')
            }}</label>
            <div class="d-flex">
              <input
                id="solar-inverter-realtime-data-sampledAt"
                data-cy="sampledAt"
                type="datetime-local"
                class="form-control"
                name="sampledAt"
                :class="{ valid: !v$.sampledAt.$invalid, invalid: v$.sampledAt.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.sampledAt.$model)"
                @change="updateZonedDateTimeField('sampledAt', $event)"
              />
            </div>
            <div v-if="v$.sampledAt.$anyDirty && v$.sampledAt.$invalid">
              <small class="form-text text-danger" v-for="error of v$.sampledAt.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-realtime-data-receivedAt">{{
              t$('ocmmsApp.solarInverterRealtimeData.receivedAt')
            }}</label>
            <div class="d-flex">
              <input
                id="solar-inverter-realtime-data-receivedAt"
                data-cy="receivedAt"
                type="datetime-local"
                class="form-control"
                name="receivedAt"
                :class="{ valid: !v$.receivedAt.$invalid, invalid: v$.receivedAt.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.receivedAt.$model)"
                @change="updateZonedDateTimeField('receivedAt', $event)"
              />
            </div>
            <div v-if="v$.receivedAt.$anyDirty && v$.receivedAt.$invalid">
              <small class="form-text text-danger" v-for="error of v$.receivedAt.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-realtime-data-dcPowerKw">{{
              t$('ocmmsApp.solarInverterRealtimeData.dcPowerKw')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="dcPowerKw"
              id="solar-inverter-realtime-data-dcPowerKw"
              data-cy="dcPowerKw"
              :class="{ valid: !v$.dcPowerKw.$invalid, invalid: v$.dcPowerKw.$invalid }"
              v-model.number="v$.dcPowerKw.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-realtime-data-acPowerKw">{{
              t$('ocmmsApp.solarInverterRealtimeData.acPowerKw')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="acPowerKw"
              id="solar-inverter-realtime-data-acPowerKw"
              data-cy="acPowerKw"
              :class="{ valid: !v$.acPowerKw.$invalid, invalid: v$.acPowerKw.$invalid }"
              v-model.number="v$.acPowerKw.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-realtime-data-dailyEnergyKwh">{{
              t$('ocmmsApp.solarInverterRealtimeData.dailyEnergyKwh')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="dailyEnergyKwh"
              id="solar-inverter-realtime-data-dailyEnergyKwh"
              data-cy="dailyEnergyKwh"
              :class="{ valid: !v$.dailyEnergyKwh.$invalid, invalid: v$.dailyEnergyKwh.$invalid }"
              v-model.number="v$.dailyEnergyKwh.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-realtime-data-totalEnergyKwh">{{
              t$('ocmmsApp.solarInverterRealtimeData.totalEnergyKwh')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="totalEnergyKwh"
              id="solar-inverter-realtime-data-totalEnergyKwh"
              data-cy="totalEnergyKwh"
              :class="{ valid: !v$.totalEnergyKwh.$invalid, invalid: v$.totalEnergyKwh.$invalid }"
              v-model.number="v$.totalEnergyKwh.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-realtime-data-irradianceWm2">{{
              t$('ocmmsApp.solarInverterRealtimeData.irradianceWm2')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="irradianceWm2"
              id="solar-inverter-realtime-data-irradianceWm2"
              data-cy="irradianceWm2"
              :class="{ valid: !v$.irradianceWm2.$invalid, invalid: v$.irradianceWm2.$invalid }"
              v-model.number="v$.irradianceWm2.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-realtime-data-moduleTemperatureC">{{
              t$('ocmmsApp.solarInverterRealtimeData.moduleTemperatureC')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="moduleTemperatureC"
              id="solar-inverter-realtime-data-moduleTemperatureC"
              data-cy="moduleTemperatureC"
              :class="{ valid: !v$.moduleTemperatureC.$invalid, invalid: v$.moduleTemperatureC.$invalid }"
              v-model.number="v$.moduleTemperatureC.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-realtime-data-ambientTemperatureC">{{
              t$('ocmmsApp.solarInverterRealtimeData.ambientTemperatureC')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="ambientTemperatureC"
              id="solar-inverter-realtime-data-ambientTemperatureC"
              data-cy="ambientTemperatureC"
              :class="{ valid: !v$.ambientTemperatureC.$invalid, invalid: v$.ambientTemperatureC.$invalid }"
              v-model.number="v$.ambientTemperatureC.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-realtime-data-gridVoltageV">{{
              t$('ocmmsApp.solarInverterRealtimeData.gridVoltageV')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="gridVoltageV"
              id="solar-inverter-realtime-data-gridVoltageV"
              data-cy="gridVoltageV"
              :class="{ valid: !v$.gridVoltageV.$invalid, invalid: v$.gridVoltageV.$invalid }"
              v-model.number="v$.gridVoltageV.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-realtime-data-gridFrequencyHz">{{
              t$('ocmmsApp.solarInverterRealtimeData.gridFrequencyHz')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="gridFrequencyHz"
              id="solar-inverter-realtime-data-gridFrequencyHz"
              data-cy="gridFrequencyHz"
              :class="{ valid: !v$.gridFrequencyHz.$invalid, invalid: v$.gridFrequencyHz.$invalid }"
              v-model.number="v$.gridFrequencyHz.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-realtime-data-powerFactor">{{
              t$('ocmmsApp.solarInverterRealtimeData.powerFactor')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="powerFactor"
              id="solar-inverter-realtime-data-powerFactor"
              data-cy="powerFactor"
              :class="{ valid: !v$.powerFactor.$invalid, invalid: v$.powerFactor.$invalid }"
              v-model.number="v$.powerFactor.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-realtime-data-conversionEfficiencyPct">{{
              t$('ocmmsApp.solarInverterRealtimeData.conversionEfficiencyPct')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="conversionEfficiencyPct"
              id="solar-inverter-realtime-data-conversionEfficiencyPct"
              data-cy="conversionEfficiencyPct"
              :class="{ valid: !v$.conversionEfficiencyPct.$invalid, invalid: v$.conversionEfficiencyPct.$invalid }"
              v-model.number="v$.conversionEfficiencyPct.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-realtime-data-performanceRatioPct">{{
              t$('ocmmsApp.solarInverterRealtimeData.performanceRatioPct')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="performanceRatioPct"
              id="solar-inverter-realtime-data-performanceRatioPct"
              data-cy="performanceRatioPct"
              :class="{ valid: !v$.performanceRatioPct.$invalid, invalid: v$.performanceRatioPct.$invalid }"
              v-model.number="v$.performanceRatioPct.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-realtime-data-installedDcCapacityKwSnapshot">{{
              t$('ocmmsApp.solarInverterRealtimeData.installedDcCapacityKwSnapshot')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="installedDcCapacityKwSnapshot"
              id="solar-inverter-realtime-data-installedDcCapacityKwSnapshot"
              data-cy="installedDcCapacityKwSnapshot"
              :class="{ valid: !v$.installedDcCapacityKwSnapshot.$invalid, invalid: v$.installedDcCapacityKwSnapshot.$invalid }"
              v-model.number="v$.installedDcCapacityKwSnapshot.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-realtime-data-operationState">{{
              t$('ocmmsApp.solarInverterRealtimeData.operationState')
            }}</label>
            <select
              class="form-select"
              name="operationState"
              :class="{ valid: !v$.operationState.$invalid, invalid: v$.operationState.$invalid }"
              v-model="v$.operationState.$model"
              id="solar-inverter-realtime-data-operationState"
              data-cy="operationState"
              required
            >
              <option
                v-for="solarOperationState in solarOperationStateValues"
                :key="solarOperationState"
                :value="solarOperationState"
                :label="t$('ocmmsApp.SolarOperationState.' + solarOperationState)"
              >
                {{ solarOperationState }}
              </option>
            </select>
            <div v-if="v$.operationState.$anyDirty && v$.operationState.$invalid">
              <small class="form-text text-danger" v-for="error of v$.operationState.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-realtime-data-communicationStatus">{{
              t$('ocmmsApp.solarInverterRealtimeData.communicationStatus')
            }}</label>
            <select
              class="form-select"
              name="communicationStatus"
              :class="{ valid: !v$.communicationStatus.$invalid, invalid: v$.communicationStatus.$invalid }"
              v-model="v$.communicationStatus.$model"
              id="solar-inverter-realtime-data-communicationStatus"
              data-cy="communicationStatus"
              required
            >
              <option
                v-for="solarCommunicationStatus in solarCommunicationStatusValues"
                :key="solarCommunicationStatus"
                :value="solarCommunicationStatus"
                :label="t$('ocmmsApp.SolarCommunicationStatus.' + solarCommunicationStatus)"
              >
                {{ solarCommunicationStatus }}
              </option>
            </select>
            <div v-if="v$.communicationStatus.$anyDirty && v$.communicationStatus.$invalid">
              <small class="form-text text-danger" v-for="error of v$.communicationStatus.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-realtime-data-faultCode">{{
              t$('ocmmsApp.solarInverterRealtimeData.faultCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="faultCode"
              id="solar-inverter-realtime-data-faultCode"
              data-cy="faultCode"
              :class="{ valid: !v$.faultCode.$invalid, invalid: v$.faultCode.$invalid }"
              v-model="v$.faultCode.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-realtime-data-dataQuality">{{
              t$('ocmmsApp.solarInverterRealtimeData.dataQuality')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="dataQuality"
              id="solar-inverter-realtime-data-dataQuality"
              data-cy="dataQuality"
              :class="{ valid: !v$.dataQuality.$invalid, invalid: v$.dataQuality.$invalid }"
              v-model="v$.dataQuality.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-realtime-data-createdBy">{{
              t$('ocmmsApp.solarInverterRealtimeData.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="solar-inverter-realtime-data-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-realtime-data-createdDate">{{
              t$('ocmmsApp.solarInverterRealtimeData.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="solar-inverter-realtime-data-createdDate"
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
            <label class="form-control-label" for="solar-inverter-realtime-data-lastModifiedBy">{{
              t$('ocmmsApp.solarInverterRealtimeData.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="solar-inverter-realtime-data-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-realtime-data-lastModifiedDate">{{
              t$('ocmmsApp.solarInverterRealtimeData.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="solar-inverter-realtime-data-lastModifiedDate"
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
            <label class="form-control-label" for="solar-inverter-realtime-data">{{
              t$('ocmmsApp.solarInverterRealtimeData.inverter')
            }}</label>
            <select
              class="form-select"
              id="solar-inverter-realtime-data-inverter"
              data-cy="inverter"
              name="inverter"
              v-model="solarInverterRealtimeData.inverter"
              required
            >
              <option v-if="!solarInverterRealtimeData.inverter" :value="null" selected></option>
              <option
                :value="
                  solarInverterRealtimeData.inverter && solarInverterOption.id === solarInverterRealtimeData.inverter.id
                    ? solarInverterRealtimeData.inverter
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
<script lang="ts" src="./solar-inverter-realtime-data-update.component.ts"></script>
