<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="rfidTag">
        <h2 class="jh-entity-heading" data-cy="rfidTagDetailsHeading">
          <span>{{ t$('ocmmsApp.rfidTag.detail.title') }}</span> {{ rfidTag.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.rfidTag.tagUid') }}</span>
          </dt>
          <dd>
            <span>{{ rfidTag.tagUid }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidTag.tid') }}</span>
          </dt>
          <dd>
            <span>{{ rfidTag.tid }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidTag.tagType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.RfidTagType.' + rfidTag.tagType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidTag.goodsType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.RfidGoodsType.' + rfidTag.goodsType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidTag.goodsCode') }}</span>
          </dt>
          <dd>
            <span>{{ rfidTag.goodsCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidTag.goodsName') }}</span>
          </dt>
          <dd>
            <span>{{ rfidTag.goodsName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidTag.tagStatus') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.RfidTagStatus.' + rfidTag.tagStatus) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidTag.trackingStatus') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.RfidTrackingStatus.' + rfidTag.trackingStatus) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidTag.registeredAt') }}</span>
          </dt>
          <dd>
            <span v-if="rfidTag.registeredAt">{{ formatDateLong(rfidTag.registeredAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidTag.lastSeenAt') }}</span>
          </dt>
          <dd>
            <span v-if="rfidTag.lastSeenAt">{{ formatDateLong(rfidTag.lastSeenAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidTag.lastSignalStrength') }}</span>
          </dt>
          <dd>
            <span>{{ rfidTag.lastSignalStrength }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidTag.lastEventType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.RfidEventType.' + rfidTag.lastEventType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidTag.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ rfidTag.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidTag.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="rfidTag.createdDate">{{ formatDateLong(rfidTag.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidTag.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ rfidTag.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidTag.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="rfidTag.lastModifiedDate">{{ formatDateLong(rfidTag.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidTag.equipment') }}</span>
          </dt>
          <dd>
            <div v-if="rfidTag.equipment">
              <router-link :to="{ name: 'EquipmentView', params: { equipmentId: rfidTag.equipment.id } }">{{
                rfidTag.equipment.tag
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidTag.materialInventory') }}</span>
          </dt>
          <dd>
            <div v-if="rfidTag.materialInventory">
              <router-link :to="{ name: 'MaterialInventoryView', params: { materialInventoryId: rfidTag.materialInventory.id } }">{{
                rfidTag.materialInventory.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidTag.fixedAsset') }}</span>
          </dt>
          <dd>
            <div v-if="rfidTag.fixedAsset">
              <router-link :to="{ name: 'FixedAssetView', params: { fixedAssetId: rfidTag.fixedAsset.id } }">{{
                rfidTag.fixedAsset.assetCode
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidTag.lastKnownFunctionalLocation') }}</span>
          </dt>
          <dd>
            <div v-if="rfidTag.lastKnownFunctionalLocation">
              <router-link
                :to="{ name: 'FunctionalLocationView', params: { functionalLocationId: rfidTag.lastKnownFunctionalLocation.id } }"
                >{{ rfidTag.lastKnownFunctionalLocation.tag }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidTag.lastKnownWarehouse') }}</span>
          </dt>
          <dd>
            <div v-if="rfidTag.lastKnownWarehouse">
              <router-link :to="{ name: 'WarehouseView', params: { warehouseId: rfidTag.lastKnownWarehouse.id } }">{{
                rfidTag.lastKnownWarehouse.code
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link v-if="rfidTag.id" :to="{ name: 'RfidTagEdit', params: { rfidTagId: rfidTag.id } }" custom v-slot="{ navigate }">
          <button @click="navigate" class="btn btn-primary">
            <font-awesome-icon icon="pencil-alt"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.edit') }}</span>
          </button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./rfid-tag-details.component.ts"></script>
