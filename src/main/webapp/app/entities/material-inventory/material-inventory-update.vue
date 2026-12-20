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
            <label class="form-control-label" for="material-inventory-materialStatus">{{
              t$('ocmmsApp.materialInventory.materialStatus')
            }}</label>
            <select
              class="form-select"
              name="materialStatus"
              :class="{ valid: !v$.materialStatus.$invalid, invalid: v$.materialStatus.$invalid }"
              v-model="v$.materialStatus.$model"
              id="material-inventory-materialStatus"
              data-cy="materialStatus"
            >
              <option
                v-for="materialStatus in materialStatusValues"
                :key="materialStatus"
                :value="materialStatus"
                :label="t$('ocmmsApp.MaterialStatus.' + materialStatus)"
              >
                {{ materialStatus }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-createdBy">{{ t$('ocmmsApp.materialInventory.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="material-inventory-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-createdDate">{{
              t$('ocmmsApp.materialInventory.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="material-inventory-createdDate"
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
            <label class="form-control-label" for="material-inventory-lastModifiedBy">{{
              t$('ocmmsApp.materialInventory.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="material-inventory-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-lastModifiedDate">{{
              t$('ocmmsApp.materialInventory.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="material-inventory-lastModifiedDate"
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
                {{ materialTypeOption.description }}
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
                {{ materialDisciplineOption.description }}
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
                {{ materialCategoryOption.description }}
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
                {{ instockTypeOption.description }}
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
<script lang="ts" src="./material-inventory-update.component.ts"></script>
