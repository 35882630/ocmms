<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="materialInventory">
        <h2 class="jh-entity-heading" data-cy="materialInventoryDetailsHeading">
          <span>{{ t$('ocmmsApp.materialInventory.detail.title') }}</span> {{ materialInventory.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.totalInstocked') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventory.totalInstocked }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.currentStock') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventory.currentStock }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.availableStock') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventory.availableStock }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.minStock') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventory.minStock }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.maxStock') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventory.maxStock }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.reorderStock') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventory.reorderStock }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.shelfLifeDay') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventory.shelfLifeDay }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.useLife') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventory.useLife }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.code') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventory.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.name') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventory.name }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.criticalPart') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventory.criticalPart }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.shortDescription') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventory.shortDescription }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.longDescription') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventory.longDescription }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.hazardousMaterial') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventory.hazardousMaterial }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.instockRequirement') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventory.instockRequirement }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.totalOutstocked') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventory.totalOutstocked }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.avgUnitPrice') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventory.avgUnitPrice }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.safetyStock') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventory.safetyStock }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.onOrderQuantity') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventory.onOrderQuantity }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.toOrderQuantity') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventory.toOrderQuantity }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.owner') }}</span>
          </dt>
          <dd>
            <div v-if="materialInventory.owner">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: materialInventory.owner.id } }">{{
                materialInventory.owner.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.abcIndicator') }}</span>
          </dt>
          <dd>
            <div v-if="materialInventory.abcIndicator">
              <router-link :to="{ name: 'AbcIndicatorView', params: { abcIndicatorId: materialInventory.abcIndicator.id } }">{{
                materialInventory.abcIndicator.indicator
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.unitOfMeasure') }}</span>
          </dt>
          <dd>
            <div v-if="materialInventory.unitOfMeasure">
              <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: materialInventory.unitOfMeasure.id } }">{{
                materialInventory.unitOfMeasure.measurement
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.materialType') }}</span>
          </dt>
          <dd>
            <div v-if="materialInventory.materialType">
              <router-link :to="{ name: 'MaterialTypeView', params: { materialTypeId: materialInventory.materialType.id } }">{{
                materialInventory.materialType.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.materialDiscipline') }}</span>
          </dt>
          <dd>
            <div v-if="materialInventory.materialDiscipline">
              <router-link
                :to="{ name: 'MaterialDisciplineView', params: { materialDisciplineId: materialInventory.materialDiscipline.id } }"
                >{{ materialInventory.materialDiscipline.code }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.materialCategory') }}</span>
          </dt>
          <dd>
            <div v-if="materialInventory.materialCategory">
              <router-link :to="{ name: 'MaterialCategoryView', params: { materialCategoryId: materialInventory.materialCategory.id } }">{{
                materialInventory.materialCategory.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.instockType') }}</span>
          </dt>
          <dd>
            <div v-if="materialInventory.instockType">
              <router-link :to="{ name: 'InstockTypeView', params: { instockTypeId: materialInventory.instockType.id } }">{{
                materialInventory.instockType.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventory.unspscCode') }}</span>
          </dt>
          <dd>
            <div v-if="materialInventory.unspscCode">
              <router-link :to="{ name: 'UnspscCodeView', params: { unspscCodeId: materialInventory.unspscCode.id } }">{{
                materialInventory.unspscCode.code
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="materialInventory.id"
          :to="{ name: 'MaterialInventoryEdit', params: { materialInventoryId: materialInventory.id } }"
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

<script lang="ts" src="./material-inventory-details.component.ts"></script>
