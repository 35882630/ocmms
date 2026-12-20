<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="electricityIntensity">
        <h2 class="jh-entity-heading" data-cy="electricityIntensityDetailsHeading">
          <span>{{ t$('ocmmsApp.electricityIntensity.detail.title') }}</span> {{ electricityIntensity.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.electricityIntensity.dataRecordTime') }}</span>
          </dt>
          <dd>
            <span v-if="electricityIntensity.dataRecordTime">{{ formatDateLong(electricityIntensity.dataRecordTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityIntensity.resultValue') }}</span>
          </dt>
          <dd>
            <span>{{ electricityIntensity.resultValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityIntensity.memo') }}</span>
          </dt>
          <dd>
            <span>{{ electricityIntensity.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityIntensity.periodStart') }}</span>
          </dt>
          <dd>
            <span v-if="electricityIntensity.periodStart">{{ formatDateLong(electricityIntensity.periodStart) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityIntensity.periodEnd') }}</span>
          </dt>
          <dd>
            <span v-if="electricityIntensity.periodEnd">{{ formatDateLong(electricityIntensity.periodEnd) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityIntensity.consumptionKwh') }}</span>
          </dt>
          <dd>
            <span>{{ electricityIntensity.consumptionKwh }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityIntensity.productionQuantity') }}</span>
          </dt>
          <dd>
            <span>{{ electricityIntensity.productionQuantity }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityIntensity.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ electricityIntensity.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityIntensity.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="electricityIntensity.createdDate">{{ formatDateLong(electricityIntensity.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityIntensity.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ electricityIntensity.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityIntensity.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="electricityIntensity.lastModifiedDate">{{ formatDateLong(electricityIntensity.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityIntensity.plantSection') }}</span>
          </dt>
          <dd>
            <div v-if="electricityIntensity.plantSection">
              <router-link :to="{ name: 'PlantSectionView', params: { plantSectionId: electricityIntensity.plantSection.id } }">{{
                electricityIntensity.plantSection.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityIntensity.uom') }}</span>
          </dt>
          <dd>
            <div v-if="electricityIntensity.uom">
              <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: electricityIntensity.uom.id } }">{{
                electricityIntensity.uom.measurement
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.electricityIntensity.dashboardSubTopic') }}</span>
          </dt>
          <dd>
            <div v-if="electricityIntensity.dashboardSubTopic">
              <router-link
                :to="{ name: 'DashboardSubTopicView', params: { dashboardSubTopicId: electricityIntensity.dashboardSubTopic.id } }"
                >{{ electricityIntensity.dashboardSubTopic.subTopic }}</router-link
              >
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="electricityIntensity.id"
          :to="{ name: 'ElectricityIntensityEdit', params: { electricityIntensityId: electricityIntensity.id } }"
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

<script lang="ts" src="./electricity-intensity-details.component.ts"></script>
