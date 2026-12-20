<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="solarDcArrayRealtimeData">
        <h2 class="jh-entity-heading" data-cy="solarDcArrayRealtimeDataDetailsHeading">
          <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.detail.title') }}</span> {{ solarDcArrayRealtimeData.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.sampledAt') }}</span>
          </dt>
          <dd>
            <span v-if="solarDcArrayRealtimeData.sampledAt">{{ formatDateLong(solarDcArrayRealtimeData.sampledAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.voltageV') }}</span>
          </dt>
          <dd>
            <span>{{ solarDcArrayRealtimeData.voltageV }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.currentA') }}</span>
          </dt>
          <dd>
            <span>{{ solarDcArrayRealtimeData.currentA }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.powerKw') }}</span>
          </dt>
          <dd>
            <span>{{ solarDcArrayRealtimeData.powerKw }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.normalizedOutputPct') }}</span>
          </dt>
          <dd>
            <span>{{ solarDcArrayRealtimeData.normalizedOutputPct }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.alarmCode') }}</span>
          </dt>
          <dd>
            <span>{{ solarDcArrayRealtimeData.alarmCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ solarDcArrayRealtimeData.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="solarDcArrayRealtimeData.createdDate">{{ formatDateLong(solarDcArrayRealtimeData.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ solarDcArrayRealtimeData.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="solarDcArrayRealtimeData.lastModifiedDate">{{ formatDateLong(solarDcArrayRealtimeData.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.dcArray') }}</span>
          </dt>
          <dd>
            <div v-if="solarDcArrayRealtimeData.dcArray">
              <router-link :to="{ name: 'SolarDcArrayView', params: { solarDcArrayId: solarDcArrayRealtimeData.dcArray.id } }">{{
                solarDcArrayRealtimeData.dcArray.arrayCode
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="solarDcArrayRealtimeData.id"
          :to="{ name: 'SolarDcArrayRealtimeDataEdit', params: { solarDcArrayRealtimeDataId: solarDcArrayRealtimeData.id } }"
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

<script lang="ts" src="./solar-dc-array-realtime-data-details.component.ts"></script>
