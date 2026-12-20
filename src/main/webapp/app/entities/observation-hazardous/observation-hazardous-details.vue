<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="observationHazardous">
        <h2 class="jh-entity-heading" data-cy="observationHazardousDetailsHeading">
          <span>{{ t$('ocmmsApp.observationHazardous.detail.title') }}</span> {{ observationHazardous.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.observationHazardous.description') }}</span>
          </dt>
          <dd>
            <span>{{ observationHazardous.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationHazardous.submitDate') }}</span>
          </dt>
          <dd>
            <span>{{ observationHazardous.submitDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationHazardous.observationDateTime') }}</span>
          </dt>
          <dd>
            <span v-if="observationHazardous.observationDateTime">{{ formatDateLong(observationHazardous.observationDateTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationHazardous.highPotential') }}</span>
          </dt>
          <dd>
            <span>{{ observationHazardous.highPotential }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationHazardous.memo') }}</span>
          </dt>
          <dd>
            <span>{{ observationHazardous.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationHazardous.rewardPoint') }}</span>
          </dt>
          <dd>
            <span>{{ observationHazardous.rewardPoint }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationHazardous.plannedCompletionTime') }}</span>
          </dt>
          <dd>
            <span v-if="observationHazardous.plannedCompletionTime">{{ formatDateLong(observationHazardous.plannedCompletionTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationHazardous.overDue') }}</span>
          </dt>
          <dd>
            <span>{{ observationHazardous.overDue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationHazardous.actualCompletionTime') }}</span>
          </dt>
          <dd>
            <span v-if="observationHazardous.actualCompletionTime">{{ formatDateLong(observationHazardous.actualCompletionTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationHazardous.code') }}</span>
          </dt>
          <dd>
            <span>{{ observationHazardous.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationHazardous.severity') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.IncidentSeverity.' + observationHazardous.severity) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationHazardous.category') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.IncidentCategory.' + observationHazardous.category) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationHazardous.type') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.IncidentType.' + observationHazardous.type) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationHazardous.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.ObservationStatus.' + observationHazardous.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationHazardous.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ observationHazardous.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationHazardous.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="observationHazardous.createdDate">{{ formatDateLong(observationHazardous.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationHazardous.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ observationHazardous.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationHazardous.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="observationHazardous.lastModifiedDate">{{ formatDateLong(observationHazardous.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationHazardous.submitter') }}</span>
          </dt>
          <dd>
            <div v-if="observationHazardous.submitter">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: observationHazardous.submitter.id } }">{{
                observationHazardous.submitter.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationHazardous.owner') }}</span>
          </dt>
          <dd>
            <div v-if="observationHazardous.owner">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: observationHazardous.owner.id } }">{{
                observationHazardous.owner.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationHazardous.functionalLocation') }}</span>
          </dt>
          <dd>
            <div v-if="observationHazardous.functionalLocation">
              <router-link
                :to="{ name: 'FunctionalLocationView', params: { functionalLocationId: observationHazardous.functionalLocation.id } }"
                >{{ observationHazardous.functionalLocation.tag }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationHazardous.equipment') }}</span>
          </dt>
          <dd>
            <div v-if="observationHazardous.equipment">
              <router-link :to="{ name: 'EquipmentView', params: { equipmentId: observationHazardous.equipment.id } }">{{
                observationHazardous.equipment.tag
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.observationHazardous.abcIndicator') }}</span>
          </dt>
          <dd>
            <div v-if="observationHazardous.abcIndicator">
              <router-link :to="{ name: 'AbcIndicatorView', params: { abcIndicatorId: observationHazardous.abcIndicator.id } }">{{
                observationHazardous.abcIndicator.riskLevel
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="observationHazardous.id"
          :to="{ name: 'ObservationHazardousEdit', params: { observationHazardousId: observationHazardous.id } }"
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

<script lang="ts" src="./observation-hazardous-details.component.ts"></script>
