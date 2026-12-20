<template>
  <div>
    <h2 id="page-heading" data-cy="SolarGenerationHistoryHeading">
      <span id="solar-generation-history">{{ t$('ocmmsApp.solarGenerationHistory.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.solarGenerationHistory.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'SolarGenerationHistoryCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-solar-generation-history"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.solarGenerationHistory.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && solarGenerationHistories?.length === 0">
      <span>{{ t$('ocmmsApp.solarGenerationHistory.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="solarGenerationHistories?.length > 0">
      <table class="table table-striped" aria-describedby="solarGenerationHistories">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('periodType')">
              <span>{{ t$('ocmmsApp.solarGenerationHistory.periodType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="periodType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('periodStart')">
              <span>{{ t$('ocmmsApp.solarGenerationHistory.periodStart') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="periodStart"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('periodEnd')">
              <span>{{ t$('ocmmsApp.solarGenerationHistory.periodEnd') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="periodEnd"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('energyKwh')">
              <span>{{ t$('ocmmsApp.solarGenerationHistory.energyKwh') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="energyKwh"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('maxPowerKw')">
              <span>{{ t$('ocmmsApp.solarGenerationHistory.maxPowerKw') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="maxPowerKw"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('averagePowerKw')">
              <span>{{ t$('ocmmsApp.solarGenerationHistory.averagePowerKw') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="averagePowerKw"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('installedDcCapacityKwSnapshot')">
              <span>{{ t$('ocmmsApp.solarGenerationHistory.installedDcCapacityKwSnapshot') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="installedDcCapacityKwSnapshot"
              ></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('specificYieldKwhPerKw')">
              <span>{{ t$('ocmmsApp.solarGenerationHistory.specificYieldKwhPerKw') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="specificYieldKwhPerKw"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('performanceRatioPct')">
              <span>{{ t$('ocmmsApp.solarGenerationHistory.performanceRatioPct') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="performanceRatioPct"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('availabilityPct')">
              <span>{{ t$('ocmmsApp.solarGenerationHistory.availabilityPct') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="availabilityPct"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('faultCount')">
              <span>{{ t$('ocmmsApp.solarGenerationHistory.faultCount') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="faultCount"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.solarGenerationHistory.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.solarGenerationHistory.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.solarGenerationHistory.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.solarGenerationHistory.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('inverter.inverterCode')">
              <span>{{ t$('ocmmsApp.solarGenerationHistory.inverter') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="inverter.inverterCode"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="solarGenerationHistory in solarGenerationHistories" :key="solarGenerationHistory.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'SolarGenerationHistoryView', params: { solarGenerationHistoryId: solarGenerationHistory.id } }">{{
                solarGenerationHistory.id
              }}</router-link>
            </td>
            <td>{{ t$('ocmmsApp.SolarGenerationPeriod.' + solarGenerationHistory.periodType) }}</td>
            <td>{{ formatDateShort(solarGenerationHistory.periodStart) || '' }}</td>
            <td>{{ formatDateShort(solarGenerationHistory.periodEnd) || '' }}</td>
            <td>{{ solarGenerationHistory.energyKwh }}</td>
            <td>{{ solarGenerationHistory.maxPowerKw }}</td>
            <td>{{ solarGenerationHistory.averagePowerKw }}</td>
            <td>{{ solarGenerationHistory.installedDcCapacityKwSnapshot }}</td>
            <td>{{ solarGenerationHistory.specificYieldKwhPerKw }}</td>
            <td>{{ solarGenerationHistory.performanceRatioPct }}</td>
            <td>{{ solarGenerationHistory.availabilityPct }}</td>
            <td>{{ solarGenerationHistory.faultCount }}</td>
            <td>{{ solarGenerationHistory.createdBy }}</td>
            <td>{{ formatDateShort(solarGenerationHistory.createdDate) || '' }}</td>
            <td>{{ solarGenerationHistory.lastModifiedBy }}</td>
            <td>{{ formatDateShort(solarGenerationHistory.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="solarGenerationHistory.inverter">
                <router-link :to="{ name: 'SolarInverterView', params: { solarInverterId: solarGenerationHistory.inverter.id } }">{{
                  solarGenerationHistory.inverter.inverterCode
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'SolarGenerationHistoryView', params: { solarGenerationHistoryId: solarGenerationHistory.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'SolarGenerationHistoryEdit', params: { solarGenerationHistoryId: solarGenerationHistory.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(solarGenerationHistory)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.solarGenerationHistory.delete.question" data-cy="solarGenerationHistoryDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-solarGenerationHistory-heading">{{ t$('ocmmsApp.solarGenerationHistory.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-solarGenerationHistory"
            data-cy="entityConfirmDeleteButton"
            @click="removeSolarGenerationHistory"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="solarGenerationHistories?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./solar-generation-history.component.ts"></script>
