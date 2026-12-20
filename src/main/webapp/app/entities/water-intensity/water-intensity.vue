<template>
  <div>
    <h2 id="page-heading" data-cy="WaterIntensityHeading">
      <span id="water-intensity">{{ t$('ocmmsApp.waterIntensity.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.waterIntensity.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'WaterIntensityCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-water-intensity"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.waterIntensity.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && waterIntensities?.length === 0">
      <span>{{ t$('ocmmsApp.waterIntensity.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="waterIntensities?.length > 0">
      <table class="table table-striped" aria-describedby="waterIntensities">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('resultValue')">
              <span>{{ t$('ocmmsApp.waterIntensity.resultValue') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="resultValue"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dataRecordTime')">
              <span>{{ t$('ocmmsApp.waterIntensity.dataRecordTime') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="dataRecordTime"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.waterIntensity.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('periodStart')">
              <span>{{ t$('ocmmsApp.waterIntensity.periodStart') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="periodStart"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('periodEnd')">
              <span>{{ t$('ocmmsApp.waterIntensity.periodEnd') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="periodEnd"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('consumptionM3')">
              <span>{{ t$('ocmmsApp.waterIntensity.consumptionM3') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="consumptionM3"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('productionQuantity')">
              <span>{{ t$('ocmmsApp.waterIntensity.productionQuantity') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="productionQuantity"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.waterIntensity.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.waterIntensity.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.waterIntensity.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.waterIntensity.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plantSection.code')">
              <span>{{ t$('ocmmsApp.waterIntensity.plantSection') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plantSection.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('uom.measurement')">
              <span>{{ t$('ocmmsApp.waterIntensity.uom') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="uom.measurement"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dashboardSubTopic.subTopic')">
              <span>{{ t$('ocmmsApp.waterIntensity.dashboardSubTopic') }}</span>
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
          <tr v-for="waterIntensity in waterIntensities" :key="waterIntensity.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'WaterIntensityView', params: { waterIntensityId: waterIntensity.id } }">{{
                waterIntensity.id
              }}</router-link>
            </td>
            <td>{{ waterIntensity.resultValue }}</td>
            <td>{{ formatDateShort(waterIntensity.dataRecordTime) || '' }}</td>
            <td>{{ waterIntensity.memo }}</td>
            <td>{{ formatDateShort(waterIntensity.periodStart) || '' }}</td>
            <td>{{ formatDateShort(waterIntensity.periodEnd) || '' }}</td>
            <td>{{ waterIntensity.consumptionM3 }}</td>
            <td>{{ waterIntensity.productionQuantity }}</td>
            <td>{{ waterIntensity.createdBy }}</td>
            <td>{{ formatDateShort(waterIntensity.createdDate) || '' }}</td>
            <td>{{ waterIntensity.lastModifiedBy }}</td>
            <td>{{ formatDateShort(waterIntensity.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="waterIntensity.plantSection">
                <router-link :to="{ name: 'PlantSectionView', params: { plantSectionId: waterIntensity.plantSection.id } }">{{
                  waterIntensity.plantSection.code
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="waterIntensity.uom">
                <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: waterIntensity.uom.id } }">{{
                  waterIntensity.uom.measurement
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="waterIntensity.dashboardSubTopic">
                <router-link
                  :to="{ name: 'DashboardSubTopicView', params: { dashboardSubTopicId: waterIntensity.dashboardSubTopic.id } }"
                  >{{ waterIntensity.dashboardSubTopic.subTopic }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'WaterIntensityView', params: { waterIntensityId: waterIntensity.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'WaterIntensityEdit', params: { waterIntensityId: waterIntensity.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(waterIntensity)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.waterIntensity.delete.question" data-cy="waterIntensityDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-waterIntensity-heading">{{ t$('ocmmsApp.waterIntensity.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-waterIntensity"
            data-cy="entityConfirmDeleteButton"
            @click="removeWaterIntensity"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="waterIntensities?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./water-intensity.component.ts"></script>
