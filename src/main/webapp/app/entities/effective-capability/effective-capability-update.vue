<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.effectiveCapability.home.createOrEditLabel" data-cy="EffectiveCapabilityCreateUpdateHeading">
          {{ t$('ocmmsApp.effectiveCapability.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="effectiveCapability.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="effectiveCapability.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="effective-capability-dataRecordTime">{{
              t$('ocmmsApp.effectiveCapability.dataRecordTime')
            }}</label>
            <div class="d-flex">
              <input
                id="effective-capability-dataRecordTime"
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
            <label class="form-control-label" for="effective-capability-resultValue">{{
              t$('ocmmsApp.effectiveCapability.resultValue')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="resultValue"
              id="effective-capability-resultValue"
              data-cy="resultValue"
              :class="{ valid: !v$.resultValue.$invalid, invalid: v$.resultValue.$invalid }"
              v-model.number="v$.resultValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="effective-capability-memo">{{ t$('ocmmsApp.effectiveCapability.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="effective-capability-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="effective-capability-createdBy">{{
              t$('ocmmsApp.effectiveCapability.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="effective-capability-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="effective-capability-createdDate">{{
              t$('ocmmsApp.effectiveCapability.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="effective-capability-createdDate"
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
            <label class="form-control-label" for="effective-capability-lastModifiedBy">{{
              t$('ocmmsApp.effectiveCapability.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="effective-capability-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="effective-capability-lastModifiedDate">{{
              t$('ocmmsApp.effectiveCapability.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="effective-capability-lastModifiedDate"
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
            <label class="form-control-label" for="effective-capability">{{ t$('ocmmsApp.effectiveCapability.uom') }}</label>
            <select class="form-select" id="effective-capability-uom" data-cy="uom" name="uom" v-model="effectiveCapability.uom">
              <option :value="null"></option>
              <option
                :value="
                  effectiveCapability.uom && unitOfMeasureOption.id === effectiveCapability.uom.id
                    ? effectiveCapability.uom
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
            <label class="form-control-label" for="effective-capability">{{ t$('ocmmsApp.effectiveCapability.dashboardSubTopic') }}</label>
            <select
              class="form-select"
              id="effective-capability-dashboardSubTopic"
              data-cy="dashboardSubTopic"
              name="dashboardSubTopic"
              v-model="effectiveCapability.dashboardSubTopic"
            >
              <option :value="null"></option>
              <option
                :value="
                  effectiveCapability.dashboardSubTopic && dashboardSubTopicOption.id === effectiveCapability.dashboardSubTopic.id
                    ? effectiveCapability.dashboardSubTopic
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
<script lang="ts" src="./effective-capability-update.component.ts"></script>
