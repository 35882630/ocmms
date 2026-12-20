<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="materialInventoryCountItem">
        <h2 class="jh-entity-heading" data-cy="materialInventoryCountItemDetailsHeading">
          <span>{{ t$('ocmmsApp.materialInventoryCountItem.detail.title') }}</span> {{ materialInventoryCountItem.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.lineNumber') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCountItem.lineNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.resultStatus') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.FixedAssetInventoryResult.' + materialInventoryCountItem.resultStatus) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.inventoryMethod') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.FixedAssetInventoryMethod.' + materialInventoryCountItem.inventoryMethod) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.expectedDepartment') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCountItem.expectedDepartment }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.actualDepartment') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCountItem.actualDepartment }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.expectedLocation') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCountItem.expectedLocation }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.actualLocation') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCountItem.actualLocation }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.expectedRoom') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCountItem.expectedRoom }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.actualRoom') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCountItem.actualRoom }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.expectedCustodian') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCountItem.expectedCustodian }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.actualCustodian') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCountItem.actualCustodian }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.expectedMaterialStatus') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCountItem.expectedMaterialStatus }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.observedMaterialCode') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCountItem.observedMaterialCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.observedDescription') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCountItem.observedDescription }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.observedSerialNumber') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCountItem.observedSerialNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.observedCondition') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.FixedAssetObservedCondition.' + materialInventoryCountItem.observedCondition) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.locationMatches') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCountItem.locationMatches }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.custodianMatches') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCountItem.custodianMatches }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.conditionMatches') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCountItem.conditionMatches }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.tagVerified') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCountItem.tagVerified }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.countedAt') }}</span>
          </dt>
          <dd>
            <span v-if="materialInventoryCountItem.countedAt">{{ formatDateLong(materialInventoryCountItem.countedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.notes') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCountItem.notes }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCountItem.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="materialInventoryCountItem.createdDate">{{ formatDateLong(materialInventoryCountItem.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCountItem.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="materialInventoryCountItem.lastModifiedDate">{{
              formatDateLong(materialInventoryCountItem.lastModifiedDate)
            }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.materialInventoryCount') }}</span>
          </dt>
          <dd>
            <div v-if="materialInventoryCountItem.materialInventoryCount">
              <router-link
                :to="{
                  name: 'MaterialInventoryCountView',
                  params: { materialInventoryCountId: materialInventoryCountItem.materialInventoryCount.id },
                }"
                >{{ materialInventoryCountItem.materialInventoryCount.inventoryCode }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.materialInventory') }}</span>
          </dt>
          <dd>
            <div v-if="materialInventoryCountItem.materialInventory">
              <router-link
                :to="{ name: 'MaterialInventoryView', params: { materialInventoryId: materialInventoryCountItem.materialInventory.id } }"
                >{{ materialInventoryCountItem.materialInventory.code }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.countedBy') }}</span>
          </dt>
          <dd>
            <div v-if="materialInventoryCountItem.countedBy">
              <router-link
                :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: materialInventoryCountItem.countedBy.id } }"
                >{{ materialInventoryCountItem.countedBy.fullName }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.confirmedBy') }}</span>
          </dt>
          <dd>
            <div v-if="materialInventoryCountItem.confirmedBy">
              <router-link
                :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: materialInventoryCountItem.confirmedBy.id } }"
                >{{ materialInventoryCountItem.confirmedBy.fullName }}</router-link
              >
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="materialInventoryCountItem.id"
          :to="{ name: 'MaterialInventoryCountItemEdit', params: { materialInventoryCountItemId: materialInventoryCountItem.id } }"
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

<script lang="ts" src="./material-inventory-count-item-details.component.ts"></script>
