<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.onStreamFactor.home.createOrEditLabel" data-cy="OnStreamFactorCreateUpdateHeading">
          {{ t$('ocmmsApp.onStreamFactor.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="onStreamFactor.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="onStreamFactor.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="on-stream-factor-dataRecordTime">{{
              t$('ocmmsApp.onStreamFactor.dataRecordTime')
            }}</label>
            <div class="d-flex">
              <input
                id="on-stream-factor-dataRecordTime"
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
            <label class="form-control-label" for="on-stream-factor-resultValue">{{ t$('ocmmsApp.onStreamFactor.resultValue') }}</label>
            <input
              type="number"
              class="form-control"
              name="resultValue"
              id="on-stream-factor-resultValue"
              data-cy="resultValue"
              :class="{ valid: !v$.resultValue.$invalid, invalid: v$.resultValue.$invalid }"
              v-model.number="v$.resultValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="on-stream-factor-memo">{{ t$('ocmmsApp.onStreamFactor.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="on-stream-factor-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="on-stream-factor-createdBy">{{ t$('ocmmsApp.onStreamFactor.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="on-stream-factor-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="on-stream-factor-createdDate">{{ t$('ocmmsApp.onStreamFactor.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="on-stream-factor-createdDate"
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
            <label class="form-control-label" for="on-stream-factor-lastModifiedBy">{{
              t$('ocmmsApp.onStreamFactor.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="on-stream-factor-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="on-stream-factor-lastModifiedDate">{{
              t$('ocmmsApp.onStreamFactor.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="on-stream-factor-lastModifiedDate"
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
            <label class="form-control-label" for="on-stream-factor">{{ t$('ocmmsApp.onStreamFactor.uom') }}</label>
            <select class="form-select" id="on-stream-factor-uom" data-cy="uom" name="uom" v-model="onStreamFactor.uom">
              <option :value="null"></option>
              <option
                :value="onStreamFactor.uom && unitOfMeasureOption.id === onStreamFactor.uom.id ? onStreamFactor.uom : unitOfMeasureOption"
                v-for="unitOfMeasureOption in unitOfMeasures"
                :key="unitOfMeasureOption.id"
              >
                {{ unitOfMeasureOption.measurement }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="on-stream-factor">{{ t$('ocmmsApp.onStreamFactor.dashboardSubTopic') }}</label>
            <select
              class="form-select"
              id="on-stream-factor-dashboardSubTopic"
              data-cy="dashboardSubTopic"
              name="dashboardSubTopic"
              v-model="onStreamFactor.dashboardSubTopic"
            >
              <option :value="null"></option>
              <option
                :value="
                  onStreamFactor.dashboardSubTopic && dashboardSubTopicOption.id === onStreamFactor.dashboardSubTopic.id
                    ? onStreamFactor.dashboardSubTopic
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
<script lang="ts" src="./on-stream-factor-update.component.ts"></script>
