<template>
  <div>
    <h2 id="page-heading" data-cy="ElectricityConsumptionHeading">
      <span id="electricity-consumption">{{ t$('ocmmsApp.electricityConsumption.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.electricityConsumption.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ElectricityConsumptionCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-electricity-consumption"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.electricityConsumption.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && electricityConsumptions?.length === 0">
      <span>{{ t$('ocmmsApp.electricityConsumption.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="electricityConsumptions?.length > 0">
      <table class="table table-striped" aria-describedby="electricityConsumptions">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dataRecordTime')">
              <span>{{ t$('ocmmsApp.electricityConsumption.dataRecordTime') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="dataRecordTime"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('resultValue')">
              <span>{{ t$('ocmmsApp.electricityConsumption.resultValue') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="resultValue"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.electricityConsumption.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('electricityType')">
              <span>{{ t$('ocmmsApp.electricityConsumption.electricityType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="electricityType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('periodStart')">
              <span>{{ t$('ocmmsApp.electricityConsumption.periodStart') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="periodStart"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('periodEnd')">
              <span>{{ t$('ocmmsApp.electricityConsumption.periodEnd') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="periodEnd"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('previousReading')">
              <span>{{ t$('ocmmsApp.electricityConsumption.previousReading') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="previousReading"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('currentReading')">
              <span>{{ t$('ocmmsApp.electricityConsumption.currentReading') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="currentReading"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('consumptionKwh')">
              <span>{{ t$('ocmmsApp.electricityConsumption.consumptionKwh') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="consumptionKwh"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('recordQuality')">
              <span>{{ t$('ocmmsApp.electricityConsumption.recordQuality') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="recordQuality"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.electricityConsumption.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.electricityConsumption.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.electricityConsumption.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.electricityConsumption.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('meter.meterCode')">
              <span>{{ t$('ocmmsApp.electricityConsumption.meter') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="meter.meterCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plantSection.code')">
              <span>{{ t$('ocmmsApp.electricityConsumption.plantSection') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plantSection.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('uom.measurement')">
              <span>{{ t$('ocmmsApp.electricityConsumption.uom') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="uom.measurement"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dashboardSubTopic.subTopic')">
              <span>{{ t$('ocmmsApp.electricityConsumption.dashboardSubTopic') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="dashboardSubTopic.subTopic"
              ></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="electricityConsumption in electricityConsumptions" :key="electricityConsumption.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ElectricityConsumptionView', params: { electricityConsumptionId: electricityConsumption.id } }">{{
                electricityConsumption.id
              }}</router-link>
            </td>
            <td>{{ formatDateShort(electricityConsumption.dataRecordTime) || '' }}</td>
            <td>{{ electricityConsumption.resultValue }}</td>
            <td>{{ electricityConsumption.memo }}</td>
            <td>{{ t$('ocmmsApp.ElectricityType.' + electricityConsumption.electricityType) }}</td>
            <td>{{ formatDateShort(electricityConsumption.periodStart) || '' }}</td>
            <td>{{ formatDateShort(electricityConsumption.periodEnd) || '' }}</td>
            <td>{{ electricityConsumption.previousReading }}</td>
            <td>{{ electricityConsumption.currentReading }}</td>
            <td>{{ electricityConsumption.consumptionKwh }}</td>
            <td>{{ t$('ocmmsApp.ConsumptionRecordQuality.' + electricityConsumption.recordQuality) }}</td>
            <td>{{ electricityConsumption.createdBy }}</td>
            <td>{{ formatDateShort(electricityConsumption.createdDate) || '' }}</td>
            <td>{{ electricityConsumption.lastModifiedBy }}</td>
            <td>{{ formatDateShort(electricityConsumption.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="electricityConsumption.meter">
                <router-link :to="{ name: 'UtilityMeterView', params: { utilityMeterId: electricityConsumption.meter.id } }">{{
                  electricityConsumption.meter.meterCode
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="electricityConsumption.plantSection">
                <router-link :to="{ name: 'PlantSectionView', params: { plantSectionId: electricityConsumption.plantSection.id } }">{{
                  electricityConsumption.plantSection.code
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="electricityConsumption.uom">
                <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: electricityConsumption.uom.id } }">{{
                  electricityConsumption.uom.measurement
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="electricityConsumption.dashboardSubTopic">
                <router-link
                  :to="{ name: 'DashboardSubTopicView', params: { dashboardSubTopicId: electricityConsumption.dashboardSubTopic.id } }"
                  >{{ electricityConsumption.dashboardSubTopic.subTopic }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'ElectricityConsumptionView', params: { electricityConsumptionId: electricityConsumption.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'ElectricityConsumptionEdit', params: { electricityConsumptionId: electricityConsumption.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(electricityConsumption)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
                  <font-awesome-icon icon="trash"></font-awesome-icon>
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
        <span id="ocmmsApp.electricityConsumption.delete.question" data-cy="electricityConsumptionDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-electricityConsumption-heading">{{ t$('ocmmsApp.electricityConsumption.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-electricityConsumption"
            data-cy="entityConfirmDeleteButton"
            @click="removeElectricityConsumption"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="electricityConsumptions?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./electricity-consumption.component.ts"></script>
