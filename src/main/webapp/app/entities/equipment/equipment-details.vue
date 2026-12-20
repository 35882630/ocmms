<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="equipment">
        <h2 class="jh-entity-heading" data-cy="equipmentDetailsHeading">
          <span>{{ t$('ocmmsApp.equipment.detail.title') }}</span> {{ equipment.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.equipment.tag') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.tag }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.description') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.modelNumber') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.modelNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.serialNumber') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.serialNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.memo') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.manufactureDate') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.manufactureDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.dimension') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.dimension }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.grossWeight') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.grossWeight }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.onServiceDate') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.onServiceDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.ehssCritical') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.ehssCritical }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.regulatory') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.regulatory }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.warrantyStartDate') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.warrantyStartDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.warrantyEndDate') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.warrantyEndDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.disposedDate') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.disposedDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="equipment.createdDate">{{ formatDateLong(equipment.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="equipment.lastModifiedDate">{{ formatDateLong(equipment.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.manufacturer') }}</span>
          </dt>
          <dd>
            <div v-if="equipment.manufacturer">
              <router-link :to="{ name: 'OrganizationView', params: { organizationId: equipment.manufacturer.id } }">{{
                equipment.manufacturer.orgName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.plantSection') }}</span>
          </dt>
          <dd>
            <div v-if="equipment.plantSection">
              <router-link :to="{ name: 'PlantSectionView', params: { plantSectionId: equipment.plantSection.id } }">{{
                equipment.plantSection.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.equipmentCategory') }}</span>
          </dt>
          <dd>
            <div v-if="equipment.equipmentCategory">
              <router-link :to="{ name: 'EquipmentCategoryView', params: { equipmentCategoryId: equipment.equipmentCategory.id } }">{{
                equipment.equipmentCategory.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.equipmentType') }}</span>
          </dt>
          <dd>
            <div v-if="equipment.equipmentType">
              <router-link :to="{ name: 'EquipmentTypeView', params: { equipmentTypeId: equipment.equipmentType.id } }">{{
                equipment.equipmentType.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.plantLocation') }}</span>
          </dt>
          <dd>
            <div v-if="equipment.plantLocation">
              <router-link :to="{ name: 'PlantLocationView', params: { plantLocationId: equipment.plantLocation.id } }">{{
                equipment.plantLocation.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.weightUom') }}</span>
          </dt>
          <dd>
            <div v-if="equipment.weightUom">
              <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: equipment.weightUom.id } }">{{
                equipment.weightUom.measurement
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.procurementInformation') }}</span>
          </dt>
          <dd>
            <div v-if="equipment.procurementInformation">
              <router-link
                :to="{ name: 'ProcurementInformationView', params: { procurementInformationId: equipment.procurementInformation.id } }"
                >{{ equipment.procurementInformation.purchaseOrder }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.ehssCriticalType') }}</span>
          </dt>
          <dd>
            <div v-if="equipment.ehssCriticalType">
              <router-link :to="{ name: 'EhssCriticalTypeView', params: { ehssCriticalTypeId: equipment.ehssCriticalType.id } }">{{
                equipment.ehssCriticalType.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.regulatoryType') }}</span>
          </dt>
          <dd>
            <div v-if="equipment.regulatoryType">
              <router-link :to="{ name: 'RegulatoryTypeView', params: { regulatoryTypeId: equipment.regulatoryType.id } }">{{
                equipment.regulatoryType.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.equipmentStatus') }}</span>
          </dt>
          <dd>
            <div v-if="equipment.equipmentStatus">
              <router-link :to="{ name: 'EquipmentStatusView', params: { equipmentStatusId: equipment.equipmentStatus.id } }">{{
                equipment.equipmentStatus.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.owner') }}</span>
          </dt>
          <dd>
            <div v-if="equipment.owner">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: equipment.owner.id } }">{{
                equipment.owner.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.fixedAsset') }}</span>
          </dt>
          <dd>
            <div v-if="equipment.fixedAsset">
              <router-link :to="{ name: 'FixedAssetView', params: { fixedAssetId: equipment.fixedAsset.id } }">{{
                equipment.fixedAsset.assetCode
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.materialInventory') }}</span>
          </dt>
          <dd>
            <div v-if="equipment.materialInventory">
              <router-link :to="{ name: 'MaterialInventoryView', params: { materialInventoryId: equipment.materialInventory.id } }">{{
                equipment.materialInventory.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipment.workTask') }}</span>
          </dt>
          <dd>
            <span v-for="(workTask, i) in equipment.workTasks" :key="workTask.id"
              >{{ i > 0 ? ', ' : '' }}
              <router-link :to="{ name: 'WorkTaskView', params: { workTaskId: workTask.id } }">{{ workTask.id }}</router-link>
            </span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="equipment.id"
          :to="{ name: 'EquipmentEdit', params: { equipmentId: equipment.id } }"
          custom
          v-slot="{ navigate }"
        >
          <button @click="navigate" class="btn btn-primary">
            <font-awesome-icon icon="pencil-alt"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.edit') }}</span>
          </button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./equipment-details.component.ts"></script>
