<template>
  <div>
    <h2 id="page-heading" data-cy="LowTemperatureWorkPermitHeading">
      <span id="low-temperature-work-permit">{{ t$('ocmmsApp.lowTemperatureWorkPermit.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'LowTemperatureWorkPermitCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-low-temperature-work-permit"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && lowTemperatureWorkPermits?.length === 0">
      <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="lowTemperatureWorkPermits?.length > 0">
      <table class="table table-striped" aria-describedby="lowTemperatureWorkPermits">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('workTemperatureCelsius')">
              <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.workTemperatureCelsius') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="workTemperatureCelsius"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('exposureDurationMinutes')">
              <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.exposureDurationMinutes') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="exposureDurationMinutes"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('thermalProtectionAvailable')">
              <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.thermalProtectionAvailable') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="thermalProtectionAvailable"
              ></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('warmUpBreakPlan')">
              <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.warmUpBreakPlan') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="warmUpBreakPlan"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('emergencyWarmingPlan')">
              <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.emergencyWarmingPlan') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="emergencyWarmingPlan"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('buddySystemRequired')">
              <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.buddySystemRequired') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="buddySystemRequired"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('buddyAssigned')">
              <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.buddyAssigned') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="buddyAssigned"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('workPermit.permitNumber')">
              <span>{{ t$('ocmmsApp.lowTemperatureWorkPermit.workPermit') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="workPermit.permitNumber"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="lowTemperatureWorkPermit in lowTemperatureWorkPermits" :key="lowTemperatureWorkPermit.id" data-cy="entityTable">
            <td>
              <router-link
                :to="{ name: 'LowTemperatureWorkPermitView', params: { lowTemperatureWorkPermitId: lowTemperatureWorkPermit.id } }"
                >{{ lowTemperatureWorkPermit.id }}</router-link
              >
            </td>
            <td>{{ lowTemperatureWorkPermit.workTemperatureCelsius }}</td>
            <td>{{ lowTemperatureWorkPermit.exposureDurationMinutes }}</td>
            <td>{{ lowTemperatureWorkPermit.thermalProtectionAvailable }}</td>
            <td>{{ lowTemperatureWorkPermit.warmUpBreakPlan }}</td>
            <td>{{ lowTemperatureWorkPermit.emergencyWarmingPlan }}</td>
            <td>{{ lowTemperatureWorkPermit.buddySystemRequired }}</td>
            <td>{{ lowTemperatureWorkPermit.buddyAssigned }}</td>
            <td>{{ lowTemperatureWorkPermit.createdBy }}</td>
            <td>{{ formatDateShort(lowTemperatureWorkPermit.createdDate) || '' }}</td>
            <td>{{ lowTemperatureWorkPermit.lastModifiedBy }}</td>
            <td>{{ formatDateShort(lowTemperatureWorkPermit.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="lowTemperatureWorkPermit.workPermit">
                <router-link :to="{ name: 'WorkPermitView', params: { workPermitId: lowTemperatureWorkPermit.workPermit.id } }">{{
                  lowTemperatureWorkPermit.workPermit.permitNumber
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'LowTemperatureWorkPermitView', params: { lowTemperatureWorkPermitId: lowTemperatureWorkPermit.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'LowTemperatureWorkPermitEdit', params: { lowTemperatureWorkPermitId: lowTemperatureWorkPermit.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(lowTemperatureWorkPermit)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.lowTemperatureWorkPermit.delete.question" data-cy="lowTemperatureWorkPermitDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-lowTemperatureWorkPermit-heading">
          {{ t$('ocmmsApp.lowTemperatureWorkPermit.delete.question', { id: removeId }) }}
        </p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-lowTemperatureWorkPermit"
            data-cy="entityConfirmDeleteButton"
            @click="removeLowTemperatureWorkPermit"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="lowTemperatureWorkPermits?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./low-temperature-work-permit.component.ts"></script>
