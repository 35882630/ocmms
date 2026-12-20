<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="materialStockReconciliation">
        <h2 class="jh-entity-heading" data-cy="materialStockReconciliationDetailsHeading">
          <span>{{ t$('ocmmsApp.materialStockReconciliation.detail.title') }}</span> {{ materialStockReconciliation.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.materialStockReconciliation.entityType') }}</span>
          </dt>
          <dd>
            <span>{{ materialStockReconciliation.entityType }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockReconciliation.entityId') }}</span>
          </dt>
          <dd>
            <span>{{ materialStockReconciliation.entityId }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockReconciliation.previousValueKnown') }}</span>
          </dt>
          <dd>
            <span>{{ materialStockReconciliation.previousValueKnown }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockReconciliation.previousQuantity') }}</span>
          </dt>
          <dd>
            <span>{{ materialStockReconciliation.previousQuantity }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockReconciliation.quantity') }}</span>
          </dt>
          <dd>
            <span>{{ materialStockReconciliation.quantity }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockReconciliation.reconciledBy') }}</span>
          </dt>
          <dd>
            <span>{{ materialStockReconciliation.reconciledBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockReconciliation.reconciledAt') }}</span>
          </dt>
          <dd>
            <span v-if="materialStockReconciliation.reconciledAt">{{ formatDateLong(materialStockReconciliation.reconciledAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockReconciliation.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ materialStockReconciliation.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockReconciliation.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="materialStockReconciliation.createdDate">{{ formatDateLong(materialStockReconciliation.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockReconciliation.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ materialStockReconciliation.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockReconciliation.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="materialStockReconciliation.lastModifiedDate">{{
              formatDateLong(materialStockReconciliation.lastModifiedDate)
            }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="materialStockReconciliation.id"
          :to="{ name: 'MaterialStockReconciliationEdit', params: { materialStockReconciliationId: materialStockReconciliation.id } }"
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

<script lang="ts" src="./material-stock-reconciliation-details.component.ts"></script>
