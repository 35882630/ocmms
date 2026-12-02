<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="warehouse">
        <h2 class="jh-entity-heading" data-cy="warehouseDetailsHeading">
          <span>{{ t$('ocmmsApp.warehouse.detail.title') }}</span> {{ warehouse.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.warehouse.code') }}</span>
          </dt>
          <dd>
            <span>{{ warehouse.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.warehouse.description') }}</span>
          </dt>
          <dd>
            <span>{{ warehouse.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.warehouse.memo') }}</span>
          </dt>
          <dd>
            <span>{{ warehouse.memo }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="warehouse.id"
          :to="{ name: 'WarehouseEdit', params: { warehouseId: warehouse.id } }"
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

<script lang="ts" src="./warehouse-details.component.ts"></script>
