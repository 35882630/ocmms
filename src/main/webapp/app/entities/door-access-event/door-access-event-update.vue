<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.doorAccessEvent.home.createOrEditLabel" data-cy="DoorAccessEventCreateUpdateHeading">
          {{ t$('ocmmsApp.doorAccessEvent.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="doorAccessEvent.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="doorAccessEvent.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="door-access-event-eventId">{{ t$('ocmmsApp.doorAccessEvent.eventId') }}</label>
            <input
              type="text"
              class="form-control"
              name="eventId"
              id="door-access-event-eventId"
              data-cy="eventId"
              :class="{ valid: !v$.eventId.$invalid, invalid: v$.eventId.$invalid }"
              v-model="v$.eventId.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="door-access-event-eventName">{{ t$('ocmmsApp.doorAccessEvent.eventName') }}</label>
            <input
              type="text"
              class="form-control"
              name="eventName"
              id="door-access-event-eventName"
              data-cy="eventName"
              :class="{ valid: !v$.eventName.$invalid, invalid: v$.eventName.$invalid }"
              v-model="v$.eventName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="door-access-event-eventTime">{{ t$('ocmmsApp.doorAccessEvent.eventTime') }}</label>
            <div class="d-flex">
              <input
                id="door-access-event-eventTime"
                data-cy="eventTime"
                type="datetime-local"
                class="form-control"
                name="eventTime"
                :class="{ valid: !v$.eventTime.$invalid, invalid: v$.eventTime.$invalid }"
                :value="convertDateTimeFromServer(v$.eventTime.$model)"
                @change="updateZonedDateTimeField('eventTime', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="door-access-event-personId">{{ t$('ocmmsApp.doorAccessEvent.personId') }}</label>
            <input
              type="text"
              class="form-control"
              name="personId"
              id="door-access-event-personId"
              data-cy="personId"
              :class="{ valid: !v$.personId.$invalid, invalid: v$.personId.$invalid }"
              v-model="v$.personId.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="door-access-event-cardNo">{{ t$('ocmmsApp.doorAccessEvent.cardNo') }}</label>
            <input
              type="text"
              class="form-control"
              name="cardNo"
              id="door-access-event-cardNo"
              data-cy="cardNo"
              :class="{ valid: !v$.cardNo.$invalid, invalid: v$.cardNo.$invalid }"
              v-model="v$.cardNo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="door-access-event-personName">{{ t$('ocmmsApp.doorAccessEvent.personName') }}</label>
            <input
              type="text"
              class="form-control"
              name="personName"
              id="door-access-event-personName"
              data-cy="personName"
              :class="{ valid: !v$.personName.$invalid, invalid: v$.personName.$invalid }"
              v-model="v$.personName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="door-access-event-orgIndexCode">{{ t$('ocmmsApp.doorAccessEvent.orgIndexCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="orgIndexCode"
              id="door-access-event-orgIndexCode"
              data-cy="orgIndexCode"
              :class="{ valid: !v$.orgIndexCode.$invalid, invalid: v$.orgIndexCode.$invalid }"
              v-model="v$.orgIndexCode.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="door-access-event-orgName">{{ t$('ocmmsApp.doorAccessEvent.orgName') }}</label>
            <input
              type="text"
              class="form-control"
              name="orgName"
              id="door-access-event-orgName"
              data-cy="orgName"
              :class="{ valid: !v$.orgName.$invalid, invalid: v$.orgName.$invalid }"
              v-model="v$.orgName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="door-access-event-doorName">{{ t$('ocmmsApp.doorAccessEvent.doorName') }}</label>
            <input
              type="text"
              class="form-control"
              name="doorName"
              id="door-access-event-doorName"
              data-cy="doorName"
              :class="{ valid: !v$.doorName.$invalid, invalid: v$.doorName.$invalid }"
              v-model="v$.doorName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="door-access-event-doorIndexCode">{{
              t$('ocmmsApp.doorAccessEvent.doorIndexCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="doorIndexCode"
              id="door-access-event-doorIndexCode"
              data-cy="doorIndexCode"
              :class="{ valid: !v$.doorIndexCode.$invalid, invalid: v$.doorIndexCode.$invalid }"
              v-model="v$.doorIndexCode.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="door-access-event-doorRegionIndexCode">{{
              t$('ocmmsApp.doorAccessEvent.doorRegionIndexCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="doorRegionIndexCode"
              id="door-access-event-doorRegionIndexCode"
              data-cy="doorRegionIndexCode"
              :class="{ valid: !v$.doorRegionIndexCode.$invalid, invalid: v$.doorRegionIndexCode.$invalid }"
              v-model="v$.doorRegionIndexCode.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="door-access-event-eventType">{{ t$('ocmmsApp.doorAccessEvent.eventType') }}</label>
            <input
              type="text"
              class="form-control"
              name="eventType"
              id="door-access-event-eventType"
              data-cy="eventType"
              :class="{ valid: !v$.eventType.$invalid, invalid: v$.eventType.$invalid }"
              v-model="v$.eventType.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="door-access-event-readerDevIndexCode">{{
              t$('ocmmsApp.doorAccessEvent.readerDevIndexCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="readerDevIndexCode"
              id="door-access-event-readerDevIndexCode"
              data-cy="readerDevIndexCode"
              :class="{ valid: !v$.readerDevIndexCode.$invalid, invalid: v$.readerDevIndexCode.$invalid }"
              v-model="v$.readerDevIndexCode.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="door-access-event-readerDevName">{{
              t$('ocmmsApp.doorAccessEvent.readerDevName')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="readerDevName"
              id="door-access-event-readerDevName"
              data-cy="readerDevName"
              :class="{ valid: !v$.readerDevName.$invalid, invalid: v$.readerDevName.$invalid }"
              v-model="v$.readerDevName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="door-access-event-devIndexCode">{{ t$('ocmmsApp.doorAccessEvent.devIndexCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="devIndexCode"
              id="door-access-event-devIndexCode"
              data-cy="devIndexCode"
              :class="{ valid: !v$.devIndexCode.$invalid, invalid: v$.devIndexCode.$invalid }"
              v-model="v$.devIndexCode.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="door-access-event-jobNo">{{ t$('ocmmsApp.doorAccessEvent.jobNo') }}</label>
            <input
              type="text"
              class="form-control"
              name="jobNo"
              id="door-access-event-jobNo"
              data-cy="jobNo"
              :class="{ valid: !v$.jobNo.$invalid, invalid: v$.jobNo.$invalid }"
              v-model="v$.jobNo.$model"
            />
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="alarm"
              id="door-access-event-alarm"
              data-cy="alarm"
              :class="{ valid: !v$.alarm.$invalid, invalid: v$.alarm.$invalid }"
              v-model="v$.alarm.$model"
            />
            <label class="form-check-label" for="door-access-event-alarm">{{ t$('ocmmsApp.doorAccessEvent.alarm') }}</label>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="door-access-event-receiveTime">{{ t$('ocmmsApp.doorAccessEvent.receiveTime') }}</label>
            <div class="d-flex">
              <input
                id="door-access-event-receiveTime"
                data-cy="receiveTime"
                type="datetime-local"
                class="form-control"
                name="receiveTime"
                :class="{ valid: !v$.receiveTime.$invalid, invalid: v$.receiveTime.$invalid }"
                :value="convertDateTimeFromServer(v$.receiveTime.$model)"
                @change="updateZonedDateTimeField('receiveTime', $event)"
              />
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="eventAlarm"
              id="door-access-event-eventAlarm"
              data-cy="eventAlarm"
              :class="{ valid: !v$.eventAlarm.$invalid, invalid: v$.eventAlarm.$invalid }"
              v-model="v$.eventAlarm.$model"
            />
            <label class="form-check-label" for="door-access-event-eventAlarm">{{ t$('ocmmsApp.doorAccessEvent.eventAlarm') }}</label>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="door-access-event-inAndOutType">{{ t$('ocmmsApp.doorAccessEvent.inAndOutType') }}</label>
            <input
              type="text"
              class="form-control"
              name="inAndOutType"
              id="door-access-event-inAndOutType"
              data-cy="inAndOutType"
              :class="{ valid: !v$.inAndOutType.$invalid, invalid: v$.inAndOutType.$invalid }"
              v-model="v$.inAndOutType.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="door-access-event-createdBy">{{ t$('ocmmsApp.doorAccessEvent.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="door-access-event-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="door-access-event-createdDate">{{ t$('ocmmsApp.doorAccessEvent.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="door-access-event-createdDate"
                data-cy="createdDate"
                type="datetime-local"
                class="form-control"
                name="createdDate"
                :class="{ valid: !v$.createdDate.$invalid, invalid: v$.createdDate.$invalid }"
                :value="convertDateTimeFromServer(v$.createdDate.$model)"
                @change="updateInstantField('createdDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="door-access-event-lastModifiedBy">{{
              t$('ocmmsApp.doorAccessEvent.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="door-access-event-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="door-access-event-lastModifiedDate">{{
              t$('ocmmsApp.doorAccessEvent.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="door-access-event-lastModifiedDate"
                data-cy="lastModifiedDate"
                type="datetime-local"
                class="form-control"
                name="lastModifiedDate"
                :class="{ valid: !v$.lastModifiedDate.$invalid, invalid: v$.lastModifiedDate.$invalid }"
                :value="convertDateTimeFromServer(v$.lastModifiedDate.$model)"
                @change="updateInstantField('lastModifiedDate', $event)"
              />
            </div>
          </div>
        </div>
        <div>
          <button type="button" id="cancel-save" data-cy="entityCreateCancelButton" class="btn btn-secondary" @click="previousState()">
            <font-awesome-icon icon="ban"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.cancel') }}</span>
          </button>
          <button
            type="submit"
            id="save-entity"
            data-cy="entityCreateSaveButton"
            :disabled="v$.$invalid || isSaving"
            class="btn btn-primary"
          >
            <font-awesome-icon icon="save"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.save') }}</span>
          </button>
        </div>
      </form>
    </div>
  </div>
</template>
<script lang="ts" src="./door-access-event-update.component.ts"></script>
