<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.customerVoice.home.createOrEditLabel" data-cy="CustomerVoiceCreateUpdateHeading">
          {{ t$('ocmmsApp.customerVoice.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="customerVoice.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="customerVoice.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="customer-voice-dataRecordTime">{{ t$('ocmmsApp.customerVoice.dataRecordTime') }}</label>
            <div class="d-flex">
              <input
                id="customer-voice-dataRecordTime"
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
            <label class="form-control-label" for="customer-voice-resultValue">{{ t$('ocmmsApp.customerVoice.resultValue') }}</label>
            <input
              type="number"
              class="form-control"
              name="resultValue"
              id="customer-voice-resultValue"
              data-cy="resultValue"
              :class="{ valid: !v$.resultValue.$invalid, invalid: v$.resultValue.$invalid }"
              v-model.number="v$.resultValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="customer-voice-memo">{{ t$('ocmmsApp.customerVoice.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="customer-voice-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="customer-voice-createdBy">{{ t$('ocmmsApp.customerVoice.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="customer-voice-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="customer-voice-createdDate">{{ t$('ocmmsApp.customerVoice.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="customer-voice-createdDate"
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
            <label class="form-control-label" for="customer-voice-lastModifiedBy">{{ t$('ocmmsApp.customerVoice.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="customer-voice-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="customer-voice-lastModifiedDate">{{
              t$('ocmmsApp.customerVoice.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="customer-voice-lastModifiedDate"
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
            <label class="form-control-label" for="customer-voice">{{ t$('ocmmsApp.customerVoice.uom') }}</label>
            <select class="form-select" id="customer-voice-uom" data-cy="uom" name="uom" v-model="customerVoice.uom">
              <option :value="null"></option>
              <option
                :value="customerVoice.uom && unitOfMeasureOption.id === customerVoice.uom.id ? customerVoice.uom : unitOfMeasureOption"
                v-for="unitOfMeasureOption in unitOfMeasures"
                :key="unitOfMeasureOption.id"
              >
                {{ unitOfMeasureOption.measurement }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="customer-voice">{{ t$('ocmmsApp.customerVoice.dashboardSubTopic') }}</label>
            <select
              class="form-select"
              id="customer-voice-dashboardSubTopic"
              data-cy="dashboardSubTopic"
              name="dashboardSubTopic"
              v-model="customerVoice.dashboardSubTopic"
            >
              <option :value="null"></option>
              <option
                :value="
                  customerVoice.dashboardSubTopic && dashboardSubTopicOption.id === customerVoice.dashboardSubTopic.id
                    ? customerVoice.dashboardSubTopic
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
<script lang="ts" src="./customer-voice-update.component.ts"></script>
