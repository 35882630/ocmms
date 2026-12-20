<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="overhaulStandardStep">
        <h2 class="jh-entity-heading" data-cy="overhaulStandardStepDetailsHeading">
          <span>{{ t$('ocmmsApp.overhaulStandardStep.detail.title') }}</span> {{ overhaulStandardStep.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandardStep.stepCode') }}</span>
          </dt>
          <dd>
            <span>{{ overhaulStandardStep.stepCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandardStep.sequenceNumber') }}</span>
          </dt>
          <dd>
            <span>{{ overhaulStandardStep.sequenceNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandardStep.name') }}</span>
          </dt>
          <dd>
            <span>{{ overhaulStandardStep.name }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandardStep.description') }}</span>
          </dt>
          <dd>
            <span>{{ overhaulStandardStep.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandardStep.acceptanceCriteria') }}</span>
          </dt>
          <dd>
            <span>{{ overhaulStandardStep.acceptanceCriteria }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandardStep.mandatory') }}</span>
          </dt>
          <dd>
            <span>{{ overhaulStandardStep.mandatory }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandardStep.estimatedDurationHours') }}</span>
          </dt>
          <dd>
            <span>{{ overhaulStandardStep.estimatedDurationHours }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandardStep.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ overhaulStandardStep.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandardStep.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="overhaulStandardStep.createdDate">{{ formatDateLong(overhaulStandardStep.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandardStep.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ overhaulStandardStep.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandardStep.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="overhaulStandardStep.lastModifiedDate">{{ formatDateLong(overhaulStandardStep.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overhaulStandardStep.standard') }}</span>
          </dt>
          <dd>
            <div v-if="overhaulStandardStep.standard">
              <router-link :to="{ name: 'OverhaulStandardView', params: { overhaulStandardId: overhaulStandardStep.standard.id } }">{{
                overhaulStandardStep.standard.standardCode
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="overhaulStandardStep.id"
          :to="{ name: 'OverhaulStandardStepEdit', params: { overhaulStandardStepId: overhaulStandardStep.id } }"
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

<script lang="ts" src="./overhaul-standard-step-details.component.ts"></script>
