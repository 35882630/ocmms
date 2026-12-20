<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="lotoGeneralInformation">
        <h2 class="jh-entity-heading" data-cy="lotoGeneralInformationDetailsHeading">
          <span>{{ t$('ocmmsApp.lotoGeneralInformation.detail.title') }}</span> {{ lotoGeneralInformation.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.lotoGeneralInformation.logoUrl') }}</span>
          </dt>
          <dd>
            <span>{{ lotoGeneralInformation.logoUrl }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoGeneralInformation.preparation') }}</span>
          </dt>
          <dd>
            <span>{{ lotoGeneralInformation.preparation }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoGeneralInformation.restorationEnergySource') }}</span>
          </dt>
          <dd>
            <span>{{ lotoGeneralInformation.restorationEnergySource }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoGeneralInformation.safetyReminder') }}</span>
          </dt>
          <dd>
            <span>{{ lotoGeneralInformation.safetyReminder }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoGeneralInformation.shutdown') }}</span>
          </dt>
          <dd>
            <span>{{ lotoGeneralInformation.shutdown }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoGeneralInformation.title') }}</span>
          </dt>
          <dd>
            <span>{{ lotoGeneralInformation.title }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoGeneralInformation.execution') }}</span>
          </dt>
          <dd>
            <span>{{ lotoGeneralInformation.execution }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoGeneralInformation.pointReminder') }}</span>
          </dt>
          <dd>
            <span>{{ lotoGeneralInformation.pointReminder }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoGeneralInformation.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ lotoGeneralInformation.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoGeneralInformation.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="lotoGeneralInformation.createdDate">{{ formatDateLong(lotoGeneralInformation.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoGeneralInformation.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ lotoGeneralInformation.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoGeneralInformation.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="lotoGeneralInformation.lastModifiedDate">{{ formatDateLong(lotoGeneralInformation.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="lotoGeneralInformation.id"
          :to="{ name: 'LotoGeneralInformationEdit', params: { lotoGeneralInformationId: lotoGeneralInformation.id } }"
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

<script lang="ts" src="./loto-general-information-details.component.ts"></script>
