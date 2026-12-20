<template>
  <div>
    <h2 id="page-heading" data-cy="SolarInverterRealtimeDataHeading">
      <span id="solar-inverter-realtime-data">{{ t$('ocmmsApp.solarInverterRealtimeData.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.solarInverterRealtimeData.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'SolarInverterRealtimeDataCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-solar-inverter-realtime-data"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.solarInverterRealtimeData.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && solarInverterRealtimeDatas?.length === 0">
      <span>{{ t$('ocmmsApp.solarInverterRealtimeData.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="solarInverterRealtimeDatas?.length > 0">
      <table class="table table-striped" aria-describedby="solarInverterRealtimeDatas">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('sampledAt')">
              <span>{{ t$('ocmmsApp.solarInverterRealtimeData.sampledAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="sampledAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('receivedAt')">
              <span>{{ t$('ocmmsApp.solarInverterRealtimeData.receivedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="receivedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dcPowerKw')">
              <span>{{ t$('ocmmsApp.solarInverterRealtimeData.dcPowerKw') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="dcPowerKw"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('acPowerKw')">
              <span>{{ t$('ocmmsApp.solarInverterRealtimeData.acPowerKw') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="acPowerKw"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dailyEnergyKwh')">
              <span>{{ t$('ocmmsApp.solarInverterRealtimeData.dailyEnergyKwh') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="dailyEnergyKwh"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('totalEnergyKwh')">
              <span>{{ t$('ocmmsApp.solarInverterRealtimeData.totalEnergyKwh') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="totalEnergyKwh"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('irradianceWm2')">
              <span>{{ t$('ocmmsApp.solarInverterRealtimeData.irradianceWm2') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="irradianceWm2"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('moduleTemperatureC')">
              <span>{{ t$('ocmmsApp.solarInverterRealtimeData.moduleTemperatureC') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="moduleTemperatureC"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ambientTemperatureC')">
              <span>{{ t$('ocmmsApp.solarInverterRealtimeData.ambientTemperatureC') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="ambientTemperatureC"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('gridVoltageV')">
              <span>{{ t$('ocmmsApp.solarInverterRealtimeData.gridVoltageV') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="gridVoltageV"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('gridFrequencyHz')">
              <span>{{ t$('ocmmsApp.solarInverterRealtimeData.gridFrequencyHz') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="gridFrequencyHz"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('powerFactor')">
              <span>{{ t$('ocmmsApp.solarInverterRealtimeData.powerFactor') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="powerFactor"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('conversionEfficiencyPct')">
              <span>{{ t$('ocmmsApp.solarInverterRealtimeData.conversionEfficiencyPct') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="conversionEfficiencyPct"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('performanceRatioPct')">
              <span>{{ t$('ocmmsApp.solarInverterRealtimeData.performanceRatioPct') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="performanceRatioPct"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('installedDcCapacityKwSnapshot')">
              <span>{{ t$('ocmmsApp.solarInverterRealtimeData.installedDcCapacityKwSnapshot') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="installedDcCapacityKwSnapshot"
              ></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('operationState')">
              <span>{{ t$('ocmmsApp.solarInverterRealtimeData.operationState') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="operationState"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('communicationStatus')">
              <span>{{ t$('ocmmsApp.solarInverterRealtimeData.communicationStatus') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="communicationStatus"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('faultCode')">
              <span>{{ t$('ocmmsApp.solarInverterRealtimeData.faultCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="faultCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dataQuality')">
              <span>{{ t$('ocmmsApp.solarInverterRealtimeData.dataQuality') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="dataQuality"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.solarInverterRealtimeData.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.solarInverterRealtimeData.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.solarInverterRealtimeData.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.solarInverterRealtimeData.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('inverter.inverterCode')">
              <span>{{ t$('ocmmsApp.solarInverterRealtimeData.inverter') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="inverter.inverterCode"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="solarInverterRealtimeData in solarInverterRealtimeDatas" :key="solarInverterRealtimeData.id" data-cy="entityTable">
            <td>
              <router-link
                :to="{ name: 'SolarInverterRealtimeDataView', params: { solarInverterRealtimeDataId: solarInverterRealtimeData.id } }"
                >{{ solarInverterRealtimeData.id }}</router-link
              >
            </td>
            <td>{{ formatDateShort(solarInverterRealtimeData.sampledAt) || '' }}</td>
            <td>{{ formatDateShort(solarInverterRealtimeData.receivedAt) || '' }}</td>
            <td>{{ solarInverterRealtimeData.dcPowerKw }}</td>
            <td>{{ solarInverterRealtimeData.acPowerKw }}</td>
            <td>{{ solarInverterRealtimeData.dailyEnergyKwh }}</td>
            <td>{{ solarInverterRealtimeData.totalEnergyKwh }}</td>
            <td>{{ solarInverterRealtimeData.irradianceWm2 }}</td>
            <td>{{ solarInverterRealtimeData.moduleTemperatureC }}</td>
            <td>{{ solarInverterRealtimeData.ambientTemperatureC }}</td>
            <td>{{ solarInverterRealtimeData.gridVoltageV }}</td>
            <td>{{ solarInverterRealtimeData.gridFrequencyHz }}</td>
            <td>{{ solarInverterRealtimeData.powerFactor }}</td>
            <td>{{ solarInverterRealtimeData.conversionEfficiencyPct }}</td>
            <td>{{ solarInverterRealtimeData.performanceRatioPct }}</td>
            <td>{{ solarInverterRealtimeData.installedDcCapacityKwSnapshot }}</td>
            <td>{{ t$('ocmmsApp.SolarOperationState.' + solarInverterRealtimeData.operationState) }}</td>
            <td>{{ t$('ocmmsApp.SolarCommunicationStatus.' + solarInverterRealtimeData.communicationStatus) }}</td>
            <td>{{ solarInverterRealtimeData.faultCode }}</td>
            <td>{{ solarInverterRealtimeData.dataQuality }}</td>
            <td>{{ solarInverterRealtimeData.createdBy }}</td>
            <td>{{ formatDateShort(solarInverterRealtimeData.createdDate) || '' }}</td>
            <td>{{ solarInverterRealtimeData.lastModifiedBy }}</td>
            <td>{{ formatDateShort(solarInverterRealtimeData.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="solarInverterRealtimeData.inverter">
                <router-link :to="{ name: 'SolarInverterView', params: { solarInverterId: solarInverterRealtimeData.inverter.id } }">{{
                  solarInverterRealtimeData.inverter.inverterCode
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'SolarInverterRealtimeDataView', params: { solarInverterRealtimeDataId: solarInverterRealtimeData.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'SolarInverterRealtimeDataEdit', params: { solarInverterRealtimeDataId: solarInverterRealtimeData.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(solarInverterRealtimeData)"
                  variant="danger"
                  class="btn btn-sm"
                  data-cy="entityDeleteButton"
                >
                  <font-awesome-icon icon="times"></font-awesome-icon>
                  <span class="d-none d-md-inline">{{ t$('entity.action.delete') }}</span>
                </b-button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
    <b-modal ref="removeEntity" id="removeEntity">
      <template #title>
        <span id="ocmmsApp.solarInverterRealtimeData.delete.question" data-cy="solarInverterRealtimeDataDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-solarInverterRealtimeData-heading">
          {{ t$('ocmmsApp.solarInverterRealtimeData.delete.question', { id: removeId }) }}
        </p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-solarInverterRealtimeData"
            data-cy="entityConfirmDeleteButton"
            @click="removeSolarInverterRealtimeData"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="solarInverterRealtimeDatas?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./solar-inverter-realtime-data.component.ts"></script>
