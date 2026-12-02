<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="workAtHeightPermit">
        <h2 class="jh-entity-heading" data-cy="workAtHeightPermitDetailsHeading">
          <span>{{ t$('ocmmsApp.workAtHeightPermit.detail.title') }}</span> {{ workAtHeightPermit.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.workAtHeightPermit.workHeightMeters') }}</span>
          </dt>
          <dd>
            <span>{{ workAtHeightPermit.workHeightMeters }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workAtHeightPermit.fallProtectionRequired') }}</span>
          </dt>
          <dd>
            <span>{{ workAtHeightPermit.fallProtectionRequired }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workAtHeightPermit.fallProtectionInspected') }}</span>
          </dt>
          <dd>
            <span>{{ workAtHeightPermit.fallProtectionInspected }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workAtHeightPermit.scaffoldUsed') }}</span>
          </dt>
          <dd>
            <span>{{ workAtHeightPermit.scaffoldUsed }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workAtHeightPermit.scaffoldInspectionValid') }}</span>
          </dt>
          <dd>
            <span>{{ workAtHeightPermit.scaffoldInspectionValid }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workAtHeightPermit.rescuePlan') }}</span>
          </dt>
          <dd>
            <span>{{ workAtHeightPermit.rescuePlan }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workAtHeightPermit.workPermit') }}</span>
          </dt>
          <dd>
            <div v-if="workAtHeightPermit.workPermit">
              <router-link :to="{ name: 'WorkPermitView', params: { workPermitId: workAtHeightPermit.workPermit.id } }">{{
                workAtHeightPermit.workPermit.permitNumber
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="workAtHeightPermit.id"
          :to="{ name: 'WorkAtHeightPermitEdit', params: { workAtHeightPermitId: workAtHeightPermit.id } }"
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

<script lang="ts" src="./work-at-height-permit-details.component.ts"></script>
