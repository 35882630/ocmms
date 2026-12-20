<template>
  <div>
    <h2 id="page-heading" data-cy="SolarDcArrayRealtimeDataHeading">
      <span id="solar-dc-array-realtime-data">{{ t$('ocmmsApp.solarDcArrayRealtimeData.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'SolarDcArrayRealtimeDataCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-solar-dc-array-realtime-data"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && solarDcArrayRealtimeDatas?.length === 0">
      <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="solarDcArrayRealtimeDatas?.length > 0">
      <table class="table table-striped" aria-describedby="solarDcArrayRealtimeDatas">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('sampledAt')">
              <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.sampledAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="sampledAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('voltageV')">
              <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.voltageV') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="voltageV"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('currentA')">
              <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.currentA') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="currentA"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('powerKw')">
              <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.powerKw') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="powerKw"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('normalizedOutputPct')">
              <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.normalizedOutputPct') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="normalizedOutputPct"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('alarmCode')">
              <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.alarmCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="alarmCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dcArray.arrayCode')">
              <span>{{ t$('ocmmsApp.solarDcArrayRealtimeData.dcArray') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="dcArray.arrayCode"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="solarDcArrayRealtimeData in solarDcArrayRealtimeDatas" :key="solarDcArrayRealtimeData.id" data-cy="entityTable">
            <td>
              <router-link
                :to="{ name: 'SolarDcArrayRealtimeDataView', params: { solarDcArrayRealtimeDataId: solarDcArrayRealtimeData.id } }"
                >{{ solarDcArrayRealtimeData.id }}</router-link
              >
            </td>
            <td>{{ formatDateShort(solarDcArrayRealtimeData.sampledAt) || '' }}</td>
            <td>{{ solarDcArrayRealtimeData.voltageV }}</td>
            <td>{{ solarDcArrayRealtimeData.currentA }}</td>
            <td>{{ solarDcArrayRealtimeData.powerKw }}</td>
            <td>{{ solarDcArrayRealtimeData.normalizedOutputPct }}</td>
            <td>{{ solarDcArrayRealtimeData.alarmCode }}</td>
            <td>{{ solarDcArrayRealtimeData.createdBy }}</td>
            <td>{{ formatDateShort(solarDcArrayRealtimeData.createdDate) || '' }}</td>
            <td>{{ solarDcArrayRealtimeData.lastModifiedBy }}</td>
            <td>{{ formatDateShort(solarDcArrayRealtimeData.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="solarDcArrayRealtimeData.dcArray">
                <router-link :to="{ name: 'SolarDcArrayView', params: { solarDcArrayId: solarDcArrayRealtimeData.dcArray.id } }">{{
                  solarDcArrayRealtimeData.dcArray.arrayCode
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'SolarDcArrayRealtimeDataView', params: { solarDcArrayRealtimeDataId: solarDcArrayRealtimeData.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'SolarDcArrayRealtimeDataEdit', params: { solarDcArrayRealtimeDataId: solarDcArrayRealtimeData.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(solarDcArrayRealtimeData)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.solarDcArrayRealtimeData.delete.question" data-cy="solarDcArrayRealtimeDataDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-solarDcArrayRealtimeData-heading">
          {{ t$('ocmmsApp.solarDcArrayRealtimeData.delete.question', { id: removeId }) }}
        </p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-solarDcArrayRealtimeData"
            data-cy="entityConfirmDeleteButton"
            @click="removeSolarDcArrayRealtimeData"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="solarDcArrayRealtimeDatas?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./solar-dc-array-realtime-data.component.ts"></script>
