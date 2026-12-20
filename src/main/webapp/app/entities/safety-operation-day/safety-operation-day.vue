<template>
  <div>
    <h2 id="page-heading" data-cy="SafetyOperationDayHeading">
      <span id="safety-operation-day">{{ t$('ocmmsApp.safetyOperationDay.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.safetyOperationDay.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'SafetyOperationDayCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-safety-operation-day"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.safetyOperationDay.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && safetyOperationDays?.length === 0">
      <span>{{ t$('ocmmsApp.safetyOperationDay.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="safetyOperationDays?.length > 0">
      <table class="table table-striped" aria-describedby="safetyOperationDays">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('safetyDayType')">
              <span>{{ t$('ocmmsApp.safetyOperationDay.safetyDayType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="safetyDayType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('startDay')">
              <span>{{ t$('ocmmsApp.safetyOperationDay.startDay') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="startDay"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('days')">
              <span>{{ t$('ocmmsApp.safetyOperationDay.days') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="days"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('endDay')">
              <span>{{ t$('ocmmsApp.safetyOperationDay.endDay') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="endDay"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.safetyOperationDay.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.safetyOperationDay.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.safetyOperationDay.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.safetyOperationDay.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.safetyOperationDay.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="safetyOperationDay in safetyOperationDays" :key="safetyOperationDay.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'SafetyOperationDayView', params: { safetyOperationDayId: safetyOperationDay.id } }">{{
                safetyOperationDay.id
              }}</router-link>
            </td>
            <td>{{ t$('ocmmsApp.SafetyDayType.' + safetyOperationDay.safetyDayType) }}</td>
            <td>{{ formatDateShort(safetyOperationDay.startDay) || '' }}</td>
            <td>{{ safetyOperationDay.days }}</td>
            <td>{{ formatDateShort(safetyOperationDay.endDay) || '' }}</td>
            <td>{{ safetyOperationDay.memo }}</td>
            <td>{{ safetyOperationDay.createdBy }}</td>
            <td>{{ formatDateShort(safetyOperationDay.createdDate) || '' }}</td>
            <td>{{ safetyOperationDay.lastModifiedBy }}</td>
            <td>{{ formatDateShort(safetyOperationDay.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'SafetyOperationDayView', params: { safetyOperationDayId: safetyOperationDay.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'SafetyOperationDayEdit', params: { safetyOperationDayId: safetyOperationDay.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(safetyOperationDay)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.safetyOperationDay.delete.question" data-cy="safetyOperationDayDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-safetyOperationDay-heading">{{ t$('ocmmsApp.safetyOperationDay.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-safetyOperationDay"
            data-cy="entityConfirmDeleteButton"
            @click="removeSafetyOperationDay"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="safetyOperationDays?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./safety-operation-day.component.ts"></script>
