<template>
  <div>
    <h2 id="page-heading" data-cy="RfidTagHeading">
      <span id="rfid-tag">{{ t$('ocmmsApp.rfidTag.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.rfidTag.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'RfidTagCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-rfid-tag"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.rfidTag.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && rfidTags?.length === 0">
      <span>{{ t$('ocmmsApp.rfidTag.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="rfidTags?.length > 0">
      <table class="table table-striped" aria-describedby="rfidTags">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('tagUid')">
              <span>{{ t$('ocmmsApp.rfidTag.tagUid') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="tagUid"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('tid')">
              <span>{{ t$('ocmmsApp.rfidTag.tid') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="tid"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('tagType')">
              <span>{{ t$('ocmmsApp.rfidTag.tagType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="tagType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('goodsType')">
              <span>{{ t$('ocmmsApp.rfidTag.goodsType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="goodsType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('goodsCode')">
              <span>{{ t$('ocmmsApp.rfidTag.goodsCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="goodsCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('goodsName')">
              <span>{{ t$('ocmmsApp.rfidTag.goodsName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="goodsName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('tagStatus')">
              <span>{{ t$('ocmmsApp.rfidTag.tagStatus') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="tagStatus"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('trackingStatus')">
              <span>{{ t$('ocmmsApp.rfidTag.trackingStatus') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="trackingStatus"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('registeredAt')">
              <span>{{ t$('ocmmsApp.rfidTag.registeredAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="registeredAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastSeenAt')">
              <span>{{ t$('ocmmsApp.rfidTag.lastSeenAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastSeenAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastSignalStrength')">
              <span>{{ t$('ocmmsApp.rfidTag.lastSignalStrength') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastSignalStrength"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastEventType')">
              <span>{{ t$('ocmmsApp.rfidTag.lastEventType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastEventType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.rfidTag.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.rfidTag.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.rfidTag.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.rfidTag.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('equipment.tag')">
              <span>{{ t$('ocmmsApp.rfidTag.equipment') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="equipment.tag"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('materialInventory.code')">
              <span>{{ t$('ocmmsApp.rfidTag.materialInventory') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="materialInventory.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('fixedAsset.assetCode')">
              <span>{{ t$('ocmmsApp.rfidTag.fixedAsset') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="fixedAsset.assetCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastKnownFunctionalLocation.tag')">
              <span>{{ t$('ocmmsApp.rfidTag.lastKnownFunctionalLocation') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="lastKnownFunctionalLocation.tag"
              ></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastKnownWarehouse.code')">
              <span>{{ t$('ocmmsApp.rfidTag.lastKnownWarehouse') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastKnownWarehouse.code"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="rfidTag in rfidTags" :key="rfidTag.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'RfidTagView', params: { rfidTagId: rfidTag.id } }">{{ rfidTag.id }}</router-link>
            </td>
            <td>{{ rfidTag.tagUid }}</td>
            <td>{{ rfidTag.tid }}</td>
            <td>{{ t$('ocmmsApp.RfidTagType.' + rfidTag.tagType) }}</td>
            <td>{{ t$('ocmmsApp.RfidGoodsType.' + rfidTag.goodsType) }}</td>
            <td>{{ rfidTag.goodsCode }}</td>
            <td>{{ rfidTag.goodsName }}</td>
            <td>{{ t$('ocmmsApp.RfidTagStatus.' + rfidTag.tagStatus) }}</td>
            <td>{{ t$('ocmmsApp.RfidTrackingStatus.' + rfidTag.trackingStatus) }}</td>
            <td>{{ formatDateShort(rfidTag.registeredAt) || '' }}</td>
            <td>{{ formatDateShort(rfidTag.lastSeenAt) || '' }}</td>
            <td>{{ rfidTag.lastSignalStrength }}</td>
            <td>{{ t$('ocmmsApp.RfidEventType.' + rfidTag.lastEventType) }}</td>
            <td>{{ rfidTag.createdBy }}</td>
            <td>{{ formatDateShort(rfidTag.createdDate) || '' }}</td>
            <td>{{ rfidTag.lastModifiedBy }}</td>
            <td>{{ formatDateShort(rfidTag.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="rfidTag.equipment">
                <router-link :to="{ name: 'EquipmentView', params: { equipmentId: rfidTag.equipment.id } }">{{
                  rfidTag.equipment.tag
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="rfidTag.materialInventory">
                <router-link :to="{ name: 'MaterialInventoryView', params: { materialInventoryId: rfidTag.materialInventory.id } }">{{
                  rfidTag.materialInventory.code
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="rfidTag.fixedAsset">
                <router-link :to="{ name: 'FixedAssetView', params: { fixedAssetId: rfidTag.fixedAsset.id } }">{{
                  rfidTag.fixedAsset.assetCode
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="rfidTag.lastKnownFunctionalLocation">
                <router-link
                  :to="{ name: 'FunctionalLocationView', params: { functionalLocationId: rfidTag.lastKnownFunctionalLocation.id } }"
                  >{{ rfidTag.lastKnownFunctionalLocation.tag }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="rfidTag.lastKnownWarehouse">
                <router-link :to="{ name: 'WarehouseView', params: { warehouseId: rfidTag.lastKnownWarehouse.id } }">{{
                  rfidTag.lastKnownWarehouse.code
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'RfidTagView', params: { rfidTagId: rfidTag.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'RfidTagEdit', params: { rfidTagId: rfidTag.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(rfidTag)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
                  <font-awesome-icon icon="times"></font-awesome-icon>
                  <span class="d-none d-md-inline">{{ t$('entity.action.delete') }}</span>
                </b-button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
    <b-modal ref="removeEntity" id="removeEntity">
      <template #title>
        <span id="ocmmsApp.rfidTag.delete.question" data-cy="rfidTagDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-rfidTag-heading">{{ t$('ocmmsApp.rfidTag.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-rfidTag"
            data-cy="entityConfirmDeleteButton"
            @click="removeRfidTag"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="rfidTags?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./rfid-tag.component.ts"></script>
