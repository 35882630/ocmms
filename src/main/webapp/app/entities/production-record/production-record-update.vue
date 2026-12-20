<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.productionRecord.home.createOrEditLabel" data-cy="ProductionRecordCreateUpdateHeading">
          {{ t$('ocmmsApp.productionRecord.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="productionRecord.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="productionRecord.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-record-recordCode">{{ t$('ocmmsApp.productionRecord.recordCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="recordCode"
              id="production-record-recordCode"
              data-cy="recordCode"
              :class="{ valid: !v$.recordCode.$invalid, invalid: v$.recordCode.$invalid }"
              v-model="v$.recordCode.$model"
              required
            />
            <div v-if="v$.recordCode.$anyDirty && v$.recordCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.recordCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-record-periodStart">{{ t$('ocmmsApp.productionRecord.periodStart') }}</label>
            <div class="d-flex">
              <input
                id="production-record-periodStart"
                data-cy="periodStart"
                type="datetime-local"
                class="form-control"
                name="periodStart"
                :class="{ valid: !v$.periodStart.$invalid, invalid: v$.periodStart.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.periodStart.$model)"
                @change="updateZonedDateTimeField('periodStart', $event)"
              />
            </div>
            <div v-if="v$.periodStart.$anyDirty && v$.periodStart.$invalid">
              <small class="form-text text-danger" v-for="error of v$.periodStart.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-record-periodEnd">{{ t$('ocmmsApp.productionRecord.periodEnd') }}</label>
            <div class="d-flex">
              <input
                id="production-record-periodEnd"
                data-cy="periodEnd"
                type="datetime-local"
                class="form-control"
                name="periodEnd"
                :class="{ valid: !v$.periodEnd.$invalid, invalid: v$.periodEnd.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.periodEnd.$model)"
                @change="updateZonedDateTimeField('periodEnd', $event)"
              />
            </div>
            <div v-if="v$.periodEnd.$anyDirty && v$.periodEnd.$invalid">
              <small class="form-text text-danger" v-for="error of v$.periodEnd.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-record-productionType">{{
              t$('ocmmsApp.productionRecord.productionType')
            }}</label>
            <select
              class="form-select"
              name="productionType"
              :class="{ valid: !v$.productionType.$invalid, invalid: v$.productionType.$invalid }"
              v-model="v$.productionType.$model"
              id="production-record-productionType"
              data-cy="productionType"
              required
            >
              <option
                v-for="productionRecordType in productionRecordTypeValues"
                :key="productionRecordType"
                :value="productionRecordType"
                :label="t$('ocmmsApp.ProductionRecordType.' + productionRecordType)"
              >
                {{ productionRecordType }}
              </option>
            </select>
            <div v-if="v$.productionType.$anyDirty && v$.productionType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.productionType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-record-productCode">{{ t$('ocmmsApp.productionRecord.productCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="productCode"
              id="production-record-productCode"
              data-cy="productCode"
              :class="{ valid: !v$.productCode.$invalid, invalid: v$.productCode.$invalid }"
              v-model="v$.productCode.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-record-productName">{{ t$('ocmmsApp.productionRecord.productName') }}</label>
            <input
              type="text"
              class="form-control"
              name="productName"
              id="production-record-productName"
              data-cy="productName"
              :class="{ valid: !v$.productName.$invalid, invalid: v$.productName.$invalid }"
              v-model="v$.productName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-record-producedQuantity">{{
              t$('ocmmsApp.productionRecord.producedQuantity')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="producedQuantity"
              id="production-record-producedQuantity"
              data-cy="producedQuantity"
              :class="{ valid: !v$.producedQuantity.$invalid, invalid: v$.producedQuantity.$invalid }"
              v-model.number="v$.producedQuantity.$model"
              required
            />
            <div v-if="v$.producedQuantity.$anyDirty && v$.producedQuantity.$invalid">
              <small class="form-text text-danger" v-for="error of v$.producedQuantity.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-record-goodQuantity">{{
              t$('ocmmsApp.productionRecord.goodQuantity')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="goodQuantity"
              id="production-record-goodQuantity"
              data-cy="goodQuantity"
              :class="{ valid: !v$.goodQuantity.$invalid, invalid: v$.goodQuantity.$invalid }"
              v-model.number="v$.goodQuantity.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-record-scrapQuantity">{{
              t$('ocmmsApp.productionRecord.scrapQuantity')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="scrapQuantity"
              id="production-record-scrapQuantity"
              data-cy="scrapQuantity"
              :class="{ valid: !v$.scrapQuantity.$invalid, invalid: v$.scrapQuantity.$invalid }"
              v-model.number="v$.scrapQuantity.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-record-recordedAt">{{ t$('ocmmsApp.productionRecord.recordedAt') }}</label>
            <div class="d-flex">
              <input
                id="production-record-recordedAt"
                data-cy="recordedAt"
                type="datetime-local"
                class="form-control"
                name="recordedAt"
                :class="{ valid: !v$.recordedAt.$invalid, invalid: v$.recordedAt.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.recordedAt.$model)"
                @change="updateZonedDateTimeField('recordedAt', $event)"
              />
            </div>
            <div v-if="v$.recordedAt.$anyDirty && v$.recordedAt.$invalid">
              <small class="form-text text-danger" v-for="error of v$.recordedAt.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-record-memo">{{ t$('ocmmsApp.productionRecord.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="production-record-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-record-createdBy">{{ t$('ocmmsApp.productionRecord.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="production-record-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-record-createdDate">{{ t$('ocmmsApp.productionRecord.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="production-record-createdDate"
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
            <label class="form-control-label" for="production-record-lastModifiedBy">{{
              t$('ocmmsApp.productionRecord.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="production-record-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-record-lastModifiedDate">{{
              t$('ocmmsApp.productionRecord.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="production-record-lastModifiedDate"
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
            <label class="form-control-label" for="production-record">{{ t$('ocmmsApp.productionRecord.productionShiftSchedule') }}</label>
            <select
              class="form-select"
              id="production-record-productionShiftSchedule"
              data-cy="productionShiftSchedule"
              name="productionShiftSchedule"
              v-model="productionRecord.productionShiftSchedule"
            >
              <option :value="null"></option>
              <option
                :value="
                  productionRecord.productionShiftSchedule &&
                  productionShiftScheduleOption.id === productionRecord.productionShiftSchedule.id
                    ? productionRecord.productionShiftSchedule
                    : productionShiftScheduleOption
                "
                v-for="productionShiftScheduleOption in productionShiftSchedules"
                :key="productionShiftScheduleOption.id"
              >
                {{ productionShiftScheduleOption.scheduleCode }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-record">{{ t$('ocmmsApp.productionRecord.plantSection') }}</label>
            <select
              class="form-select"
              id="production-record-plantSection"
              data-cy="plantSection"
              name="plantSection"
              v-model="productionRecord.plantSection"
              required
            >
              <option v-if="!productionRecord.plantSection" :value="null" selected></option>
              <option
                :value="
                  productionRecord.plantSection && plantSectionOption.id === productionRecord.plantSection.id
                    ? productionRecord.plantSection
                    : plantSectionOption
                "
                v-for="plantSectionOption in plantSections"
                :key="plantSectionOption.id"
              >
                {{ plantSectionOption.code }}
              </option>
            </select>
          </div>
          <div v-if="v$.plantSection.$anyDirty && v$.plantSection.$invalid">
            <small class="form-text text-danger" v-for="error of v$.plantSection.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-record">{{ t$('ocmmsApp.productionRecord.unit') }}</label>
            <select class="form-select" id="production-record-unit" data-cy="unit" name="unit" v-model="productionRecord.unit" required>
              <option v-if="!productionRecord.unit" :value="null" selected></option>
              <option
                :value="
                  productionRecord.unit && unitOfMeasureOption.id === productionRecord.unit.id ? productionRecord.unit : unitOfMeasureOption
                "
                v-for="unitOfMeasureOption in unitOfMeasures"
                :key="unitOfMeasureOption.id"
              >
                {{ unitOfMeasureOption.measurement }}
              </option>
            </select>
          </div>
          <div v-if="v$.unit.$anyDirty && v$.unit.$invalid">
            <small class="form-text text-danger" v-for="error of v$.unit.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-record">{{ t$('ocmmsApp.productionRecord.processOrder') }}</label>
            <select
              class="form-select"
              id="production-record-processOrder"
              data-cy="processOrder"
              name="processOrder"
              v-model="productionRecord.processOrder"
            >
              <option :value="null"></option>
              <option
                :value="
                  productionRecord.processOrder && processOrderOption.id === productionRecord.processOrder.id
                    ? productionRecord.processOrder
                    : processOrderOption
                "
                v-for="processOrderOption in processOrders"
                :key="processOrderOption.id"
              >
                {{ processOrderOption.processOrder }}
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
<script lang="ts" src="./production-record-update.component.ts"></script>
