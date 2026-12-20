<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="materialStockBalance">
        <h2 class="jh-entity-heading" data-cy="materialStockBalanceDetailsHeading">
          <span>{{ t$('ocmmsApp.materialStockBalance.detail.title') }}</span> {{ materialStockBalance.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.materialStockBalance.quantity') }}</span>
          </dt>
          <dd>
            <span>{{ materialStockBalance.quantity }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockBalance.revision') }}</span>
          </dt>
          <dd>
            <span>{{ materialStockBalance.revision }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockBalance.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ materialStockBalance.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockBalance.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="materialStockBalance.createdDate">{{ formatDateLong(materialStockBalance.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockBalance.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ materialStockBalance.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockBalance.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="materialStockBalance.lastModifiedDate">{{ formatDateLong(materialStockBalance.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockBalance.material') }}</span>
          </dt>
          <dd>
            <div v-if="materialStockBalance.material">
              <router-link :to="{ name: 'MaterialInventoryView', params: { materialInventoryId: materialStockBalance.material.id } }">{{
                materialStockBalance.material.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockBalance.location') }}</span>
          </dt>
          <dd>
            <div v-if="materialStockBalance.location">
              <router-link :to="{ name: 'StockLocationView', params: { stockLocationId: materialStockBalance.location.id } }">{{
                materialStockBalance.location.code
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="materialStockBalance.id"
          :to="{ name: 'MaterialStockBalanceEdit', params: { materialStockBalanceId: materialStockBalance.id } }"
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

<script lang="ts" src="./material-stock-balance-details.component.ts"></script>
