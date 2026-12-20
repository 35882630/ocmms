<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.outputPerManHour.home.createOrEditLabel" data-cy="OutputPerManHourCreateUpdateHeading">
          {{ t$('ocmmsApp.outputPerManHour.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="outputPerManHour.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="outputPerManHour.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="output-per-man-hour-dataRecordTime">{{
              t$('ocmmsApp.outputPerManHour.dataRecordTime')
            }}</label>
            <div class="d-flex">
              <input
                id="output-per-man-hour-dataRecordTime"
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
            <label class="form-control-label" for="output-per-man-hour-resultValue">{{
              t$('ocmmsApp.outputPerManHour.resultValue')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="resultValue"
              id="output-per-man-hour-resultValue"
              data-cy="resultValue"
              :class="{ valid: !v$.resultValue.$invalid, invalid: v$.resultValue.$invalid }"
              v-model.number="v$.resultValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="output-per-man-hour-memo">{{ t$('ocmmsApp.outputPerManHour.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="output-per-man-hour-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="output-per-man-hour-createdBy">{{ t$('ocmmsApp.outputPerManHour.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="output-per-man-hour-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="output-per-man-hour-createdDate">{{
              t$('ocmmsApp.outputPerManHour.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="output-per-man-hour-createdDate"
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
            <label class="form-control-label" for="output-per-man-hour-lastModifiedBy">{{
              t$('ocmmsApp.outputPerManHour.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="output-per-man-hour-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="output-per-man-hour-lastModifiedDate">{{
              t$('ocmmsApp.outputPerManHour.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="output-per-man-hour-lastModifiedDate"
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
            <label class="form-control-label" for="output-per-man-hour">{{ t$('ocmmsApp.outputPerManHour.uom') }}</label>
            <select class="form-select" id="output-per-man-hour-uom" data-cy="uom" name="uom" v-model="outputPerManHour.uom">
              <option :value="null"></option>
              <option
                :value="
                  outputPerManHour.uom && unitOfMeasureOption.id === outputPerManHour.uom.id ? outputPerManHour.uom : unitOfMeasureOption
                "
                v-for="unitOfMeasureOption in unitOfMeasures"
                :key="unitOfMeasureOption.id"
              >
                {{ unitOfMeasureOption.measurement }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="output-per-man-hour">{{ t$('ocmmsApp.outputPerManHour.dashboardSubTopic') }}</label>
            <select
              class="form-select"
              id="output-per-man-hour-dashboardSubTopic"
              data-cy="dashboardSubTopic"
              name="dashboardSubTopic"
              v-model="outputPerManHour.dashboardSubTopic"
            >
              <option :value="null"></option>
              <option
                :value="
                  outputPerManHour.dashboardSubTopic && dashboardSubTopicOption.id === outputPerManHour.dashboardSubTopic.id
                    ? outputPerManHour.dashboardSubTopic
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
<script lang="ts" src="./output-per-man-hour-update.component.ts"></script>
