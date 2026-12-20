<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="purchaseRequestCategory">
        <h2 class="jh-entity-heading" data-cy="purchaseRequestCategoryDetailsHeading">
          <span>{{ t$('ocmmsApp.purchaseRequestCategory.detail.title') }}</span> {{ purchaseRequestCategory.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.purchaseRequestCategory.code') }}</span>
          </dt>
          <dd>
            <span>{{ purchaseRequestCategory.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.purchaseRequestCategory.description') }}</span>
          </dt>
          <dd>
            <span>{{ purchaseRequestCategory.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.purchaseRequestCategory.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ purchaseRequestCategory.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.purchaseRequestCategory.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="purchaseRequestCategory.createdDate">{{ formatDateLong(purchaseRequestCategory.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.purchaseRequestCategory.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ purchaseRequestCategory.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.purchaseRequestCategory.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="purchaseRequestCategory.lastModifiedDate">{{ formatDateLong(purchaseRequestCategory.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="purchaseRequestCategory.id"
          :to="{ name: 'PurchaseRequestCategoryEdit', params: { purchaseRequestCategoryId: purchaseRequestCategory.id } }"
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

<script lang="ts" src="./purchase-request-category-details.component.ts"></script>
