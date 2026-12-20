<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="assetStatus">
        <h2 class="jh-entity-heading" data-cy="assetStatusDetailsHeading">
          <span>{{ t$('ocmmsApp.assetStatus.detail.title') }}</span> {{ assetStatus.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.assetStatus.code') }}</span>
          </dt>
          <dd>
            <span>{{ assetStatus.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.assetStatus.description') }}</span>
          </dt>
          <dd>
            <span>{{ assetStatus.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.assetStatus.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ assetStatus.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.assetStatus.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="assetStatus.createdDate">{{ formatDateLong(assetStatus.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.assetStatus.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ assetStatus.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.assetStatus.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="assetStatus.lastModifiedDate">{{ formatDateLong(assetStatus.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="assetStatus.id"
          :to="{ name: 'AssetStatusEdit', params: { assetStatusId: assetStatus.id } }"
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

<script lang="ts" src="./asset-status-details.component.ts"></script>
