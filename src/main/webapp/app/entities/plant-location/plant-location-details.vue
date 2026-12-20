<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="plantLocation">
        <h2 class="jh-entity-heading" data-cy="plantLocationDetailsHeading">
          <span>{{ t$('ocmmsApp.plantLocation.detail.title') }}</span> {{ plantLocation.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.plantLocation.code') }}</span>
          </dt>
          <dd>
            <span>{{ plantLocation.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.plantLocation.description') }}</span>
          </dt>
          <dd>
            <span>{{ plantLocation.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.plantLocation.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ plantLocation.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.plantLocation.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="plantLocation.createdDate">{{ formatDateLong(plantLocation.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.plantLocation.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ plantLocation.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.plantLocation.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="plantLocation.lastModifiedDate">{{ formatDateLong(plantLocation.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.plantLocation.organization') }}</span>
          </dt>
          <dd>
            <div v-if="plantLocation.organization">
              <router-link :to="{ name: 'OrganizationView', params: { organizationId: plantLocation.organization.id } }">{{
                plantLocation.organization.orgName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="plantLocation.id"
          :to="{ name: 'PlantLocationEdit', params: { plantLocationId: plantLocation.id } }"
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

<script lang="ts" src="./plant-location-details.component.ts"></script>
