<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="materialInventoryCount">
        <h2 class="jh-entity-heading" data-cy="materialInventoryCountDetailsHeading">
          <span>{{ t$('ocmmsApp.materialInventoryCount.detail.title') }}</span> {{ materialInventoryCount.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCount.inventoryCode') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCount.inventoryCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCount.name') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCount.name }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCount.inventoryType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.FixedAssetInventoryType.' + materialInventoryCount.inventoryType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCount.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.FixedAssetInventoryStatus.' + materialInventoryCount.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCount.scopeDescription') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCount.scopeDescription }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCount.inventoryDate') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCount.inventoryDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCount.plannedStart') }}</span>
          </dt>
          <dd>
            <span v-if="materialInventoryCount.plannedStart">{{ formatDateLong(materialInventoryCount.plannedStart) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCount.plannedFinish') }}</span>
          </dt>
          <dd>
            <span v-if="materialInventoryCount.plannedFinish">{{ formatDateLong(materialInventoryCount.plannedFinish) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCount.startedAt') }}</span>
          </dt>
          <dd>
            <span v-if="materialInventoryCount.startedAt">{{ formatDateLong(materialInventoryCount.startedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCount.submittedAt') }}</span>
          </dt>
          <dd>
            <span v-if="materialInventoryCount.submittedAt">{{ formatDateLong(materialInventoryCount.submittedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCount.approvedAt') }}</span>
          </dt>
          <dd>
            <span v-if="materialInventoryCount.approvedAt">{{ formatDateLong(materialInventoryCount.approvedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCount.closedAt') }}</span>
          </dt>
          <dd>
            <span v-if="materialInventoryCount.closedAt">{{ formatDateLong(materialInventoryCount.closedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCount.memo') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCount.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCount.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCount.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCount.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="materialInventoryCount.createdDate">{{ formatDateLong(materialInventoryCount.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCount.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ materialInventoryCount.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCount.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="materialInventoryCount.lastModifiedDate">{{ formatDateLong(materialInventoryCount.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCount.coordinator') }}</span>
          </dt>
          <dd>
            <div v-if="materialInventoryCount.coordinator">
              <router-link
                :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: materialInventoryCount.coordinator.id } }"
                >{{ materialInventoryCount.coordinator.fullName }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInventoryCount.approvedBy') }}</span>
          </dt>
          <dd>
            <div v-if="materialInventoryCount.approvedBy">
              <router-link
                :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: materialInventoryCount.approvedBy.id } }"
                >{{ materialInventoryCount.approvedBy.fullName }}</router-link
              >
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="materialInventoryCount.id"
          :to="{ name: 'MaterialInventoryCountEdit', params: { materialInventoryCountId: materialInventoryCount.id } }"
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

<script lang="ts" src="./material-inventory-count-details.component.ts"></script>
