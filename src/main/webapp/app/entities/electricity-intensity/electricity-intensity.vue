<template>
  <div>
    <h2 id="page-heading" data-cy="ElectricityIntensityHeading">
      <span id="electricity-intensity">{{ t$('ocmmsApp.electricityIntensity.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.electricityIntensity.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ElectricityIntensityCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-electricity-intensity"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.electricityIntensity.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && electricityIntensities?.length === 0">
      <span>{{ t$('ocmmsApp.electricityIntensity.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="electricityIntensities?.length > 0">
      <table class="table table-striped" aria-describedby="electricityIntensities">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dataRecordTime')">
              <span>{{ t$('ocmmsApp.electricityIntensity.dataRecordTime') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="dataRecordTime"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('resultValue')">
              <span>{{ t$('ocmmsApp.electricityIntensity.resultValue') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="resultValue"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.electricityIntensity.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('periodStart')">
              <span>{{ t$('ocmmsApp.electricityIntensity.periodStart') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="periodStart"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('periodEnd')">
              <span>{{ t$('ocmmsApp.electricityIntensity.periodEnd') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="periodEnd"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('consumptionKwh')">
              <span>{{ t$('ocmmsApp.electricityIntensity.consumptionKwh') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="consumptionKwh"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('productionQuantity')">
              <span>{{ t$('ocmmsApp.electricityIntensity.productionQuantity') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="productionQuantity"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.electricityIntensity.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.electricityIntensity.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.electricityIntensity.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.electricityIntensity.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plantSection.code')">
              <span>{{ t$('ocmmsApp.electricityIntensity.plantSection') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plantSection.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('uom.measurement')">
              <span>{{ t$('ocmmsApp.electricityIntensity.uom') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="uom.measurement"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dashboardSubTopic.subTopic')">
              <span>{{ t$('ocmmsApp.electricityIntensity.dashboardSubTopic') }}</span>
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
          <tr v-for="electricityIntensity in electricityIntensities" :key="electricityIntensity.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ElectricityIntensityView', params: { electricityIntensityId: electricityIntensity.id } }">{{
                electricityIntensity.id
              }}</router-link>
            </td>
            <td>{{ formatDateShort(electricityIntensity.dataRecordTime) || '' }}</td>
            <td>{{ electricityIntensity.resultValue }}</td>
            <td>{{ electricityIntensity.memo }}</td>
            <td>{{ formatDateShort(electricityIntensity.periodStart) || '' }}</td>
            <td>{{ formatDateShort(electricityIntensity.periodEnd) || '' }}</td>
            <td>{{ electricityIntensity.consumptionKwh }}</td>
            <td>{{ electricityIntensity.productionQuantity }}</td>
            <td>{{ electricityIntensity.createdBy }}</td>
            <td>{{ formatDateShort(electricityIntensity.createdDate) || '' }}</td>
            <td>{{ electricityIntensity.lastModifiedBy }}</td>
            <td>{{ formatDateShort(electricityIntensity.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="electricityIntensity.plantSection">
                <router-link :to="{ name: 'PlantSectionView', params: { plantSectionId: electricityIntensity.plantSection.id } }">{{
                  electricityIntensity.plantSection.code
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="electricityIntensity.uom">
                <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: electricityIntensity.uom.id } }">{{
                  electricityIntensity.uom.measurement
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="electricityIntensity.dashboardSubTopic">
                <router-link
                  :to="{ name: 'DashboardSubTopicView', params: { dashboardSubTopicId: electricityIntensity.dashboardSubTopic.id } }"
                  >{{ electricityIntensity.dashboardSubTopic.subTopic }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'ElectricityIntensityView', params: { electricityIntensityId: electricityIntensity.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'ElectricityIntensityEdit', params: { electricityIntensityId: electricityIntensity.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(electricityIntensity)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.electricityIntensity.delete.question" data-cy="electricityIntensityDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-electricityIntensity-heading">{{ t$('ocmmsApp.electricityIntensity.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-electricityIntensity"
            data-cy="entityConfirmDeleteButton"
            @click="removeElectricityIntensity"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="electricityIntensities?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./electricity-intensity.component.ts"></script>
