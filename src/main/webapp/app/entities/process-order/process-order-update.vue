<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.processOrder.home.createOrEditLabel" data-cy="ProcessOrderCreateUpdateHeading">
          {{ t$('ocmmsApp.processOrder.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="processOrder.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="processOrder.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-order-processOrder">{{ t$('ocmmsApp.processOrder.processOrder') }}</label>
            <input
              type="text"
              class="form-control"
              name="processOrder"
              id="process-order-processOrder"
              data-cy="processOrder"
              :class="{ valid: !v$.processOrder.$invalid, invalid: v$.processOrder.$invalid }"
              v-model="v$.processOrder.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-order-recipeGroup">{{ t$('ocmmsApp.processOrder.recipeGroup') }}</label>
            <input
              type="text"
              class="form-control"
              name="recipeGroup"
              id="process-order-recipeGroup"
              data-cy="recipeGroup"
              :class="{ valid: !v$.recipeGroup.$invalid, invalid: v$.recipeGroup.$invalid }"
              v-model="v$.recipeGroup.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-order-recipeGroupDesc">{{ t$('ocmmsApp.processOrder.recipeGroupDesc') }}</label>
            <input
              type="text"
              class="form-control"
              name="recipeGroupDesc"
              id="process-order-recipeGroupDesc"
              data-cy="recipeGroupDesc"
              :class="{ valid: !v$.recipeGroupDesc.$invalid, invalid: v$.recipeGroupDesc.$invalid }"
              v-model="v$.recipeGroupDesc.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-order-productMaterial">{{ t$('ocmmsApp.processOrder.productMaterial') }}</label>
            <input
              type="text"
              class="form-control"
              name="productMaterial"
              id="process-order-productMaterial"
              data-cy="productMaterial"
              :class="{ valid: !v$.productMaterial.$invalid, invalid: v$.productMaterial.$invalid }"
              v-model="v$.productMaterial.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-order-productMaterialDesc">{{
              t$('ocmmsApp.processOrder.productMaterialDesc')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="productMaterialDesc"
              id="process-order-productMaterialDesc"
              data-cy="productMaterialDesc"
              :class="{ valid: !v$.productMaterialDesc.$invalid, invalid: v$.productMaterialDesc.$invalid }"
              v-model="v$.productMaterialDesc.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-order-productBatch">{{ t$('ocmmsApp.processOrder.productBatch') }}</label>
            <input
              type="text"
              class="form-control"
              name="productBatch"
              id="process-order-productBatch"
              data-cy="productBatch"
              :class="{ valid: !v$.productBatch.$invalid, invalid: v$.productBatch.$invalid }"
              v-model="v$.productBatch.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-order-grade">{{ t$('ocmmsApp.processOrder.grade') }}</label>
            <input
              type="text"
              class="form-control"
              name="grade"
              id="process-order-grade"
              data-cy="grade"
              :class="{ valid: !v$.grade.$invalid, invalid: v$.grade.$invalid }"
              v-model="v$.grade.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-order-color">{{ t$('ocmmsApp.processOrder.color') }}</label>
            <input
              type="text"
              class="form-control"
              name="color"
              id="process-order-color"
              data-cy="color"
              :class="{ valid: !v$.color.$invalid, invalid: v$.color.$invalid }"
              v-model="v$.color.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-order-mrpController">{{ t$('ocmmsApp.processOrder.mrpController') }}</label>
            <input
              type="text"
              class="form-control"
              name="mrpController"
              id="process-order-mrpController"
              data-cy="mrpController"
              :class="{ valid: !v$.mrpController.$invalid, invalid: v$.mrpController.$invalid }"
              v-model="v$.mrpController.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-order-quantity">{{ t$('ocmmsApp.processOrder.quantity') }}</label>
            <input
              type="number"
              class="form-control"
              name="quantity"
              id="process-order-quantity"
              data-cy="quantity"
              :class="{ valid: !v$.quantity.$invalid, invalid: v$.quantity.$invalid }"
              v-model.number="v$.quantity.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-order-trademark">{{ t$('ocmmsApp.processOrder.trademark') }}</label>
            <input
              type="text"
              class="form-control"
              name="trademark"
              id="process-order-trademark"
              data-cy="trademark"
              :class="{ valid: !v$.trademark.$invalid, invalid: v$.trademark.$invalid }"
              v-model="v$.trademark.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-order-memo">{{ t$('ocmmsApp.processOrder.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="process-order-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-order-createdBy">{{ t$('ocmmsApp.processOrder.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="process-order-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-order-createdDate">{{ t$('ocmmsApp.processOrder.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="process-order-createdDate"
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
            <label class="form-control-label" for="process-order-lastModifiedBy">{{ t$('ocmmsApp.processOrder.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="process-order-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-order-lastModifiedDate">{{
              t$('ocmmsApp.processOrder.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="process-order-lastModifiedDate"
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
            <label class="form-control-label" for="process-order">{{ t$('ocmmsApp.processOrder.unitOfMeasure') }}</label>
            <select
              class="form-select"
              id="process-order-unitOfMeasure"
              data-cy="unitOfMeasure"
              name="unitOfMeasure"
              v-model="processOrder.unitOfMeasure"
            >
              <option :value="null"></option>
              <option
                :value="
                  processOrder.unitOfMeasure && unitOfMeasureOption.id === processOrder.unitOfMeasure.id
                    ? processOrder.unitOfMeasure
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
            <label class="form-control-label" for="process-order">{{ t$('ocmmsApp.processOrder.customer') }}</label>
            <select class="form-select" id="process-order-customer" data-cy="customer" name="customer" v-model="processOrder.customer">
              <option :value="null"></option>
              <option
                :value="
                  processOrder.customer && organizationOption.id === processOrder.customer.id ? processOrder.customer : organizationOption
                "
                v-for="organizationOption in organizations"
                :key="organizationOption.id"
              >
                {{ organizationOption.orgName }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-order">{{ t$('ocmmsApp.processOrder.productLabelTemplate') }}</label>
            <select
              class="form-select"
              id="process-order-productLabelTemplate"
              data-cy="productLabelTemplate"
              name="productLabelTemplate"
              v-model="processOrder.productLabelTemplate"
            >
              <option :value="null"></option>
              <option
                :value="
                  processOrder.productLabelTemplate && productLabelTemplateOption.id === processOrder.productLabelTemplate.id
                    ? processOrder.productLabelTemplate
                    : productLabelTemplateOption
                "
                v-for="productLabelTemplateOption in productLabelTemplates"
                :key="productLabelTemplateOption.id"
              >
                {{ productLabelTemplateOption.code }}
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
<script lang="ts" src="./process-order-update.component.ts"></script>
