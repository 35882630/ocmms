<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="lowTemperatureWorkPermit">
        <h2 class="jh-entity-heading" data-cy="lowTemperatureWorkPermitDetailsHeading">
          <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.detail.title') }}</span> {{ lowTemperatureWorkPermit.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.workTemperatureCelsius') }}</span>
          </dt>
          <dd>
            <span>{{ lowTemperatureWorkPermit.workTemperatureCelsius }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.exposureDurationMinutes') }}</span>
          </dt>
          <dd>
            <span>{{ lowTemperatureWorkPermit.exposureDurationMinutes }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.thermalProtectionAvailable') }}</span>
          </dt>
          <dd>
            <span>{{ lowTemperatureWorkPermit.thermalProtectionAvailable }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.warmUpBreakPlan') }}</span>
          </dt>
          <dd>
            <span>{{ lowTemperatureWorkPermit.warmUpBreakPlan }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.emergencyWarmingPlan') }}</span>
          </dt>
          <dd>
            <span>{{ lowTemperatureWorkPermit.emergencyWarmingPlan }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.buddySystemRequired') }}</span>
          </dt>
          <dd>
            <span>{{ lowTemperatureWorkPermit.buddySystemRequired }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.buddyAssigned') }}</span>
          </dt>
          <dd>
            <span>{{ lowTemperatureWorkPermit.buddyAssigned }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ lowTemperatureWorkPermit.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="lowTemperatureWorkPermit.createdDate">{{ formatDateLong(lowTemperatureWorkPermit.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ lowTemperatureWorkPermit.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="lowTemperatureWorkPermit.lastModifiedDate">{{ formatDateLong(lowTemperatureWorkPermit.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.workPermit') }}</span>
          </dt>
          <dd>
            <div v-if="lowTemperatureWorkPermit.workPermit">
              <router-link :to="{ name: 'WorkPermitView', params: { workPermitId: lowTemperatureWorkPermit.workPermit.id } }">{{
                lowTemperatureWorkPermit.workPermit.permitNumber
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="lowTemperatureWorkPermit.id"
          :to="{ name: 'LowTemperatureWorkPermitEdit', params: { lowTemperatureWorkPermitId: lowTemperatureWorkPermit.id } }"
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

<script lang="ts" src="./low-temperature-work-permit-details.component.ts"></script>
