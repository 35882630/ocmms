<template>
  <div>
    <h2 id="page-heading" data-cy="ElectricalWorkPermitHeading">
      <span id="electrical-work-permit">{{ t$('ocmmsApp.electricalWorkPermit.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.electricalWorkPermit.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ElectricalWorkPermitCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-electrical-work-permit"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.electricalWorkPermit.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && electricalWorkPermits?.length === 0">
      <span>{{ t$('ocmmsApp.electricalWorkPermit.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="electricalWorkPermits?.length > 0">
      <table class="table table-striped" aria-describedby="electricalWorkPermits">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('equipmentOrCircuit')">
              <span>{{ t$('ocmmsApp.electricalWorkPermit.equipmentOrCircuit') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="equipmentOrCircuit"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('voltage')">
              <span>{{ t$('ocmmsApp.electricalWorkPermit.voltage') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="voltage"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('isolationVerified')">
              <span>{{ t$('ocmmsApp.electricalWorkPermit.isolationVerified') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="isolationVerified"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lotoApplied')">
              <span>{{ t$('ocmmsApp.electricalWorkPermit.lotoApplied') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lotoApplied"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('absenceOfVoltageVerified')">
              <span>{{ t$('ocmmsApp.electricalWorkPermit.absenceOfVoltageVerified') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="absenceOfVoltageVerified"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('groundingApplied')">
              <span>{{ t$('ocmmsApp.electricalWorkPermit.groundingApplied') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="groundingApplied"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('arcFlashPpeAvailable')">
              <span>{{ t$('ocmmsApp.electricalWorkPermit.arcFlashPpeAvailable') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="arcFlashPpeAvailable"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.electricalWorkPermit.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.electricalWorkPermit.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.electricalWorkPermit.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.electricalWorkPermit.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('workPermit.permitNumber')">
              <span>{{ t$('ocmmsApp.electricalWorkPermit.workPermit') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="workPermit.permitNumber"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="electricalWorkPermit in electricalWorkPermits" :key="electricalWorkPermit.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ElectricalWorkPermitView', params: { electricalWorkPermitId: electricalWorkPermit.id } }">{{
                electricalWorkPermit.id
              }}</router-link>
            </td>
            <td>{{ electricalWorkPermit.equipmentOrCircuit }}</td>
            <td>{{ electricalWorkPermit.voltage }}</td>
            <td>{{ electricalWorkPermit.isolationVerified }}</td>
            <td>{{ electricalWorkPermit.lotoApplied }}</td>
            <td>{{ electricalWorkPermit.absenceOfVoltageVerified }}</td>
            <td>{{ electricalWorkPermit.groundingApplied }}</td>
            <td>{{ electricalWorkPermit.arcFlashPpeAvailable }}</td>
            <td>{{ electricalWorkPermit.createdBy }}</td>
            <td>{{ formatDateShort(electricalWorkPermit.createdDate) || '' }}</td>
            <td>{{ electricalWorkPermit.lastModifiedBy }}</td>
            <td>{{ formatDateShort(electricalWorkPermit.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="electricalWorkPermit.workPermit">
                <router-link :to="{ name: 'WorkPermitView', params: { workPermitId: electricalWorkPermit.workPermit.id } }">{{
                  electricalWorkPermit.workPermit.permitNumber
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'ElectricalWorkPermitView', params: { electricalWorkPermitId: electricalWorkPermit.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'ElectricalWorkPermitEdit', params: { electricalWorkPermitId: electricalWorkPermit.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(electricalWorkPermit)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.electricalWorkPermit.delete.question" data-cy="electricalWorkPermitDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-electricalWorkPermit-heading">{{ t$('ocmmsApp.electricalWorkPermit.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-electricalWorkPermit"
            data-cy="entityConfirmDeleteButton"
            @click="removeElectricalWorkPermit"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="electricalWorkPermits?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./electrical-work-permit.component.ts"></script>
