<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="materialStockLine">
        <h2 class="jh-entity-heading" data-cy="materialStockLineDetailsHeading">
          <span>{{ t$('ocmmsApp.materialStockLine.detail.title') }}</span> {{ materialStockLine.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.materialStockLine.quantity') }}</span>
          </dt>
          <dd>
            <span>{{ materialStockLine.quantity }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockLine.snapshotQuantity') }}</span>
          </dt>
          <dd>
            <span>{{ materialStockLine.snapshotQuantity }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockLine.snapshotRevision') }}</span>
          </dt>
          <dd>
            <span>{{ materialStockLine.snapshotRevision }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockLine.postedDelta') }}</span>
          </dt>
          <dd>
            <span>{{ materialStockLine.postedDelta }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockLine.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ materialStockLine.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockLine.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="materialStockLine.createdDate">{{ formatDateLong(materialStockLine.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockLine.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ materialStockLine.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockLine.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="materialStockLine.lastModifiedDate">{{ formatDateLong(materialStockLine.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockLine.document') }}</span>
          </dt>
          <dd>
            <div v-if="materialStockLine.document">
              <router-link
                :to="{ name: 'MaterialStockDocumentView', params: { materialStockDocumentId: materialStockLine.document.id } }"
                >{{ materialStockLine.document.id }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockLine.material') }}</span>
          </dt>
          <dd>
            <div v-if="materialStockLine.material">
              <router-link :to="{ name: 'MaterialInventoryView', params: { materialInventoryId: materialStockLine.material.id } }">{{
                materialStockLine.material.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockLine.location') }}</span>
          </dt>
          <dd>
            <div v-if="materialStockLine.location">
              <router-link :to="{ name: 'StockLocationView', params: { stockLocationId: materialStockLine.location.id } }">{{
                materialStockLine.location.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockLine.procurement') }}</span>
          </dt>
          <dd>
            <div v-if="materialStockLine.procurement">
              <router-link
                :to="{ name: 'ProcurementInformationView', params: { procurementInformationId: materialStockLine.procurement.id } }"
                >{{ materialStockLine.procurement.requisition }}</router-link
              >
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="materialStockLine.id"
          :to="{ name: 'MaterialStockLineEdit', params: { materialStockLineId: materialStockLine.id } }"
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

<script lang="ts" src="./material-stock-line-details.component.ts"></script>
