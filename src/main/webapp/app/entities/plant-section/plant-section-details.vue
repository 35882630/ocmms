<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="plantSection">
        <h2 class="jh-entity-heading" data-cy="plantSectionDetailsHeading">
          <span>{{ t$('ocmmsApp.plantSection.detail.title') }}</span> {{ plantSection.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.plantSection.description') }}</span>
          </dt>
          <dd>
            <span>{{ plantSection.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.plantSection.code') }}</span>
          </dt>
          <dd>
            <span>{{ plantSection.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.plantSection.sectionPhoneNumber') }}</span>
          </dt>
          <dd>
            <span>{{ plantSection.sectionPhoneNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.plantSection.memo') }}</span>
          </dt>
          <dd>
            <span>{{ plantSection.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.plantSection.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ plantSection.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.plantSection.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="plantSection.createdDate">{{ formatDateLong(plantSection.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.plantSection.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ plantSection.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.plantSection.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="plantSection.lastModifiedDate">{{ formatDateLong(plantSection.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.plantSection.organization') }}</span>
          </dt>
          <dd>
            <div v-if="plantSection.organization">
              <router-link :to="{ name: 'OrganizationView', params: { organizationId: plantSection.organization.id } }">{{
                plantSection.organization.orgName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="plantSection.id"
          :to="{ name: 'PlantSectionEdit', params: { plantSectionId: plantSection.id } }"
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

<script lang="ts" src="./plant-section-details.component.ts"></script>
