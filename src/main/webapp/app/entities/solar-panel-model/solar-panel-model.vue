<template>
  <div>
    <h2 id="page-heading" data-cy="SolarPanelModelHeading">
      <span id="solar-panel-model">{{ t$('ocmmsApp.solarPanelModel.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.solarPanelModel.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'SolarPanelModelCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-solar-panel-model"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.solarPanelModel.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && solarPanelModels?.length === 0">
      <span>{{ t$('ocmmsApp.solarPanelModel.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="solarPanelModels?.length > 0">
      <table class="table table-striped" aria-describedby="solarPanelModels">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('modelCode')">
              <span>{{ t$('ocmmsApp.solarPanelModel.modelCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="modelCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('manufacturer')">
              <span>{{ t$('ocmmsApp.solarPanelModel.manufacturer') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="manufacturer"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('model')">
              <span>{{ t$('ocmmsApp.solarPanelModel.model') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="model"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ratedPowerW')">
              <span>{{ t$('ocmmsApp.solarPanelModel.ratedPowerW') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="ratedPowerW"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('moduleEfficiencyPct')">
              <span>{{ t$('ocmmsApp.solarPanelModel.moduleEfficiencyPct') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="moduleEfficiencyPct"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('openCircuitVoltageV')">
              <span>{{ t$('ocmmsApp.solarPanelModel.openCircuitVoltageV') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="openCircuitVoltageV"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('shortCircuitCurrentA')">
              <span>{{ t$('ocmmsApp.solarPanelModel.shortCircuitCurrentA') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="shortCircuitCurrentA"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('maxPowerVoltageV')">
              <span>{{ t$('ocmmsApp.solarPanelModel.maxPowerVoltageV') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="maxPowerVoltageV"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('maxPowerCurrentA')">
              <span>{{ t$('ocmmsApp.solarPanelModel.maxPowerCurrentA') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="maxPowerCurrentA"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('powerTemperatureCoefficientPctPerC')">
              <span>{{ t$('ocmmsApp.solarPanelModel.powerTemperatureCoefficientPctPerC') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="powerTemperatureCoefficientPctPerC"
              ></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('warrantyYears')">
              <span>{{ t$('ocmmsApp.solarPanelModel.warrantyYears') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="warrantyYears"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.solarPanelModel.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.solarPanelModel.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.solarPanelModel.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.solarPanelModel.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="solarPanelModel in solarPanelModels" :key="solarPanelModel.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'SolarPanelModelView', params: { solarPanelModelId: solarPanelModel.id } }">{{
                solarPanelModel.id
              }}</router-link>
            </td>
            <td>{{ solarPanelModel.modelCode }}</td>
            <td>{{ solarPanelModel.manufacturer }}</td>
            <td>{{ solarPanelModel.model }}</td>
            <td>{{ solarPanelModel.ratedPowerW }}</td>
            <td>{{ solarPanelModel.moduleEfficiencyPct }}</td>
            <td>{{ solarPanelModel.openCircuitVoltageV }}</td>
            <td>{{ solarPanelModel.shortCircuitCurrentA }}</td>
            <td>{{ solarPanelModel.maxPowerVoltageV }}</td>
            <td>{{ solarPanelModel.maxPowerCurrentA }}</td>
            <td>{{ solarPanelModel.powerTemperatureCoefficientPctPerC }}</td>
            <td>{{ solarPanelModel.warrantyYears }}</td>
            <td>{{ solarPanelModel.createdBy }}</td>
            <td>{{ formatDateShort(solarPanelModel.createdDate) || '' }}</td>
            <td>{{ solarPanelModel.lastModifiedBy }}</td>
            <td>{{ formatDateShort(solarPanelModel.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'SolarPanelModelView', params: { solarPanelModelId: solarPanelModel.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'SolarPanelModelEdit', params: { solarPanelModelId: solarPanelModel.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(solarPanelModel)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.solarPanelModel.delete.question" data-cy="solarPanelModelDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-solarPanelModel-heading">{{ t$('ocmmsApp.solarPanelModel.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-solarPanelModel"
            data-cy="entityConfirmDeleteButton"
            @click="removeSolarPanelModel"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="solarPanelModels?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./solar-panel-model.component.ts"></script>
