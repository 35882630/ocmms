<template>
  <div>
    <h2 id="page-heading" data-cy="LiftingWorkPermitHeading">
      <span id="lifting-work-permit">{{ t$('ocmmsApp.liftingWorkPermit.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.liftingWorkPermit.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'LiftingWorkPermitCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-lifting-work-permit"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.liftingWorkPermit.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && liftingWorkPermits?.length === 0">
      <span>{{ t$('ocmmsApp.liftingWorkPermit.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="liftingWorkPermits?.length > 0">
      <table class="table table-striped" aria-describedby="liftingWorkPermits">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('liftingPlanNumber')">
              <span>{{ t$('ocmmsApp.liftingWorkPermit.liftingPlanNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="liftingPlanNumber"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('loadDescription')">
              <span>{{ t$('ocmmsApp.liftingWorkPermit.loadDescription') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="loadDescription"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('loadWeightTons')">
              <span>{{ t$('ocmmsApp.liftingWorkPermit.loadWeightTons') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="loadWeightTons"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('liftingEquipment')">
              <span>{{ t$('ocmmsApp.liftingWorkPermit.liftingEquipment') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="liftingEquipment"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('equipmentInspectionValid')">
              <span>{{ t$('ocmmsApp.liftingWorkPermit.equipmentInspectionValid') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="equipmentInspectionValid"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('operatorQualified')">
              <span>{{ t$('ocmmsApp.liftingWorkPermit.operatorQualified') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="operatorQualified"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('riggingInspected')">
              <span>{{ t$('ocmmsApp.liftingWorkPermit.riggingInspected') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="riggingInspected"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('groundBearingChecked')">
              <span>{{ t$('ocmmsApp.liftingWorkPermit.groundBearingChecked') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="groundBearingChecked"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('exclusionZoneEstablished')">
              <span>{{ t$('ocmmsApp.liftingWorkPermit.exclusionZoneEstablished') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="exclusionZoneEstablished"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('signalPersonName')">
              <span>{{ t$('ocmmsApp.liftingWorkPermit.signalPersonName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="signalPersonName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.liftingWorkPermit.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.liftingWorkPermit.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.liftingWorkPermit.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.liftingWorkPermit.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('workPermit.permitNumber')">
              <span>{{ t$('ocmmsApp.liftingWorkPermit.workPermit') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="workPermit.permitNumber"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="liftingWorkPermit in liftingWorkPermits" :key="liftingWorkPermit.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'LiftingWorkPermitView', params: { liftingWorkPermitId: liftingWorkPermit.id } }">{{
                liftingWorkPermit.id
              }}</router-link>
            </td>
            <td>{{ liftingWorkPermit.liftingPlanNumber }}</td>
            <td>{{ liftingWorkPermit.loadDescription }}</td>
            <td>{{ liftingWorkPermit.loadWeightTons }}</td>
            <td>{{ liftingWorkPermit.liftingEquipment }}</td>
            <td>{{ liftingWorkPermit.equipmentInspectionValid }}</td>
            <td>{{ liftingWorkPermit.operatorQualified }}</td>
            <td>{{ liftingWorkPermit.riggingInspected }}</td>
            <td>{{ liftingWorkPermit.groundBearingChecked }}</td>
            <td>{{ liftingWorkPermit.exclusionZoneEstablished }}</td>
            <td>{{ liftingWorkPermit.signalPersonName }}</td>
            <td>{{ liftingWorkPermit.createdBy }}</td>
            <td>{{ formatDateShort(liftingWorkPermit.createdDate) || '' }}</td>
            <td>{{ liftingWorkPermit.lastModifiedBy }}</td>
            <td>{{ formatDateShort(liftingWorkPermit.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="liftingWorkPermit.workPermit">
                <router-link :to="{ name: 'WorkPermitView', params: { workPermitId: liftingWorkPermit.workPermit.id } }">{{
                  liftingWorkPermit.workPermit.permitNumber
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'LiftingWorkPermitView', params: { liftingWorkPermitId: liftingWorkPermit.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'LiftingWorkPermitEdit', params: { liftingWorkPermitId: liftingWorkPermit.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(liftingWorkPermit)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.liftingWorkPermit.delete.question" data-cy="liftingWorkPermitDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-liftingWorkPermit-heading">{{ t$('ocmmsApp.liftingWorkPermit.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-liftingWorkPermit"
            data-cy="entityConfirmDeleteButton"
            @click="removeLiftingWorkPermit"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="liftingWorkPermits?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./lifting-work-permit.component.ts"></script>
