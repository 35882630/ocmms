<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="utilityMeter">
        <h2 class="jh-entity-heading" data-cy="utilityMeterDetailsHeading">
          <span>{{ t$('ocmmsApp.utilityMeter.detail.title') }}</span> {{ utilityMeter.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.utilityMeter.meterCode') }}</span>
          </dt>
          <dd>
            <span>{{ utilityMeter.meterCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityMeter.name') }}</span>
          </dt>
          <dd>
            <span>{{ utilityMeter.name }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityMeter.utilityType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.UtilityType.' + utilityMeter.utilityType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityMeter.serialNumber') }}</span>
          </dt>
          <dd>
            <span>{{ utilityMeter.serialNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityMeter.readingMode') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.MeterReadingMode.' + utilityMeter.readingMode) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityMeter.multiplier') }}</span>
          </dt>
          <dd>
            <span>{{ utilityMeter.multiplier }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityMeter.installationDate') }}</span>
          </dt>
          <dd>
            <span>{{ utilityMeter.installationDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityMeter.active') }}</span>
          </dt>
          <dd>
            <span>{{ utilityMeter.active }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityMeter.lastReadingAt') }}</span>
          </dt>
          <dd>
            <span v-if="utilityMeter.lastReadingAt">{{ formatDateLong(utilityMeter.lastReadingAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityMeter.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ utilityMeter.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityMeter.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="utilityMeter.createdDate">{{ formatDateLong(utilityMeter.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityMeter.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ utilityMeter.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityMeter.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="utilityMeter.lastModifiedDate">{{ formatDateLong(utilityMeter.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityMeter.unit') }}</span>
          </dt>
          <dd>
            <div v-if="utilityMeter.unit">
              <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: utilityMeter.unit.id } }">{{
                utilityMeter.unit.measurement
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityMeter.plantSection') }}</span>
          </dt>
          <dd>
            <div v-if="utilityMeter.plantSection">
              <router-link :to="{ name: 'PlantSectionView', params: { plantSectionId: utilityMeter.plantSection.id } }">{{
                utilityMeter.plantSection.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityMeter.functionalLocation') }}</span>
          </dt>
          <dd>
            <div v-if="utilityMeter.functionalLocation">
              <router-link :to="{ name: 'FunctionalLocationView', params: { functionalLocationId: utilityMeter.functionalLocation.id } }">{{
                utilityMeter.functionalLocation.tag
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="utilityMeter.id"
          :to="{ name: 'UtilityMeterEdit', params: { utilityMeterId: utilityMeter.id } }"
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

<script lang="ts" src="./utility-meter-details.component.ts"></script>
