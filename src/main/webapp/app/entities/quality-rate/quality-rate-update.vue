<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.qualityRate.home.createOrEditLabel" data-cy="QualityRateCreateUpdateHeading">
          {{ t$('ocmmsApp.qualityRate.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="qualityRate.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="qualityRate.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="quality-rate-dataRecordTime">{{ t$('ocmmsApp.qualityRate.dataRecordTime') }}</label>
            <div class="d-flex">
              <input
                id="quality-rate-dataRecordTime"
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
            <label class="form-control-label" for="quality-rate-resultValue">{{ t$('ocmmsApp.qualityRate.resultValue') }}</label>
            <input
              type="number"
              class="form-control"
              name="resultValue"
              id="quality-rate-resultValue"
              data-cy="resultValue"
              :class="{ valid: !v$.resultValue.$invalid, invalid: v$.resultValue.$invalid }"
              v-model.number="v$.resultValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="quality-rate-memo">{{ t$('ocmmsApp.qualityRate.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="quality-rate-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="quality-rate-createdBy">{{ t$('ocmmsApp.qualityRate.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="quality-rate-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="quality-rate-createdDate">{{ t$('ocmmsApp.qualityRate.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="quality-rate-createdDate"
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
            <label class="form-control-label" for="quality-rate-lastModifiedBy">{{ t$('ocmmsApp.qualityRate.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="quality-rate-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="quality-rate-lastModifiedDate">{{ t$('ocmmsApp.qualityRate.lastModifiedDate') }}</label>
            <div class="d-flex">
              <input
                id="quality-rate-lastModifiedDate"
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
            <label class="form-control-label" for="quality-rate">{{ t$('ocmmsApp.qualityRate.uom') }}</label>
            <select class="form-select" id="quality-rate-uom" data-cy="uom" name="uom" v-model="qualityRate.uom">
              <option :value="null"></option>
              <option
                :value="qualityRate.uom && unitOfMeasureOption.id === qualityRate.uom.id ? qualityRate.uom : unitOfMeasureOption"
                v-for="unitOfMeasureOption in unitOfMeasures"
                :key="unitOfMeasureOption.id"
              >
                {{ unitOfMeasureOption.measurement }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="quality-rate">{{ t$('ocmmsApp.qualityRate.dashboardSubTopic') }}</label>
            <select
              class="form-select"
              id="quality-rate-dashboardSubTopic"
              data-cy="dashboardSubTopic"
              name="dashboardSubTopic"
              v-model="qualityRate.dashboardSubTopic"
            >
              <option :value="null"></option>
              <option
                :value="
                  qualityRate.dashboardSubTopic && dashboardSubTopicOption.id === qualityRate.dashboardSubTopic.id
                    ? qualityRate.dashboardSubTopic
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
<script lang="ts" src="./quality-rate-update.component.ts"></script>
