<template>
  <div>
    <h2 id="page-heading" data-cy="EquipmentHeading">
      <span id="equipment">{{ t$('ocmmsApp.equipment.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.equipment.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'EquipmentCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-equipment"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.equipment.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && equipments?.length === 0">
      <span>{{ t$('ocmmsApp.equipment.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="equipments?.length > 0">
      <table class="table table-striped" aria-describedby="equipments">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('tag')">
              <span>{{ t$('ocmmsApp.equipment.tag') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="tag"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.equipment.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('modelNumber')">
              <span>{{ t$('ocmmsApp.equipment.modelNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="modelNumber"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('serialNumber')">
              <span>{{ t$('ocmmsApp.equipment.serialNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="serialNumber"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.equipment.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('manufactureDate')">
              <span>{{ t$('ocmmsApp.equipment.manufactureDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="manufactureDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dimension')">
              <span>{{ t$('ocmmsApp.equipment.dimension') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="dimension"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('grossWeight')">
              <span>{{ t$('ocmmsApp.equipment.grossWeight') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="grossWeight"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('onServiceDate')">
              <span>{{ t$('ocmmsApp.equipment.onServiceDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="onServiceDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ehssCritical')">
              <span>{{ t$('ocmmsApp.equipment.ehssCritical') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="ehssCritical"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('regulatory')">
              <span>{{ t$('ocmmsApp.equipment.regulatory') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="regulatory"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('warrantyStartDate')">
              <span>{{ t$('ocmmsApp.equipment.warrantyStartDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="warrantyStartDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('warrantyEndDate')">
              <span>{{ t$('ocmmsApp.equipment.warrantyEndDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="warrantyEndDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('disposedDate')">
              <span>{{ t$('ocmmsApp.equipment.disposedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="disposedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.equipment.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.equipment.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.equipment.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.equipment.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('manufacturer.orgName')">
              <span>{{ t$('ocmmsApp.equipment.manufacturer') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="manufacturer.orgName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plantSection.code')">
              <span>{{ t$('ocmmsApp.equipment.plantSection') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plantSection.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('equipmentCategory.code')">
              <span>{{ t$('ocmmsApp.equipment.equipmentCategory') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="equipmentCategory.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('equipmentType.code')">
              <span>{{ t$('ocmmsApp.equipment.equipmentType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="equipmentType.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plantLocation.code')">
              <span>{{ t$('ocmmsApp.equipment.plantLocation') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plantLocation.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('weightUom.measurement')">
              <span>{{ t$('ocmmsApp.equipment.weightUom') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="weightUom.measurement"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('procurementInformation.purchaseOrder')">
              <span>{{ t$('ocmmsApp.equipment.procurementInformation') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="procurementInformation.purchaseOrder"
              ></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ehssCriticalType.code')">
              <span>{{ t$('ocmmsApp.equipment.ehssCriticalType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="ehssCriticalType.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('regulatoryType.code')">
              <span>{{ t$('ocmmsApp.equipment.regulatoryType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="regulatoryType.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('equipmentStatus.code')">
              <span>{{ t$('ocmmsApp.equipment.equipmentStatus') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="equipmentStatus.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('owner.fullName')">
              <span>{{ t$('ocmmsApp.equipment.owner') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="owner.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('fixedAsset.assetCode')">
              <span>{{ t$('ocmmsApp.equipment.fixedAsset') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="fixedAsset.assetCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('materialInventory.code')">
              <span>{{ t$('ocmmsApp.equipment.materialInventory') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="materialInventory.code"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="equipment in equipments" :key="equipment.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'EquipmentView', params: { equipmentId: equipment.id } }">{{ equipment.id }}</router-link>
            </td>
            <td>{{ equipment.tag }}</td>
            <td>{{ equipment.description }}</td>
            <td>{{ equipment.modelNumber }}</td>
            <td>{{ equipment.serialNumber }}</td>
            <td>{{ equipment.memo }}</td>
            <td>{{ equipment.manufactureDate }}</td>
            <td>{{ equipment.dimension }}</td>
            <td>{{ equipment.grossWeight }}</td>
            <td>{{ equipment.onServiceDate }}</td>
            <td>{{ equipment.ehssCritical }}</td>
            <td>{{ equipment.regulatory }}</td>
            <td>{{ equipment.warrantyStartDate }}</td>
            <td>{{ equipment.warrantyEndDate }}</td>
            <td>{{ equipment.disposedDate }}</td>
            <td>{{ equipment.createdBy }}</td>
            <td>{{ formatDateShort(equipment.createdDate) || '' }}</td>
            <td>{{ equipment.lastModifiedBy }}</td>
            <td>{{ formatDateShort(equipment.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="equipment.manufacturer">
                <router-link :to="{ name: 'OrganizationView', params: { organizationId: equipment.manufacturer.id } }">{{
                  equipment.manufacturer.orgName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="equipment.plantSection">
                <router-link :to="{ name: 'PlantSectionView', params: { plantSectionId: equipment.plantSection.id } }">{{
                  equipment.plantSection.code
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="equipment.equipmentCategory">
                <router-link :to="{ name: 'EquipmentCategoryView', params: { equipmentCategoryId: equipment.equipmentCategory.id } }">{{
                  equipment.equipmentCategory.code
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="equipment.equipmentType">
                <router-link :to="{ name: 'EquipmentTypeView', params: { equipmentTypeId: equipment.equipmentType.id } }">{{
                  equipment.equipmentType.code
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="equipment.plantLocation">
                <router-link :to="{ name: 'PlantLocationView', params: { plantLocationId: equipment.plantLocation.id } }">{{
                  equipment.plantLocation.code
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="equipment.weightUom">
                <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: equipment.weightUom.id } }">{{
                  equipment.weightUom.measurement
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="equipment.procurementInformation">
                <router-link
                  :to="{ name: 'ProcurementInformationView', params: { procurementInformationId: equipment.procurementInformation.id } }"
                  >{{ equipment.procurementInformation.purchaseOrder }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="equipment.ehssCriticalType">
                <router-link :to="{ name: 'EhssCriticalTypeView', params: { ehssCriticalTypeId: equipment.ehssCriticalType.id } }">{{
                  equipment.ehssCriticalType.code
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="equipment.regulatoryType">
                <router-link :to="{ name: 'RegulatoryTypeView', params: { regulatoryTypeId: equipment.regulatoryType.id } }">{{
                  equipment.regulatoryType.code
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="equipment.equipmentStatus">
                <router-link :to="{ name: 'EquipmentStatusView', params: { equipmentStatusId: equipment.equipmentStatus.id } }">{{
                  equipment.equipmentStatus.code
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="equipment.owner">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: equipment.owner.id } }">{{
                  equipment.owner.fullName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="equipment.fixedAsset">
                <router-link :to="{ name: 'FixedAssetView', params: { fixedAssetId: equipment.fixedAsset.id } }">{{
                  equipment.fixedAsset.assetCode
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="equipment.materialInventory">
                <router-link :to="{ name: 'MaterialInventoryView', params: { materialInventoryId: equipment.materialInventory.id } }">{{
                  equipment.materialInventory.code
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'EquipmentView', params: { equipmentId: equipment.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'EquipmentEdit', params: { equipmentId: equipment.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(equipment)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.equipment.delete.question" data-cy="equipmentDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-equipment-heading">{{ t$('ocmmsApp.equipment.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-equipment"
            data-cy="entityConfirmDeleteButton"
            @click="removeEquipment"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="equipments?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./equipment.component.ts"></script>
