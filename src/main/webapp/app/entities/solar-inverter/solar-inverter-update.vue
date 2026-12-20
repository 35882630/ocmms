<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.solarInverter.home.createOrEditLabel" data-cy="SolarInverterCreateUpdateHeading">
          {{ t$('ocmmsApp.solarInverter.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="solarInverter.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="solarInverter.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-inverterCode">{{ t$('ocmmsApp.solarInverter.inverterCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="inverterCode"
              id="solar-inverter-inverterCode"
              data-cy="inverterCode"
              :class="{ valid: !v$.inverterCode.$invalid, invalid: v$.inverterCode.$invalid }"
              v-model="v$.inverterCode.$model"
              required
            />
            <div v-if="v$.inverterCode.$anyDirty && v$.inverterCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.inverterCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-serialNumber">{{ t$('ocmmsApp.solarInverter.serialNumber') }}</label>
            <input
              type="text"
              class="form-control"
              name="serialNumber"
              id="solar-inverter-serialNumber"
              data-cy="serialNumber"
              :class="{ valid: !v$.serialNumber.$invalid, invalid: v$.serialNumber.$invalid }"
              v-model="v$.serialNumber.$model"
            />
            <div v-if="v$.serialNumber.$anyDirty && v$.serialNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.serialNumber.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-manufacturer">{{ t$('ocmmsApp.solarInverter.manufacturer') }}</label>
            <input
              type="text"
              class="form-control"
              name="manufacturer"
              id="solar-inverter-manufacturer"
              data-cy="manufacturer"
              :class="{ valid: !v$.manufacturer.$invalid, invalid: v$.manufacturer.$invalid }"
              v-model="v$.manufacturer.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-model">{{ t$('ocmmsApp.solarInverter.model') }}</label>
            <input
              type="text"
              class="form-control"
              name="model"
              id="solar-inverter-model"
              data-cy="model"
              :class="{ valid: !v$.model.$invalid, invalid: v$.model.$invalid }"
              v-model="v$.model.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-ratedAcPowerKw">{{ t$('ocmmsApp.solarInverter.ratedAcPowerKw') }}</label>
            <input
              type="number"
              class="form-control"
              name="ratedAcPowerKw"
              id="solar-inverter-ratedAcPowerKw"
              data-cy="ratedAcPowerKw"
              :class="{ valid: !v$.ratedAcPowerKw.$invalid, invalid: v$.ratedAcPowerKw.$invalid }"
              v-model.number="v$.ratedAcPowerKw.$model"
              required
            />
            <div v-if="v$.ratedAcPowerKw.$anyDirty && v$.ratedAcPowerKw.$invalid">
              <small class="form-text text-danger" v-for="error of v$.ratedAcPowerKw.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-maxDcInputPowerKw">{{
              t$('ocmmsApp.solarInverter.maxDcInputPowerKw')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="maxDcInputPowerKw"
              id="solar-inverter-maxDcInputPowerKw"
              data-cy="maxDcInputPowerKw"
              :class="{ valid: !v$.maxDcInputPowerKw.$invalid, invalid: v$.maxDcInputPowerKw.$invalid }"
              v-model.number="v$.maxDcInputPowerKw.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-ratedEfficiencyPct">{{
              t$('ocmmsApp.solarInverter.ratedEfficiencyPct')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="ratedEfficiencyPct"
              id="solar-inverter-ratedEfficiencyPct"
              data-cy="ratedEfficiencyPct"
              :class="{ valid: !v$.ratedEfficiencyPct.$invalid, invalid: v$.ratedEfficiencyPct.$invalid }"
              v-model.number="v$.ratedEfficiencyPct.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-mpptCount">{{ t$('ocmmsApp.solarInverter.mpptCount') }}</label>
            <input
              type="number"
              class="form-control"
              name="mpptCount"
              id="solar-inverter-mpptCount"
              data-cy="mpptCount"
              :class="{ valid: !v$.mpptCount.$invalid, invalid: v$.mpptCount.$invalid }"
              v-model.number="v$.mpptCount.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-commissionedAt">{{ t$('ocmmsApp.solarInverter.commissionedAt') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="solar-inverter-commissionedAt"
                  v-model="v$.commissionedAt.$model"
                  name="commissionedAt"
                  class="form-control"
                  :locale="currentLanguage"
                  button-only
                  today-button
                  reset-button
                  close-button
                >
                </b-form-datepicker>
              </b-input-group-prepend>
              <b-form-input
                id="solar-inverter-commissionedAt"
                data-cy="commissionedAt"
                type="text"
                class="form-control"
                name="commissionedAt"
                :class="{ valid: !v$.commissionedAt.$invalid, invalid: v$.commissionedAt.$invalid }"
                v-model="v$.commissionedAt.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-status">{{ t$('ocmmsApp.solarInverter.status') }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="solar-inverter-status"
              data-cy="status"
              required
            >
              <option
                v-for="solarInverterStatus in solarInverterStatusValues"
                :key="solarInverterStatus"
                :value="solarInverterStatus"
                :label="t$('ocmmsApp.SolarInverterStatus.' + solarInverterStatus)"
              >
                {{ solarInverterStatus }}
              </option>
            </select>
            <div v-if="v$.status.$anyDirty && v$.status.$invalid">
              <small class="form-text text-danger" v-for="error of v$.status.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-lastCommunicationAt">{{
              t$('ocmmsApp.solarInverter.lastCommunicationAt')
            }}</label>
            <div class="d-flex">
              <input
                id="solar-inverter-lastCommunicationAt"
                data-cy="lastCommunicationAt"
                type="datetime-local"
                class="form-control"
                name="lastCommunicationAt"
                :class="{ valid: !v$.lastCommunicationAt.$invalid, invalid: v$.lastCommunicationAt.$invalid }"
                :value="convertDateTimeFromServer(v$.lastCommunicationAt.$model)"
                @change="updateZonedDateTimeField('lastCommunicationAt', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-createdBy">{{ t$('ocmmsApp.solarInverter.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="solar-inverter-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-createdDate">{{ t$('ocmmsApp.solarInverter.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="solar-inverter-createdDate"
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
            <label class="form-control-label" for="solar-inverter-lastModifiedBy">{{ t$('ocmmsApp.solarInverter.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="solar-inverter-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-inverter-lastModifiedDate">{{
              t$('ocmmsApp.solarInverter.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="solar-inverter-lastModifiedDate"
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
            <label class="form-control-label" for="solar-inverter">{{ t$('ocmmsApp.solarInverter.station') }}</label>
            <select
              class="form-select"
              id="solar-inverter-station"
              data-cy="station"
              name="station"
              v-model="solarInverter.station"
              required
            >
              <option v-if="!solarInverter.station" :value="null" selected></option>
              <option
                :value="
                  solarInverter.station && solarPowerStationOption.id === solarInverter.station.id
                    ? solarInverter.station
                    : solarPowerStationOption
                "
                v-for="solarPowerStationOption in solarPowerStations"
                :key="solarPowerStationOption.id"
              >
                {{ solarPowerStationOption.stationCode }}
              </option>
            </select>
          </div>
          <div v-if="v$.station.$anyDirty && v$.station.$invalid">
            <small class="form-text text-danger" v-for="error of v$.station.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./solar-inverter-update.component.ts"></script>
