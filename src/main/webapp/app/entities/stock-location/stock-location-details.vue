<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="stockLocation">
        <h2 class="jh-entity-heading" data-cy="stockLocationDetailsHeading">
          <span>{{ t$('ocmmsApp.stockLocation.detail.title') }}</span> {{ stockLocation.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.stockLocation.code') }}</span>
          </dt>
          <dd>
            <span>{{ stockLocation.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.stockLocation.description') }}</span>
          </dt>
          <dd>
            <span>{{ stockLocation.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.stockLocation.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ stockLocation.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.stockLocation.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="stockLocation.createdDate">{{ formatDateLong(stockLocation.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.stockLocation.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ stockLocation.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.stockLocation.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="stockLocation.lastModifiedDate">{{ formatDateLong(stockLocation.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.stockLocation.warehouse') }}</span>
          </dt>
          <dd>
            <div v-if="stockLocation.warehouse">
              <router-link :to="{ name: 'WarehouseView', params: { warehouseId: stockLocation.warehouse.id } }">{{
                stockLocation.warehouse.code
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="stockLocation.id"
          :to="{ name: 'StockLocationEdit', params: { stockLocationId: stockLocation.id } }"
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

<script lang="ts" src="./stock-location-details.component.ts"></script>
