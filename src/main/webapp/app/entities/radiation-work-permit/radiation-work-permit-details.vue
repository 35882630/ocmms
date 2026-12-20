<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="radiationWorkPermit">
        <h2 class="jh-entity-heading" data-cy="radiationWorkPermitDetailsHeading">
          <span>{{ t$('ocmmsApp.radiationWorkPermit.detail.title') }}</span> {{ radiationWorkPermit.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.radiationWorkPermit.radiationSource') }}</span>
          </dt>
          <dd>
            <span>{{ radiationWorkPermit.radiationSource }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.radiationWorkPermit.radiationType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.RadiationType.' + radiationWorkPermit.radiationType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.radiationWorkPermit.doseRateMicrosievertPerHour') }}</span>
          </dt>
          <dd>
            <span>{{ radiationWorkPermit.doseRateMicrosievertPerHour }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.radiationWorkPermit.dosimeterRequired') }}</span>
          </dt>
          <dd>
            <span>{{ radiationWorkPermit.dosimeterRequired }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.radiationWorkPermit.dosimeterAvailable') }}</span>
          </dt>
          <dd>
            <span>{{ radiationWorkPermit.dosimeterAvailable }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.radiationWorkPermit.radiationSurveyCompleted') }}</span>
          </dt>
          <dd>
            <span>{{ radiationWorkPermit.radiationSurveyCompleted }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.radiationWorkPermit.controlledAreaEstablished') }}</span>
          </dt>
          <dd>
            <span>{{ radiationWorkPermit.controlledAreaEstablished }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.radiationWorkPermit.radiationSafetyOfficer') }}</span>
          </dt>
          <dd>
            <span>{{ radiationWorkPermit.radiationSafetyOfficer }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.radiationWorkPermit.emergencyPlan') }}</span>
          </dt>
          <dd>
            <span>{{ radiationWorkPermit.emergencyPlan }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.radiationWorkPermit.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ radiationWorkPermit.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.radiationWorkPermit.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="radiationWorkPermit.createdDate">{{ formatDateLong(radiationWorkPermit.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.radiationWorkPermit.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ radiationWorkPermit.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.radiationWorkPermit.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="radiationWorkPermit.lastModifiedDate">{{ formatDateLong(radiationWorkPermit.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.radiationWorkPermit.workPermit') }}</span>
          </dt>
          <dd>
            <div v-if="radiationWorkPermit.workPermit">
              <router-link :to="{ name: 'WorkPermitView', params: { workPermitId: radiationWorkPermit.workPermit.id } }">{{
                radiationWorkPermit.workPermit.permitNumber
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="radiationWorkPermit.id"
          :to="{ name: 'RadiationWorkPermitEdit', params: { radiationWorkPermitId: radiationWorkPermit.id } }"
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

<script lang="ts" src="./radiation-work-permit-details.component.ts"></script>
