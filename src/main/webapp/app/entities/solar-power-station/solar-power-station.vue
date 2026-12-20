<template>
  <div>
    <h2 id="page-heading" data-cy="SolarPowerStationHeading">
      <span id="solar-power-station">{{ t$('ocmmsApp.solarPowerStation.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.solarPowerStation.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'SolarPowerStationCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-solar-power-station"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.solarPowerStation.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && solarPowerStations?.length === 0">
      <span>{{ t$('ocmmsApp.solarPowerStation.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="solarPowerStations?.length > 0">
      <table class="table table-striped" aria-describedby="solarPowerStations">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('stationCode')">
              <span>{{ t$('ocmmsApp.solarPowerStation.stationCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="stationCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('name')">
              <span>{{ t$('ocmmsApp.solarPowerStation.name') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="name"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('location')">
              <span>{{ t$('ocmmsApp.solarPowerStation.location') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="location"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('latitude')">
              <span>{{ t$('ocmmsApp.solarPowerStation.latitude') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="latitude"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('longitude')">
              <span>{{ t$('ocmmsApp.solarPowerStation.longitude') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="longitude"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ratedAcCapacityKw')">
              <span>{{ t$('ocmmsApp.solarPowerStation.ratedAcCapacityKw') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="ratedAcCapacityKw"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('installedDcCapacityKw')">
              <span>{{ t$('ocmmsApp.solarPowerStation.installedDcCapacityKw') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="installedDcCapacityKw"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('commissionedAt')">
              <span>{{ t$('ocmmsApp.solarPowerStation.commissionedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="commissionedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('timezone')">
              <span>{{ t$('ocmmsApp.solarPowerStation.timezone') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="timezone"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('status')">
              <span>{{ t$('ocmmsApp.solarPowerStation.status') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="status"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.solarPowerStation.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.solarPowerStation.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.solarPowerStation.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.solarPowerStation.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="solarPowerStation in solarPowerStations" :key="solarPowerStation.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'SolarPowerStationView', params: { solarPowerStationId: solarPowerStation.id } }">{{
                solarPowerStation.id
              }}</router-link>
            </td>
            <td>{{ solarPowerStation.stationCode }}</td>
            <td>{{ solarPowerStation.name }}</td>
            <td>{{ solarPowerStation.location }}</td>
            <td>{{ solarPowerStation.latitude }}</td>
            <td>{{ solarPowerStation.longitude }}</td>
            <td>{{ solarPowerStation.ratedAcCapacityKw }}</td>
            <td>{{ solarPowerStation.installedDcCapacityKw }}</td>
            <td>{{ solarPowerStation.commissionedAt }}</td>
            <td>{{ solarPowerStation.timezone }}</td>
            <td>{{ t$('ocmmsApp.SolarStationStatus.' + solarPowerStation.status) }}</td>
            <td>{{ solarPowerStation.createdBy }}</td>
            <td>{{ formatDateShort(solarPowerStation.createdDate) || '' }}</td>
            <td>{{ solarPowerStation.lastModifiedBy }}</td>
            <td>{{ formatDateShort(solarPowerStation.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'SolarPowerStationView', params: { solarPowerStationId: solarPowerStation.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'SolarPowerStationEdit', params: { solarPowerStationId: solarPowerStation.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(solarPowerStation)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.solarPowerStation.delete.question" data-cy="solarPowerStationDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-solarPowerStation-heading">{{ t$('ocmmsApp.solarPowerStation.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-solarPowerStation"
            data-cy="entityConfirmDeleteButton"
            @click="removeSolarPowerStation"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="solarPowerStations?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./solar-power-station.component.ts"></script>
