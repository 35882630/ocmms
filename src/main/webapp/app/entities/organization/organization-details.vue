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
            <span>{{ t$('ocmmsApp.organization.orgName') }}</span>
          </dt>
          <dd>
            <span>{{ organization.orgName }}</span>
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
            <span>{{ t$('ocmmsApp.organization.isSubOrg') }}</span>
          </dt>
          <dd>
            <span>{{ organization.isSubOrg }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organization.disabled') }}</span>
          </dt>
          <dd>
            <span>{{ organization.disabled }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organization.organizationLevel') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.OrganizationLevel.' + organization.organizationLevel) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organization.organizationType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.OrganizationType.' + organization.organizationType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organization.root') }}</span>
          </dt>
          <dd>
            <span>{{ organization.root }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organization.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ organization.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organization.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="organization.createdDate">{{ formatDateLong(organization.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organization.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ organization.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organization.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="organization.lastModifiedDate">{{ formatDateLong(organization.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organization.parentOrganization') }}</span>
          </dt>
          <dd>
            <div v-if="organization.parentOrganization">
              <router-link :to="{ name: 'OrganizationView', params: { organizationId: organization.parentOrganization.id } }">{{
                organization.parentOrganization.orgName
              }}</router-link>
            </div>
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
