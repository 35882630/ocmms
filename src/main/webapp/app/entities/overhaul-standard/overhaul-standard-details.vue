<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="overhaulStandard">
        <h2 class="jh-entity-heading" data-cy="overhaulStandardDetailsHeading">
          <span>{{ t$('ocmmsApp.overhaulStandard.detail.title') }}</span> {{ overhaulStandard.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandard.standardCode') }}</span>
          </dt>
          <dd>
            <span>{{ overhaulStandard.standardCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandard.name') }}</span>
          </dt>
          <dd>
            <span>{{ overhaulStandard.name }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandard.version') }}</span>
          </dt>
          <dd>
            <span>{{ overhaulStandard.version }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandard.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.MaintenanceStandardStatus.' + overhaulStandard.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandard.scope') }}</span>
          </dt>
          <dd>
            <span>{{ overhaulStandard.scope }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandard.acceptanceCriteria') }}</span>
          </dt>
          <dd>
            <span>{{ overhaulStandard.acceptanceCriteria }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandard.safetyRequirements') }}</span>
          </dt>
          <dd>
            <span>{{ overhaulStandard.safetyRequirements }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandard.estimatedDurationHours') }}</span>
          </dt>
          <dd>
            <span>{{ overhaulStandard.estimatedDurationHours }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandard.validFrom') }}</span>
          </dt>
          <dd>
            <span>{{ overhaulStandard.validFrom }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandard.validTo') }}</span>
          </dt>
          <dd>
            <span>{{ overhaulStandard.validTo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandard.approvedAt') }}</span>
          </dt>
          <dd>
            <span v-if="overhaulStandard.approvedAt">{{ formatDateLong(overhaulStandard.approvedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandard.notes') }}</span>
          </dt>
          <dd>
            <span>{{ overhaulStandard.notes }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandard.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ overhaulStandard.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandard.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="overhaulStandard.createdDate">{{ formatDateLong(overhaulStandard.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandard.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ overhaulStandard.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandard.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="overhaulStandard.lastModifiedDate">{{ formatDateLong(overhaulStandard.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="overhaulStandard.id"
          :to="{ name: 'OverhaulStandardEdit', params: { overhaulStandardId: overhaulStandard.id } }"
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

<script lang="ts" src="./overhaul-standard-details.component.ts"></script>
