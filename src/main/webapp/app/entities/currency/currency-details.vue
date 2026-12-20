<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="currency">
        <h2 class="jh-entity-heading" data-cy="currencyDetailsHeading">
          <span>{{ t$('ocmmsApp.currency.detail.title') }}</span> {{ currency.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.currency.code') }}</span>
          </dt>
          <dd>
            <span>{{ currency.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.currency.showabled') }}</span>
          </dt>
          <dd>
            <span>{{ currency.showabled }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.currency.description') }}</span>
          </dt>
          <dd>
            <span>{{ currency.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.currency.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ currency.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.currency.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="currency.createdDate">{{ formatDateLong(currency.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.currency.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ currency.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.currency.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="currency.lastModifiedDate">{{ formatDateLong(currency.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link v-if="currency.id" :to="{ name: 'CurrencyEdit', params: { currencyId: currency.id } }" custom v-slot="{ navigate }">
          <button @click="navigate" class="btn btn-primary">
            <font-awesome-icon icon="pencil-alt"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.edit') }}</span>
          </button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./currency-details.component.ts"></script>
