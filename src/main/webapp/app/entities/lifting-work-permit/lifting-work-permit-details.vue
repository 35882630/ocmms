<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="liftingWorkPermit">
        <h2 class="jh-entity-heading" data-cy="liftingWorkPermitDetailsHeading">
          <span>{{ t$('ocmmsApp.liftingWorkPermit.detail.title') }}</span> {{ liftingWorkPermit.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.liftingWorkPermit.liftingPlanNumber') }}</span>
          </dt>
          <dd>
            <span>{{ liftingWorkPermit.liftingPlanNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.liftingWorkPermit.loadDescription') }}</span>
          </dt>
          <dd>
            <span>{{ liftingWorkPermit.loadDescription }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.liftingWorkPermit.loadWeightTons') }}</span>
          </dt>
          <dd>
            <span>{{ liftingWorkPermit.loadWeightTons }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.liftingWorkPermit.liftingEquipment') }}</span>
          </dt>
          <dd>
            <span>{{ liftingWorkPermit.liftingEquipment }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.liftingWorkPermit.equipmentInspectionValid') }}</span>
          </dt>
          <dd>
            <span>{{ liftingWorkPermit.equipmentInspectionValid }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.liftingWorkPermit.operatorQualified') }}</span>
          </dt>
          <dd>
            <span>{{ liftingWorkPermit.operatorQualified }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.liftingWorkPermit.riggingInspected') }}</span>
          </dt>
          <dd>
            <span>{{ liftingWorkPermit.riggingInspected }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.liftingWorkPermit.groundBearingChecked') }}</span>
          </dt>
          <dd>
            <span>{{ liftingWorkPermit.groundBearingChecked }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.liftingWorkPermit.exclusionZoneEstablished') }}</span>
          </dt>
          <dd>
            <span>{{ liftingWorkPermit.exclusionZoneEstablished }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.liftingWorkPermit.signalPersonName') }}</span>
          </dt>
          <dd>
            <span>{{ liftingWorkPermit.signalPersonName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.liftingWorkPermit.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ liftingWorkPermit.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.liftingWorkPermit.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="liftingWorkPermit.createdDate">{{ formatDateLong(liftingWorkPermit.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.liftingWorkPermit.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ liftingWorkPermit.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.liftingWorkPermit.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="liftingWorkPermit.lastModifiedDate">{{ formatDateLong(liftingWorkPermit.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.liftingWorkPermit.workPermit') }}</span>
          </dt>
          <dd>
            <div v-if="liftingWorkPermit.workPermit">
              <router-link :to="{ name: 'WorkPermitView', params: { workPermitId: liftingWorkPermit.workPermit.id } }">{{
                liftingWorkPermit.workPermit.permitNumber
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="liftingWorkPermit.id"
          :to="{ name: 'LiftingWorkPermitEdit', params: { liftingWorkPermitId: liftingWorkPermit.id } }"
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

<script lang="ts" src="./lifting-work-permit-details.component.ts"></script>
