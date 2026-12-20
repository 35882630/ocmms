<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="fixedAssetInventoryItem">
        <h2 class="jh-entity-heading" data-cy="fixedAssetInventoryItemDetailsHeading">
          <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.detail.title') }}</span> {{ fixedAssetInventoryItem.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.lineNumber') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventoryItem.lineNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.resultStatus') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.FixedAssetInventoryResult.' + fixedAssetInventoryItem.resultStatus) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.inventoryMethod') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.FixedAssetInventoryMethod.' + fixedAssetInventoryItem.inventoryMethod) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.expectedDepartment') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventoryItem.expectedDepartment }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.actualDepartment') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventoryItem.actualDepartment }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.expectedLocation') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventoryItem.expectedLocation }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.actualLocation') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventoryItem.actualLocation }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.expectedRoom') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventoryItem.expectedRoom }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.actualRoom') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventoryItem.actualRoom }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.expectedCustodian') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventoryItem.expectedCustodian }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.actualCustodian') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventoryItem.actualCustodian }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.expectedAssetStatus') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventoryItem.expectedAssetStatus }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.observedAssetCode') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventoryItem.observedAssetCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.observedDescription') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventoryItem.observedDescription }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.observedSerialNumber') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventoryItem.observedSerialNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.observedCondition') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.FixedAssetObservedCondition.' + fixedAssetInventoryItem.observedCondition) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.locationMatches') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventoryItem.locationMatches }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.custodianMatches') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventoryItem.custodianMatches }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.conditionMatches') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventoryItem.conditionMatches }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.tagVerified') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventoryItem.tagVerified }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.countedAt') }}</span>
          </dt>
          <dd>
            <span v-if="fixedAssetInventoryItem.countedAt">{{ formatDateLong(fixedAssetInventoryItem.countedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.notes') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventoryItem.notes }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventoryItem.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="fixedAssetInventoryItem.createdDate">{{ formatDateLong(fixedAssetInventoryItem.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventoryItem.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="fixedAssetInventoryItem.lastModifiedDate">{{ formatDateLong(fixedAssetInventoryItem.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.inventory') }}</span>
          </dt>
          <dd>
            <div v-if="fixedAssetInventoryItem.inventory">
              <router-link
                :to="{ name: 'FixedAssetInventoryView', params: { fixedAssetInventoryId: fixedAssetInventoryItem.inventory.id } }"
                >{{ fixedAssetInventoryItem.inventory.inventoryCode }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.fixedAsset') }}</span>
          </dt>
          <dd>
            <div v-if="fixedAssetInventoryItem.fixedAsset">
              <router-link :to="{ name: 'FixedAssetView', params: { fixedAssetId: fixedAssetInventoryItem.fixedAsset.id } }">{{
                fixedAssetInventoryItem.fixedAsset.assetCode
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.countedBy') }}</span>
          </dt>
          <dd>
            <div v-if="fixedAssetInventoryItem.countedBy">
              <router-link
                :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: fixedAssetInventoryItem.countedBy.id } }"
                >{{ fixedAssetInventoryItem.countedBy.fullName }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.rfidTag') }}</span>
          </dt>
          <dd>
            <div v-if="fixedAssetInventoryItem.rfidTag">
              <router-link :to="{ name: 'RfidTagView', params: { rfidTagId: fixedAssetInventoryItem.rfidTag.id } }">{{
                fixedAssetInventoryItem.rfidTag.tagUid
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="fixedAssetInventoryItem.id"
          :to="{ name: 'FixedAssetInventoryItemEdit', params: { fixedAssetInventoryItemId: fixedAssetInventoryItem.id } }"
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

<script lang="ts" src="./fixed-asset-inventory-item-details.component.ts"></script>
