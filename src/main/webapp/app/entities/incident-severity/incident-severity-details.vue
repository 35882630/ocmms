<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="incidentSeverity">
        <h2 class="jh-entity-heading" data-cy="incidentSeverityDetailsHeading">
          <span>{{ t$('ocmmsApp.incidentSeverity.detail.title') }}</span> {{ incidentSeverity.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.incidentSeverity.code') }}</span>
          </dt>
          <dd>
            <span>{{ incidentSeverity.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.incidentSeverity.description') }}</span>
          </dt>
          <dd>
            <span>{{ incidentSeverity.description }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="incidentSeverity.id"
          :to="{ name: 'IncidentSeverityEdit', params: { incidentSeverityId: incidentSeverity.id } }"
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

<script lang="ts" src="./incident-severity-details.component.ts"></script>
