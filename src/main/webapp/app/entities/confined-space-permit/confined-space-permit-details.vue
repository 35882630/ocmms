<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="confinedSpacePermit">
        <h2 class="jh-entity-heading" data-cy="confinedSpacePermitDetailsHeading">
          <span>{{ t$('ocmmsApp.confinedSpacePermit.detail.title') }}</span> {{ confinedSpacePermit.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.confinedSpacePermit.spaceDescription') }}</span>
          </dt>
          <dd>
            <span>{{ confinedSpacePermit.spaceDescription }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.confinedSpacePermit.oxygenPercent') }}</span>
          </dt>
          <dd>
            <span>{{ confinedSpacePermit.oxygenPercent }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.confinedSpacePermit.combustibleGasPercentLEL') }}</span>
          </dt>
          <dd>
            <span>{{ confinedSpacePermit.combustibleGasPercentLEL }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.confinedSpacePermit.toxicGasPpm') }}</span>
          </dt>
          <dd>
            <span>{{ confinedSpacePermit.toxicGasPpm }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.confinedSpacePermit.ventilationProvided') }}</span>
          </dt>
          <dd>
            <span>{{ confinedSpacePermit.ventilationProvided }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.confinedSpacePermit.attendantName') }}</span>
          </dt>
          <dd>
            <span>{{ confinedSpacePermit.attendantName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.confinedSpacePermit.rescuePlan') }}</span>
          </dt>
          <dd>
            <span>{{ confinedSpacePermit.rescuePlan }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.confinedSpacePermit.isolationVerified') }}</span>
          </dt>
          <dd>
            <span>{{ confinedSpacePermit.isolationVerified }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.confinedSpacePermit.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ confinedSpacePermit.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.confinedSpacePermit.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="confinedSpacePermit.createdDate">{{ formatDateLong(confinedSpacePermit.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.confinedSpacePermit.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ confinedSpacePermit.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.confinedSpacePermit.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="confinedSpacePermit.lastModifiedDate">{{ formatDateLong(confinedSpacePermit.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.confinedSpacePermit.workPermit') }}</span>
          </dt>
          <dd>
            <div v-if="confinedSpacePermit.workPermit">
              <router-link :to="{ name: 'WorkPermitView', params: { workPermitId: confinedSpacePermit.workPermit.id } }">{{
                confinedSpacePermit.workPermit.permitNumber
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="confinedSpacePermit.id"
          :to="{ name: 'ConfinedSpacePermitEdit', params: { confinedSpacePermitId: confinedSpacePermit.id } }"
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

<script lang="ts" src="./confined-space-permit-details.component.ts"></script>
