<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="incidentCategory">
        <h2 class="jh-entity-heading" data-cy="incidentCategoryDetailsHeading">
          <span>{{ t$('ocmmsApp.incidentCategory.detail.title') }}</span> {{ incidentCategory.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.incidentCategory.code') }}</span>
          </dt>
          <dd>
            <span>{{ incidentCategory.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.incidentCategory.description') }}</span>
          </dt>
          <dd>
            <span>{{ incidentCategory.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.incidentCategory.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ incidentCategory.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.incidentCategory.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="incidentCategory.createdDate">{{ formatDateLong(incidentCategory.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.incidentCategory.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ incidentCategory.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.incidentCategory.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="incidentCategory.lastModifiedDate">{{ formatDateLong(incidentCategory.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="incidentCategory.id"
          :to="{ name: 'IncidentCategoryEdit', params: { incidentCategoryId: incidentCategory.id } }"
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

<script lang="ts" src="./incident-category-details.component.ts"></script>
