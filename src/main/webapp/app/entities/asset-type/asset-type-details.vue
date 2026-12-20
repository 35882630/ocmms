<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="assetType">
        <h2 class="jh-entity-heading" data-cy="assetTypeDetailsHeading">
          <span>{{ t$('ocmmsApp.assetType.detail.title') }}</span> {{ assetType.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.assetType.code') }}</span>
          </dt>
          <dd>
            <span>{{ assetType.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.assetType.description') }}</span>
          </dt>
          <dd>
            <span>{{ assetType.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.assetType.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ assetType.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.assetType.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="assetType.createdDate">{{ formatDateLong(assetType.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.assetType.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ assetType.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.assetType.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="assetType.lastModifiedDate">{{ formatDateLong(assetType.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="assetType.id"
          :to="{ name: 'AssetTypeEdit', params: { assetTypeId: assetType.id } }"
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

<script lang="ts" src="./asset-type-details.component.ts"></script>
