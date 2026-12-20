<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.equipment.home.createOrEditLabel" data-cy="EquipmentCreateUpdateHeading">
          {{ t$('ocmmsApp.equipment.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="equipment.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="equipment.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-tag">{{ t$('ocmmsApp.equipment.tag') }}</label>
            <input
              type="text"
              class="form-control"
              name="tag"
              id="equipment-tag"
              data-cy="tag"
              :class="{ valid: !v$.tag.$invalid, invalid: v$.tag.$invalid }"
              v-model="v$.tag.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-description">{{ t$('ocmmsApp.equipment.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="equipment-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-modelNumber">{{ t$('ocmmsApp.equipment.modelNumber') }}</label>
            <input
              type="text"
              class="form-control"
              name="modelNumber"
              id="equipment-modelNumber"
              data-cy="modelNumber"
              :class="{ valid: !v$.modelNumber.$invalid, invalid: v$.modelNumber.$invalid }"
              v-model="v$.modelNumber.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-serialNumber">{{ t$('ocmmsApp.equipment.serialNumber') }}</label>
            <input
              type="text"
              class="form-control"
              name="serialNumber"
              id="equipment-serialNumber"
              data-cy="serialNumber"
              :class="{ valid: !v$.serialNumber.$invalid, invalid: v$.serialNumber.$invalid }"
              v-model="v$.serialNumber.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-memo">{{ t$('ocmmsApp.equipment.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="equipment-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-manufactureDate">{{ t$('ocmmsApp.equipment.manufactureDate') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="equipment-manufactureDate"
                  v-model="v$.manufactureDate.$model"
                  name="manufactureDate"
                  class="form-control"
                  :locale="currentLanguage"
                  button-only
                  today-button
                  reset-button
                  close-button
                >
                </b-form-datepicker>
              </b-input-group-prepend>
              <b-form-input
                id="equipment-manufactureDate"
                data-cy="manufactureDate"
                type="text"
                class="form-control"
                name="manufactureDate"
                :class="{ valid: !v$.manufactureDate.$invalid, invalid: v$.manufactureDate.$invalid }"
                v-model="v$.manufactureDate.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-dimension">{{ t$('ocmmsApp.equipment.dimension') }}</label>
            <input
              type="text"
              class="form-control"
              name="dimension"
              id="equipment-dimension"
              data-cy="dimension"
              :class="{ valid: !v$.dimension.$invalid, invalid: v$.dimension.$invalid }"
              v-model="v$.dimension.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-grossWeight">{{ t$('ocmmsApp.equipment.grossWeight') }}</label>
            <input
              type="text"
              class="form-control"
              name="grossWeight"
              id="equipment-grossWeight"
              data-cy="grossWeight"
              :class="{ valid: !v$.grossWeight.$invalid, invalid: v$.grossWeight.$invalid }"
              v-model="v$.grossWeight.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-onServiceDate">{{ t$('ocmmsApp.equipment.onServiceDate') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="equipment-onServiceDate"
                  v-model="v$.onServiceDate.$model"
                  name="onServiceDate"
                  class="form-control"
                  :locale="currentLanguage"
                  button-only
                  today-button
                  reset-button
                  close-button
                >
                </b-form-datepicker>
              </b-input-group-prepend>
              <b-form-input
                id="equipment-onServiceDate"
                data-cy="onServiceDate"
                type="text"
                class="form-control"
                name="onServiceDate"
                :class="{ valid: !v$.onServiceDate.$invalid, invalid: v$.onServiceDate.$invalid }"
                v-model="v$.onServiceDate.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="ehssCritical"
              id="equipment-ehssCritical"
              data-cy="ehssCritical"
              :class="{ valid: !v$.ehssCritical.$invalid, invalid: v$.ehssCritical.$invalid }"
              v-model="v$.ehssCritical.$model"
            />
            <label class="form-check-label" for="equipment-ehssCritical">{{ t$('ocmmsApp.equipment.ehssCritical') }}</label>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="regulatory"
              id="equipment-regulatory"
              data-cy="regulatory"
              :class="{ valid: !v$.regulatory.$invalid, invalid: v$.regulatory.$invalid }"
              v-model="v$.regulatory.$model"
            />
            <label class="form-check-label" for="equipment-regulatory">{{ t$('ocmmsApp.equipment.regulatory') }}</label>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-warrantyStartDate">{{ t$('ocmmsApp.equipment.warrantyStartDate') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="equipment-warrantyStartDate"
                  v-model="v$.warrantyStartDate.$model"
                  name="warrantyStartDate"
                  class="form-control"
                  :locale="currentLanguage"
                  button-only
                  today-button
                  reset-button
                  close-button
                >
                </b-form-datepicker>
              </b-input-group-prepend>
              <b-form-input
                id="equipment-warrantyStartDate"
                data-cy="warrantyStartDate"
                type="text"
                class="form-control"
                name="warrantyStartDate"
                :class="{ valid: !v$.warrantyStartDate.$invalid, invalid: v$.warrantyStartDate.$invalid }"
                v-model="v$.warrantyStartDate.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-warrantyEndDate">{{ t$('ocmmsApp.equipment.warrantyEndDate') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="equipment-warrantyEndDate"
                  v-model="v$.warrantyEndDate.$model"
                  name="warrantyEndDate"
                  class="form-control"
                  :locale="currentLanguage"
                  button-only
                  today-button
                  reset-button
                  close-button
                >
                </b-form-datepicker>
              </b-input-group-prepend>
              <b-form-input
                id="equipment-warrantyEndDate"
                data-cy="warrantyEndDate"
                type="text"
                class="form-control"
                name="warrantyEndDate"
                :class="{ valid: !v$.warrantyEndDate.$invalid, invalid: v$.warrantyEndDate.$invalid }"
                v-model="v$.warrantyEndDate.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-disposedDate">{{ t$('ocmmsApp.equipment.disposedDate') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="equipment-disposedDate"
                  v-model="v$.disposedDate.$model"
                  name="disposedDate"
                  class="form-control"
                  :locale="currentLanguage"
                  button-only
                  today-button
                  reset-button
                  close-button
                >
                </b-form-datepicker>
              </b-input-group-prepend>
              <b-form-input
                id="equipment-disposedDate"
                data-cy="disposedDate"
                type="text"
                class="form-control"
                name="disposedDate"
                :class="{ valid: !v$.disposedDate.$invalid, invalid: v$.disposedDate.$invalid }"
                v-model="v$.disposedDate.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-createdBy">{{ t$('ocmmsApp.equipment.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="equipment-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-createdDate">{{ t$('ocmmsApp.equipment.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="equipment-createdDate"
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
            <label class="form-control-label" for="equipment-lastModifiedBy">{{ t$('ocmmsApp.equipment.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="equipment-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-lastModifiedDate">{{ t$('ocmmsApp.equipment.lastModifiedDate') }}</label>
            <div class="d-flex">
              <input
                id="equipment-lastModifiedDate"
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
            <label class="form-control-label" for="equipment">{{ t$('ocmmsApp.equipment.manufacturer') }}</label>
            <select
              class="form-select"
              id="equipment-manufacturer"
              data-cy="manufacturer"
              name="manufacturer"
              v-model="equipment.manufacturer"
            >
              <option :value="null"></option>
              <option
                :value="
                  equipment.manufacturer && organizationOption.id === equipment.manufacturer.id
                    ? equipment.manufacturer
                    : organizationOption
                "
                v-for="organizationOption in organizations"
                :key="organizationOption.id"
              >
                {{ organizationOption.orgName }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('ocmmsApp.equipment.plantSection') }}</label>
            <select
              class="form-select"
              id="equipment-plantSection"
              data-cy="plantSection"
              name="plantSection"
              v-model="equipment.plantSection"
            >
              <option :value="null"></option>
              <option
                :value="
                  equipment.plantSection && plantSectionOption.id === equipment.plantSection.id
                    ? equipment.plantSection
                    : plantSectionOption
                "
                v-for="plantSectionOption in plantSections"
                :key="plantSectionOption.id"
              >
                {{ plantSectionOption.code }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('ocmmsApp.equipment.equipmentCategory') }}</label>
            <select
              class="form-select"
              id="equipment-equipmentCategory"
              data-cy="equipmentCategory"
              name="equipmentCategory"
              v-model="equipment.equipmentCategory"
            >
              <option :value="null"></option>
              <option
                :value="
                  equipment.equipmentCategory && equipmentCategoryOption.id === equipment.equipmentCategory.id
                    ? equipment.equipmentCategory
                    : equipmentCategoryOption
                "
                v-for="equipmentCategoryOption in equipmentCategories"
                :key="equipmentCategoryOption.id"
              >
                {{ equipmentCategoryOption.code }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('ocmmsApp.equipment.equipmentType') }}</label>
            <select
              class="form-select"
              id="equipment-equipmentType"
              data-cy="equipmentType"
              name="equipmentType"
              v-model="equipment.equipmentType"
            >
              <option :value="null"></option>
              <option
                :value="
                  equipment.equipmentType && equipmentTypeOption.id === equipment.equipmentType.id
                    ? equipment.equipmentType
                    : equipmentTypeOption
                "
                v-for="equipmentTypeOption in equipmentTypes"
                :key="equipmentTypeOption.id"
              >
                {{ equipmentTypeOption.code }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('ocmmsApp.equipment.plantLocation') }}</label>
            <select
              class="form-select"
              id="equipment-plantLocation"
              data-cy="plantLocation"
              name="plantLocation"
              v-model="equipment.plantLocation"
            >
              <option :value="null"></option>
              <option
                :value="
                  equipment.plantLocation && plantLocationOption.id === equipment.plantLocation.id
                    ? equipment.plantLocation
                    : plantLocationOption
                "
                v-for="plantLocationOption in plantLocations"
                :key="plantLocationOption.id"
              >
                {{ plantLocationOption.code }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('ocmmsApp.equipment.weightUom') }}</label>
            <select class="form-select" id="equipment-weightUom" data-cy="weightUom" name="weightUom" v-model="equipment.weightUom">
              <option :value="null"></option>
              <option
                :value="
                  equipment.weightUom && unitOfMeasureOption.id === equipment.weightUom.id ? equipment.weightUom : unitOfMeasureOption
                "
                v-for="unitOfMeasureOption in unitOfMeasures"
                :key="unitOfMeasureOption.id"
              >
                {{ unitOfMeasureOption.measurement }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('ocmmsApp.equipment.procurementInformation') }}</label>
            <select
              class="form-select"
              id="equipment-procurementInformation"
              data-cy="procurementInformation"
              name="procurementInformation"
              v-model="equipment.procurementInformation"
            >
              <option :value="null"></option>
              <option
                :value="
                  equipment.procurementInformation && procurementInformationOption.id === equipment.procurementInformation.id
                    ? equipment.procurementInformation
                    : procurementInformationOption
                "
                v-for="procurementInformationOption in procurementInformations"
                :key="procurementInformationOption.id"
              >
                {{ procurementInformationOption.purchaseOrder }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('ocmmsApp.equipment.ehssCriticalType') }}</label>
            <select
              class="form-select"
              id="equipment-ehssCriticalType"
              data-cy="ehssCriticalType"
              name="ehssCriticalType"
              v-model="equipment.ehssCriticalType"
            >
              <option :value="null"></option>
              <option
                :value="
                  equipment.ehssCriticalType && ehssCriticalTypeOption.id === equipment.ehssCriticalType.id
                    ? equipment.ehssCriticalType
                    : ehssCriticalTypeOption
                "
                v-for="ehssCriticalTypeOption in ehssCriticalTypes"
                :key="ehssCriticalTypeOption.id"
              >
                {{ ehssCriticalTypeOption.code }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('ocmmsApp.equipment.regulatoryType') }}</label>
            <select
              class="form-select"
              id="equipment-regulatoryType"
              data-cy="regulatoryType"
              name="regulatoryType"
              v-model="equipment.regulatoryType"
            >
              <option :value="null"></option>
              <option
                :value="
                  equipment.regulatoryType && regulatoryTypeOption.id === equipment.regulatoryType.id
                    ? equipment.regulatoryType
                    : regulatoryTypeOption
                "
                v-for="regulatoryTypeOption in regulatoryTypes"
                :key="regulatoryTypeOption.id"
              >
                {{ regulatoryTypeOption.code }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('ocmmsApp.equipment.equipmentStatus') }}</label>
            <select
              class="form-select"
              id="equipment-equipmentStatus"
              data-cy="equipmentStatus"
              name="equipmentStatus"
              v-model="equipment.equipmentStatus"
            >
              <option :value="null"></option>
              <option
                :value="
                  equipment.equipmentStatus && equipmentStatusOption.id === equipment.equipmentStatus.id
                    ? equipment.equipmentStatus
                    : equipmentStatusOption
                "
                v-for="equipmentStatusOption in equipmentStatuses"
                :key="equipmentStatusOption.id"
              >
                {{ equipmentStatusOption.code }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('ocmmsApp.equipment.owner') }}</label>
            <select class="form-select" id="equipment-owner" data-cy="owner" name="owner" v-model="equipment.owner">
              <option :value="null"></option>
              <option
                :value="equipment.owner && organizationMemberOption.id === equipment.owner.id ? equipment.owner : organizationMemberOption"
                v-for="organizationMemberOption in organizationMembers"
                :key="organizationMemberOption.id"
              >
                {{ organizationMemberOption.fullName }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('ocmmsApp.equipment.fixedAsset') }}</label>
            <select class="form-select" id="equipment-fixedAsset" data-cy="fixedAsset" name="fixedAsset" v-model="equipment.fixedAsset">
              <option :value="null"></option>
              <option
                :value="equipment.fixedAsset && fixedAssetOption.id === equipment.fixedAsset.id ? equipment.fixedAsset : fixedAssetOption"
                v-for="fixedAssetOption in fixedAssets"
                :key="fixedAssetOption.id"
              >
                {{ fixedAssetOption.assetCode }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('ocmmsApp.equipment.materialInventory') }}</label>
            <select
              class="form-select"
              id="equipment-materialInventory"
              data-cy="materialInventory"
              name="materialInventory"
              v-model="equipment.materialInventory"
            >
              <option :value="null"></option>
              <option
                :value="
                  equipment.materialInventory && materialInventoryOption.id === equipment.materialInventory.id
                    ? equipment.materialInventory
                    : materialInventoryOption
                "
                v-for="materialInventoryOption in materialInventories"
                :key="materialInventoryOption.id"
              >
                {{ materialInventoryOption.code }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label for="equipment">{{ t$('ocmmsApp.equipment.workTask') }}</label>
            <select
              class="form-select"
              id="equipment-workTasks"
              data-cy="workTask"
              multiple
              name="workTask"
              v-if="equipment.workTasks !== undefined"
              v-model="equipment.workTasks"
            >
              <option
                :value="getSelected(equipment.workTasks, workTaskOption, 'id')"
                v-for="workTaskOption in workTasks"
                :key="workTaskOption.id"
              >
                {{ workTaskOption.id }}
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
<script lang="ts" src="./equipment-update.component.ts"></script>
