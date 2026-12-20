<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.qualityIssue.home.createOrEditLabel" data-cy="QualityIssueCreateUpdateHeading">
          {{ t$('ocmmsApp.qualityIssue.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="qualityIssue.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="qualityIssue.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="quality-issue-dataRecordTime">{{ t$('ocmmsApp.qualityIssue.dataRecordTime') }}</label>
            <div class="d-flex">
              <input
                id="quality-issue-dataRecordTime"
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
            <label class="form-control-label" for="quality-issue-resultValue">{{ t$('ocmmsApp.qualityIssue.resultValue') }}</label>
            <input
              type="number"
              class="form-control"
              name="resultValue"
              id="quality-issue-resultValue"
              data-cy="resultValue"
              :class="{ valid: !v$.resultValue.$invalid, invalid: v$.resultValue.$invalid }"
              v-model.number="v$.resultValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="quality-issue-memo">{{ t$('ocmmsApp.qualityIssue.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="quality-issue-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="quality-issue-createdBy">{{ t$('ocmmsApp.qualityIssue.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="quality-issue-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="quality-issue-createdDate">{{ t$('ocmmsApp.qualityIssue.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="quality-issue-createdDate"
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
            <label class="form-control-label" for="quality-issue-lastModifiedBy">{{ t$('ocmmsApp.qualityIssue.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="quality-issue-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="quality-issue-lastModifiedDate">{{
              t$('ocmmsApp.qualityIssue.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="quality-issue-lastModifiedDate"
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
            <label class="form-control-label" for="quality-issue">{{ t$('ocmmsApp.qualityIssue.uom') }}</label>
            <select class="form-select" id="quality-issue-uom" data-cy="uom" name="uom" v-model="qualityIssue.uom">
              <option :value="null"></option>
              <option
                :value="qualityIssue.uom && unitOfMeasureOption.id === qualityIssue.uom.id ? qualityIssue.uom : unitOfMeasureOption"
                v-for="unitOfMeasureOption in unitOfMeasures"
                :key="unitOfMeasureOption.id"
              >
                {{ unitOfMeasureOption.measurement }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="quality-issue">{{ t$('ocmmsApp.qualityIssue.dashboardSubTopic') }}</label>
            <select
              class="form-select"
              id="quality-issue-dashboardSubTopic"
              data-cy="dashboardSubTopic"
              name="dashboardSubTopic"
              v-model="qualityIssue.dashboardSubTopic"
            >
              <option :value="null"></option>
              <option
                :value="
                  qualityIssue.dashboardSubTopic && dashboardSubTopicOption.id === qualityIssue.dashboardSubTopic.id
                    ? qualityIssue.dashboardSubTopic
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
<script lang="ts" src="./quality-issue-update.component.ts"></script>
