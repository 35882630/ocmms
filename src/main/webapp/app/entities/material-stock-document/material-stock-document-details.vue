<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="materialStockDocument">
        <h2 class="jh-entity-heading" data-cy="materialStockDocumentDetailsHeading">
          <span>{{ t$('ocmmsApp.materialStockDocument.detail.title') }}</span> {{ materialStockDocument.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.materialStockDocument.kind') }}</span>
          </dt>
          <dd>
            <span>{{ materialStockDocument.kind }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockDocument.status') }}</span>
          </dt>
          <dd>
            <span>{{ materialStockDocument.status }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockDocument.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ materialStockDocument.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockDocument.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="materialStockDocument.createdDate">{{ formatDateLong(materialStockDocument.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockDocument.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ materialStockDocument.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockDocument.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="materialStockDocument.lastModifiedDate">{{ formatDateLong(materialStockDocument.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialStockDocument.originalDocument') }}</span>
          </dt>
          <dd>
            <div v-if="materialStockDocument.originalDocument">
              <router-link
                :to="{ name: 'MaterialStockDocumentView', params: { materialStockDocumentId: materialStockDocument.originalDocument.id } }"
                >{{ materialStockDocument.originalDocument.id }}</router-link
              >
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="materialStockDocument.id"
          :to="{ name: 'MaterialStockDocumentEdit', params: { materialStockDocumentId: materialStockDocument.id } }"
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

<script lang="ts" src="./material-stock-document-details.component.ts"></script>
