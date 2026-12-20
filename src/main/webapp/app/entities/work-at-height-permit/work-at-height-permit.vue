<template>
  <div>
    <h2 id="page-heading" data-cy="WorkAtHeightPermitHeading">
      <span id="work-at-height-permit">{{ t$('ocmmsApp.workAtHeightPermit.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.workAtHeightPermit.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'WorkAtHeightPermitCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-work-at-height-permit"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.workAtHeightPermit.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && workAtHeightPermits?.length === 0">
      <span>{{ t$('ocmmsApp.workAtHeightPermit.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="workAtHeightPermits?.length > 0">
      <table class="table table-striped" aria-describedby="workAtHeightPermits">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('workHeightMeters')">
              <span>{{ t$('ocmmsApp.workAtHeightPermit.workHeightMeters') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="workHeightMeters"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('fallProtectionRequired')">
              <span>{{ t$('ocmmsApp.workAtHeightPermit.fallProtectionRequired') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="fallProtectionRequired"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('fallProtectionInspected')">
              <span>{{ t$('ocmmsApp.workAtHeightPermit.fallProtectionInspected') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="fallProtectionInspected"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('scaffoldUsed')">
              <span>{{ t$('ocmmsApp.workAtHeightPermit.scaffoldUsed') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="scaffoldUsed"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('scaffoldInspectionValid')">
              <span>{{ t$('ocmmsApp.workAtHeightPermit.scaffoldInspectionValid') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="scaffoldInspectionValid"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('rescuePlan')">
              <span>{{ t$('ocmmsApp.workAtHeightPermit.rescuePlan') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="rescuePlan"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.workAtHeightPermit.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.workAtHeightPermit.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.workAtHeightPermit.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.workAtHeightPermit.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('workPermit.permitNumber')">
              <span>{{ t$('ocmmsApp.workAtHeightPermit.workPermit') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="workPermit.permitNumber"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="workAtHeightPermit in workAtHeightPermits" :key="workAtHeightPermit.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'WorkAtHeightPermitView', params: { workAtHeightPermitId: workAtHeightPermit.id } }">{{
                workAtHeightPermit.id
              }}</router-link>
            </td>
            <td>{{ workAtHeightPermit.workHeightMeters }}</td>
            <td>{{ workAtHeightPermit.fallProtectionRequired }}</td>
            <td>{{ workAtHeightPermit.fallProtectionInspected }}</td>
            <td>{{ workAtHeightPermit.scaffoldUsed }}</td>
            <td>{{ workAtHeightPermit.scaffoldInspectionValid }}</td>
            <td>{{ workAtHeightPermit.rescuePlan }}</td>
            <td>{{ workAtHeightPermit.createdBy }}</td>
            <td>{{ formatDateShort(workAtHeightPermit.createdDate) || '' }}</td>
            <td>{{ workAtHeightPermit.lastModifiedBy }}</td>
            <td>{{ formatDateShort(workAtHeightPermit.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="workAtHeightPermit.workPermit">
                <router-link :to="{ name: 'WorkPermitView', params: { workPermitId: workAtHeightPermit.workPermit.id } }">{{
                  workAtHeightPermit.workPermit.permitNumber
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'WorkAtHeightPermitView', params: { workAtHeightPermitId: workAtHeightPermit.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'WorkAtHeightPermitEdit', params: { workAtHeightPermitId: workAtHeightPermit.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(workAtHeightPermit)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.workAtHeightPermit.delete.question" data-cy="workAtHeightPermitDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-workAtHeightPermit-heading">{{ t$('ocmmsApp.workAtHeightPermit.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-workAtHeightPermit"
            data-cy="entityConfirmDeleteButton"
            @click="removeWorkAtHeightPermit"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="workAtHeightPermits?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./work-at-height-permit.component.ts"></script>
