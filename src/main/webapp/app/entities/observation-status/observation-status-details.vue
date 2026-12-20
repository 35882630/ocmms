<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="observationStatus">
        <h2 class="jh-entity-heading" data-cy="observationStatusDetailsHeading">
          <span>{{ t$('ocmmsApp.observationStatus.detail.title') }}</span> {{ observationStatus.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.observationStatus.code') }}</span>
          </dt>
          <dd>
            <span>{{ observationStatus.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationStatus.description') }}</span>
          </dt>
          <dd>
            <span>{{ observationStatus.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationStatus.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ observationStatus.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationStatus.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="observationStatus.createdDate">{{ formatDateLong(observationStatus.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationStatus.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ observationStatus.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationStatus.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="observationStatus.lastModifiedDate">{{ formatDateLong(observationStatus.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="observationStatus.id"
          :to="{ name: 'ObservationStatusEdit', params: { observationStatusId: observationStatus.id } }"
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

<script lang="ts" src="./observation-status-details.component.ts"></script>
