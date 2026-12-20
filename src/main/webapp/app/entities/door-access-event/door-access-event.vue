<template>
  <div>
    <h2 id="page-heading" data-cy="DoorAccessEventHeading">
      <span id="door-access-event">{{ t$('ocmmsApp.doorAccessEvent.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.doorAccessEvent.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'DoorAccessEventCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-door-access-event"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.doorAccessEvent.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && doorAccessEvents?.length === 0">
      <span>{{ t$('ocmmsApp.doorAccessEvent.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="doorAccessEvents?.length > 0">
      <table class="table table-striped" aria-describedby="doorAccessEvents">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('eventId')">
              <span>{{ t$('ocmmsApp.doorAccessEvent.eventId') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="eventId"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('eventName')">
              <span>{{ t$('ocmmsApp.doorAccessEvent.eventName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="eventName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('eventTime')">
              <span>{{ t$('ocmmsApp.doorAccessEvent.eventTime') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="eventTime"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('personId')">
              <span>{{ t$('ocmmsApp.doorAccessEvent.personId') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="personId"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('cardNo')">
              <span>{{ t$('ocmmsApp.doorAccessEvent.cardNo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="cardNo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('personName')">
              <span>{{ t$('ocmmsApp.doorAccessEvent.personName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="personName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('orgIndexCode')">
              <span>{{ t$('ocmmsApp.doorAccessEvent.orgIndexCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="orgIndexCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('orgName')">
              <span>{{ t$('ocmmsApp.doorAccessEvent.orgName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="orgName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('doorName')">
              <span>{{ t$('ocmmsApp.doorAccessEvent.doorName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="doorName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('doorIndexCode')">
              <span>{{ t$('ocmmsApp.doorAccessEvent.doorIndexCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="doorIndexCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('doorRegionIndexCode')">
              <span>{{ t$('ocmmsApp.doorAccessEvent.doorRegionIndexCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="doorRegionIndexCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('eventType')">
              <span>{{ t$('ocmmsApp.doorAccessEvent.eventType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="eventType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('readerDevIndexCode')">
              <span>{{ t$('ocmmsApp.doorAccessEvent.readerDevIndexCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="readerDevIndexCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('readerDevName')">
              <span>{{ t$('ocmmsApp.doorAccessEvent.readerDevName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="readerDevName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('devIndexCode')">
              <span>{{ t$('ocmmsApp.doorAccessEvent.devIndexCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="devIndexCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('jobNo')">
              <span>{{ t$('ocmmsApp.doorAccessEvent.jobNo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="jobNo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('alarm')">
              <span>{{ t$('ocmmsApp.doorAccessEvent.alarm') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="alarm"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('receiveTime')">
              <span>{{ t$('ocmmsApp.doorAccessEvent.receiveTime') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="receiveTime"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('eventAlarm')">
              <span>{{ t$('ocmmsApp.doorAccessEvent.eventAlarm') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="eventAlarm"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('inAndOutType')">
              <span>{{ t$('ocmmsApp.doorAccessEvent.inAndOutType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="inAndOutType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.doorAccessEvent.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.doorAccessEvent.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.doorAccessEvent.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.doorAccessEvent.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="doorAccessEvent in doorAccessEvents" :key="doorAccessEvent.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'DoorAccessEventView', params: { doorAccessEventId: doorAccessEvent.id } }">{{
                doorAccessEvent.id
              }}</router-link>
            </td>
            <td>{{ doorAccessEvent.eventId }}</td>
            <td>{{ doorAccessEvent.eventName }}</td>
            <td>{{ formatDateShort(doorAccessEvent.eventTime) || '' }}</td>
            <td>{{ doorAccessEvent.personId }}</td>
            <td>{{ doorAccessEvent.cardNo }}</td>
            <td>{{ doorAccessEvent.personName }}</td>
            <td>{{ doorAccessEvent.orgIndexCode }}</td>
            <td>{{ doorAccessEvent.orgName }}</td>
            <td>{{ doorAccessEvent.doorName }}</td>
            <td>{{ doorAccessEvent.doorIndexCode }}</td>
            <td>{{ doorAccessEvent.doorRegionIndexCode }}</td>
            <td>{{ doorAccessEvent.eventType }}</td>
            <td>{{ doorAccessEvent.readerDevIndexCode }}</td>
            <td>{{ doorAccessEvent.readerDevName }}</td>
            <td>{{ doorAccessEvent.devIndexCode }}</td>
            <td>{{ doorAccessEvent.jobNo }}</td>
            <td>{{ doorAccessEvent.alarm }}</td>
            <td>{{ formatDateShort(doorAccessEvent.receiveTime) || '' }}</td>
            <td>{{ doorAccessEvent.eventAlarm }}</td>
            <td>{{ doorAccessEvent.inAndOutType }}</td>
            <td>{{ doorAccessEvent.createdBy }}</td>
            <td>{{ formatDateShort(doorAccessEvent.createdDate) || '' }}</td>
            <td>{{ doorAccessEvent.lastModifiedBy }}</td>
            <td>{{ formatDateShort(doorAccessEvent.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'DoorAccessEventView', params: { doorAccessEventId: doorAccessEvent.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'DoorAccessEventEdit', params: { doorAccessEventId: doorAccessEvent.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(doorAccessEvent)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.doorAccessEvent.delete.question" data-cy="doorAccessEventDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-doorAccessEvent-heading">{{ t$('ocmmsApp.doorAccessEvent.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-doorAccessEvent"
            data-cy="entityConfirmDeleteButton"
            @click="removeDoorAccessEvent"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="doorAccessEvents?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./door-access-event.component.ts"></script>
