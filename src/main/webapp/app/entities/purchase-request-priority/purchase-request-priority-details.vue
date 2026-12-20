<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="purchaseRequestPriority">
        <h2 class="jh-entity-heading" data-cy="purchaseRequestPriorityDetailsHeading">
          <span>{{ t$('ocmmsApp.purchaseRequestPriority.detail.title') }}</span> {{ purchaseRequestPriority.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.purchaseRequestPriority.code') }}</span>
          </dt>
          <dd>
            <span>{{ purchaseRequestPriority.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.purchaseRequestPriority.description') }}</span>
          </dt>
          <dd>
            <span>{{ purchaseRequestPriority.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.purchaseRequestPriority.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ purchaseRequestPriority.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.purchaseRequestPriority.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="purchaseRequestPriority.createdDate">{{ formatDateLong(purchaseRequestPriority.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.purchaseRequestPriority.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ purchaseRequestPriority.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.purchaseRequestPriority.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="purchaseRequestPriority.lastModifiedDate">{{ formatDateLong(purchaseRequestPriority.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="purchaseRequestPriority.id"
          :to="{ name: 'PurchaseRequestPriorityEdit', params: { purchaseRequestPriorityId: purchaseRequestPriority.id } }"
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

<script lang="ts" src="./purchase-request-priority-details.component.ts"></script>
