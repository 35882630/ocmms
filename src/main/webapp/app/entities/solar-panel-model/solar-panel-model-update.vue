<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.solarPanelModel.home.createOrEditLabel" data-cy="SolarPanelModelCreateUpdateHeading">
          {{ t$('ocmmsApp.solarPanelModel.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="solarPanelModel.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="solarPanelModel.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-panel-model-modelCode">{{ t$('ocmmsApp.solarPanelModel.modelCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="modelCode"
              id="solar-panel-model-modelCode"
              data-cy="modelCode"
              :class="{ valid: !v$.modelCode.$invalid, invalid: v$.modelCode.$invalid }"
              v-model="v$.modelCode.$model"
              required
            />
            <div v-if="v$.modelCode.$anyDirty && v$.modelCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.modelCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-panel-model-manufacturer">{{ t$('ocmmsApp.solarPanelModel.manufacturer') }}</label>
            <input
              type="text"
              class="form-control"
              name="manufacturer"
              id="solar-panel-model-manufacturer"
              data-cy="manufacturer"
              :class="{ valid: !v$.manufacturer.$invalid, invalid: v$.manufacturer.$invalid }"
              v-model="v$.manufacturer.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-panel-model-model">{{ t$('ocmmsApp.solarPanelModel.model') }}</label>
            <input
              type="text"
              class="form-control"
              name="model"
              id="solar-panel-model-model"
              data-cy="model"
              :class="{ valid: !v$.model.$invalid, invalid: v$.model.$invalid }"
              v-model="v$.model.$model"
              required
            />
            <div v-if="v$.model.$anyDirty && v$.model.$invalid">
              <small class="form-text text-danger" v-for="error of v$.model.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-panel-model-ratedPowerW">{{ t$('ocmmsApp.solarPanelModel.ratedPowerW') }}</label>
            <input
              type="number"
              class="form-control"
              name="ratedPowerW"
              id="solar-panel-model-ratedPowerW"
              data-cy="ratedPowerW"
              :class="{ valid: !v$.ratedPowerW.$invalid, invalid: v$.ratedPowerW.$invalid }"
              v-model.number="v$.ratedPowerW.$model"
              required
            />
            <div v-if="v$.ratedPowerW.$anyDirty && v$.ratedPowerW.$invalid">
              <small class="form-text text-danger" v-for="error of v$.ratedPowerW.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-panel-model-moduleEfficiencyPct">{{
              t$('ocmmsApp.solarPanelModel.moduleEfficiencyPct')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="moduleEfficiencyPct"
              id="solar-panel-model-moduleEfficiencyPct"
              data-cy="moduleEfficiencyPct"
              :class="{ valid: !v$.moduleEfficiencyPct.$invalid, invalid: v$.moduleEfficiencyPct.$invalid }"
              v-model.number="v$.moduleEfficiencyPct.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-panel-model-openCircuitVoltageV">{{
              t$('ocmmsApp.solarPanelModel.openCircuitVoltageV')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="openCircuitVoltageV"
              id="solar-panel-model-openCircuitVoltageV"
              data-cy="openCircuitVoltageV"
              :class="{ valid: !v$.openCircuitVoltageV.$invalid, invalid: v$.openCircuitVoltageV.$invalid }"
              v-model.number="v$.openCircuitVoltageV.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-panel-model-shortCircuitCurrentA">{{
              t$('ocmmsApp.solarPanelModel.shortCircuitCurrentA')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="shortCircuitCurrentA"
              id="solar-panel-model-shortCircuitCurrentA"
              data-cy="shortCircuitCurrentA"
              :class="{ valid: !v$.shortCircuitCurrentA.$invalid, invalid: v$.shortCircuitCurrentA.$invalid }"
              v-model.number="v$.shortCircuitCurrentA.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-panel-model-maxPowerVoltageV">{{
              t$('ocmmsApp.solarPanelModel.maxPowerVoltageV')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="maxPowerVoltageV"
              id="solar-panel-model-maxPowerVoltageV"
              data-cy="maxPowerVoltageV"
              :class="{ valid: !v$.maxPowerVoltageV.$invalid, invalid: v$.maxPowerVoltageV.$invalid }"
              v-model.number="v$.maxPowerVoltageV.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-panel-model-maxPowerCurrentA">{{
              t$('ocmmsApp.solarPanelModel.maxPowerCurrentA')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="maxPowerCurrentA"
              id="solar-panel-model-maxPowerCurrentA"
              data-cy="maxPowerCurrentA"
              :class="{ valid: !v$.maxPowerCurrentA.$invalid, invalid: v$.maxPowerCurrentA.$invalid }"
              v-model.number="v$.maxPowerCurrentA.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-panel-model-powerTemperatureCoefficientPctPerC">{{
              t$('ocmmsApp.solarPanelModel.powerTemperatureCoefficientPctPerC')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="powerTemperatureCoefficientPctPerC"
              id="solar-panel-model-powerTemperatureCoefficientPctPerC"
              data-cy="powerTemperatureCoefficientPctPerC"
              :class="{ valid: !v$.powerTemperatureCoefficientPctPerC.$invalid, invalid: v$.powerTemperatureCoefficientPctPerC.$invalid }"
              v-model.number="v$.powerTemperatureCoefficientPctPerC.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-panel-model-warrantyYears">{{
              t$('ocmmsApp.solarPanelModel.warrantyYears')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="warrantyYears"
              id="solar-panel-model-warrantyYears"
              data-cy="warrantyYears"
              :class="{ valid: !v$.warrantyYears.$invalid, invalid: v$.warrantyYears.$invalid }"
              v-model.number="v$.warrantyYears.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-panel-model-createdBy">{{ t$('ocmmsApp.solarPanelModel.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="solar-panel-model-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-panel-model-createdDate">{{ t$('ocmmsApp.solarPanelModel.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="solar-panel-model-createdDate"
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
            <label class="form-control-label" for="solar-panel-model-lastModifiedBy">{{
              t$('ocmmsApp.solarPanelModel.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="solar-panel-model-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-panel-model-lastModifiedDate">{{
              t$('ocmmsApp.solarPanelModel.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="solar-panel-model-lastModifiedDate"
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
<script lang="ts" src="./solar-panel-model-update.component.ts"></script>
