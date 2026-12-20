<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.waterConsumption.home.createOrEditLabel" data-cy="WaterConsumptionCreateUpdateHeading">
          {{ t$('ocmmsApp.waterConsumption.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="waterConsumption.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="waterConsumption.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="water-consumption-dataRecordTime">{{
              t$('ocmmsApp.waterConsumption.dataRecordTime')
            }}</label>
            <div class="d-flex">
              <input
                id="water-consumption-dataRecordTime"
                data-cy="dataRecordTime"
                type="datetime-local"
                class="form-control"
                name="dataRecordTime"
                :class="{ valid: !v$.dataRecordTime.$invalid, invalid: v$.dataRecordTime.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.dataRecordTime.$model)"
                @change="updateZonedDateTimeField('dataRecordTime', $event)"
              />
            </div>
            <div v-if="v$.dataRecordTime.$anyDirty && v$.dataRecordTime.$invalid">
              <small class="form-text text-danger" v-for="error of v$.dataRecordTime.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="water-consumption-periodStart">{{ t$('ocmmsApp.waterConsumption.periodStart') }}</label>
            <div class="d-flex">
              <input
                id="water-consumption-periodStart"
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
            <label class="form-control-label" for="water-consumption-periodEnd">{{ t$('ocmmsApp.waterConsumption.periodEnd') }}</label>
            <div class="d-flex">
              <input
                id="water-consumption-periodEnd"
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
            <label class="form-control-label" for="water-consumption-previousReading">{{
              t$('ocmmsApp.waterConsumption.previousReading')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="previousReading"
              id="water-consumption-previousReading"
              data-cy="previousReading"
              :class="{ valid: !v$.previousReading.$invalid, invalid: v$.previousReading.$invalid }"
              v-model.number="v$.previousReading.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="water-consumption-currentReading">{{
              t$('ocmmsApp.waterConsumption.currentReading')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="currentReading"
              id="water-consumption-currentReading"
              data-cy="currentReading"
              :class="{ valid: !v$.currentReading.$invalid, invalid: v$.currentReading.$invalid }"
              v-model.number="v$.currentReading.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="water-consumption-consumptionM3">{{
              t$('ocmmsApp.waterConsumption.consumptionM3')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="consumptionM3"
              id="water-consumption-consumptionM3"
              data-cy="consumptionM3"
              :class="{ valid: !v$.consumptionM3.$invalid, invalid: v$.consumptionM3.$invalid }"
              v-model.number="v$.consumptionM3.$model"
              required
            />
            <div v-if="v$.consumptionM3.$anyDirty && v$.consumptionM3.$invalid">
              <small class="form-text text-danger" v-for="error of v$.consumptionM3.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="water-consumption-recordQuality">{{
              t$('ocmmsApp.waterConsumption.recordQuality')
            }}</label>
            <select
              class="form-select"
              name="recordQuality"
              :class="{ valid: !v$.recordQuality.$invalid, invalid: v$.recordQuality.$invalid }"
              v-model="v$.recordQuality.$model"
              id="water-consumption-recordQuality"
              data-cy="recordQuality"
              required
            >
              <option
                v-for="consumptionRecordQuality in consumptionRecordQualityValues"
                :key="consumptionRecordQuality"
                :value="consumptionRecordQuality"
                :label="t$('ocmmsApp.ConsumptionRecordQuality.' + consumptionRecordQuality)"
              >
                {{ consumptionRecordQuality }}
              </option>
            </select>
            <div v-if="v$.recordQuality.$anyDirty && v$.recordQuality.$invalid">
              <small class="form-text text-danger" v-for="error of v$.recordQuality.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="water-consumption-memo">{{ t$('ocmmsApp.waterConsumption.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="water-consumption-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="water-consumption-createdBy">{{ t$('ocmmsApp.waterConsumption.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="water-consumption-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="water-consumption-createdDate">{{ t$('ocmmsApp.waterConsumption.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="water-consumption-createdDate"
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
            <label class="form-control-label" for="water-consumption-lastModifiedBy">{{
              t$('ocmmsApp.waterConsumption.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="water-consumption-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="water-consumption-lastModifiedDate">{{
              t$('ocmmsApp.waterConsumption.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="water-consumption-lastModifiedDate"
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
            <label class="form-control-label" for="water-consumption">{{ t$('ocmmsApp.waterConsumption.meter') }}</label>
            <select class="form-select" id="water-consumption-meter" data-cy="meter" name="meter" v-model="waterConsumption.meter" required>
              <option v-if="!waterConsumption.meter" :value="null" selected></option>
              <option
                :value="
                  waterConsumption.meter && utilityMeterOption.id === waterConsumption.meter.id
                    ? waterConsumption.meter
                    : utilityMeterOption
                "
                v-for="utilityMeterOption in utilityMeters"
                :key="utilityMeterOption.id"
              >
                {{ utilityMeterOption.meterCode }}
              </option>
            </select>
          </div>
          <div v-if="v$.meter.$anyDirty && v$.meter.$invalid">
            <small class="form-text text-danger" v-for="error of v$.meter.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="water-consumption">{{ t$('ocmmsApp.waterConsumption.unit') }}</label>
            <select class="form-select" id="water-consumption-unit" data-cy="unit" name="unit" v-model="waterConsumption.unit" required>
              <option v-if="!waterConsumption.unit" :value="null" selected></option>
              <option
                :value="
                  waterConsumption.unit && unitOfMeasureOption.id === waterConsumption.unit.id ? waterConsumption.unit : unitOfMeasureOption
                "
                v-for="unitOfMeasureOption in unitOfMeasures"
                :key="unitOfMeasureOption.id"
              >
                {{ unitOfMeasureOption.measurement }}
              </option>
            </select>
          </div>
          <div v-if="v$.unit.$anyDirty && v$.unit.$invalid">
            <small class="form-text text-danger" v-for="error of v$.unit.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./water-consumption-update.component.ts"></script>
