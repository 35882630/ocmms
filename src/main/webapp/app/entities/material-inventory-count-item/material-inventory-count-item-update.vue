<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.materialInventoryCountItem.home.createOrEditLabel" data-cy="MaterialInventoryCountItemCreateUpdateHeading">
          {{ t$('ocmmsApp.materialInventoryCountItem.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="materialInventoryCountItem.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="materialInventoryCountItem.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-item-lineNumber">{{
              t$('ocmmsApp.materialInventoryCountItem.lineNumber')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="lineNumber"
              id="material-inventory-count-item-lineNumber"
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
            <label class="form-control-label" for="material-inventory-count-item-resultStatus">{{
              t$('ocmmsApp.materialInventoryCountItem.resultStatus')
            }}</label>
            <select
              class="form-select"
              name="resultStatus"
              :class="{ valid: !v$.resultStatus.$invalid, invalid: v$.resultStatus.$invalid }"
              v-model="v$.resultStatus.$model"
              id="material-inventory-count-item-resultStatus"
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
            <label class="form-control-label" for="material-inventory-count-item-inventoryMethod">{{
              t$('ocmmsApp.materialInventoryCountItem.inventoryMethod')
            }}</label>
            <select
              class="form-select"
              name="inventoryMethod"
              :class="{ valid: !v$.inventoryMethod.$invalid, invalid: v$.inventoryMethod.$invalid }"
              v-model="v$.inventoryMethod.$model"
              id="material-inventory-count-item-inventoryMethod"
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
            <label class="form-control-label" for="material-inventory-count-item-expectedDepartment">{{
              t$('ocmmsApp.materialInventoryCountItem.expectedDepartment')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="expectedDepartment"
              id="material-inventory-count-item-expectedDepartment"
              data-cy="expectedDepartment"
              :class="{ valid: !v$.expectedDepartment.$invalid, invalid: v$.expectedDepartment.$invalid }"
              v-model="v$.expectedDepartment.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-item-actualDepartment">{{
              t$('ocmmsApp.materialInventoryCountItem.actualDepartment')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="actualDepartment"
              id="material-inventory-count-item-actualDepartment"
              data-cy="actualDepartment"
              :class="{ valid: !v$.actualDepartment.$invalid, invalid: v$.actualDepartment.$invalid }"
              v-model="v$.actualDepartment.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-item-expectedLocation">{{
              t$('ocmmsApp.materialInventoryCountItem.expectedLocation')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="expectedLocation"
              id="material-inventory-count-item-expectedLocation"
              data-cy="expectedLocation"
              :class="{ valid: !v$.expectedLocation.$invalid, invalid: v$.expectedLocation.$invalid }"
              v-model="v$.expectedLocation.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-item-actualLocation">{{
              t$('ocmmsApp.materialInventoryCountItem.actualLocation')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="actualLocation"
              id="material-inventory-count-item-actualLocation"
              data-cy="actualLocation"
              :class="{ valid: !v$.actualLocation.$invalid, invalid: v$.actualLocation.$invalid }"
              v-model="v$.actualLocation.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-item-expectedRoom">{{
              t$('ocmmsApp.materialInventoryCountItem.expectedRoom')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="expectedRoom"
              id="material-inventory-count-item-expectedRoom"
              data-cy="expectedRoom"
              :class="{ valid: !v$.expectedRoom.$invalid, invalid: v$.expectedRoom.$invalid }"
              v-model="v$.expectedRoom.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-item-actualRoom">{{
              t$('ocmmsApp.materialInventoryCountItem.actualRoom')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="actualRoom"
              id="material-inventory-count-item-actualRoom"
              data-cy="actualRoom"
              :class="{ valid: !v$.actualRoom.$invalid, invalid: v$.actualRoom.$invalid }"
              v-model="v$.actualRoom.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-item-expectedCustodian">{{
              t$('ocmmsApp.materialInventoryCountItem.expectedCustodian')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="expectedCustodian"
              id="material-inventory-count-item-expectedCustodian"
              data-cy="expectedCustodian"
              :class="{ valid: !v$.expectedCustodian.$invalid, invalid: v$.expectedCustodian.$invalid }"
              v-model="v$.expectedCustodian.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-item-actualCustodian">{{
              t$('ocmmsApp.materialInventoryCountItem.actualCustodian')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="actualCustodian"
              id="material-inventory-count-item-actualCustodian"
              data-cy="actualCustodian"
              :class="{ valid: !v$.actualCustodian.$invalid, invalid: v$.actualCustodian.$invalid }"
              v-model="v$.actualCustodian.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-item-expectedMaterialStatus">{{
              t$('ocmmsApp.materialInventoryCountItem.expectedMaterialStatus')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="expectedMaterialStatus"
              id="material-inventory-count-item-expectedMaterialStatus"
              data-cy="expectedMaterialStatus"
              :class="{ valid: !v$.expectedMaterialStatus.$invalid, invalid: v$.expectedMaterialStatus.$invalid }"
              v-model="v$.expectedMaterialStatus.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-item-observedMaterialCode">{{
              t$('ocmmsApp.materialInventoryCountItem.observedMaterialCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="observedMaterialCode"
              id="material-inventory-count-item-observedMaterialCode"
              data-cy="observedMaterialCode"
              :class="{ valid: !v$.observedMaterialCode.$invalid, invalid: v$.observedMaterialCode.$invalid }"
              v-model="v$.observedMaterialCode.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-item-observedDescription">{{
              t$('ocmmsApp.materialInventoryCountItem.observedDescription')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="observedDescription"
              id="material-inventory-count-item-observedDescription"
              data-cy="observedDescription"
              :class="{ valid: !v$.observedDescription.$invalid, invalid: v$.observedDescription.$invalid }"
              v-model="v$.observedDescription.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-item-observedSerialNumber">{{
              t$('ocmmsApp.materialInventoryCountItem.observedSerialNumber')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="observedSerialNumber"
              id="material-inventory-count-item-observedSerialNumber"
              data-cy="observedSerialNumber"
              :class="{ valid: !v$.observedSerialNumber.$invalid, invalid: v$.observedSerialNumber.$invalid }"
              v-model="v$.observedSerialNumber.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-item-observedCondition">{{
              t$('ocmmsApp.materialInventoryCountItem.observedCondition')
            }}</label>
            <select
              class="form-select"
              name="observedCondition"
              :class="{ valid: !v$.observedCondition.$invalid, invalid: v$.observedCondition.$invalid }"
              v-model="v$.observedCondition.$model"
              id="material-inventory-count-item-observedCondition"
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
              id="material-inventory-count-item-locationMatches"
              data-cy="locationMatches"
              :class="{ valid: !v$.locationMatches.$invalid, invalid: v$.locationMatches.$invalid }"
              v-model="v$.locationMatches.$model"
            />
            <label class="form-check-label" for="material-inventory-count-item-locationMatches">{{
              t$('ocmmsApp.materialInventoryCountItem.locationMatches')
            }}</label>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="custodianMatches"
              id="material-inventory-count-item-custodianMatches"
              data-cy="custodianMatches"
              :class="{ valid: !v$.custodianMatches.$invalid, invalid: v$.custodianMatches.$invalid }"
              v-model="v$.custodianMatches.$model"
            />
            <label class="form-check-label" for="material-inventory-count-item-custodianMatches">{{
              t$('ocmmsApp.materialInventoryCountItem.custodianMatches')
            }}</label>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="conditionMatches"
              id="material-inventory-count-item-conditionMatches"
              data-cy="conditionMatches"
              :class="{ valid: !v$.conditionMatches.$invalid, invalid: v$.conditionMatches.$invalid }"
              v-model="v$.conditionMatches.$model"
            />
            <label class="form-check-label" for="material-inventory-count-item-conditionMatches">{{
              t$('ocmmsApp.materialInventoryCountItem.conditionMatches')
            }}</label>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="tagVerified"
              id="material-inventory-count-item-tagVerified"
              data-cy="tagVerified"
              :class="{ valid: !v$.tagVerified.$invalid, invalid: v$.tagVerified.$invalid }"
              v-model="v$.tagVerified.$model"
            />
            <label class="form-check-label" for="material-inventory-count-item-tagVerified">{{
              t$('ocmmsApp.materialInventoryCountItem.tagVerified')
            }}</label>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-item-countedAt">{{
              t$('ocmmsApp.materialInventoryCountItem.countedAt')
            }}</label>
            <div class="d-flex">
              <input
                id="material-inventory-count-item-countedAt"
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
            <label class="form-control-label" for="material-inventory-count-item-notes">{{
              t$('ocmmsApp.materialInventoryCountItem.notes')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="notes"
              id="material-inventory-count-item-notes"
              data-cy="notes"
              :class="{ valid: !v$.notes.$invalid, invalid: v$.notes.$invalid }"
              v-model="v$.notes.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-item-createdBy">{{
              t$('ocmmsApp.materialInventoryCountItem.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="material-inventory-count-item-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-item-createdDate">{{
              t$('ocmmsApp.materialInventoryCountItem.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="material-inventory-count-item-createdDate"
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
            <label class="form-control-label" for="material-inventory-count-item-lastModifiedBy">{{
              t$('ocmmsApp.materialInventoryCountItem.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="material-inventory-count-item-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-item-lastModifiedDate">{{
              t$('ocmmsApp.materialInventoryCountItem.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="material-inventory-count-item-lastModifiedDate"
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
            <label class="form-control-label" for="material-inventory-count-item">{{
              t$('ocmmsApp.materialInventoryCountItem.materialInventoryCount')
            }}</label>
            <select
              class="form-select"
              id="material-inventory-count-item-materialInventoryCount"
              data-cy="materialInventoryCount"
              name="materialInventoryCount"
              v-model="materialInventoryCountItem.materialInventoryCount"
            >
              <option :value="null"></option>
              <option
                :value="
                  materialInventoryCountItem.materialInventoryCount &&
                  materialInventoryCountOption.id === materialInventoryCountItem.materialInventoryCount.id
                    ? materialInventoryCountItem.materialInventoryCount
                    : materialInventoryCountOption
                "
                v-for="materialInventoryCountOption in materialInventoryCounts"
                :key="materialInventoryCountOption.id"
              >
                {{ materialInventoryCountOption.inventoryCode }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-item">{{
              t$('ocmmsApp.materialInventoryCountItem.materialInventory')
            }}</label>
            <select
              class="form-select"
              id="material-inventory-count-item-materialInventory"
              data-cy="materialInventory"
              name="materialInventory"
              v-model="materialInventoryCountItem.materialInventory"
            >
              <option :value="null"></option>
              <option
                :value="
                  materialInventoryCountItem.materialInventory &&
                  materialInventoryOption.id === materialInventoryCountItem.materialInventory.id
                    ? materialInventoryCountItem.materialInventory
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
            <label class="form-control-label" for="material-inventory-count-item">{{
              t$('ocmmsApp.materialInventoryCountItem.countedBy')
            }}</label>
            <select
              class="form-select"
              id="material-inventory-count-item-countedBy"
              data-cy="countedBy"
              name="countedBy"
              v-model="materialInventoryCountItem.countedBy"
            >
              <option :value="null"></option>
              <option
                :value="
                  materialInventoryCountItem.countedBy && organizationMemberOption.id === materialInventoryCountItem.countedBy.id
                    ? materialInventoryCountItem.countedBy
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
            <label class="form-control-label" for="material-inventory-count-item">{{
              t$('ocmmsApp.materialInventoryCountItem.confirmedBy')
            }}</label>
            <select
              class="form-select"
              id="material-inventory-count-item-confirmedBy"
              data-cy="confirmedBy"
              name="confirmedBy"
              v-model="materialInventoryCountItem.confirmedBy"
            >
              <option :value="null"></option>
              <option
                :value="
                  materialInventoryCountItem.confirmedBy && organizationMemberOption.id === materialInventoryCountItem.confirmedBy.id
                    ? materialInventoryCountItem.confirmedBy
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
<script lang="ts" src="./material-inventory-count-item-update.component.ts"></script>
