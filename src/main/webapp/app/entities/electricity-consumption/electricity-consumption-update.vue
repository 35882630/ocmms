<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.electricityConsumption.home.createOrEditLabel" data-cy="ElectricityConsumptionCreateUpdateHeading">
          {{ t$('ocmmsApp.electricityConsumption.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="electricityConsumption.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="electricityConsumption.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electricity-consumption-dataRecordTime">{{
              t$('ocmmsApp.electricityConsumption.dataRecordTime')
            }}</label>
            <div class="d-flex">
              <input
                id="electricity-consumption-dataRecordTime"
                data-cy="dataRecordTime"
                type="datetime-local"
                class="form-control"
                name="dataRecordTime"
                :class="{ valid: !v$.dataRecordTime.$invalid, invalid: v$.dataRecordTime.$invalid }"
                :value="convertDateTimeFromServer(v$.dataRecordTime.$model)"
                @change="updateZonedDateTimeField('dataRecordTime', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electricity-consumption-resultValue">{{
              t$('ocmmsApp.electricityConsumption.resultValue')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="resultValue"
              id="electricity-consumption-resultValue"
              data-cy="resultValue"
              :class="{ valid: !v$.resultValue.$invalid, invalid: v$.resultValue.$invalid }"
              v-model.number="v$.resultValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electricity-consumption-memo">{{ t$('ocmmsApp.electricityConsumption.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="electricity-consumption-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electricity-consumption-electricityType">{{
              t$('ocmmsApp.electricityConsumption.electricityType')
            }}</label>
            <select
              class="form-select"
              name="electricityType"
              :class="{ valid: !v$.electricityType.$invalid, invalid: v$.electricityType.$invalid }"
              v-model="v$.electricityType.$model"
              id="electricity-consumption-electricityType"
              data-cy="electricityType"
            >
              <option
                v-for="electricityType in electricityTypeValues"
                :key="electricityType"
                :value="electricityType"
                :label="t$('ocmmsApp.ElectricityType.' + electricityType)"
              >
                {{ electricityType }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electricity-consumption-periodStart">{{
              t$('ocmmsApp.electricityConsumption.periodStart')
            }}</label>
            <div class="d-flex">
              <input
                id="electricity-consumption-periodStart"
                data-cy="periodStart"
                type="datetime-local"
                class="form-control"
                name="periodStart"
                :class="{ valid: !v$.periodStart.$invalid, invalid: v$.periodStart.$invalid }"
                :value="convertDateTimeFromServer(v$.periodStart.$model)"
                @change="updateZonedDateTimeField('periodStart', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electricity-consumption-periodEnd">{{
              t$('ocmmsApp.electricityConsumption.periodEnd')
            }}</label>
            <div class="d-flex">
              <input
                id="electricity-consumption-periodEnd"
                data-cy="periodEnd"
                type="datetime-local"
                class="form-control"
                name="periodEnd"
                :class="{ valid: !v$.periodEnd.$invalid, invalid: v$.periodEnd.$invalid }"
                :value="convertDateTimeFromServer(v$.periodEnd.$model)"
                @change="updateZonedDateTimeField('periodEnd', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electricity-consumption-previousReading">{{
              t$('ocmmsApp.electricityConsumption.previousReading')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="previousReading"
              id="electricity-consumption-previousReading"
              data-cy="previousReading"
              :class="{ valid: !v$.previousReading.$invalid, invalid: v$.previousReading.$invalid }"
              v-model.number="v$.previousReading.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electricity-consumption-currentReading">{{
              t$('ocmmsApp.electricityConsumption.currentReading')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="currentReading"
              id="electricity-consumption-currentReading"
              data-cy="currentReading"
              :class="{ valid: !v$.currentReading.$invalid, invalid: v$.currentReading.$invalid }"
              v-model.number="v$.currentReading.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electricity-consumption-consumptionKwh">{{
              t$('ocmmsApp.electricityConsumption.consumptionKwh')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="consumptionKwh"
              id="electricity-consumption-consumptionKwh"
              data-cy="consumptionKwh"
              :class="{ valid: !v$.consumptionKwh.$invalid, invalid: v$.consumptionKwh.$invalid }"
              v-model.number="v$.consumptionKwh.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electricity-consumption-recordQuality">{{
              t$('ocmmsApp.electricityConsumption.recordQuality')
            }}</label>
            <select
              class="form-select"
              name="recordQuality"
              :class="{ valid: !v$.recordQuality.$invalid, invalid: v$.recordQuality.$invalid }"
              v-model="v$.recordQuality.$model"
              id="electricity-consumption-recordQuality"
              data-cy="recordQuality"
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
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electricity-consumption-createdBy">{{
              t$('ocmmsApp.electricityConsumption.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="electricity-consumption-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electricity-consumption-createdDate">{{
              t$('ocmmsApp.electricityConsumption.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="electricity-consumption-createdDate"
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
            <label class="form-control-label" for="electricity-consumption-lastModifiedBy">{{
              t$('ocmmsApp.electricityConsumption.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="electricity-consumption-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electricity-consumption-lastModifiedDate">{{
              t$('ocmmsApp.electricityConsumption.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="electricity-consumption-lastModifiedDate"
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
            <label class="form-control-label" for="electricity-consumption">{{ t$('ocmmsApp.electricityConsumption.meter') }}</label>
            <select
              class="form-select"
              id="electricity-consumption-meter"
              data-cy="meter"
              name="meter"
              v-model="electricityConsumption.meter"
            >
              <option :value="null"></option>
              <option
                :value="
                  electricityConsumption.meter && utilityMeterOption.id === electricityConsumption.meter.id
                    ? electricityConsumption.meter
                    : utilityMeterOption
                "
                v-for="utilityMeterOption in utilityMeters"
                :key="utilityMeterOption.id"
              >
                {{ utilityMeterOption.meterCode }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electricity-consumption">{{ t$('ocmmsApp.electricityConsumption.plantSection') }}</label>
            <select
              class="form-select"
              id="electricity-consumption-plantSection"
              data-cy="plantSection"
              name="plantSection"
              v-model="electricityConsumption.plantSection"
            >
              <option :value="null"></option>
              <option
                :value="
                  electricityConsumption.plantSection && plantSectionOption.id === electricityConsumption.plantSection.id
                    ? electricityConsumption.plantSection
                    : plantSectionOption
                "
                v-for="plantSectionOption in plantSections"
                :key="plantSectionOption.id"
              >
                {{ plantSectionOption.code }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electricity-consumption">{{ t$('ocmmsApp.electricityConsumption.uom') }}</label>
            <select class="form-select" id="electricity-consumption-uom" data-cy="uom" name="uom" v-model="electricityConsumption.uom">
              <option :value="null"></option>
              <option
                :value="
                  electricityConsumption.uom && unitOfMeasureOption.id === electricityConsumption.uom.id
                    ? electricityConsumption.uom
                    : unitOfMeasureOption
                "
                v-for="unitOfMeasureOption in unitOfMeasures"
                :key="unitOfMeasureOption.id"
              >
                {{ unitOfMeasureOption.measurement }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electricity-consumption">{{
              t$('ocmmsApp.electricityConsumption.dashboardSubTopic')
            }}</label>
            <select
              class="form-select"
              id="electricity-consumption-dashboardSubTopic"
              data-cy="dashboardSubTopic"
              name="dashboardSubTopic"
              v-model="electricityConsumption.dashboardSubTopic"
            >
              <option :value="null"></option>
              <option
                :value="
                  electricityConsumption.dashboardSubTopic && dashboardSubTopicOption.id === electricityConsumption.dashboardSubTopic.id
                    ? electricityConsumption.dashboardSubTopic
                    : dashboardSubTopicOption
                "
                v-for="dashboardSubTopicOption in dashboardSubTopics"
                :key="dashboardSubTopicOption.id"
              >
                {{ dashboardSubTopicOption.subTopic }}
              </option>
            </select>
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
<script lang="ts" src="./electricity-consumption-update.component.ts"></script>
