<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="incidentType">
        <h2 class="jh-entity-heading" data-cy="incidentTypeDetailsHeading">
          <span>{{ t$('ocmmsApp.incidentType.detail.title') }}</span> {{ incidentType.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.incidentType.code') }}</span>
          </dt>
          <dd>
            <span>{{ incidentType.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.incidentType.description') }}</span>
          </dt>
          <dd>
            <span>{{ incidentType.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.incidentType.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ incidentType.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.incidentType.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="incidentType.createdDate">{{ formatDateLong(incidentType.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.incidentType.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ incidentType.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.incidentType.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="incidentType.lastModifiedDate">{{ formatDateLong(incidentType.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="incidentType.id"
          :to="{ name: 'IncidentTypeEdit', params: { incidentTypeId: incidentType.id } }"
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

<script lang="ts" src="./incident-type-details.component.ts"></script>
