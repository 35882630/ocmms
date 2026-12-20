<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.productGrade.home.createOrEditLabel" data-cy="ProductGradeCreateUpdateHeading">
          {{ t$('ocmmsApp.productGrade.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="productGrade.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="productGrade.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="product-grade-dataRecordTime">{{ t$('ocmmsApp.productGrade.dataRecordTime') }}</label>
            <div class="d-flex">
              <input
                id="product-grade-dataRecordTime"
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
            <label class="form-control-label" for="product-grade-resultValue">{{ t$('ocmmsApp.productGrade.resultValue') }}</label>
            <input
              type="number"
              class="form-control"
              name="resultValue"
              id="product-grade-resultValue"
              data-cy="resultValue"
              :class="{ valid: !v$.resultValue.$invalid, invalid: v$.resultValue.$invalid }"
              v-model.number="v$.resultValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="product-grade-memo">{{ t$('ocmmsApp.productGrade.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="product-grade-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="product-grade-createdBy">{{ t$('ocmmsApp.productGrade.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="product-grade-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="product-grade-createdDate">{{ t$('ocmmsApp.productGrade.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="product-grade-createdDate"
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
            <label class="form-control-label" for="product-grade-lastModifiedBy">{{ t$('ocmmsApp.productGrade.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="product-grade-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="product-grade-lastModifiedDate">{{
              t$('ocmmsApp.productGrade.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="product-grade-lastModifiedDate"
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
            <label class="form-control-label" for="product-grade">{{ t$('ocmmsApp.productGrade.uom') }}</label>
            <select class="form-select" id="product-grade-uom" data-cy="uom" name="uom" v-model="productGrade.uom">
              <option :value="null"></option>
              <option
                :value="productGrade.uom && unitOfMeasureOption.id === productGrade.uom.id ? productGrade.uom : unitOfMeasureOption"
                v-for="unitOfMeasureOption in unitOfMeasures"
                :key="unitOfMeasureOption.id"
              >
                {{ unitOfMeasureOption.measurement }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="product-grade">{{ t$('ocmmsApp.productGrade.dashboardSubTopic') }}</label>
            <select
              class="form-select"
              id="product-grade-dashboardSubTopic"
              data-cy="dashboardSubTopic"
              name="dashboardSubTopic"
              v-model="productGrade.dashboardSubTopic"
            >
              <option :value="null"></option>
              <option
                :value="
                  productGrade.dashboardSubTopic && dashboardSubTopicOption.id === productGrade.dashboardSubTopic.id
                    ? productGrade.dashboardSubTopic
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
<script lang="ts" src="./product-grade-update.component.ts"></script>
