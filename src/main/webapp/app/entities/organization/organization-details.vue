<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="organization">
        <h2 class="jh-entity-heading" data-cy="organizationDetailsHeading">
          <span>{{ t$('ocmmsApp.organization.detail.title') }}</span> {{ organization.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.organization.code') }}</span>
          </dt>
          <dd>
            <span>{{ organization.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organization.description') }}</span>
          </dt>
          <dd>
            <span>{{ organization.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organization.address') }}</span>
          </dt>
          <dd>
            <span>{{ organization.address }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organization.phone') }}</span>
          </dt>
          <dd>
            <span>{{ organization.phone }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organization.mail') }}</span>
          </dt>
          <dd>
            <span>{{ organization.mail }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organization.disabled') }}</span>
          </dt>
          <dd>
            <span>{{ organization.disabled }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="organization.id"
          :to="{ name: 'OrganizationEdit', params: { organizationId: organization.id } }"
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

<script lang="ts" src="./organization-details.component.ts"></script>
