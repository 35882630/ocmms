<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.ehssRate.home.createOrEditLabel" data-cy="EhssRateCreateUpdateHeading">
          {{ t$('ocmmsApp.ehssRate.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="ehssRate.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="ehssRate.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ehss-rate-dataRecordTime">{{ t$('ocmmsApp.ehssRate.dataRecordTime') }}</label>
            <div class="d-flex">
              <input
                id="ehss-rate-dataRecordTime"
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
            <label class="form-control-label" for="ehss-rate-resultValue">{{ t$('ocmmsApp.ehssRate.resultValue') }}</label>
            <input
              type="number"
              class="form-control"
              name="resultValue"
              id="ehss-rate-resultValue"
              data-cy="resultValue"
              :class="{ valid: !v$.resultValue.$invalid, invalid: v$.resultValue.$invalid }"
              v-model.number="v$.resultValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ehss-rate-memo">{{ t$('ocmmsApp.ehssRate.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="ehss-rate-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ehss-rate-createdBy">{{ t$('ocmmsApp.ehssRate.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="ehss-rate-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ehss-rate-createdDate">{{ t$('ocmmsApp.ehssRate.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="ehss-rate-createdDate"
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
            <label class="form-control-label" for="ehss-rate-lastModifiedBy">{{ t$('ocmmsApp.ehssRate.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="ehss-rate-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ehss-rate-lastModifiedDate">{{ t$('ocmmsApp.ehssRate.lastModifiedDate') }}</label>
            <div class="d-flex">
              <input
                id="ehss-rate-lastModifiedDate"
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
            <label class="form-control-label" for="ehss-rate">{{ t$('ocmmsApp.ehssRate.uom') }}</label>
            <select class="form-select" id="ehss-rate-uom" data-cy="uom" name="uom" v-model="ehssRate.uom">
              <option :value="null"></option>
              <option
                :value="ehssRate.uom && unitOfMeasureOption.id === ehssRate.uom.id ? ehssRate.uom : unitOfMeasureOption"
                v-for="unitOfMeasureOption in unitOfMeasures"
                :key="unitOfMeasureOption.id"
              >
                {{ unitOfMeasureOption.measurement }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ehss-rate">{{ t$('ocmmsApp.ehssRate.dashboardSubTopic') }}</label>
            <select
              class="form-select"
              id="ehss-rate-dashboardSubTopic"
              data-cy="dashboardSubTopic"
              name="dashboardSubTopic"
              v-model="ehssRate.dashboardSubTopic"
            >
              <option :value="null"></option>
              <option
                :value="
                  ehssRate.dashboardSubTopic && dashboardSubTopicOption.id === ehssRate.dashboardSubTopic.id
                    ? ehssRate.dashboardSubTopic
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
<script lang="ts" src="./ehss-rate-update.component.ts"></script>
