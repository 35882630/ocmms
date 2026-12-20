<template>
  <div>
    <h2 id="page-heading" data-cy="WorkPermitHeading">
      <span id="work-permit">{{ t$('ocmmsApp.workPermit.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.workPermit.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'WorkPermitCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-work-permit"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.workPermit.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && workPermits?.length === 0">
      <span>{{ t$('ocmmsApp.workPermit.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="workPermits?.length > 0">
      <table class="table table-striped" aria-describedby="workPermits">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('permitNumber')">
              <span>{{ t$('ocmmsApp.workPermit.permitNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="permitNumber"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('title')">
              <span>{{ t$('ocmmsApp.workPermit.title') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="title"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('workDescription')">
              <span>{{ t$('ocmmsApp.workPermit.workDescription') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="workDescription"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('worksite')">
              <span>{{ t$('ocmmsApp.workPermit.worksite') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="worksite"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('permitType')">
              <span>{{ t$('ocmmsApp.workPermit.permitType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="permitType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('status')">
              <span>{{ t$('ocmmsApp.workPermit.status') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="status"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plannedStart')">
              <span>{{ t$('ocmmsApp.workPermit.plannedStart') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plannedStart"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plannedEnd')">
              <span>{{ t$('ocmmsApp.workPermit.plannedEnd') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plannedEnd"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('submittedAt')">
              <span>{{ t$('ocmmsApp.workPermit.submittedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="submittedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('approvedAt')">
              <span>{{ t$('ocmmsApp.workPermit.approvedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="approvedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('closedAt')">
              <span>{{ t$('ocmmsApp.workPermit.closedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="closedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('emergency')">
              <span>{{ t$('ocmmsApp.workPermit.emergency') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="emergency"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.workPermit.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.workPermit.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.workPermit.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.workPermit.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('requester.fullName')">
              <span>{{ t$('ocmmsApp.workPermit.requester') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="requester.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('functionalLocation.tag')">
              <span>{{ t$('ocmmsApp.workPermit.functionalLocation') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="functionalLocation.tag"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('equipment.tag')">
              <span>{{ t$('ocmmsApp.workPermit.equipment') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="equipment.tag"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="workPermit in workPermits" :key="workPermit.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'WorkPermitView', params: { workPermitId: workPermit.id } }">{{ workPermit.id }}</router-link>
            </td>
            <td>{{ workPermit.permitNumber }}</td>
            <td>{{ workPermit.title }}</td>
            <td>{{ workPermit.workDescription }}</td>
            <td>{{ workPermit.worksite }}</td>
            <td>{{ t$('ocmmsApp.WorkPermitType.' + workPermit.permitType) }}</td>
            <td>{{ t$('ocmmsApp.WorkPermitStatus.' + workPermit.status) }}</td>
            <td>{{ formatDateShort(workPermit.plannedStart) || '' }}</td>
            <td>{{ formatDateShort(workPermit.plannedEnd) || '' }}</td>
            <td>{{ formatDateShort(workPermit.submittedAt) || '' }}</td>
            <td>{{ formatDateShort(workPermit.approvedAt) || '' }}</td>
            <td>{{ formatDateShort(workPermit.closedAt) || '' }}</td>
            <td>{{ workPermit.emergency }}</td>
            <td>{{ workPermit.createdBy }}</td>
            <td>{{ formatDateShort(workPermit.createdDate) || '' }}</td>
            <td>{{ workPermit.lastModifiedBy }}</td>
            <td>{{ formatDateShort(workPermit.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="workPermit.requester">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: workPermit.requester.id } }">{{
                  workPermit.requester.fullName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="workPermit.functionalLocation">
                <router-link :to="{ name: 'FunctionalLocationView', params: { functionalLocationId: workPermit.functionalLocation.id } }">{{
                  workPermit.functionalLocation.tag
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="workPermit.equipment">
                <router-link :to="{ name: 'EquipmentView', params: { equipmentId: workPermit.equipment.id } }">{{
                  workPermit.equipment.tag
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'WorkPermitView', params: { workPermitId: workPermit.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'WorkPermitEdit', params: { workPermitId: workPermit.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(workPermit)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.workPermit.delete.question" data-cy="workPermitDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-workPermit-heading">{{ t$('ocmmsApp.workPermit.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-workPermit"
            data-cy="entityConfirmDeleteButton"
            @click="removeWorkPermit"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="workPermits?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./work-permit.component.ts"></script>
