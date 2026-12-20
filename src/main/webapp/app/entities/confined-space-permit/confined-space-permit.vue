<template>
  <div>
    <h2 id="page-heading" data-cy="ConfinedSpacePermitHeading">
      <span id="confined-space-permit">{{ t$('ocmmsApp.confinedSpacePermit.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.confinedSpacePermit.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ConfinedSpacePermitCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-confined-space-permit"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.confinedSpacePermit.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && confinedSpacePermits?.length === 0">
      <span>{{ t$('ocmmsApp.confinedSpacePermit.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="confinedSpacePermits?.length > 0">
      <table class="table table-striped" aria-describedby="confinedSpacePermits">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('spaceDescription')">
              <span>{{ t$('ocmmsApp.confinedSpacePermit.spaceDescription') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="spaceDescription"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('oxygenPercent')">
              <span>{{ t$('ocmmsApp.confinedSpacePermit.oxygenPercent') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="oxygenPercent"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('combustibleGasPercentLEL')">
              <span>{{ t$('ocmmsApp.confinedSpacePermit.combustibleGasPercentLEL') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="combustibleGasPercentLEL"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('toxicGasPpm')">
              <span>{{ t$('ocmmsApp.confinedSpacePermit.toxicGasPpm') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="toxicGasPpm"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ventilationProvided')">
              <span>{{ t$('ocmmsApp.confinedSpacePermit.ventilationProvided') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="ventilationProvided"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('attendantName')">
              <span>{{ t$('ocmmsApp.confinedSpacePermit.attendantName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="attendantName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('rescuePlan')">
              <span>{{ t$('ocmmsApp.confinedSpacePermit.rescuePlan') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="rescuePlan"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('isolationVerified')">
              <span>{{ t$('ocmmsApp.confinedSpacePermit.isolationVerified') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="isolationVerified"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.confinedSpacePermit.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.confinedSpacePermit.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.confinedSpacePermit.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.confinedSpacePermit.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('workPermit.permitNumber')">
              <span>{{ t$('ocmmsApp.confinedSpacePermit.workPermit') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="workPermit.permitNumber"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="confinedSpacePermit in confinedSpacePermits" :key="confinedSpacePermit.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ConfinedSpacePermitView', params: { confinedSpacePermitId: confinedSpacePermit.id } }">{{
                confinedSpacePermit.id
              }}</router-link>
            </td>
            <td>{{ confinedSpacePermit.spaceDescription }}</td>
            <td>{{ confinedSpacePermit.oxygenPercent }}</td>
            <td>{{ confinedSpacePermit.combustibleGasPercentLEL }}</td>
            <td>{{ confinedSpacePermit.toxicGasPpm }}</td>
            <td>{{ confinedSpacePermit.ventilationProvided }}</td>
            <td>{{ confinedSpacePermit.attendantName }}</td>
            <td>{{ confinedSpacePermit.rescuePlan }}</td>
            <td>{{ confinedSpacePermit.isolationVerified }}</td>
            <td>{{ confinedSpacePermit.createdBy }}</td>
            <td>{{ formatDateShort(confinedSpacePermit.createdDate) || '' }}</td>
            <td>{{ confinedSpacePermit.lastModifiedBy }}</td>
            <td>{{ formatDateShort(confinedSpacePermit.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="confinedSpacePermit.workPermit">
                <router-link :to="{ name: 'WorkPermitView', params: { workPermitId: confinedSpacePermit.workPermit.id } }">{{
                  confinedSpacePermit.workPermit.permitNumber
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'ConfinedSpacePermitView', params: { confinedSpacePermitId: confinedSpacePermit.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'ConfinedSpacePermitEdit', params: { confinedSpacePermitId: confinedSpacePermit.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(confinedSpacePermit)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.confinedSpacePermit.delete.question" data-cy="confinedSpacePermitDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-confinedSpacePermit-heading">{{ t$('ocmmsApp.confinedSpacePermit.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-confinedSpacePermit"
            data-cy="entityConfirmDeleteButton"
            @click="removeConfinedSpacePermit"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="confinedSpacePermits?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./confined-space-permit.component.ts"></script>
