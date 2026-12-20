<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.solarGenerationHistory.home.createOrEditLabel" data-cy="SolarGenerationHistoryCreateUpdateHeading">
          {{ t$('ocmmsApp.solarGenerationHistory.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="solarGenerationHistory.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="solarGenerationHistory.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-generation-history-periodType">{{
              t$('ocmmsApp.solarGenerationHistory.periodType')
            }}</label>
            <select
              class="form-select"
              name="periodType"
              :class="{ valid: !v$.periodType.$invalid, invalid: v$.periodType.$invalid }"
              v-model="v$.periodType.$model"
              id="solar-generation-history-periodType"
              data-cy="periodType"
              required
            >
              <option
                v-for="solarGenerationPeriod in solarGenerationPeriodValues"
                :key="solarGenerationPeriod"
                :value="solarGenerationPeriod"
                :label="t$('ocmmsApp.SolarGenerationPeriod.' + solarGenerationPeriod)"
              >
                {{ solarGenerationPeriod }}
              </option>
            </select>
            <div v-if="v$.periodType.$anyDirty && v$.periodType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.periodType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-generation-history-periodStart">{{
              t$('ocmmsApp.solarGenerationHistory.periodStart')
            }}</label>
            <div class="d-flex">
              <input
                id="solar-generation-history-periodStart"
                data-cy="periodStart"
                type="datetime-local"
                class="form-control"
                name="periodStart"
                :class="{ valid: !v$.periodStart.$invalid, invalid: v$.periodStart.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.periodStart.$model)"
                @change="updateZonedDateTimeField('periodStart', $event)"
              />
            </div>
            <div v-if="v$.periodStart.$anyDirty && v$.periodStart.$invalid">
              <small class="form-text text-danger" v-for="error of v$.periodStart.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-generation-history-periodEnd">{{
              t$('ocmmsApp.solarGenerationHistory.periodEnd')
            }}</label>
            <div class="d-flex">
              <input
                id="solar-generation-history-periodEnd"
                data-cy="periodEnd"
                type="datetime-local"
                class="form-control"
                name="periodEnd"
                :class="{ valid: !v$.periodEnd.$invalid, invalid: v$.periodEnd.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.periodEnd.$model)"
                @change="updateZonedDateTimeField('periodEnd', $event)"
              />
            </div>
            <div v-if="v$.periodEnd.$anyDirty && v$.periodEnd.$invalid">
              <small class="form-text text-danger" v-for="error of v$.periodEnd.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-generation-history-energyKwh">{{
              t$('ocmmsApp.solarGenerationHistory.energyKwh')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="energyKwh"
              id="solar-generation-history-energyKwh"
              data-cy="energyKwh"
              :class="{ valid: !v$.energyKwh.$invalid, invalid: v$.energyKwh.$invalid }"
              v-model.number="v$.energyKwh.$model"
              required
            />
            <div v-if="v$.energyKwh.$anyDirty && v$.energyKwh.$invalid">
              <small class="form-text text-danger" v-for="error of v$.energyKwh.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-generation-history-maxPowerKw">{{
              t$('ocmmsApp.solarGenerationHistory.maxPowerKw')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="maxPowerKw"
              id="solar-generation-history-maxPowerKw"
              data-cy="maxPowerKw"
              :class="{ valid: !v$.maxPowerKw.$invalid, invalid: v$.maxPowerKw.$invalid }"
              v-model.number="v$.maxPowerKw.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-generation-history-averagePowerKw">{{
              t$('ocmmsApp.solarGenerationHistory.averagePowerKw')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="averagePowerKw"
              id="solar-generation-history-averagePowerKw"
              data-cy="averagePowerKw"
              :class="{ valid: !v$.averagePowerKw.$invalid, invalid: v$.averagePowerKw.$invalid }"
              v-model.number="v$.averagePowerKw.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-generation-history-installedDcCapacityKwSnapshot">{{
              t$('ocmmsApp.solarGenerationHistory.installedDcCapacityKwSnapshot')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="installedDcCapacityKwSnapshot"
              id="solar-generation-history-installedDcCapacityKwSnapshot"
              data-cy="installedDcCapacityKwSnapshot"
              :class="{ valid: !v$.installedDcCapacityKwSnapshot.$invalid, invalid: v$.installedDcCapacityKwSnapshot.$invalid }"
              v-model.number="v$.installedDcCapacityKwSnapshot.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-generation-history-specificYieldKwhPerKw">{{
              t$('ocmmsApp.solarGenerationHistory.specificYieldKwhPerKw')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="specificYieldKwhPerKw"
              id="solar-generation-history-specificYieldKwhPerKw"
              data-cy="specificYieldKwhPerKw"
              :class="{ valid: !v$.specificYieldKwhPerKw.$invalid, invalid: v$.specificYieldKwhPerKw.$invalid }"
              v-model.number="v$.specificYieldKwhPerKw.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-generation-history-performanceRatioPct">{{
              t$('ocmmsApp.solarGenerationHistory.performanceRatioPct')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="performanceRatioPct"
              id="solar-generation-history-performanceRatioPct"
              data-cy="performanceRatioPct"
              :class="{ valid: !v$.performanceRatioPct.$invalid, invalid: v$.performanceRatioPct.$invalid }"
              v-model.number="v$.performanceRatioPct.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-generation-history-availabilityPct">{{
              t$('ocmmsApp.solarGenerationHistory.availabilityPct')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="availabilityPct"
              id="solar-generation-history-availabilityPct"
              data-cy="availabilityPct"
              :class="{ valid: !v$.availabilityPct.$invalid, invalid: v$.availabilityPct.$invalid }"
              v-model.number="v$.availabilityPct.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-generation-history-faultCount">{{
              t$('ocmmsApp.solarGenerationHistory.faultCount')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="faultCount"
              id="solar-generation-history-faultCount"
              data-cy="faultCount"
              :class="{ valid: !v$.faultCount.$invalid, invalid: v$.faultCount.$invalid }"
              v-model.number="v$.faultCount.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-generation-history-createdBy">{{
              t$('ocmmsApp.solarGenerationHistory.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="solar-generation-history-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-generation-history-createdDate">{{
              t$('ocmmsApp.solarGenerationHistory.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="solar-generation-history-createdDate"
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
            <label class="form-control-label" for="solar-generation-history-lastModifiedBy">{{
              t$('ocmmsApp.solarGenerationHistory.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="solar-generation-history-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-generation-history-lastModifiedDate">{{
              t$('ocmmsApp.solarGenerationHistory.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="solar-generation-history-lastModifiedDate"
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
            <label class="form-control-label" for="solar-generation-history">{{ t$('ocmmsApp.solarGenerationHistory.inverter') }}</label>
            <select
              class="form-select"
              id="solar-generation-history-inverter"
              data-cy="inverter"
              name="inverter"
              v-model="solarGenerationHistory.inverter"
              required
            >
              <option v-if="!solarGenerationHistory.inverter" :value="null" selected></option>
              <option
                :value="
                  solarGenerationHistory.inverter && solarInverterOption.id === solarGenerationHistory.inverter.id
                    ? solarGenerationHistory.inverter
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
          <button type="button" id="cancel-save" data-cy="entityCreateCancelButton" class="btn btn-secondary" @click="previousState()">
            <font-awesome-icon icon="ban"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.cancel') }}</span>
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
<script lang="ts" src="./solar-generation-history-update.component.ts"></script>
