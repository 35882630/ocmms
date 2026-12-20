<template>
  <div>
    <h2 id="page-heading" data-cy="WorkShiftHeading">
      <span id="work-shift">{{ t$('ocmmsApp.workShift.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.workShift.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'WorkShiftCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-work-shift"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.workShift.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && workShifts?.length === 0">
      <span>{{ t$('ocmmsApp.workShift.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="workShifts?.length > 0">
      <table class="table table-striped" aria-describedby="workShifts">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('shiftCode')">
              <span>{{ t$('ocmmsApp.workShift.shiftCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="shiftCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('name')">
              <span>{{ t$('ocmmsApp.workShift.name') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="name"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('shiftType')">
              <span>{{ t$('ocmmsApp.workShift.shiftType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="shiftType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('startTime')">
              <span>{{ t$('ocmmsApp.workShift.startTime') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="startTime"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('endTime')">
              <span>{{ t$('ocmmsApp.workShift.endTime') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="endTime"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('breakMinutes')">
              <span>{{ t$('ocmmsApp.workShift.breakMinutes') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="breakMinutes"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('crossesMidnight')">
              <span>{{ t$('ocmmsApp.workShift.crossesMidnight') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="crossesMidnight"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('active')">
              <span>{{ t$('ocmmsApp.workShift.active') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="active"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.workShift.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.workShift.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.workShift.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.workShift.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="workShift in workShifts" :key="workShift.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'WorkShiftView', params: { workShiftId: workShift.id } }">{{ workShift.id }}</router-link>
            </td>
            <td>{{ workShift.shiftCode }}</td>
            <td>{{ workShift.name }}</td>
            <td>{{ t$('ocmmsApp.WorkShiftType.' + workShift.shiftType) }}</td>
            <td>{{ formatDateShort(workShift.startTime) || '' }}</td>
            <td>{{ formatDateShort(workShift.endTime) || '' }}</td>
            <td>{{ workShift.breakMinutes }}</td>
            <td>{{ workShift.crossesMidnight }}</td>
            <td>{{ workShift.active }}</td>
            <td>{{ workShift.createdBy }}</td>
            <td>{{ formatDateShort(workShift.createdDate) || '' }}</td>
            <td>{{ workShift.lastModifiedBy }}</td>
            <td>{{ formatDateShort(workShift.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'WorkShiftView', params: { workShiftId: workShift.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'WorkShiftEdit', params: { workShiftId: workShift.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(workShift)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.workShift.delete.question" data-cy="workShiftDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-workShift-heading">{{ t$('ocmmsApp.workShift.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-workShift"
            data-cy="entityConfirmDeleteButton"
            @click="removeWorkShift"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="workShifts?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./work-shift.component.ts"></script>
