<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.fixedAsset.home.createOrEditLabel" data-cy="FixedAssetCreateUpdateHeading">
          {{ t$('ocmmsApp.fixedAsset.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="fixedAsset.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="fixedAsset.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-assetCode">{{ t$('ocmmsApp.fixedAsset.assetCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="assetCode"
              id="fixed-asset-assetCode"
              data-cy="assetCode"
              :class="{ valid: !v$.assetCode.$invalid, invalid: v$.assetCode.$invalid }"
              v-model="v$.assetCode.$model"
              required
            />
            <div v-if="v$.assetCode.$anyDirty && v$.assetCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.assetCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-description">{{ t$('ocmmsApp.fixedAsset.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="fixed-asset-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-localDescription">{{ t$('ocmmsApp.fixedAsset.localDescription') }}</label>
            <input
              type="text"
              class="form-control"
              name="localDescription"
              id="fixed-asset-localDescription"
              data-cy="localDescription"
              :class="{ valid: !v$.localDescription.$invalid, invalid: v$.localDescription.$invalid }"
              v-model="v$.localDescription.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-acquiredDate">{{ t$('ocmmsApp.fixedAsset.acquiredDate') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="fixed-asset-acquiredDate"
                  v-model="v$.acquiredDate.$model"
                  name="acquiredDate"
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
                id="fixed-asset-acquiredDate"
                data-cy="acquiredDate"
                type="text"
                class="form-control"
                name="acquiredDate"
                :class="{ valid: !v$.acquiredDate.$invalid, invalid: v$.acquiredDate.$invalid }"
                v-model="v$.acquiredDate.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-capitalizedDate">{{ t$('ocmmsApp.fixedAsset.capitalizedDate') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="fixed-asset-capitalizedDate"
                  v-model="v$.capitalizedDate.$model"
                  name="capitalizedDate"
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
                id="fixed-asset-capitalizedDate"
                data-cy="capitalizedDate"
                type="text"
                class="form-control"
                name="capitalizedDate"
                :class="{ valid: !v$.capitalizedDate.$invalid, invalid: v$.capitalizedDate.$invalid }"
                v-model="v$.capitalizedDate.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-capitalizedValue">{{ t$('ocmmsApp.fixedAsset.capitalizedValue') }}</label>
            <input
              type="number"
              class="form-control"
              name="capitalizedValue"
              id="fixed-asset-capitalizedValue"
              data-cy="capitalizedValue"
              :class="{ valid: !v$.capitalizedValue.$invalid, invalid: v$.capitalizedValue.$invalid }"
              v-model.number="v$.capitalizedValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-depreciationYear">{{ t$('ocmmsApp.fixedAsset.depreciationYear') }}</label>
            <input
              type="number"
              class="form-control"
              name="depreciationYear"
              id="fixed-asset-depreciationYear"
              data-cy="depreciationYear"
              :class="{ valid: !v$.depreciationYear.$invalid, invalid: v$.depreciationYear.$invalid }"
              v-model.number="v$.depreciationYear.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-projectNumber">{{ t$('ocmmsApp.fixedAsset.projectNumber') }}</label>
            <input
              type="text"
              class="form-control"
              name="projectNumber"
              id="fixed-asset-projectNumber"
              data-cy="projectNumber"
              :class="{ valid: !v$.projectNumber.$invalid, invalid: v$.projectNumber.$invalid }"
              v-model="v$.projectNumber.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-contract">{{ t$('ocmmsApp.fixedAsset.contract') }}</label>
            <input
              type="text"
              class="form-control"
              name="contract"
              id="fixed-asset-contract"
              data-cy="contract"
              :class="{ valid: !v$.contract.$invalid, invalid: v$.contract.$invalid }"
              v-model="v$.contract.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-department">{{ t$('ocmmsApp.fixedAsset.department') }}</label>
            <input
              type="text"
              class="form-control"
              name="department"
              id="fixed-asset-department"
              data-cy="department"
              :class="{ valid: !v$.department.$invalid, invalid: v$.department.$invalid }"
              v-model="v$.department.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-location">{{ t$('ocmmsApp.fixedAsset.location') }}</label>
            <input
              type="text"
              class="form-control"
              name="location"
              id="fixed-asset-location"
              data-cy="location"
              :class="{ valid: !v$.location.$invalid, invalid: v$.location.$invalid }"
              v-model="v$.location.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-room">{{ t$('ocmmsApp.fixedAsset.room') }}</label>
            <input
              type="text"
              class="form-control"
              name="room"
              id="fixed-asset-room"
              data-cy="room"
              :class="{ valid: !v$.room.$invalid, invalid: v$.room.$invalid }"
              v-model="v$.room.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-memo">{{ t$('ocmmsApp.fixedAsset.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="fixed-asset-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-disposedDate">{{ t$('ocmmsApp.fixedAsset.disposedDate') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="fixed-asset-disposedDate"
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
                id="fixed-asset-disposedDate"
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
            <label class="form-control-label" for="fixed-asset-createdBy">{{ t$('ocmmsApp.fixedAsset.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="fixed-asset-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-createdDate">{{ t$('ocmmsApp.fixedAsset.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="fixed-asset-createdDate"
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
            <label class="form-control-label" for="fixed-asset-lastModifiedBy">{{ t$('ocmmsApp.fixedAsset.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="fixed-asset-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-lastModifiedDate">{{ t$('ocmmsApp.fixedAsset.lastModifiedDate') }}</label>
            <div class="d-flex">
              <input
                id="fixed-asset-lastModifiedDate"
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
            <label class="form-control-label" for="fixed-asset">{{ t$('ocmmsApp.fixedAsset.assetStatus') }}</label>
            <select
              class="form-select"
              id="fixed-asset-assetStatus"
              data-cy="assetStatus"
              name="assetStatus"
              v-model="fixedAsset.assetStatus"
            >
              <option :value="null"></option>
              <option
                :value="
                  fixedAsset.assetStatus && assetStatusOption.id === fixedAsset.assetStatus.id ? fixedAsset.assetStatus : assetStatusOption
                "
                v-for="assetStatusOption in assetStatuses"
                :key="assetStatusOption.id"
              >
                {{ assetStatusOption.description }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset">{{ t$('ocmmsApp.fixedAsset.assetType') }}</label>
            <select class="form-select" id="fixed-asset-assetType" data-cy="assetType" name="assetType" v-model="fixedAsset.assetType">
              <option :value="null"></option>
              <option
                :value="fixedAsset.assetType && assetTypeOption.id === fixedAsset.assetType.id ? fixedAsset.assetType : assetTypeOption"
                v-for="assetTypeOption in assetTypes"
                :key="assetTypeOption.id"
              >
                {{ assetTypeOption.description }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset">{{ t$('ocmmsApp.fixedAsset.organization') }}</label>
            <select
              class="form-select"
              id="fixed-asset-organization"
              data-cy="organization"
              name="organization"
              v-model="fixedAsset.organization"
            >
              <option :value="null"></option>
              <option
                :value="
                  fixedAsset.organization && organizationOption.id === fixedAsset.organization.id
                    ? fixedAsset.organization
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
            <label class="form-control-label" for="fixed-asset">{{ t$('ocmmsApp.fixedAsset.focalPoint') }}</label>
            <select class="form-select" id="fixed-asset-focalPoint" data-cy="focalPoint" name="focalPoint" v-model="fixedAsset.focalPoint">
              <option :value="null"></option>
              <option
                :value="
                  fixedAsset.focalPoint && organizationMemberOption.id === fixedAsset.focalPoint.id
                    ? fixedAsset.focalPoint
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
            <label class="form-control-label" for="fixed-asset">{{ t$('ocmmsApp.fixedAsset.capitalizedCurrency') }}</label>
            <select
              class="form-select"
              id="fixed-asset-capitalizedCurrency"
              data-cy="capitalizedCurrency"
              name="capitalizedCurrency"
              v-model="fixedAsset.capitalizedCurrency"
            >
              <option :value="null"></option>
              <option
                :value="
                  fixedAsset.capitalizedCurrency && currencyOption.id === fixedAsset.capitalizedCurrency.id
                    ? fixedAsset.capitalizedCurrency
                    : currencyOption
                "
                v-for="currencyOption in currencies"
                :key="currencyOption.id"
              >
                {{ currencyOption.code }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset">{{ t$('ocmmsApp.fixedAsset.costCenter') }}</label>
            <select class="form-select" id="fixed-asset-costCenter" data-cy="costCenter" name="costCenter" v-model="fixedAsset.costCenter">
              <option :value="null"></option>
              <option
                :value="
                  fixedAsset.costCenter && costCenterOption.id === fixedAsset.costCenter.id ? fixedAsset.costCenter : costCenterOption
                "
                v-for="costCenterOption in costCenters"
                :key="costCenterOption.id"
              >
                {{ costCenterOption.description }}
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
<script lang="ts" src="./fixed-asset-update.component.ts"></script>
