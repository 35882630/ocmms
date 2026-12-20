<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="maintenanceStandard">
        <h2 class="jh-entity-heading" data-cy="maintenanceStandardDetailsHeading">
          <span>{{ t$('ocmmsApp.maintenanceStandard.detail.title') }}</span> {{ maintenanceStandard.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandard.standardCode') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceStandard.standardCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandard.name') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceStandard.name }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandard.version') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceStandard.version }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandard.strategy') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.MaintenanceStrategy.' + maintenanceStandard.strategy) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandard.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.MaintenanceStandardStatus.' + maintenanceStandard.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandard.description') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceStandard.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandard.intervalValue') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceStandard.intervalValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandard.intervalUnit') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.MaintenanceIntervalUnit.' + maintenanceStandard.intervalUnit) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandard.recommendedAction') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceStandard.recommendedAction }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandard.validFrom') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceStandard.validFrom }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandard.validTo') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceStandard.validTo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandard.approvedAt') }}</span>
          </dt>
          <dd>
            <span v-if="maintenanceStandard.approvedAt">{{ formatDateLong(maintenanceStandard.approvedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandard.notes') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceStandard.notes }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandard.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceStandard.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandard.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="maintenanceStandard.createdDate">{{ formatDateLong(maintenanceStandard.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandard.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceStandard.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandard.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="maintenanceStandard.lastModifiedDate">{{ formatDateLong(maintenanceStandard.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="maintenanceStandard.id"
          :to="{ name: 'MaintenanceStandardEdit', params: { maintenanceStandardId: maintenanceStandard.id } }"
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

<script lang="ts" src="./maintenance-standard-details.component.ts"></script>
