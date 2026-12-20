<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="lotoPotentialHazardous">
        <h2 class="jh-entity-heading" data-cy="lotoPotentialHazardousDetailsHeading">
          <span>{{ t$('ocmmsApp.lotoPotentialHazardous.detail.title') }}</span> {{ lotoPotentialHazardous.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.lotoPotentialHazardous.code') }}</span>
          </dt>
          <dd>
            <span>{{ lotoPotentialHazardous.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoPotentialHazardous.description') }}</span>
          </dt>
          <dd>
            <span>{{ lotoPotentialHazardous.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoPotentialHazardous.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ lotoPotentialHazardous.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoPotentialHazardous.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="lotoPotentialHazardous.createdDate">{{ formatDateLong(lotoPotentialHazardous.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoPotentialHazardous.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ lotoPotentialHazardous.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoPotentialHazardous.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="lotoPotentialHazardous.lastModifiedDate">{{ formatDateLong(lotoPotentialHazardous.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="lotoPotentialHazardous.id"
          :to="{ name: 'LotoPotentialHazardousEdit', params: { lotoPotentialHazardousId: lotoPotentialHazardous.id } }"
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

<script lang="ts" src="./loto-potential-hazardous-details.component.ts"></script>
