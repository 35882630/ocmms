<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="inspectionStandard">
        <h2 class="jh-entity-heading" data-cy="inspectionStandardDetailsHeading">
          <span>{{ t$('ocmmsApp.inspectionStandard.detail.title') }}</span> {{ inspectionStandard.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandard.standardCode') }}</span>
          </dt>
          <dd>
            <span>{{ inspectionStandard.standardCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandard.name') }}</span>
          </dt>
          <dd>
            <span>{{ inspectionStandard.name }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandard.version') }}</span>
          </dt>
          <dd>
            <span>{{ inspectionStandard.version }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandard.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.MaintenanceStandardStatus.' + inspectionStandard.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandard.description') }}</span>
          </dt>
          <dd>
            <span>{{ inspectionStandard.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandard.frequencyValue') }}</span>
          </dt>
          <dd>
            <span>{{ inspectionStandard.frequencyValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandard.frequencyUnit') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.MaintenanceIntervalUnit.' + inspectionStandard.frequencyUnit) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandard.validFrom') }}</span>
          </dt>
          <dd>
            <span>{{ inspectionStandard.validFrom }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandard.validTo') }}</span>
          </dt>
          <dd>
            <span>{{ inspectionStandard.validTo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandard.approvedAt') }}</span>
          </dt>
          <dd>
            <span v-if="inspectionStandard.approvedAt">{{ formatDateLong(inspectionStandard.approvedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandard.notes') }}</span>
          </dt>
          <dd>
            <span>{{ inspectionStandard.notes }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandard.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ inspectionStandard.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandard.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="inspectionStandard.createdDate">{{ formatDateLong(inspectionStandard.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandard.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ inspectionStandard.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandard.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="inspectionStandard.lastModifiedDate">{{ formatDateLong(inspectionStandard.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="inspectionStandard.id"
          :to="{ name: 'InspectionStandardEdit', params: { inspectionStandardId: inspectionStandard.id } }"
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

<script lang="ts" src="./inspection-standard-details.component.ts"></script>
