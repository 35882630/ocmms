<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.productItem.home.createOrEditLabel" data-cy="ProductItemCreateUpdateHeading">
          {{ t$('ocmmsApp.productItem.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="productItem.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="productItem.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="product-item-dataRecordTime">{{ t$('ocmmsApp.productItem.dataRecordTime') }}</label>
            <div class="d-flex">
              <input
                id="product-item-dataRecordTime"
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
            <label class="form-control-label" for="product-item-resultValue">{{ t$('ocmmsApp.productItem.resultValue') }}</label>
            <input
              type="number"
              class="form-control"
              name="resultValue"
              id="product-item-resultValue"
              data-cy="resultValue"
              :class="{ valid: !v$.resultValue.$invalid, invalid: v$.resultValue.$invalid }"
              v-model.number="v$.resultValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="product-item-memo">{{ t$('ocmmsApp.productItem.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="product-item-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="product-item-createdBy">{{ t$('ocmmsApp.productItem.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="product-item-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="product-item-createdDate">{{ t$('ocmmsApp.productItem.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="product-item-createdDate"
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
            <label class="form-control-label" for="product-item-lastModifiedBy">{{ t$('ocmmsApp.productItem.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="product-item-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="product-item-lastModifiedDate">{{ t$('ocmmsApp.productItem.lastModifiedDate') }}</label>
            <div class="d-flex">
              <input
                id="product-item-lastModifiedDate"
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
            <label class="form-control-label" for="product-item">{{ t$('ocmmsApp.productItem.uom') }}</label>
            <select class="form-select" id="product-item-uom" data-cy="uom" name="uom" v-model="productItem.uom">
              <option :value="null"></option>
              <option
                :value="productItem.uom && unitOfMeasureOption.id === productItem.uom.id ? productItem.uom : unitOfMeasureOption"
                v-for="unitOfMeasureOption in unitOfMeasures"
                :key="unitOfMeasureOption.id"
              >
                {{ unitOfMeasureOption.measurement }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="product-item">{{ t$('ocmmsApp.productItem.dashboardSubTopic') }}</label>
            <select
              class="form-select"
              id="product-item-dashboardSubTopic"
              data-cy="dashboardSubTopic"
              name="dashboardSubTopic"
              v-model="productItem.dashboardSubTopic"
            >
              <option :value="null"></option>
              <option
                :value="
                  productItem.dashboardSubTopic && dashboardSubTopicOption.id === productItem.dashboardSubTopic.id
                    ? productItem.dashboardSubTopic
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
<script lang="ts" src="./product-item-update.component.ts"></script>
