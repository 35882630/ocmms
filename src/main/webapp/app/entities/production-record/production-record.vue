<template>
  <div>
    <h2 id="page-heading" data-cy="ProductionRecordHeading">
      <span id="production-record">{{ t$('ocmmsApp.productionRecord.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.productionRecord.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ProductionRecordCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-production-record"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.productionRecord.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && productionRecords?.length === 0">
      <span>{{ t$('ocmmsApp.productionRecord.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="productionRecords?.length > 0">
      <table class="table table-striped" aria-describedby="productionRecords">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('recordCode')">
              <span>{{ t$('ocmmsApp.productionRecord.recordCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="recordCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('periodStart')">
              <span>{{ t$('ocmmsApp.productionRecord.periodStart') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="periodStart"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('periodEnd')">
              <span>{{ t$('ocmmsApp.productionRecord.periodEnd') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="periodEnd"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('productionType')">
              <span>{{ t$('ocmmsApp.productionRecord.productionType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="productionType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('productCode')">
              <span>{{ t$('ocmmsApp.productionRecord.productCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="productCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('productName')">
              <span>{{ t$('ocmmsApp.productionRecord.productName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="productName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('producedQuantity')">
              <span>{{ t$('ocmmsApp.productionRecord.producedQuantity') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="producedQuantity"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('goodQuantity')">
              <span>{{ t$('ocmmsApp.productionRecord.goodQuantity') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="goodQuantity"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('scrapQuantity')">
              <span>{{ t$('ocmmsApp.productionRecord.scrapQuantity') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="scrapQuantity"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('recordedAt')">
              <span>{{ t$('ocmmsApp.productionRecord.recordedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="recordedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.productionRecord.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.productionRecord.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.productionRecord.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.productionRecord.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.productionRecord.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('productionShiftSchedule.scheduleCode')">
              <span>{{ t$('ocmmsApp.productionRecord.productionShiftSchedule') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="productionShiftSchedule.scheduleCode"
              ></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plantSection.code')">
              <span>{{ t$('ocmmsApp.productionRecord.plantSection') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plantSection.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('unit.measurement')">
              <span>{{ t$('ocmmsApp.productionRecord.unit') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="unit.measurement"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('processOrder.processOrder')">
              <span>{{ t$('ocmmsApp.productionRecord.processOrder') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="processOrder.processOrder"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="productionRecord in productionRecords" :key="productionRecord.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ProductionRecordView', params: { productionRecordId: productionRecord.id } }">{{
                productionRecord.id
              }}</router-link>
            </td>
            <td>{{ productionRecord.recordCode }}</td>
            <td>{{ formatDateShort(productionRecord.periodStart) || '' }}</td>
            <td>{{ formatDateShort(productionRecord.periodEnd) || '' }}</td>
            <td>{{ t$('ocmmsApp.ProductionRecordType.' + productionRecord.productionType) }}</td>
            <td>{{ productionRecord.productCode }}</td>
            <td>{{ productionRecord.productName }}</td>
            <td>{{ productionRecord.producedQuantity }}</td>
            <td>{{ productionRecord.goodQuantity }}</td>
            <td>{{ productionRecord.scrapQuantity }}</td>
            <td>{{ formatDateShort(productionRecord.recordedAt) || '' }}</td>
            <td>{{ productionRecord.memo }}</td>
            <td>{{ productionRecord.createdBy }}</td>
            <td>{{ formatDateShort(productionRecord.createdDate) || '' }}</td>
            <td>{{ productionRecord.lastModifiedBy }}</td>
            <td>{{ formatDateShort(productionRecord.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="productionRecord.productionShiftSchedule">
                <router-link
                  :to="{
                    name: 'ProductionShiftScheduleView',
                    params: { productionShiftScheduleId: productionRecord.productionShiftSchedule.id },
                  }"
                  >{{ productionRecord.productionShiftSchedule.scheduleCode }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="productionRecord.plantSection">
                <router-link :to="{ name: 'PlantSectionView', params: { plantSectionId: productionRecord.plantSection.id } }">{{
                  productionRecord.plantSection.code
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="productionRecord.unit">
                <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: productionRecord.unit.id } }">{{
                  productionRecord.unit.measurement
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="productionRecord.processOrder">
                <router-link :to="{ name: 'ProcessOrderView', params: { processOrderId: productionRecord.processOrder.id } }">{{
                  productionRecord.processOrder.processOrder
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'ProductionRecordView', params: { productionRecordId: productionRecord.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'ProductionRecordEdit', params: { productionRecordId: productionRecord.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(productionRecord)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.productionRecord.delete.question" data-cy="productionRecordDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-productionRecord-heading">{{ t$('ocmmsApp.productionRecord.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-productionRecord"
            data-cy="entityConfirmDeleteButton"
            @click="removeProductionRecord"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="productionRecords?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./production-record.component.ts"></script>
