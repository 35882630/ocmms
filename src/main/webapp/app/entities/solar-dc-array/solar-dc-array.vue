<template>
  <div>
    <h2 id="page-heading" data-cy="SolarDcArrayHeading">
      <span id="solar-dc-array">{{ t$('ocmmsApp.solarDcArray.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.solarDcArray.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'SolarDcArrayCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-solar-dc-array"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.solarDcArray.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && solarDcArrays?.length === 0">
      <span>{{ t$('ocmmsApp.solarDcArray.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="solarDcArrays?.length > 0">
      <table class="table table-striped" aria-describedby="solarDcArrays">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('arrayCode')">
              <span>{{ t$('ocmmsApp.solarDcArray.arrayCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="arrayCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('stringCount')">
              <span>{{ t$('ocmmsApp.solarDcArray.stringCount') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="stringCount"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('modulesPerString')">
              <span>{{ t$('ocmmsApp.solarDcArray.modulesPerString') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="modulesPerString"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ratedDcCapacityKw')">
              <span>{{ t$('ocmmsApp.solarDcArray.ratedDcCapacityKw') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="ratedDcCapacityKw"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('azimuthDegrees')">
              <span>{{ t$('ocmmsApp.solarDcArray.azimuthDegrees') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="azimuthDegrees"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('tiltDegrees')">
              <span>{{ t$('ocmmsApp.solarDcArray.tiltDegrees') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="tiltDegrees"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('validFrom')">
              <span>{{ t$('ocmmsApp.solarDcArray.validFrom') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="validFrom"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('validTo')">
              <span>{{ t$('ocmmsApp.solarDcArray.validTo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="validTo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('active')">
              <span>{{ t$('ocmmsApp.solarDcArray.active') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="active"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.solarDcArray.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.solarDcArray.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.solarDcArray.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.solarDcArray.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('inverter.inverterCode')">
              <span>{{ t$('ocmmsApp.solarDcArray.inverter') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="inverter.inverterCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('panelModel.modelCode')">
              <span>{{ t$('ocmmsApp.solarDcArray.panelModel') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="panelModel.modelCode"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="solarDcArray in solarDcArrays" :key="solarDcArray.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'SolarDcArrayView', params: { solarDcArrayId: solarDcArray.id } }">{{
                solarDcArray.id
              }}</router-link>
            </td>
            <td>{{ solarDcArray.arrayCode }}</td>
            <td>{{ solarDcArray.stringCount }}</td>
            <td>{{ solarDcArray.modulesPerString }}</td>
            <td>{{ solarDcArray.ratedDcCapacityKw }}</td>
            <td>{{ solarDcArray.azimuthDegrees }}</td>
            <td>{{ solarDcArray.tiltDegrees }}</td>
            <td>{{ solarDcArray.validFrom }}</td>
            <td>{{ solarDcArray.validTo }}</td>
            <td>{{ solarDcArray.active }}</td>
            <td>{{ solarDcArray.createdBy }}</td>
            <td>{{ formatDateShort(solarDcArray.createdDate) || '' }}</td>
            <td>{{ solarDcArray.lastModifiedBy }}</td>
            <td>{{ formatDateShort(solarDcArray.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="solarDcArray.inverter">
                <router-link :to="{ name: 'SolarInverterView', params: { solarInverterId: solarDcArray.inverter.id } }">{{
                  solarDcArray.inverter.inverterCode
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="solarDcArray.panelModel">
                <router-link :to="{ name: 'SolarPanelModelView', params: { solarPanelModelId: solarDcArray.panelModel.id } }">{{
                  solarDcArray.panelModel.modelCode
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'SolarDcArrayView', params: { solarDcArrayId: solarDcArray.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'SolarDcArrayEdit', params: { solarDcArrayId: solarDcArray.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(solarDcArray)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.solarDcArray.delete.question" data-cy="solarDcArrayDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-solarDcArray-heading">{{ t$('ocmmsApp.solarDcArray.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-solarDcArray"
            data-cy="entityConfirmDeleteButton"
            @click="removeSolarDcArray"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="solarDcArrays?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./solar-dc-array.component.ts"></script>
