<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="costCenter">
        <h2 class="jh-entity-heading" data-cy="costCenterDetailsHeading">
          <span>{{ t$('ocmmsApp.costCenter.detail.title') }}</span> {{ costCenter.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.costCenter.code') }}</span>
          </dt>
          <dd>
            <span>{{ costCenter.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.costCenter.description') }}</span>
          </dt>
          <dd>
            <span>{{ costCenter.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.costCenter.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ costCenter.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.costCenter.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="costCenter.createdDate">{{ formatDateLong(costCenter.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.costCenter.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ costCenter.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.costCenter.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="costCenter.lastModifiedDate">{{ formatDateLong(costCenter.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.costCenter.organization') }}</span>
          </dt>
          <dd>
            <div v-if="costCenter.organization">
              <router-link :to="{ name: 'OrganizationView', params: { organizationId: costCenter.organization.id } }">{{
                costCenter.organization.orgName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="costCenter.id"
          :to="{ name: 'CostCenterEdit', params: { costCenterId: costCenter.id } }"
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

<script lang="ts" src="./cost-center-details.component.ts"></script>
