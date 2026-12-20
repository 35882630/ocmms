<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="fixedAssetInventory">
        <h2 class="jh-entity-heading" data-cy="fixedAssetInventoryDetailsHeading">
          <span>{{ t$('ocmmsApp.fixedAssetInventory.detail.title') }}</span> {{ fixedAssetInventory.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventory.inventoryCode') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventory.inventoryCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventory.name') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventory.name }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventory.inventoryType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.FixedAssetInventoryType.' + fixedAssetInventory.inventoryType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventory.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.FixedAssetInventoryStatus.' + fixedAssetInventory.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventory.scopeDescription') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventory.scopeDescription }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventory.inventoryDate') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventory.inventoryDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventory.plannedStart') }}</span>
          </dt>
          <dd>
            <span v-if="fixedAssetInventory.plannedStart">{{ formatDateLong(fixedAssetInventory.plannedStart) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventory.plannedFinish') }}</span>
          </dt>
          <dd>
            <span v-if="fixedAssetInventory.plannedFinish">{{ formatDateLong(fixedAssetInventory.plannedFinish) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventory.startedAt') }}</span>
          </dt>
          <dd>
            <span v-if="fixedAssetInventory.startedAt">{{ formatDateLong(fixedAssetInventory.startedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventory.submittedAt') }}</span>
          </dt>
          <dd>
            <span v-if="fixedAssetInventory.submittedAt">{{ formatDateLong(fixedAssetInventory.submittedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventory.approvedAt') }}</span>
          </dt>
          <dd>
            <span v-if="fixedAssetInventory.approvedAt">{{ formatDateLong(fixedAssetInventory.approvedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventory.closedAt') }}</span>
          </dt>
          <dd>
            <span v-if="fixedAssetInventory.closedAt">{{ formatDateLong(fixedAssetInventory.closedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventory.includeDisposedAssets') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventory.includeDisposedAssets }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventory.memo') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventory.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventory.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventory.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventory.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="fixedAssetInventory.createdDate">{{ formatDateLong(fixedAssetInventory.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventory.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAssetInventory.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventory.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="fixedAssetInventory.lastModifiedDate">{{ formatDateLong(fixedAssetInventory.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventory.coordinator') }}</span>
          </dt>
          <dd>
            <div v-if="fixedAssetInventory.coordinator">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: fixedAssetInventory.coordinator.id } }">{{
                fixedAssetInventory.coordinator.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAssetInventory.approvedBy') }}</span>
          </dt>
          <dd>
            <div v-if="fixedAssetInventory.approvedBy">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: fixedAssetInventory.approvedBy.id } }">{{
                fixedAssetInventory.approvedBy.fullName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="fixedAssetInventory.id"
          :to="{ name: 'FixedAssetInventoryEdit', params: { fixedAssetInventoryId: fixedAssetInventory.id } }"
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

<script lang="ts" src="./fixed-asset-inventory-details.component.ts"></script>
