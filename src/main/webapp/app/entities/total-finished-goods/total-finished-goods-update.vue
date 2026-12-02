<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.totalFinishedGoods.home.createOrEditLabel" data-cy="TotalFinishedGoodsCreateUpdateHeading">
          {{ t$('ocmmsApp.totalFinishedGoods.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="totalFinishedGoods.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="totalFinishedGoods.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="total-finished-goods-dataRecordTime">{{
              t$('ocmmsApp.totalFinishedGoods.dataRecordTime')
            }}</label>
            <div class="d-flex">
              <input
                id="total-finished-goods-dataRecordTime"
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
            <label class="form-control-label" for="total-finished-goods-resultValue">{{
              t$('ocmmsApp.totalFinishedGoods.resultValue')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="resultValue"
              id="total-finished-goods-resultValue"
              data-cy="resultValue"
              :class="{ valid: !v$.resultValue.$invalid, invalid: v$.resultValue.$invalid }"
              v-model.number="v$.resultValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="total-finished-goods-memo">{{ t$('ocmmsApp.totalFinishedGoods.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="total-finished-goods-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="total-finished-goods">{{ t$('ocmmsApp.totalFinishedGoods.uom') }}</label>
            <select class="form-select" id="total-finished-goods-uom" data-cy="uom" name="uom" v-model="totalFinishedGoods.uom">
              <option :value="null"></option>
              <option
                :value="
                  totalFinishedGoods.uom && unitOfMeasureOption.id === totalFinishedGoods.uom.id
                    ? totalFinishedGoods.uom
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
            <label class="form-control-label" for="total-finished-goods">{{ t$('ocmmsApp.totalFinishedGoods.dashboardSubTopic') }}</label>
            <select
              class="form-select"
              id="total-finished-goods-dashboardSubTopic"
              data-cy="dashboardSubTopic"
              name="dashboardSubTopic"
              v-model="totalFinishedGoods.dashboardSubTopic"
            >
              <option :value="null"></option>
              <option
                :value="
                  totalFinishedGoods.dashboardSubTopic && dashboardSubTopicOption.id === totalFinishedGoods.dashboardSubTopic.id
                    ? totalFinishedGoods.dashboardSubTopic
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
<script lang="ts" src="./total-finished-goods-update.component.ts"></script>
