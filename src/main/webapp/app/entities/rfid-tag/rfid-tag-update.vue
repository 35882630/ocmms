<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.rfidTag.home.createOrEditLabel" data-cy="RfidTagCreateUpdateHeading">
          {{ t$('ocmmsApp.rfidTag.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="rfidTag.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="rfidTag.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-tag-tagUid">{{ t$('ocmmsApp.rfidTag.tagUid') }}</label>
            <input
              type="text"
              class="form-control"
              name="tagUid"
              id="rfid-tag-tagUid"
              data-cy="tagUid"
              :class="{ valid: !v$.tagUid.$invalid, invalid: v$.tagUid.$invalid }"
              v-model="v$.tagUid.$model"
              required
            />
            <div v-if="v$.tagUid.$anyDirty && v$.tagUid.$invalid">
              <small class="form-text text-danger" v-for="error of v$.tagUid.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-tag-tid">{{ t$('ocmmsApp.rfidTag.tid') }}</label>
            <input
              type="text"
              class="form-control"
              name="tid"
              id="rfid-tag-tid"
              data-cy="tid"
              :class="{ valid: !v$.tid.$invalid, invalid: v$.tid.$invalid }"
              v-model="v$.tid.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-tag-tagType">{{ t$('ocmmsApp.rfidTag.tagType') }}</label>
            <select
              class="form-select"
              name="tagType"
              :class="{ valid: !v$.tagType.$invalid, invalid: v$.tagType.$invalid }"
              v-model="v$.tagType.$model"
              id="rfid-tag-tagType"
              data-cy="tagType"
              required
            >
              <option
                v-for="rfidTagType in rfidTagTypeValues"
                :key="rfidTagType"
                :value="rfidTagType"
                :label="t$('ocmmsApp.RfidTagType.' + rfidTagType)"
              >
                {{ rfidTagType }}
              </option>
            </select>
            <div v-if="v$.tagType.$anyDirty && v$.tagType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.tagType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-tag-goodsType">{{ t$('ocmmsApp.rfidTag.goodsType') }}</label>
            <select
              class="form-select"
              name="goodsType"
              :class="{ valid: !v$.goodsType.$invalid, invalid: v$.goodsType.$invalid }"
              v-model="v$.goodsType.$model"
              id="rfid-tag-goodsType"
              data-cy="goodsType"
              required
            >
              <option
                v-for="rfidGoodsType in rfidGoodsTypeValues"
                :key="rfidGoodsType"
                :value="rfidGoodsType"
                :label="t$('ocmmsApp.RfidGoodsType.' + rfidGoodsType)"
              >
                {{ rfidGoodsType }}
              </option>
            </select>
            <div v-if="v$.goodsType.$anyDirty && v$.goodsType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.goodsType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-tag-goodsCode">{{ t$('ocmmsApp.rfidTag.goodsCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="goodsCode"
              id="rfid-tag-goodsCode"
              data-cy="goodsCode"
              :class="{ valid: !v$.goodsCode.$invalid, invalid: v$.goodsCode.$invalid }"
              v-model="v$.goodsCode.$model"
              required
            />
            <div v-if="v$.goodsCode.$anyDirty && v$.goodsCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.goodsCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-tag-goodsName">{{ t$('ocmmsApp.rfidTag.goodsName') }}</label>
            <input
              type="text"
              class="form-control"
              name="goodsName"
              id="rfid-tag-goodsName"
              data-cy="goodsName"
              :class="{ valid: !v$.goodsName.$invalid, invalid: v$.goodsName.$invalid }"
              v-model="v$.goodsName.$model"
              required
            />
            <div v-if="v$.goodsName.$anyDirty && v$.goodsName.$invalid">
              <small class="form-text text-danger" v-for="error of v$.goodsName.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-tag-tagStatus">{{ t$('ocmmsApp.rfidTag.tagStatus') }}</label>
            <select
              class="form-select"
              name="tagStatus"
              :class="{ valid: !v$.tagStatus.$invalid, invalid: v$.tagStatus.$invalid }"
              v-model="v$.tagStatus.$model"
              id="rfid-tag-tagStatus"
              data-cy="tagStatus"
              required
            >
              <option
                v-for="rfidTagStatus in rfidTagStatusValues"
                :key="rfidTagStatus"
                :value="rfidTagStatus"
                :label="t$('ocmmsApp.RfidTagStatus.' + rfidTagStatus)"
              >
                {{ rfidTagStatus }}
              </option>
            </select>
            <div v-if="v$.tagStatus.$anyDirty && v$.tagStatus.$invalid">
              <small class="form-text text-danger" v-for="error of v$.tagStatus.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-tag-trackingStatus">{{ t$('ocmmsApp.rfidTag.trackingStatus') }}</label>
            <select
              class="form-select"
              name="trackingStatus"
              :class="{ valid: !v$.trackingStatus.$invalid, invalid: v$.trackingStatus.$invalid }"
              v-model="v$.trackingStatus.$model"
              id="rfid-tag-trackingStatus"
              data-cy="trackingStatus"
              required
            >
              <option
                v-for="rfidTrackingStatus in rfidTrackingStatusValues"
                :key="rfidTrackingStatus"
                :value="rfidTrackingStatus"
                :label="t$('ocmmsApp.RfidTrackingStatus.' + rfidTrackingStatus)"
              >
                {{ rfidTrackingStatus }}
              </option>
            </select>
            <div v-if="v$.trackingStatus.$anyDirty && v$.trackingStatus.$invalid">
              <small class="form-text text-danger" v-for="error of v$.trackingStatus.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-tag-registeredAt">{{ t$('ocmmsApp.rfidTag.registeredAt') }}</label>
            <div class="d-flex">
              <input
                id="rfid-tag-registeredAt"
                data-cy="registeredAt"
                type="datetime-local"
                class="form-control"
                name="registeredAt"
                :class="{ valid: !v$.registeredAt.$invalid, invalid: v$.registeredAt.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.registeredAt.$model)"
                @change="updateZonedDateTimeField('registeredAt', $event)"
              />
            </div>
            <div v-if="v$.registeredAt.$anyDirty && v$.registeredAt.$invalid">
              <small class="form-text text-danger" v-for="error of v$.registeredAt.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-tag-lastSeenAt">{{ t$('ocmmsApp.rfidTag.lastSeenAt') }}</label>
            <div class="d-flex">
              <input
                id="rfid-tag-lastSeenAt"
                data-cy="lastSeenAt"
                type="datetime-local"
                class="form-control"
                name="lastSeenAt"
                :class="{ valid: !v$.lastSeenAt.$invalid, invalid: v$.lastSeenAt.$invalid }"
                :value="convertDateTimeFromServer(v$.lastSeenAt.$model)"
                @change="updateZonedDateTimeField('lastSeenAt', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-tag-lastSignalStrength">{{ t$('ocmmsApp.rfidTag.lastSignalStrength') }}</label>
            <input
              type="number"
              class="form-control"
              name="lastSignalStrength"
              id="rfid-tag-lastSignalStrength"
              data-cy="lastSignalStrength"
              :class="{ valid: !v$.lastSignalStrength.$invalid, invalid: v$.lastSignalStrength.$invalid }"
              v-model.number="v$.lastSignalStrength.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-tag-lastEventType">{{ t$('ocmmsApp.rfidTag.lastEventType') }}</label>
            <select
              class="form-select"
              name="lastEventType"
              :class="{ valid: !v$.lastEventType.$invalid, invalid: v$.lastEventType.$invalid }"
              v-model="v$.lastEventType.$model"
              id="rfid-tag-lastEventType"
              data-cy="lastEventType"
            >
              <option
                v-for="rfidEventType in rfidEventTypeValues"
                :key="rfidEventType"
                :value="rfidEventType"
                :label="t$('ocmmsApp.RfidEventType.' + rfidEventType)"
              >
                {{ rfidEventType }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-tag-createdBy">{{ t$('ocmmsApp.rfidTag.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="rfid-tag-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-tag-createdDate">{{ t$('ocmmsApp.rfidTag.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="rfid-tag-createdDate"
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
            <label class="form-control-label" for="rfid-tag-lastModifiedBy">{{ t$('ocmmsApp.rfidTag.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="rfid-tag-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-tag-lastModifiedDate">{{ t$('ocmmsApp.rfidTag.lastModifiedDate') }}</label>
            <div class="d-flex">
              <input
                id="rfid-tag-lastModifiedDate"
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
            <label class="form-control-label" for="rfid-tag">{{ t$('ocmmsApp.rfidTag.equipment') }}</label>
            <select class="form-select" id="rfid-tag-equipment" data-cy="equipment" name="equipment" v-model="rfidTag.equipment">
              <option :value="null"></option>
              <option
                :value="rfidTag.equipment && equipmentOption.id === rfidTag.equipment.id ? rfidTag.equipment : equipmentOption"
                v-for="equipmentOption in equipments"
                :key="equipmentOption.id"
              >
                {{ equipmentOption.tag }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-tag">{{ t$('ocmmsApp.rfidTag.materialInventory') }}</label>
            <select
              class="form-select"
              id="rfid-tag-materialInventory"
              data-cy="materialInventory"
              name="materialInventory"
              v-model="rfidTag.materialInventory"
            >
              <option :value="null"></option>
              <option
                :value="
                  rfidTag.materialInventory && materialInventoryOption.id === rfidTag.materialInventory.id
                    ? rfidTag.materialInventory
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
            <label class="form-control-label" for="rfid-tag">{{ t$('ocmmsApp.rfidTag.fixedAsset') }}</label>
            <select class="form-select" id="rfid-tag-fixedAsset" data-cy="fixedAsset" name="fixedAsset" v-model="rfidTag.fixedAsset">
              <option :value="null"></option>
              <option
                :value="rfidTag.fixedAsset && fixedAssetOption.id === rfidTag.fixedAsset.id ? rfidTag.fixedAsset : fixedAssetOption"
                v-for="fixedAssetOption in fixedAssets"
                :key="fixedAssetOption.id"
              >
                {{ fixedAssetOption.assetCode }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-tag">{{ t$('ocmmsApp.rfidTag.lastKnownFunctionalLocation') }}</label>
            <select
              class="form-select"
              id="rfid-tag-lastKnownFunctionalLocation"
              data-cy="lastKnownFunctionalLocation"
              name="lastKnownFunctionalLocation"
              v-model="rfidTag.lastKnownFunctionalLocation"
            >
              <option :value="null"></option>
              <option
                :value="
                  rfidTag.lastKnownFunctionalLocation && functionalLocationOption.id === rfidTag.lastKnownFunctionalLocation.id
                    ? rfidTag.lastKnownFunctionalLocation
                    : functionalLocationOption
                "
                v-for="functionalLocationOption in functionalLocations"
                :key="functionalLocationOption.id"
              >
                {{ functionalLocationOption.tag }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-tag">{{ t$('ocmmsApp.rfidTag.lastKnownWarehouse') }}</label>
            <select
              class="form-select"
              id="rfid-tag-lastKnownWarehouse"
              data-cy="lastKnownWarehouse"
              name="lastKnownWarehouse"
              v-model="rfidTag.lastKnownWarehouse"
            >
              <option :value="null"></option>
              <option
                :value="
                  rfidTag.lastKnownWarehouse && warehouseOption.id === rfidTag.lastKnownWarehouse.id
                    ? rfidTag.lastKnownWarehouse
                    : warehouseOption
                "
                v-for="warehouseOption in warehouses"
                :key="warehouseOption.id"
              >
                {{ warehouseOption.code }}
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
<script lang="ts" src="./rfid-tag-update.component.ts"></script>
