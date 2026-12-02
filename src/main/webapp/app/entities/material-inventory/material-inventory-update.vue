<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.materialInventory.home.createOrEditLabel" data-cy="MaterialInventoryCreateUpdateHeading">
          {{ t$('ocmmsApp.materialInventory.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="materialInventory.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="materialInventory.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-totalInstocked">{{
              t$('ocmmsApp.materialInventory.totalInstocked')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="totalInstocked"
              id="material-inventory-totalInstocked"
              data-cy="totalInstocked"
              :class="{ valid: !v$.totalInstocked.$invalid, invalid: v$.totalInstocked.$invalid }"
              v-model.number="v$.totalInstocked.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-currentStock">{{
              t$('ocmmsApp.materialInventory.currentStock')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="currentStock"
              id="material-inventory-currentStock"
              data-cy="currentStock"
              :class="{ valid: !v$.currentStock.$invalid, invalid: v$.currentStock.$invalid }"
              v-model.number="v$.currentStock.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-availableStock">{{
              t$('ocmmsApp.materialInventory.availableStock')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="availableStock"
              id="material-inventory-availableStock"
              data-cy="availableStock"
              :class="{ valid: !v$.availableStock.$invalid, invalid: v$.availableStock.$invalid }"
              v-model.number="v$.availableStock.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-minStock">{{ t$('ocmmsApp.materialInventory.minStock') }}</label>
            <input
              type="number"
              class="form-control"
              name="minStock"
              id="material-inventory-minStock"
              data-cy="minStock"
              :class="{ valid: !v$.minStock.$invalid, invalid: v$.minStock.$invalid }"
              v-model.number="v$.minStock.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-maxStock">{{ t$('ocmmsApp.materialInventory.maxStock') }}</label>
            <input
              type="number"
              class="form-control"
              name="maxStock"
              id="material-inventory-maxStock"
              data-cy="maxStock"
              :class="{ valid: !v$.maxStock.$invalid, invalid: v$.maxStock.$invalid }"
              v-model.number="v$.maxStock.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-reorderStock">{{
              t$('ocmmsApp.materialInventory.reorderStock')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="reorderStock"
              id="material-inventory-reorderStock"
              data-cy="reorderStock"
              :class="{ valid: !v$.reorderStock.$invalid, invalid: v$.reorderStock.$invalid }"
              v-model.number="v$.reorderStock.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-shelfLifeDay">{{
              t$('ocmmsApp.materialInventory.shelfLifeDay')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="shelfLifeDay"
              id="material-inventory-shelfLifeDay"
              data-cy="shelfLifeDay"
              :class="{ valid: !v$.shelfLifeDay.$invalid, invalid: v$.shelfLifeDay.$invalid }"
              v-model.number="v$.shelfLifeDay.$model"
            />
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="useLife"
              id="material-inventory-useLife"
              data-cy="useLife"
              :class="{ valid: !v$.useLife.$invalid, invalid: v$.useLife.$invalid }"
              v-model="v$.useLife.$model"
            />
            <label class="form-check-label" for="material-inventory-useLife">{{ t$('ocmmsApp.materialInventory.useLife') }}</label>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-code">{{ t$('ocmmsApp.materialInventory.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="material-inventory-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-name">{{ t$('ocmmsApp.materialInventory.name') }}</label>
            <input
              type="text"
              class="form-control"
              name="name"
              id="material-inventory-name"
              data-cy="name"
              :class="{ valid: !v$.name.$invalid, invalid: v$.name.$invalid }"
              v-model="v$.name.$model"
            />
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="criticalPart"
              id="material-inventory-criticalPart"
              data-cy="criticalPart"
              :class="{ valid: !v$.criticalPart.$invalid, invalid: v$.criticalPart.$invalid }"
              v-model="v$.criticalPart.$model"
            />
            <label class="form-check-label" for="material-inventory-criticalPart">{{
              t$('ocmmsApp.materialInventory.criticalPart')
            }}</label>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-shortDescription">{{
              t$('ocmmsApp.materialInventory.shortDescription')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="shortDescription"
              id="material-inventory-shortDescription"
              data-cy="shortDescription"
              :class="{ valid: !v$.shortDescription.$invalid, invalid: v$.shortDescription.$invalid }"
              v-model="v$.shortDescription.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-longDescription">{{
              t$('ocmmsApp.materialInventory.longDescription')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="longDescription"
              id="material-inventory-longDescription"
              data-cy="longDescription"
              :class="{ valid: !v$.longDescription.$invalid, invalid: v$.longDescription.$invalid }"
              v-model="v$.longDescription.$model"
            />
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="hazardousMaterial"
              id="material-inventory-hazardousMaterial"
              data-cy="hazardousMaterial"
              :class="{ valid: !v$.hazardousMaterial.$invalid, invalid: v$.hazardousMaterial.$invalid }"
              v-model="v$.hazardousMaterial.$model"
            />
            <label class="form-check-label" for="material-inventory-hazardousMaterial">{{
              t$('ocmmsApp.materialInventory.hazardousMaterial')
            }}</label>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-instockRequirement">{{
              t$('ocmmsApp.materialInventory.instockRequirement')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="instockRequirement"
              id="material-inventory-instockRequirement"
              data-cy="instockRequirement"
              :class="{ valid: !v$.instockRequirement.$invalid, invalid: v$.instockRequirement.$invalid }"
              v-model="v$.instockRequirement.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-totalOutstocked">{{
              t$('ocmmsApp.materialInventory.totalOutstocked')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="totalOutstocked"
              id="material-inventory-totalOutstocked"
              data-cy="totalOutstocked"
              :class="{ valid: !v$.totalOutstocked.$invalid, invalid: v$.totalOutstocked.$invalid }"
              v-model.number="v$.totalOutstocked.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-avgUnitPrice">{{
              t$('ocmmsApp.materialInventory.avgUnitPrice')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="avgUnitPrice"
              id="material-inventory-avgUnitPrice"
              data-cy="avgUnitPrice"
              :class="{ valid: !v$.avgUnitPrice.$invalid, invalid: v$.avgUnitPrice.$invalid }"
              v-model.number="v$.avgUnitPrice.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-safetyStock">{{
              t$('ocmmsApp.materialInventory.safetyStock')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="safetyStock"
              id="material-inventory-safetyStock"
              data-cy="safetyStock"
              :class="{ valid: !v$.safetyStock.$invalid, invalid: v$.safetyStock.$invalid }"
              v-model.number="v$.safetyStock.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-onOrderQuantity">{{
              t$('ocmmsApp.materialInventory.onOrderQuantity')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="onOrderQuantity"
              id="material-inventory-onOrderQuantity"
              data-cy="onOrderQuantity"
              :class="{ valid: !v$.onOrderQuantity.$invalid, invalid: v$.onOrderQuantity.$invalid }"
              v-model.number="v$.onOrderQuantity.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-toOrderQuantity">{{
              t$('ocmmsApp.materialInventory.toOrderQuantity')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="toOrderQuantity"
              id="material-inventory-toOrderQuantity"
              data-cy="toOrderQuantity"
              :class="{ valid: !v$.toOrderQuantity.$invalid, invalid: v$.toOrderQuantity.$invalid }"
              v-model.number="v$.toOrderQuantity.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory">{{ t$('ocmmsApp.materialInventory.owner') }}</label>
            <select class="form-select" id="material-inventory-owner" data-cy="owner" name="owner" v-model="materialInventory.owner">
              <option :value="null"></option>
              <option
                :value="
                  materialInventory.owner && organizationMemberOption.id === materialInventory.owner.id
                    ? materialInventory.owner
                    : organizationMemberOption
                "
                v-for="organizationMemberOption in organizationMembers"
                :key="organizationMemberOption.id"
              >
                {{ organizationMemberOption.fullName }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory">{{ t$('ocmmsApp.materialInventory.abcIndicator') }}</label>
            <select
              class="form-select"
              id="material-inventory-abcIndicator"
              data-cy="abcIndicator"
              name="abcIndicator"
              v-model="materialInventory.abcIndicator"
            >
              <option :value="null"></option>
              <option
                :value="
                  materialInventory.abcIndicator && abcIndicatorOption.id === materialInventory.abcIndicator.id
                    ? materialInventory.abcIndicator
                    : abcIndicatorOption
                "
                v-for="abcIndicatorOption in abcIndicators"
                :key="abcIndicatorOption.id"
              >
                {{ abcIndicatorOption.indicator }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory">{{ t$('ocmmsApp.materialInventory.unitOfMeasure') }}</label>
            <select
              class="form-select"
              id="material-inventory-unitOfMeasure"
              data-cy="unitOfMeasure"
              name="unitOfMeasure"
              v-model="materialInventory.unitOfMeasure"
            >
              <option :value="null"></option>
              <option
                :value="
                  materialInventory.unitOfMeasure && unitOfMeasureOption.id === materialInventory.unitOfMeasure.id
                    ? materialInventory.unitOfMeasure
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
            <label class="form-control-label" for="material-inventory">{{ t$('ocmmsApp.materialInventory.materialType') }}</label>
            <select
              class="form-select"
              id="material-inventory-materialType"
              data-cy="materialType"
              name="materialType"
              v-model="materialInventory.materialType"
            >
              <option :value="null"></option>
              <option
                :value="
                  materialInventory.materialType && materialTypeOption.id === materialInventory.materialType.id
                    ? materialInventory.materialType
                    : materialTypeOption
                "
                v-for="materialTypeOption in materialTypes"
                :key="materialTypeOption.id"
              >
                {{ materialTypeOption.code }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory">{{ t$('ocmmsApp.materialInventory.materialDiscipline') }}</label>
            <select
              class="form-select"
              id="material-inventory-materialDiscipline"
              data-cy="materialDiscipline"
              name="materialDiscipline"
              v-model="materialInventory.materialDiscipline"
            >
              <option :value="null"></option>
              <option
                :value="
                  materialInventory.materialDiscipline && materialDisciplineOption.id === materialInventory.materialDiscipline.id
                    ? materialInventory.materialDiscipline
                    : materialDisciplineOption
                "
                v-for="materialDisciplineOption in materialDisciplines"
                :key="materialDisciplineOption.id"
              >
                {{ materialDisciplineOption.code }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory">{{ t$('ocmmsApp.materialInventory.materialCategory') }}</label>
            <select
              class="form-select"
              id="material-inventory-materialCategory"
              data-cy="materialCategory"
              name="materialCategory"
              v-model="materialInventory.materialCategory"
            >
              <option :value="null"></option>
              <option
                :value="
                  materialInventory.materialCategory && materialCategoryOption.id === materialInventory.materialCategory.id
                    ? materialInventory.materialCategory
                    : materialCategoryOption
                "
                v-for="materialCategoryOption in materialCategories"
                :key="materialCategoryOption.id"
              >
                {{ materialCategoryOption.code }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory">{{ t$('ocmmsApp.materialInventory.instockType') }}</label>
            <select
              class="form-select"
              id="material-inventory-instockType"
              data-cy="instockType"
              name="instockType"
              v-model="materialInventory.instockType"
            >
              <option :value="null"></option>
              <option
                :value="
                  materialInventory.instockType && instockTypeOption.id === materialInventory.instockType.id
                    ? materialInventory.instockType
                    : instockTypeOption
                "
                v-for="instockTypeOption in instockTypes"
                :key="instockTypeOption.id"
              >
                {{ instockTypeOption.code }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory">{{ t$('ocmmsApp.materialInventory.unspscCode') }}</label>
            <select
              class="form-select"
              id="material-inventory-unspscCode"
              data-cy="unspscCode"
              name="unspscCode"
              v-model="materialInventory.unspscCode"
            >
              <option :value="null"></option>
              <option
                :value="
                  materialInventory.unspscCode && unspscCodeOption.id === materialInventory.unspscCode.id
                    ? materialInventory.unspscCode
                    : unspscCodeOption
                "
                v-for="unspscCodeOption in unspscCodes"
                :key="unspscCodeOption.id"
              >
                {{ unspscCodeOption.code }}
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
<script lang="ts" src="./material-inventory-update.component.ts"></script>
