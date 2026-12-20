<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.solarPowerStation.home.createOrEditLabel" data-cy="SolarPowerStationCreateUpdateHeading">
          {{ t$('ocmmsApp.solarPowerStation.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="solarPowerStation.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="solarPowerStation.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-power-station-stationCode">{{
              t$('ocmmsApp.solarPowerStation.stationCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="stationCode"
              id="solar-power-station-stationCode"
              data-cy="stationCode"
              :class="{ valid: !v$.stationCode.$invalid, invalid: v$.stationCode.$invalid }"
              v-model="v$.stationCode.$model"
              required
            />
            <div v-if="v$.stationCode.$anyDirty && v$.stationCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.stationCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-power-station-name">{{ t$('ocmmsApp.solarPowerStation.name') }}</label>
            <input
              type="text"
              class="form-control"
              name="name"
              id="solar-power-station-name"
              data-cy="name"
              :class="{ valid: !v$.name.$invalid, invalid: v$.name.$invalid }"
              v-model="v$.name.$model"
              required
            />
            <div v-if="v$.name.$anyDirty && v$.name.$invalid">
              <small class="form-text text-danger" v-for="error of v$.name.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-power-station-location">{{ t$('ocmmsApp.solarPowerStation.location') }}</label>
            <input
              type="text"
              class="form-control"
              name="location"
              id="solar-power-station-location"
              data-cy="location"
              :class="{ valid: !v$.location.$invalid, invalid: v$.location.$invalid }"
              v-model="v$.location.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-power-station-latitude">{{ t$('ocmmsApp.solarPowerStation.latitude') }}</label>
            <input
              type="number"
              class="form-control"
              name="latitude"
              id="solar-power-station-latitude"
              data-cy="latitude"
              :class="{ valid: !v$.latitude.$invalid, invalid: v$.latitude.$invalid }"
              v-model.number="v$.latitude.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-power-station-longitude">{{ t$('ocmmsApp.solarPowerStation.longitude') }}</label>
            <input
              type="number"
              class="form-control"
              name="longitude"
              id="solar-power-station-longitude"
              data-cy="longitude"
              :class="{ valid: !v$.longitude.$invalid, invalid: v$.longitude.$invalid }"
              v-model.number="v$.longitude.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-power-station-ratedAcCapacityKw">{{
              t$('ocmmsApp.solarPowerStation.ratedAcCapacityKw')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="ratedAcCapacityKw"
              id="solar-power-station-ratedAcCapacityKw"
              data-cy="ratedAcCapacityKw"
              :class="{ valid: !v$.ratedAcCapacityKw.$invalid, invalid: v$.ratedAcCapacityKw.$invalid }"
              v-model.number="v$.ratedAcCapacityKw.$model"
              required
            />
            <div v-if="v$.ratedAcCapacityKw.$anyDirty && v$.ratedAcCapacityKw.$invalid">
              <small class="form-text text-danger" v-for="error of v$.ratedAcCapacityKw.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-power-station-installedDcCapacityKw">{{
              t$('ocmmsApp.solarPowerStation.installedDcCapacityKw')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="installedDcCapacityKw"
              id="solar-power-station-installedDcCapacityKw"
              data-cy="installedDcCapacityKw"
              :class="{ valid: !v$.installedDcCapacityKw.$invalid, invalid: v$.installedDcCapacityKw.$invalid }"
              v-model.number="v$.installedDcCapacityKw.$model"
              required
            />
            <div v-if="v$.installedDcCapacityKw.$anyDirty && v$.installedDcCapacityKw.$invalid">
              <small class="form-text text-danger" v-for="error of v$.installedDcCapacityKw.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-power-station-commissionedAt">{{
              t$('ocmmsApp.solarPowerStation.commissionedAt')
            }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="solar-power-station-commissionedAt"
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
                id="solar-power-station-commissionedAt"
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
            <label class="form-control-label" for="solar-power-station-timezone">{{ t$('ocmmsApp.solarPowerStation.timezone') }}</label>
            <input
              type="text"
              class="form-control"
              name="timezone"
              id="solar-power-station-timezone"
              data-cy="timezone"
              :class="{ valid: !v$.timezone.$invalid, invalid: v$.timezone.$invalid }"
              v-model="v$.timezone.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-power-station-status">{{ t$('ocmmsApp.solarPowerStation.status') }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="solar-power-station-status"
              data-cy="status"
              required
            >
              <option
                v-for="solarStationStatus in solarStationStatusValues"
                :key="solarStationStatus"
                :value="solarStationStatus"
                :label="t$('ocmmsApp.SolarStationStatus.' + solarStationStatus)"
              >
                {{ solarStationStatus }}
              </option>
            </select>
            <div v-if="v$.status.$anyDirty && v$.status.$invalid">
              <small class="form-text text-danger" v-for="error of v$.status.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-power-station-createdBy">{{ t$('ocmmsApp.solarPowerStation.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="solar-power-station-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-power-station-createdDate">{{
              t$('ocmmsApp.solarPowerStation.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="solar-power-station-createdDate"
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
            <label class="form-control-label" for="solar-power-station-lastModifiedBy">{{
              t$('ocmmsApp.solarPowerStation.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="solar-power-station-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-power-station-lastModifiedDate">{{
              t$('ocmmsApp.solarPowerStation.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="solar-power-station-lastModifiedDate"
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
<script lang="ts" src="./solar-power-station-update.component.ts"></script>
