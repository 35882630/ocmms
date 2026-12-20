<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.fixedAssetInventory.home.createOrEditLabel" data-cy="FixedAssetInventoryCreateUpdateHeading">
          {{ t$('ocmmsApp.fixedAssetInventory.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="fixedAssetInventory.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="fixedAssetInventory.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-inventoryCode">{{
              t$('ocmmsApp.fixedAssetInventory.inventoryCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="inventoryCode"
              id="fixed-asset-inventory-inventoryCode"
              data-cy="inventoryCode"
              :class="{ valid: !v$.inventoryCode.$invalid, invalid: v$.inventoryCode.$invalid }"
              v-model="v$.inventoryCode.$model"
              required
            />
            <div v-if="v$.inventoryCode.$anyDirty && v$.inventoryCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.inventoryCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-name">{{ t$('ocmmsApp.fixedAssetInventory.name') }}</label>
            <input
              type="text"
              class="form-control"
              name="name"
              id="fixed-asset-inventory-name"
              data-cy="name"
              :class="{ valid: !v$.name.$invalid, invalid: v$.name.$invalid }"
              v-model="v$.name.$model"
              required
            />
            <div v-if="v$.name.$anyDirty && v$.name.$invalid">
              <small class="form-text text-danger" v-for="error of v$.name.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-inventoryType">{{
              t$('ocmmsApp.fixedAssetInventory.inventoryType')
            }}</label>
            <select
              class="form-select"
              name="inventoryType"
              :class="{ valid: !v$.inventoryType.$invalid, invalid: v$.inventoryType.$invalid }"
              v-model="v$.inventoryType.$model"
              id="fixed-asset-inventory-inventoryType"
              data-cy="inventoryType"
              required
            >
              <option
                v-for="fixedAssetInventoryType in fixedAssetInventoryTypeValues"
                :key="fixedAssetInventoryType"
                :value="fixedAssetInventoryType"
                :label="t$('ocmmsApp.FixedAssetInventoryType.' + fixedAssetInventoryType)"
              >
                {{ fixedAssetInventoryType }}
              </option>
            </select>
            <div v-if="v$.inventoryType.$anyDirty && v$.inventoryType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.inventoryType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-status">{{ t$('ocmmsApp.fixedAssetInventory.status') }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="fixed-asset-inventory-status"
              data-cy="status"
              required
            >
              <option
                v-for="fixedAssetInventoryStatus in fixedAssetInventoryStatusValues"
                :key="fixedAssetInventoryStatus"
                :value="fixedAssetInventoryStatus"
                :label="t$('ocmmsApp.FixedAssetInventoryStatus.' + fixedAssetInventoryStatus)"
              >
                {{ fixedAssetInventoryStatus }}
              </option>
            </select>
            <div v-if="v$.status.$anyDirty && v$.status.$invalid">
              <small class="form-text text-danger" v-for="error of v$.status.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-scopeDescription">{{
              t$('ocmmsApp.fixedAssetInventory.scopeDescription')
            }}</label>
            <textarea
              class="form-control"
              name="scopeDescription"
              id="fixed-asset-inventory-scopeDescription"
              data-cy="scopeDescription"
              :class="{ valid: !v$.scopeDescription.$invalid, invalid: v$.scopeDescription.$invalid }"
              v-model="v$.scopeDescription.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-inventoryDate">{{
              t$('ocmmsApp.fixedAssetInventory.inventoryDate')
            }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="fixed-asset-inventory-inventoryDate"
                  v-model="v$.inventoryDate.$model"
                  name="inventoryDate"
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
                id="fixed-asset-inventory-inventoryDate"
                data-cy="inventoryDate"
                type="text"
                class="form-control"
                name="inventoryDate"
                :class="{ valid: !v$.inventoryDate.$invalid, invalid: v$.inventoryDate.$invalid }"
                v-model="v$.inventoryDate.$model"
                required
              />
            </b-input-group>
            <div v-if="v$.inventoryDate.$anyDirty && v$.inventoryDate.$invalid">
              <small class="form-text text-danger" v-for="error of v$.inventoryDate.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-plannedStart">{{
              t$('ocmmsApp.fixedAssetInventory.plannedStart')
            }}</label>
            <div class="d-flex">
              <input
                id="fixed-asset-inventory-plannedStart"
                data-cy="plannedStart"
                type="datetime-local"
                class="form-control"
                name="plannedStart"
                :class="{ valid: !v$.plannedStart.$invalid, invalid: v$.plannedStart.$invalid }"
                :value="convertDateTimeFromServer(v$.plannedStart.$model)"
                @change="updateZonedDateTimeField('plannedStart', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-plannedFinish">{{
              t$('ocmmsApp.fixedAssetInventory.plannedFinish')
            }}</label>
            <div class="d-flex">
              <input
                id="fixed-asset-inventory-plannedFinish"
                data-cy="plannedFinish"
                type="datetime-local"
                class="form-control"
                name="plannedFinish"
                :class="{ valid: !v$.plannedFinish.$invalid, invalid: v$.plannedFinish.$invalid }"
                :value="convertDateTimeFromServer(v$.plannedFinish.$model)"
                @change="updateZonedDateTimeField('plannedFinish', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-startedAt">{{
              t$('ocmmsApp.fixedAssetInventory.startedAt')
            }}</label>
            <div class="d-flex">
              <input
                id="fixed-asset-inventory-startedAt"
                data-cy="startedAt"
                type="datetime-local"
                class="form-control"
                name="startedAt"
                :class="{ valid: !v$.startedAt.$invalid, invalid: v$.startedAt.$invalid }"
                :value="convertDateTimeFromServer(v$.startedAt.$model)"
                @change="updateZonedDateTimeField('startedAt', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-submittedAt">{{
              t$('ocmmsApp.fixedAssetInventory.submittedAt')
            }}</label>
            <div class="d-flex">
              <input
                id="fixed-asset-inventory-submittedAt"
                data-cy="submittedAt"
                type="datetime-local"
                class="form-control"
                name="submittedAt"
                :class="{ valid: !v$.submittedAt.$invalid, invalid: v$.submittedAt.$invalid }"
                :value="convertDateTimeFromServer(v$.submittedAt.$model)"
                @change="updateZonedDateTimeField('submittedAt', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-approvedAt">{{
              t$('ocmmsApp.fixedAssetInventory.approvedAt')
            }}</label>
            <div class="d-flex">
              <input
                id="fixed-asset-inventory-approvedAt"
                data-cy="approvedAt"
                type="datetime-local"
                class="form-control"
                name="approvedAt"
                :class="{ valid: !v$.approvedAt.$invalid, invalid: v$.approvedAt.$invalid }"
                :value="convertDateTimeFromServer(v$.approvedAt.$model)"
                @change="updateZonedDateTimeField('approvedAt', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-closedAt">{{ t$('ocmmsApp.fixedAssetInventory.closedAt') }}</label>
            <div class="d-flex">
              <input
                id="fixed-asset-inventory-closedAt"
                data-cy="closedAt"
                type="datetime-local"
                class="form-control"
                name="closedAt"
                :class="{ valid: !v$.closedAt.$invalid, invalid: v$.closedAt.$invalid }"
                :value="convertDateTimeFromServer(v$.closedAt.$model)"
                @change="updateZonedDateTimeField('closedAt', $event)"
              />
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="includeDisposedAssets"
              id="fixed-asset-inventory-includeDisposedAssets"
              data-cy="includeDisposedAssets"
              :class="{ valid: !v$.includeDisposedAssets.$invalid, invalid: v$.includeDisposedAssets.$invalid }"
              v-model="v$.includeDisposedAssets.$model"
              required
            />
            <label class="form-check-label" for="fixed-asset-inventory-includeDisposedAssets">{{
              t$('ocmmsApp.fixedAssetInventory.includeDisposedAssets')
            }}</label>
            <div v-if="v$.includeDisposedAssets.$anyDirty && v$.includeDisposedAssets.$invalid">
              <small class="form-text text-danger" v-for="error of v$.includeDisposedAssets.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-memo">{{ t$('ocmmsApp.fixedAssetInventory.memo') }}</label>
            <textarea
              class="form-control"
              name="memo"
              id="fixed-asset-inventory-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-createdBy">{{
              t$('ocmmsApp.fixedAssetInventory.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="fixed-asset-inventory-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-createdDate">{{
              t$('ocmmsApp.fixedAssetInventory.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="fixed-asset-inventory-createdDate"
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
            <label class="form-control-label" for="fixed-asset-inventory-lastModifiedBy">{{
              t$('ocmmsApp.fixedAssetInventory.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="fixed-asset-inventory-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-lastModifiedDate">{{
              t$('ocmmsApp.fixedAssetInventory.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="fixed-asset-inventory-lastModifiedDate"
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
            <label class="form-control-label" for="fixed-asset-inventory">{{ t$('ocmmsApp.fixedAssetInventory.coordinator') }}</label>
            <select
              class="form-select"
              id="fixed-asset-inventory-coordinator"
              data-cy="coordinator"
              name="coordinator"
              v-model="fixedAssetInventory.coordinator"
            >
              <option :value="null"></option>
              <option
                :value="
                  fixedAssetInventory.coordinator && organizationMemberOption.id === fixedAssetInventory.coordinator.id
                    ? fixedAssetInventory.coordinator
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
            <label class="form-control-label" for="fixed-asset-inventory">{{ t$('ocmmsApp.fixedAssetInventory.approvedBy') }}</label>
            <select
              class="form-select"
              id="fixed-asset-inventory-approvedBy"
              data-cy="approvedBy"
              name="approvedBy"
              v-model="fixedAssetInventory.approvedBy"
            >
              <option :value="null"></option>
              <option
                :value="
                  fixedAssetInventory.approvedBy && organizationMemberOption.id === fixedAssetInventory.approvedBy.id
                    ? fixedAssetInventory.approvedBy
                    : organizationMemberOption
                "
                v-for="organizationMemberOption in organizationMembers"
                :key="organizationMemberOption.id"
              >
                {{ organizationMemberOption.fullName }}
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
<script lang="ts" src="./fixed-asset-inventory-update.component.ts"></script>
