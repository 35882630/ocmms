<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.fixedAssetInventoryItem.home.createOrEditLabel" data-cy="FixedAssetInventoryItemCreateUpdateHeading">
          {{ t$('ocmmsApp.fixedAssetInventoryItem.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="fixedAssetInventoryItem.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="fixedAssetInventoryItem.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-item-lineNumber">{{
              t$('ocmmsApp.fixedAssetInventoryItem.lineNumber')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="lineNumber"
              id="fixed-asset-inventory-item-lineNumber"
              data-cy="lineNumber"
              :class="{ valid: !v$.lineNumber.$invalid, invalid: v$.lineNumber.$invalid }"
              v-model.number="v$.lineNumber.$model"
              required
            />
            <div v-if="v$.lineNumber.$anyDirty && v$.lineNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.lineNumber.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-item-resultStatus">{{
              t$('ocmmsApp.fixedAssetInventoryItem.resultStatus')
            }}</label>
            <select
              class="form-select"
              name="resultStatus"
              :class="{ valid: !v$.resultStatus.$invalid, invalid: v$.resultStatus.$invalid }"
              v-model="v$.resultStatus.$model"
              id="fixed-asset-inventory-item-resultStatus"
              data-cy="resultStatus"
              required
            >
              <option
                v-for="fixedAssetInventoryResult in fixedAssetInventoryResultValues"
                :key="fixedAssetInventoryResult"
                :value="fixedAssetInventoryResult"
                :label="t$('ocmmsApp.FixedAssetInventoryResult.' + fixedAssetInventoryResult)"
              >
                {{ fixedAssetInventoryResult }}
              </option>
            </select>
            <div v-if="v$.resultStatus.$anyDirty && v$.resultStatus.$invalid">
              <small class="form-text text-danger" v-for="error of v$.resultStatus.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-item-inventoryMethod">{{
              t$('ocmmsApp.fixedAssetInventoryItem.inventoryMethod')
            }}</label>
            <select
              class="form-select"
              name="inventoryMethod"
              :class="{ valid: !v$.inventoryMethod.$invalid, invalid: v$.inventoryMethod.$invalid }"
              v-model="v$.inventoryMethod.$model"
              id="fixed-asset-inventory-item-inventoryMethod"
              data-cy="inventoryMethod"
              required
            >
              <option
                v-for="fixedAssetInventoryMethod in fixedAssetInventoryMethodValues"
                :key="fixedAssetInventoryMethod"
                :value="fixedAssetInventoryMethod"
                :label="t$('ocmmsApp.FixedAssetInventoryMethod.' + fixedAssetInventoryMethod)"
              >
                {{ fixedAssetInventoryMethod }}
              </option>
            </select>
            <div v-if="v$.inventoryMethod.$anyDirty && v$.inventoryMethod.$invalid">
              <small class="form-text text-danger" v-for="error of v$.inventoryMethod.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-item-expectedDepartment">{{
              t$('ocmmsApp.fixedAssetInventoryItem.expectedDepartment')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="expectedDepartment"
              id="fixed-asset-inventory-item-expectedDepartment"
              data-cy="expectedDepartment"
              :class="{ valid: !v$.expectedDepartment.$invalid, invalid: v$.expectedDepartment.$invalid }"
              v-model="v$.expectedDepartment.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-item-actualDepartment">{{
              t$('ocmmsApp.fixedAssetInventoryItem.actualDepartment')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="actualDepartment"
              id="fixed-asset-inventory-item-actualDepartment"
              data-cy="actualDepartment"
              :class="{ valid: !v$.actualDepartment.$invalid, invalid: v$.actualDepartment.$invalid }"
              v-model="v$.actualDepartment.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-item-expectedLocation">{{
              t$('ocmmsApp.fixedAssetInventoryItem.expectedLocation')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="expectedLocation"
              id="fixed-asset-inventory-item-expectedLocation"
              data-cy="expectedLocation"
              :class="{ valid: !v$.expectedLocation.$invalid, invalid: v$.expectedLocation.$invalid }"
              v-model="v$.expectedLocation.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-item-actualLocation">{{
              t$('ocmmsApp.fixedAssetInventoryItem.actualLocation')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="actualLocation"
              id="fixed-asset-inventory-item-actualLocation"
              data-cy="actualLocation"
              :class="{ valid: !v$.actualLocation.$invalid, invalid: v$.actualLocation.$invalid }"
              v-model="v$.actualLocation.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-item-expectedRoom">{{
              t$('ocmmsApp.fixedAssetInventoryItem.expectedRoom')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="expectedRoom"
              id="fixed-asset-inventory-item-expectedRoom"
              data-cy="expectedRoom"
              :class="{ valid: !v$.expectedRoom.$invalid, invalid: v$.expectedRoom.$invalid }"
              v-model="v$.expectedRoom.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-item-actualRoom">{{
              t$('ocmmsApp.fixedAssetInventoryItem.actualRoom')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="actualRoom"
              id="fixed-asset-inventory-item-actualRoom"
              data-cy="actualRoom"
              :class="{ valid: !v$.actualRoom.$invalid, invalid: v$.actualRoom.$invalid }"
              v-model="v$.actualRoom.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-item-expectedCustodian">{{
              t$('ocmmsApp.fixedAssetInventoryItem.expectedCustodian')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="expectedCustodian"
              id="fixed-asset-inventory-item-expectedCustodian"
              data-cy="expectedCustodian"
              :class="{ valid: !v$.expectedCustodian.$invalid, invalid: v$.expectedCustodian.$invalid }"
              v-model="v$.expectedCustodian.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-item-actualCustodian">{{
              t$('ocmmsApp.fixedAssetInventoryItem.actualCustodian')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="actualCustodian"
              id="fixed-asset-inventory-item-actualCustodian"
              data-cy="actualCustodian"
              :class="{ valid: !v$.actualCustodian.$invalid, invalid: v$.actualCustodian.$invalid }"
              v-model="v$.actualCustodian.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-item-expectedAssetStatus">{{
              t$('ocmmsApp.fixedAssetInventoryItem.expectedAssetStatus')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="expectedAssetStatus"
              id="fixed-asset-inventory-item-expectedAssetStatus"
              data-cy="expectedAssetStatus"
              :class="{ valid: !v$.expectedAssetStatus.$invalid, invalid: v$.expectedAssetStatus.$invalid }"
              v-model="v$.expectedAssetStatus.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-item-observedAssetCode">{{
              t$('ocmmsApp.fixedAssetInventoryItem.observedAssetCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="observedAssetCode"
              id="fixed-asset-inventory-item-observedAssetCode"
              data-cy="observedAssetCode"
              :class="{ valid: !v$.observedAssetCode.$invalid, invalid: v$.observedAssetCode.$invalid }"
              v-model="v$.observedAssetCode.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-item-observedDescription">{{
              t$('ocmmsApp.fixedAssetInventoryItem.observedDescription')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="observedDescription"
              id="fixed-asset-inventory-item-observedDescription"
              data-cy="observedDescription"
              :class="{ valid: !v$.observedDescription.$invalid, invalid: v$.observedDescription.$invalid }"
              v-model="v$.observedDescription.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-item-observedSerialNumber">{{
              t$('ocmmsApp.fixedAssetInventoryItem.observedSerialNumber')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="observedSerialNumber"
              id="fixed-asset-inventory-item-observedSerialNumber"
              data-cy="observedSerialNumber"
              :class="{ valid: !v$.observedSerialNumber.$invalid, invalid: v$.observedSerialNumber.$invalid }"
              v-model="v$.observedSerialNumber.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-item-observedCondition">{{
              t$('ocmmsApp.fixedAssetInventoryItem.observedCondition')
            }}</label>
            <select
              class="form-select"
              name="observedCondition"
              :class="{ valid: !v$.observedCondition.$invalid, invalid: v$.observedCondition.$invalid }"
              v-model="v$.observedCondition.$model"
              id="fixed-asset-inventory-item-observedCondition"
              data-cy="observedCondition"
            >
              <option
                v-for="fixedAssetObservedCondition in fixedAssetObservedConditionValues"
                :key="fixedAssetObservedCondition"
                :value="fixedAssetObservedCondition"
                :label="t$('ocmmsApp.FixedAssetObservedCondition.' + fixedAssetObservedCondition)"
              >
                {{ fixedAssetObservedCondition }}
              </option>
            </select>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="locationMatches"
              id="fixed-asset-inventory-item-locationMatches"
              data-cy="locationMatches"
              :class="{ valid: !v$.locationMatches.$invalid, invalid: v$.locationMatches.$invalid }"
              v-model="v$.locationMatches.$model"
            />
            <label class="form-check-label" for="fixed-asset-inventory-item-locationMatches">{{
              t$('ocmmsApp.fixedAssetInventoryItem.locationMatches')
            }}</label>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="custodianMatches"
              id="fixed-asset-inventory-item-custodianMatches"
              data-cy="custodianMatches"
              :class="{ valid: !v$.custodianMatches.$invalid, invalid: v$.custodianMatches.$invalid }"
              v-model="v$.custodianMatches.$model"
            />
            <label class="form-check-label" for="fixed-asset-inventory-item-custodianMatches">{{
              t$('ocmmsApp.fixedAssetInventoryItem.custodianMatches')
            }}</label>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="conditionMatches"
              id="fixed-asset-inventory-item-conditionMatches"
              data-cy="conditionMatches"
              :class="{ valid: !v$.conditionMatches.$invalid, invalid: v$.conditionMatches.$invalid }"
              v-model="v$.conditionMatches.$model"
            />
            <label class="form-check-label" for="fixed-asset-inventory-item-conditionMatches">{{
              t$('ocmmsApp.fixedAssetInventoryItem.conditionMatches')
            }}</label>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="tagVerified"
              id="fixed-asset-inventory-item-tagVerified"
              data-cy="tagVerified"
              :class="{ valid: !v$.tagVerified.$invalid, invalid: v$.tagVerified.$invalid }"
              v-model="v$.tagVerified.$model"
            />
            <label class="form-check-label" for="fixed-asset-inventory-item-tagVerified">{{
              t$('ocmmsApp.fixedAssetInventoryItem.tagVerified')
            }}</label>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-item-countedAt">{{
              t$('ocmmsApp.fixedAssetInventoryItem.countedAt')
            }}</label>
            <div class="d-flex">
              <input
                id="fixed-asset-inventory-item-countedAt"
                data-cy="countedAt"
                type="datetime-local"
                class="form-control"
                name="countedAt"
                :class="{ valid: !v$.countedAt.$invalid, invalid: v$.countedAt.$invalid }"
                :value="convertDateTimeFromServer(v$.countedAt.$model)"
                @change="updateZonedDateTimeField('countedAt', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-item-notes">{{
              t$('ocmmsApp.fixedAssetInventoryItem.notes')
            }}</label>
            <textarea
              class="form-control"
              name="notes"
              id="fixed-asset-inventory-item-notes"
              data-cy="notes"
              :class="{ valid: !v$.notes.$invalid, invalid: v$.notes.$invalid }"
              v-model="v$.notes.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-item-createdBy">{{
              t$('ocmmsApp.fixedAssetInventoryItem.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="fixed-asset-inventory-item-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-item-createdDate">{{
              t$('ocmmsApp.fixedAssetInventoryItem.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="fixed-asset-inventory-item-createdDate"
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
            <label class="form-control-label" for="fixed-asset-inventory-item-lastModifiedBy">{{
              t$('ocmmsApp.fixedAssetInventoryItem.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="fixed-asset-inventory-item-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-item-lastModifiedDate">{{
              t$('ocmmsApp.fixedAssetInventoryItem.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="fixed-asset-inventory-item-lastModifiedDate"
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
            <label class="form-control-label" for="fixed-asset-inventory-item">{{
              t$('ocmmsApp.fixedAssetInventoryItem.inventory')
            }}</label>
            <select
              class="form-select"
              id="fixed-asset-inventory-item-inventory"
              data-cy="inventory"
              name="inventory"
              v-model="fixedAssetInventoryItem.inventory"
              required
            >
              <option v-if="!fixedAssetInventoryItem.inventory" :value="null" selected></option>
              <option
                :value="
                  fixedAssetInventoryItem.inventory && fixedAssetInventoryOption.id === fixedAssetInventoryItem.inventory.id
                    ? fixedAssetInventoryItem.inventory
                    : fixedAssetInventoryOption
                "
                v-for="fixedAssetInventoryOption in fixedAssetInventories"
                :key="fixedAssetInventoryOption.id"
              >
                {{ fixedAssetInventoryOption.inventoryCode }}
              </option>
            </select>
          </div>
          <div v-if="v$.inventory.$anyDirty && v$.inventory.$invalid">
            <small class="form-text text-danger" v-for="error of v$.inventory.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-item">{{
              t$('ocmmsApp.fixedAssetInventoryItem.fixedAsset')
            }}</label>
            <select
              class="form-select"
              id="fixed-asset-inventory-item-fixedAsset"
              data-cy="fixedAsset"
              name="fixedAsset"
              v-model="fixedAssetInventoryItem.fixedAsset"
            >
              <option :value="null"></option>
              <option
                :value="
                  fixedAssetInventoryItem.fixedAsset && fixedAssetOption.id === fixedAssetInventoryItem.fixedAsset.id
                    ? fixedAssetInventoryItem.fixedAsset
                    : fixedAssetOption
                "
                v-for="fixedAssetOption in fixedAssets"
                :key="fixedAssetOption.id"
              >
                {{ fixedAssetOption.assetCode }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset-inventory-item">{{
              t$('ocmmsApp.fixedAssetInventoryItem.countedBy')
            }}</label>
            <select
              class="form-select"
              id="fixed-asset-inventory-item-countedBy"
              data-cy="countedBy"
              name="countedBy"
              v-model="fixedAssetInventoryItem.countedBy"
            >
              <option :value="null"></option>
              <option
                :value="
                  fixedAssetInventoryItem.countedBy && organizationMemberOption.id === fixedAssetInventoryItem.countedBy.id
                    ? fixedAssetInventoryItem.countedBy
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
            <label class="form-control-label" for="fixed-asset-inventory-item">{{ t$('ocmmsApp.fixedAssetInventoryItem.rfidTag') }}</label>
            <select
              class="form-select"
              id="fixed-asset-inventory-item-rfidTag"
              data-cy="rfidTag"
              name="rfidTag"
              v-model="fixedAssetInventoryItem.rfidTag"
            >
              <option :value="null"></option>
              <option
                :value="
                  fixedAssetInventoryItem.rfidTag && rfidTagOption.id === fixedAssetInventoryItem.rfidTag.id
                    ? fixedAssetInventoryItem.rfidTag
                    : rfidTagOption
                "
                v-for="rfidTagOption in rfidTags"
                :key="rfidTagOption.id"
              >
                {{ rfidTagOption.tagUid }}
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
<script lang="ts" src="./fixed-asset-inventory-item-update.component.ts"></script>
