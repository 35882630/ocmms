<template>
  <div>
    <h2 id="page-heading" data-cy="ProductionShiftScheduleHeading">
      <span id="production-shift-schedule">{{ t$('ocmmsApp.productionShiftSchedule.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.productionShiftSchedule.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ProductionShiftScheduleCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-production-shift-schedule"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.productionShiftSchedule.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && productionShiftSchedules?.length === 0">
      <span>{{ t$('ocmmsApp.productionShiftSchedule.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="productionShiftSchedules?.length > 0">
      <table class="table table-striped" aria-describedby="productionShiftSchedules">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('scheduleCode')">
              <span>{{ t$('ocmmsApp.productionShiftSchedule.scheduleCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="scheduleCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('workDate')">
              <span>{{ t$('ocmmsApp.productionShiftSchedule.workDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="workDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plannedStart')">
              <span>{{ t$('ocmmsApp.productionShiftSchedule.plannedStart') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plannedStart"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plannedEnd')">
              <span>{{ t$('ocmmsApp.productionShiftSchedule.plannedEnd') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plannedEnd"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plannedQuantity')">
              <span>{{ t$('ocmmsApp.productionShiftSchedule.plannedQuantity') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plannedQuantity"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('status')">
              <span>{{ t$('ocmmsApp.productionShiftSchedule.status') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="status"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.productionShiftSchedule.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.productionShiftSchedule.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.productionShiftSchedule.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.productionShiftSchedule.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.productionShiftSchedule.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('workShift.shiftCode')">
              <span>{{ t$('ocmmsApp.productionShiftSchedule.workShift') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="workShift.shiftCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plantSection.code')">
              <span>{{ t$('ocmmsApp.productionShiftSchedule.plantSection') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plantSection.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('processOrder.processOrder')">
              <span>{{ t$('ocmmsApp.productionShiftSchedule.processOrder') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="processOrder.processOrder"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="productionShiftSchedule in productionShiftSchedules" :key="productionShiftSchedule.id" data-cy="entityTable">
            <td>
              <router-link
                :to="{ name: 'ProductionShiftScheduleView', params: { productionShiftScheduleId: productionShiftSchedule.id } }"
                >{{ productionShiftSchedule.id }}</router-link
              >
            </td>
            <td>{{ productionShiftSchedule.scheduleCode }}</td>
            <td>{{ productionShiftSchedule.workDate }}</td>
            <td>{{ formatDateShort(productionShiftSchedule.plannedStart) || '' }}</td>
            <td>{{ formatDateShort(productionShiftSchedule.plannedEnd) || '' }}</td>
            <td>{{ productionShiftSchedule.plannedQuantity }}</td>
            <td>{{ t$('ocmmsApp.ShiftScheduleStatus.' + productionShiftSchedule.status) }}</td>
            <td>{{ productionShiftSchedule.memo }}</td>
            <td>{{ productionShiftSchedule.createdBy }}</td>
            <td>{{ formatDateShort(productionShiftSchedule.createdDate) || '' }}</td>
            <td>{{ productionShiftSchedule.lastModifiedBy }}</td>
            <td>{{ formatDateShort(productionShiftSchedule.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="productionShiftSchedule.workShift">
                <router-link :to="{ name: 'WorkShiftView', params: { workShiftId: productionShiftSchedule.workShift.id } }">{{
                  productionShiftSchedule.workShift.shiftCode
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="productionShiftSchedule.plantSection">
                <router-link :to="{ name: 'PlantSectionView', params: { plantSectionId: productionShiftSchedule.plantSection.id } }">{{
                  productionShiftSchedule.plantSection.code
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="productionShiftSchedule.processOrder">
                <router-link :to="{ name: 'ProcessOrderView', params: { processOrderId: productionShiftSchedule.processOrder.id } }">{{
                  productionShiftSchedule.processOrder.processOrder
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'ProductionShiftScheduleView', params: { productionShiftScheduleId: productionShiftSchedule.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'ProductionShiftScheduleEdit', params: { productionShiftScheduleId: productionShiftSchedule.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(productionShiftSchedule)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.productionShiftSchedule.delete.question" data-cy="productionShiftScheduleDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-productionShiftSchedule-heading">
          {{ t$('ocmmsApp.productionShiftSchedule.delete.question', { id: removeId }) }}
        </p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-productionShiftSchedule"
            data-cy="entityConfirmDeleteButton"
            @click="removeProductionShiftSchedule"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="productionShiftSchedules?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./production-shift-schedule.component.ts"></script>
