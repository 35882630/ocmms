<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="excavationPermit">
        <h2 class="jh-entity-heading" data-cy="excavationPermitDetailsHeading">
          <span>{{ t$('ocmmsApp.excavationPermit.detail.title') }}</span> {{ excavationPermit.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.excavationPermit.depthMeters') }}</span>
          </dt>
          <dd>
            <span>{{ excavationPermit.depthMeters }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.excavationPermit.soilType') }}</span>
          </dt>
          <dd>
            <span>{{ excavationPermit.soilType }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.excavationPermit.undergroundUtilitiesLocated') }}</span>
          </dt>
          <dd>
            <span>{{ excavationPermit.undergroundUtilitiesLocated }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.excavationPermit.shoringRequired') }}</span>
          </dt>
          <dd>
            <span>{{ excavationPermit.shoringRequired }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.excavationPermit.shoringInstalled') }}</span>
          </dt>
          <dd>
            <span>{{ excavationPermit.shoringInstalled }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.excavationPermit.barricadesInstalled') }}</span>
          </dt>
          <dd>
            <span>{{ excavationPermit.barricadesInstalled }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.excavationPermit.permitToDigObtained') }}</span>
          </dt>
          <dd>
            <span>{{ excavationPermit.permitToDigObtained }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.excavationPermit.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ excavationPermit.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.excavationPermit.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="excavationPermit.createdDate">{{ formatDateLong(excavationPermit.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.excavationPermit.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ excavationPermit.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.excavationPermit.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="excavationPermit.lastModifiedDate">{{ formatDateLong(excavationPermit.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.excavationPermit.workPermit') }}</span>
          </dt>
          <dd>
            <div v-if="excavationPermit.workPermit">
              <router-link :to="{ name: 'WorkPermitView', params: { workPermitId: excavationPermit.workPermit.id } }">{{
                excavationPermit.workPermit.permitNumber
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="excavationPermit.id"
          :to="{ name: 'ExcavationPermitEdit', params: { excavationPermitId: excavationPermit.id } }"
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

<script lang="ts" src="./excavation-permit-details.component.ts"></script>
