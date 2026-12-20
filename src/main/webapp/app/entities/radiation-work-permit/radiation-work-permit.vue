<template>
  <div>
    <h2 id="page-heading" data-cy="RadiationWorkPermitHeading">
      <span id="radiation-work-permit">{{ t$('ocmmsApp.radiationWorkPermit.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.radiationWorkPermit.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'RadiationWorkPermitCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-radiation-work-permit"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.radiationWorkPermit.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && radiationWorkPermits?.length === 0">
      <span>{{ t$('ocmmsApp.radiationWorkPermit.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="radiationWorkPermits?.length > 0">
      <table class="table table-striped" aria-describedby="radiationWorkPermits">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('radiationSource')">
              <span>{{ t$('ocmmsApp.radiationWorkPermit.radiationSource') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="radiationSource"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('radiationType')">
              <span>{{ t$('ocmmsApp.radiationWorkPermit.radiationType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="radiationType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('doseRateMicrosievertPerHour')">
              <span>{{ t$('ocmmsApp.radiationWorkPermit.doseRateMicrosievertPerHour') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="doseRateMicrosievertPerHour"
              ></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dosimeterRequired')">
              <span>{{ t$('ocmmsApp.radiationWorkPermit.dosimeterRequired') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="dosimeterRequired"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dosimeterAvailable')">
              <span>{{ t$('ocmmsApp.radiationWorkPermit.dosimeterAvailable') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="dosimeterAvailable"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('radiationSurveyCompleted')">
              <span>{{ t$('ocmmsApp.radiationWorkPermit.radiationSurveyCompleted') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="radiationSurveyCompleted"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('controlledAreaEstablished')">
              <span>{{ t$('ocmmsApp.radiationWorkPermit.controlledAreaEstablished') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="controlledAreaEstablished"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('radiationSafetyOfficer')">
              <span>{{ t$('ocmmsApp.radiationWorkPermit.radiationSafetyOfficer') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="radiationSafetyOfficer"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('emergencyPlan')">
              <span>{{ t$('ocmmsApp.radiationWorkPermit.emergencyPlan') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="emergencyPlan"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.radiationWorkPermit.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.radiationWorkPermit.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.radiationWorkPermit.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.radiationWorkPermit.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('workPermit.permitNumber')">
              <span>{{ t$('ocmmsApp.radiationWorkPermit.workPermit') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="workPermit.permitNumber"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="radiationWorkPermit in radiationWorkPermits" :key="radiationWorkPermit.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'RadiationWorkPermitView', params: { radiationWorkPermitId: radiationWorkPermit.id } }">{{
                radiationWorkPermit.id
              }}</router-link>
            </td>
            <td>{{ radiationWorkPermit.radiationSource }}</td>
            <td>{{ t$('ocmmsApp.RadiationType.' + radiationWorkPermit.radiationType) }}</td>
            <td>{{ radiationWorkPermit.doseRateMicrosievertPerHour }}</td>
            <td>{{ radiationWorkPermit.dosimeterRequired }}</td>
            <td>{{ radiationWorkPermit.dosimeterAvailable }}</td>
            <td>{{ radiationWorkPermit.radiationSurveyCompleted }}</td>
            <td>{{ radiationWorkPermit.controlledAreaEstablished }}</td>
            <td>{{ radiationWorkPermit.radiationSafetyOfficer }}</td>
            <td>{{ radiationWorkPermit.emergencyPlan }}</td>
            <td>{{ radiationWorkPermit.createdBy }}</td>
            <td>{{ formatDateShort(radiationWorkPermit.createdDate) || '' }}</td>
            <td>{{ radiationWorkPermit.lastModifiedBy }}</td>
            <td>{{ formatDateShort(radiationWorkPermit.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="radiationWorkPermit.workPermit">
                <router-link :to="{ name: 'WorkPermitView', params: { workPermitId: radiationWorkPermit.workPermit.id } }">{{
                  radiationWorkPermit.workPermit.permitNumber
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'RadiationWorkPermitView', params: { radiationWorkPermitId: radiationWorkPermit.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'RadiationWorkPermitEdit', params: { radiationWorkPermitId: radiationWorkPermit.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(radiationWorkPermit)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.radiationWorkPermit.delete.question" data-cy="radiationWorkPermitDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-radiationWorkPermit-heading">{{ t$('ocmmsApp.radiationWorkPermit.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-radiationWorkPermit"
            data-cy="entityConfirmDeleteButton"
            @click="removeRadiationWorkPermit"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="radiationWorkPermits?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./radiation-work-permit.component.ts"></script>
