<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="electricalWorkPermit">
        <h2 class="jh-entity-heading" data-cy="electricalWorkPermitDetailsHeading">
          <span>{{ t$('ocmmsApp.electricalWorkPermit.detail.title') }}</span> {{ electricalWorkPermit.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.electricalWorkPermit.equipmentOrCircuit') }}</span>
          </dt>
          <dd>
            <span>{{ electricalWorkPermit.equipmentOrCircuit }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricalWorkPermit.voltage') }}</span>
          </dt>
          <dd>
            <span>{{ electricalWorkPermit.voltage }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricalWorkPermit.isolationVerified') }}</span>
          </dt>
          <dd>
            <span>{{ electricalWorkPermit.isolationVerified }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricalWorkPermit.lotoApplied') }}</span>
          </dt>
          <dd>
            <span>{{ electricalWorkPermit.lotoApplied }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricalWorkPermit.absenceOfVoltageVerified') }}</span>
          </dt>
          <dd>
            <span>{{ electricalWorkPermit.absenceOfVoltageVerified }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricalWorkPermit.groundingApplied') }}</span>
          </dt>
          <dd>
            <span>{{ electricalWorkPermit.groundingApplied }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricalWorkPermit.arcFlashPpeAvailable') }}</span>
          </dt>
          <dd>
            <span>{{ electricalWorkPermit.arcFlashPpeAvailable }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricalWorkPermit.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ electricalWorkPermit.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricalWorkPermit.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="electricalWorkPermit.createdDate">{{ formatDateLong(electricalWorkPermit.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricalWorkPermit.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ electricalWorkPermit.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricalWorkPermit.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="electricalWorkPermit.lastModifiedDate">{{ formatDateLong(electricalWorkPermit.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricalWorkPermit.workPermit') }}</span>
          </dt>
          <dd>
            <div v-if="electricalWorkPermit.workPermit">
              <router-link :to="{ name: 'WorkPermitView', params: { workPermitId: electricalWorkPermit.workPermit.id } }">{{
                electricalWorkPermit.workPermit.permitNumber
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="electricalWorkPermit.id"
          :to="{ name: 'ElectricalWorkPermitEdit', params: { electricalWorkPermitId: electricalWorkPermit.id } }"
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

<script lang="ts" src="./electrical-work-permit-details.component.ts"></script>
