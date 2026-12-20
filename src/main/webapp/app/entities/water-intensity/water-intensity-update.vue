<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.waterIntensity.home.createOrEditLabel" data-cy="WaterIntensityCreateUpdateHeading">
          {{ t$('ocmmsApp.waterIntensity.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="waterIntensity.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="waterIntensity.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="water-intensity-resultValue">{{ t$('ocmmsApp.waterIntensity.resultValue') }}</label>
            <input
              type="number"
              class="form-control"
              name="resultValue"
              id="water-intensity-resultValue"
              data-cy="resultValue"
              :class="{ valid: !v$.resultValue.$invalid, invalid: v$.resultValue.$invalid }"
              v-model.number="v$.resultValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="water-intensity-dataRecordTime">{{
              t$('ocmmsApp.waterIntensity.dataRecordTime')
            }}</label>
            <div class="d-flex">
              <input
                id="water-intensity-dataRecordTime"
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
            <label class="form-control-label" for="water-intensity-memo">{{ t$('ocmmsApp.waterIntensity.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="water-intensity-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="water-intensity-periodStart">{{ t$('ocmmsApp.waterIntensity.periodStart') }}</label>
            <div class="d-flex">
              <input
                id="water-intensity-periodStart"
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
            <label class="form-control-label" for="water-intensity-periodEnd">{{ t$('ocmmsApp.waterIntensity.periodEnd') }}</label>
            <div class="d-flex">
              <input
                id="water-intensity-periodEnd"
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
            <label class="form-control-label" for="water-intensity-consumptionM3">{{ t$('ocmmsApp.waterIntensity.consumptionM3') }}</label>
            <input
              type="number"
              class="form-control"
              name="consumptionM3"
              id="water-intensity-consumptionM3"
              data-cy="consumptionM3"
              :class="{ valid: !v$.consumptionM3.$invalid, invalid: v$.consumptionM3.$invalid }"
              v-model.number="v$.consumptionM3.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="water-intensity-productionQuantity">{{
              t$('ocmmsApp.waterIntensity.productionQuantity')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="productionQuantity"
              id="water-intensity-productionQuantity"
              data-cy="productionQuantity"
              :class="{ valid: !v$.productionQuantity.$invalid, invalid: v$.productionQuantity.$invalid }"
              v-model.number="v$.productionQuantity.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="water-intensity-createdBy">{{ t$('ocmmsApp.waterIntensity.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="water-intensity-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="water-intensity-createdDate">{{ t$('ocmmsApp.waterIntensity.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="water-intensity-createdDate"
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
            <label class="form-control-label" for="water-intensity-lastModifiedBy">{{
              t$('ocmmsApp.waterIntensity.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="water-intensity-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="water-intensity-lastModifiedDate">{{
              t$('ocmmsApp.waterIntensity.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="water-intensity-lastModifiedDate"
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
            <label class="form-control-label" for="water-intensity">{{ t$('ocmmsApp.waterIntensity.plantSection') }}</label>
            <select
              class="form-select"
              id="water-intensity-plantSection"
              data-cy="plantSection"
              name="plantSection"
              v-model="waterIntensity.plantSection"
            >
              <option :value="null"></option>
              <option
                :value="
                  waterIntensity.plantSection && plantSectionOption.id === waterIntensity.plantSection.id
                    ? waterIntensity.plantSection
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
            <label class="form-control-label" for="water-intensity">{{ t$('ocmmsApp.waterIntensity.uom') }}</label>
            <select class="form-select" id="water-intensity-uom" data-cy="uom" name="uom" v-model="waterIntensity.uom">
              <option :value="null"></option>
              <option
                :value="waterIntensity.uom && unitOfMeasureOption.id === waterIntensity.uom.id ? waterIntensity.uom : unitOfMeasureOption"
                v-for="unitOfMeasureOption in unitOfMeasures"
                :key="unitOfMeasureOption.id"
              >
                {{ unitOfMeasureOption.measurement }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="water-intensity">{{ t$('ocmmsApp.waterIntensity.dashboardSubTopic') }}</label>
            <select
              class="form-select"
              id="water-intensity-dashboardSubTopic"
              data-cy="dashboardSubTopic"
              name="dashboardSubTopic"
              v-model="waterIntensity.dashboardSubTopic"
            >
              <option :value="null"></option>
              <option
                :value="
                  waterIntensity.dashboardSubTopic && dashboardSubTopicOption.id === waterIntensity.dashboardSubTopic.id
                    ? waterIntensity.dashboardSubTopic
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
<script lang="ts" src="./water-intensity-update.component.ts"></script>
