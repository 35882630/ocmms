<template>
  <div>
    <h2 id="page-heading" data-cy="SolarInverterHeading">
      <span id="solar-inverter">{{ t$('ocmmsApp.solarInverter.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.solarInverter.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'SolarInverterCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-solar-inverter"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.solarInverter.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && solarInverters?.length === 0">
      <span>{{ t$('ocmmsApp.solarInverter.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="solarInverters?.length > 0">
      <table class="table table-striped" aria-describedby="solarInverters">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('inverterCode')">
              <span>{{ t$('ocmmsApp.solarInverter.inverterCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="inverterCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('serialNumber')">
              <span>{{ t$('ocmmsApp.solarInverter.serialNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="serialNumber"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('manufacturer')">
              <span>{{ t$('ocmmsApp.solarInverter.manufacturer') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="manufacturer"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('model')">
              <span>{{ t$('ocmmsApp.solarInverter.model') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="model"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ratedAcPowerKw')">
              <span>{{ t$('ocmmsApp.solarInverter.ratedAcPowerKw') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="ratedAcPowerKw"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('maxDcInputPowerKw')">
              <span>{{ t$('ocmmsApp.solarInverter.maxDcInputPowerKw') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="maxDcInputPowerKw"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ratedEfficiencyPct')">
              <span>{{ t$('ocmmsApp.solarInverter.ratedEfficiencyPct') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="ratedEfficiencyPct"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('mpptCount')">
              <span>{{ t$('ocmmsApp.solarInverter.mpptCount') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="mpptCount"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('commissionedAt')">
              <span>{{ t$('ocmmsApp.solarInverter.commissionedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="commissionedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('status')">
              <span>{{ t$('ocmmsApp.solarInverter.status') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="status"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastCommunicationAt')">
              <span>{{ t$('ocmmsApp.solarInverter.lastCommunicationAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastCommunicationAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.solarInverter.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.solarInverter.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.solarInverter.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.solarInverter.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('station.stationCode')">
              <span>{{ t$('ocmmsApp.solarInverter.station') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="station.stationCode"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="solarInverter in solarInverters" :key="solarInverter.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'SolarInverterView', params: { solarInverterId: solarInverter.id } }">{{
                solarInverter.id
              }}</router-link>
            </td>
            <td>{{ solarInverter.inverterCode }}</td>
            <td>{{ solarInverter.serialNumber }}</td>
            <td>{{ solarInverter.manufacturer }}</td>
            <td>{{ solarInverter.model }}</td>
            <td>{{ solarInverter.ratedAcPowerKw }}</td>
            <td>{{ solarInverter.maxDcInputPowerKw }}</td>
            <td>{{ solarInverter.ratedEfficiencyPct }}</td>
            <td>{{ solarInverter.mpptCount }}</td>
            <td>{{ solarInverter.commissionedAt }}</td>
            <td>{{ t$('ocmmsApp.SolarInverterStatus.' + solarInverter.status) }}</td>
            <td>{{ formatDateShort(solarInverter.lastCommunicationAt) || '' }}</td>
            <td>{{ solarInverter.createdBy }}</td>
            <td>{{ formatDateShort(solarInverter.createdDate) || '' }}</td>
            <td>{{ solarInverter.lastModifiedBy }}</td>
            <td>{{ formatDateShort(solarInverter.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="solarInverter.station">
                <router-link :to="{ name: 'SolarPowerStationView', params: { solarPowerStationId: solarInverter.station.id } }">{{
                  solarInverter.station.stationCode
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'SolarInverterView', params: { solarInverterId: solarInverter.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'SolarInverterEdit', params: { solarInverterId: solarInverter.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(solarInverter)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.solarInverter.delete.question" data-cy="solarInverterDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-solarInverter-heading">{{ t$('ocmmsApp.solarInverter.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-solarInverter"
            data-cy="entityConfirmDeleteButton"
            @click="removeSolarInverter"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="solarInverters?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./solar-inverter.component.ts"></script>
