<template>
  <div>
    <h2 id="page-heading" data-cy="WaterConsumptionHeading">
      <span id="water-consumption">{{ t$('ocmmsApp.waterConsumption.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.waterConsumption.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'WaterConsumptionCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-water-consumption"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.waterConsumption.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && waterConsumptions?.length === 0">
      <span>{{ t$('ocmmsApp.waterConsumption.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="waterConsumptions?.length > 0">
      <table class="table table-striped" aria-describedby="waterConsumptions">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dataRecordTime')">
              <span>{{ t$('ocmmsApp.waterConsumption.dataRecordTime') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="dataRecordTime"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('periodStart')">
              <span>{{ t$('ocmmsApp.waterConsumption.periodStart') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="periodStart"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('periodEnd')">
              <span>{{ t$('ocmmsApp.waterConsumption.periodEnd') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="periodEnd"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('previousReading')">
              <span>{{ t$('ocmmsApp.waterConsumption.previousReading') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="previousReading"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('currentReading')">
              <span>{{ t$('ocmmsApp.waterConsumption.currentReading') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="currentReading"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('consumptionM3')">
              <span>{{ t$('ocmmsApp.waterConsumption.consumptionM3') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="consumptionM3"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('recordQuality')">
              <span>{{ t$('ocmmsApp.waterConsumption.recordQuality') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="recordQuality"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.waterConsumption.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.waterConsumption.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.waterConsumption.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.waterConsumption.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.waterConsumption.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('meter.meterCode')">
              <span>{{ t$('ocmmsApp.waterConsumption.meter') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="meter.meterCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('unit.measurement')">
              <span>{{ t$('ocmmsApp.waterConsumption.unit') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="unit.measurement"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="waterConsumption in waterConsumptions" :key="waterConsumption.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'WaterConsumptionView', params: { waterConsumptionId: waterConsumption.id } }">{{
                waterConsumption.id
              }}</router-link>
            </td>
            <td>{{ formatDateShort(waterConsumption.dataRecordTime) || '' }}</td>
            <td>{{ formatDateShort(waterConsumption.periodStart) || '' }}</td>
            <td>{{ formatDateShort(waterConsumption.periodEnd) || '' }}</td>
            <td>{{ waterConsumption.previousReading }}</td>
            <td>{{ waterConsumption.currentReading }}</td>
            <td>{{ waterConsumption.consumptionM3 }}</td>
            <td>{{ t$('ocmmsApp.ConsumptionRecordQuality.' + waterConsumption.recordQuality) }}</td>
            <td>{{ waterConsumption.memo }}</td>
            <td>{{ waterConsumption.createdBy }}</td>
            <td>{{ formatDateShort(waterConsumption.createdDate) || '' }}</td>
            <td>{{ waterConsumption.lastModifiedBy }}</td>
            <td>{{ formatDateShort(waterConsumption.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="waterConsumption.meter">
                <router-link :to="{ name: 'UtilityMeterView', params: { utilityMeterId: waterConsumption.meter.id } }">{{
                  waterConsumption.meter.meterCode
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="waterConsumption.unit">
                <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: waterConsumption.unit.id } }">{{
                  waterConsumption.unit.measurement
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'WaterConsumptionView', params: { waterConsumptionId: waterConsumption.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'WaterConsumptionEdit', params: { waterConsumptionId: waterConsumption.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(waterConsumption)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.waterConsumption.delete.question" data-cy="waterConsumptionDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-waterConsumption-heading">{{ t$('ocmmsApp.waterConsumption.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-waterConsumption"
            data-cy="entityConfirmDeleteButton"
            @click="removeWaterConsumption"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="waterConsumptions?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./water-consumption.component.ts"></script>
