<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.electricityIntensity.home.createOrEditLabel" data-cy="ElectricityIntensityCreateUpdateHeading">
          {{ t$('ocmmsApp.electricityIntensity.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="electricityIntensity.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="electricityIntensity.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electricity-intensity-dataRecordTime">{{
              t$('ocmmsApp.electricityIntensity.dataRecordTime')
            }}</label>
            <div class="d-flex">
              <input
                id="electricity-intensity-dataRecordTime"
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
            <label class="form-control-label" for="electricity-intensity-resultValue">{{
              t$('ocmmsApp.electricityIntensity.resultValue')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="resultValue"
              id="electricity-intensity-resultValue"
              data-cy="resultValue"
              :class="{ valid: !v$.resultValue.$invalid, invalid: v$.resultValue.$invalid }"
              v-model.number="v$.resultValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electricity-intensity-memo">{{ t$('ocmmsApp.electricityIntensity.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="electricity-intensity-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electricity-intensity-periodStart">{{
              t$('ocmmsApp.electricityIntensity.periodStart')
            }}</label>
            <div class="d-flex">
              <input
                id="electricity-intensity-periodStart"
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
            <label class="form-control-label" for="electricity-intensity-periodEnd">{{
              t$('ocmmsApp.electricityIntensity.periodEnd')
            }}</label>
            <div class="d-flex">
              <input
                id="electricity-intensity-periodEnd"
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
            <label class="form-control-label" for="electricity-intensity-consumptionKwh">{{
              t$('ocmmsApp.electricityIntensity.consumptionKwh')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="consumptionKwh"
              id="electricity-intensity-consumptionKwh"
              data-cy="consumptionKwh"
              :class="{ valid: !v$.consumptionKwh.$invalid, invalid: v$.consumptionKwh.$invalid }"
              v-model.number="v$.consumptionKwh.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electricity-intensity-productionQuantity">{{
              t$('ocmmsApp.electricityIntensity.productionQuantity')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="productionQuantity"
              id="electricity-intensity-productionQuantity"
              data-cy="productionQuantity"
              :class="{ valid: !v$.productionQuantity.$invalid, invalid: v$.productionQuantity.$invalid }"
              v-model.number="v$.productionQuantity.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electricity-intensity-createdBy">{{
              t$('ocmmsApp.electricityIntensity.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="electricity-intensity-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electricity-intensity-createdDate">{{
              t$('ocmmsApp.electricityIntensity.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="electricity-intensity-createdDate"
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
            <label class="form-control-label" for="electricity-intensity-lastModifiedBy">{{
              t$('ocmmsApp.electricityIntensity.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="electricity-intensity-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electricity-intensity-lastModifiedDate">{{
              t$('ocmmsApp.electricityIntensity.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="electricity-intensity-lastModifiedDate"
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
            <label class="form-control-label" for="electricity-intensity">{{ t$('ocmmsApp.electricityIntensity.plantSection') }}</label>
            <select
              class="form-select"
              id="electricity-intensity-plantSection"
              data-cy="plantSection"
              name="plantSection"
              v-model="electricityIntensity.plantSection"
            >
              <option :value="null"></option>
              <option
                :value="
                  electricityIntensity.plantSection && plantSectionOption.id === electricityIntensity.plantSection.id
                    ? electricityIntensity.plantSection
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
            <label class="form-control-label" for="electricity-intensity">{{ t$('ocmmsApp.electricityIntensity.uom') }}</label>
            <select class="form-select" id="electricity-intensity-uom" data-cy="uom" name="uom" v-model="electricityIntensity.uom">
              <option :value="null"></option>
              <option
                :value="
                  electricityIntensity.uom && unitOfMeasureOption.id === electricityIntensity.uom.id
                    ? electricityIntensity.uom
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
            <label class="form-control-label" for="electricity-intensity">{{
              t$('ocmmsApp.electricityIntensity.dashboardSubTopic')
            }}</label>
            <select
              class="form-select"
              id="electricity-intensity-dashboardSubTopic"
              data-cy="dashboardSubTopic"
              name="dashboardSubTopic"
              v-model="electricityIntensity.dashboardSubTopic"
            >
              <option :value="null"></option>
              <option
                :value="
                  electricityIntensity.dashboardSubTopic && dashboardSubTopicOption.id === electricityIntensity.dashboardSubTopic.id
                    ? electricityIntensity.dashboardSubTopic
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
<script lang="ts" src="./electricity-intensity-update.component.ts"></script>
