<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.solarDcArray.home.createOrEditLabel" data-cy="SolarDcArrayCreateUpdateHeading">
          {{ t$('ocmmsApp.solarDcArray.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="solarDcArray.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="solarDcArray.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-dc-array-arrayCode">{{ t$('ocmmsApp.solarDcArray.arrayCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="arrayCode"
              id="solar-dc-array-arrayCode"
              data-cy="arrayCode"
              :class="{ valid: !v$.arrayCode.$invalid, invalid: v$.arrayCode.$invalid }"
              v-model="v$.arrayCode.$model"
              required
            />
            <div v-if="v$.arrayCode.$anyDirty && v$.arrayCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.arrayCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-dc-array-stringCount">{{ t$('ocmmsApp.solarDcArray.stringCount') }}</label>
            <input
              type="number"
              class="form-control"
              name="stringCount"
              id="solar-dc-array-stringCount"
              data-cy="stringCount"
              :class="{ valid: !v$.stringCount.$invalid, invalid: v$.stringCount.$invalid }"
              v-model.number="v$.stringCount.$model"
              required
            />
            <div v-if="v$.stringCount.$anyDirty && v$.stringCount.$invalid">
              <small class="form-text text-danger" v-for="error of v$.stringCount.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-dc-array-modulesPerString">{{
              t$('ocmmsApp.solarDcArray.modulesPerString')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="modulesPerString"
              id="solar-dc-array-modulesPerString"
              data-cy="modulesPerString"
              :class="{ valid: !v$.modulesPerString.$invalid, invalid: v$.modulesPerString.$invalid }"
              v-model.number="v$.modulesPerString.$model"
              required
            />
            <div v-if="v$.modulesPerString.$anyDirty && v$.modulesPerString.$invalid">
              <small class="form-text text-danger" v-for="error of v$.modulesPerString.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-dc-array-ratedDcCapacityKw">{{
              t$('ocmmsApp.solarDcArray.ratedDcCapacityKw')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="ratedDcCapacityKw"
              id="solar-dc-array-ratedDcCapacityKw"
              data-cy="ratedDcCapacityKw"
              :class="{ valid: !v$.ratedDcCapacityKw.$invalid, invalid: v$.ratedDcCapacityKw.$invalid }"
              v-model.number="v$.ratedDcCapacityKw.$model"
              required
            />
            <div v-if="v$.ratedDcCapacityKw.$anyDirty && v$.ratedDcCapacityKw.$invalid">
              <small class="form-text text-danger" v-for="error of v$.ratedDcCapacityKw.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-dc-array-azimuthDegrees">{{ t$('ocmmsApp.solarDcArray.azimuthDegrees') }}</label>
            <input
              type="number"
              class="form-control"
              name="azimuthDegrees"
              id="solar-dc-array-azimuthDegrees"
              data-cy="azimuthDegrees"
              :class="{ valid: !v$.azimuthDegrees.$invalid, invalid: v$.azimuthDegrees.$invalid }"
              v-model.number="v$.azimuthDegrees.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-dc-array-tiltDegrees">{{ t$('ocmmsApp.solarDcArray.tiltDegrees') }}</label>
            <input
              type="number"
              class="form-control"
              name="tiltDegrees"
              id="solar-dc-array-tiltDegrees"
              data-cy="tiltDegrees"
              :class="{ valid: !v$.tiltDegrees.$invalid, invalid: v$.tiltDegrees.$invalid }"
              v-model.number="v$.tiltDegrees.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-dc-array-validFrom">{{ t$('ocmmsApp.solarDcArray.validFrom') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="solar-dc-array-validFrom"
                  v-model="v$.validFrom.$model"
                  name="validFrom"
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
                id="solar-dc-array-validFrom"
                data-cy="validFrom"
                type="text"
                class="form-control"
                name="validFrom"
                :class="{ valid: !v$.validFrom.$invalid, invalid: v$.validFrom.$invalid }"
                v-model="v$.validFrom.$model"
                required
              />
            </b-input-group>
            <div v-if="v$.validFrom.$anyDirty && v$.validFrom.$invalid">
              <small class="form-text text-danger" v-for="error of v$.validFrom.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-dc-array-validTo">{{ t$('ocmmsApp.solarDcArray.validTo') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="solar-dc-array-validTo"
                  v-model="v$.validTo.$model"
                  name="validTo"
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
                id="solar-dc-array-validTo"
                data-cy="validTo"
                type="text"
                class="form-control"
                name="validTo"
                :class="{ valid: !v$.validTo.$invalid, invalid: v$.validTo.$invalid }"
                v-model="v$.validTo.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="active"
              id="solar-dc-array-active"
              data-cy="active"
              :class="{ valid: !v$.active.$invalid, invalid: v$.active.$invalid }"
              v-model="v$.active.$model"
              required
            />
            <label class="form-check-label" for="solar-dc-array-active">{{ t$('ocmmsApp.solarDcArray.active') }}</label>
            <div v-if="v$.active.$anyDirty && v$.active.$invalid">
              <small class="form-text text-danger" v-for="error of v$.active.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-dc-array-createdBy">{{ t$('ocmmsApp.solarDcArray.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="solar-dc-array-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-dc-array-createdDate">{{ t$('ocmmsApp.solarDcArray.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="solar-dc-array-createdDate"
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
            <label class="form-control-label" for="solar-dc-array-lastModifiedBy">{{ t$('ocmmsApp.solarDcArray.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="solar-dc-array-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-dc-array-lastModifiedDate">{{
              t$('ocmmsApp.solarDcArray.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="solar-dc-array-lastModifiedDate"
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
            <label class="form-control-label" for="solar-dc-array">{{ t$('ocmmsApp.solarDcArray.inverter') }}</label>
            <select
              class="form-select"
              id="solar-dc-array-inverter"
              data-cy="inverter"
              name="inverter"
              v-model="solarDcArray.inverter"
              required
            >
              <option v-if="!solarDcArray.inverter" :value="null" selected></option>
              <option
                :value="
                  solarDcArray.inverter && solarInverterOption.id === solarDcArray.inverter.id ? solarDcArray.inverter : solarInverterOption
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
            <label class="form-control-label" for="solar-dc-array">{{ t$('ocmmsApp.solarDcArray.panelModel') }}</label>
            <select
              class="form-select"
              id="solar-dc-array-panelModel"
              data-cy="panelModel"
              name="panelModel"
              v-model="solarDcArray.panelModel"
              required
            >
              <option v-if="!solarDcArray.panelModel" :value="null" selected></option>
              <option
                :value="
                  solarDcArray.panelModel && solarPanelModelOption.id === solarDcArray.panelModel.id
                    ? solarDcArray.panelModel
                    : solarPanelModelOption
                "
                v-for="solarPanelModelOption in solarPanelModels"
                :key="solarPanelModelOption.id"
              >
                {{ solarPanelModelOption.modelCode }}
              </option>
            </select>
          </div>
          <div v-if="v$.panelModel.$anyDirty && v$.panelModel.$invalid">
            <small class="form-text text-danger" v-for="error of v$.panelModel.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./solar-dc-array-update.component.ts"></script>
