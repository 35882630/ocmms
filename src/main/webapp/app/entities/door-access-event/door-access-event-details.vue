<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="doorAccessEvent">
        <h2 class="jh-entity-heading" data-cy="doorAccessEventDetailsHeading">
          <span>{{ t$('ocmmsApp.doorAccessEvent.detail.title') }}</span> {{ doorAccessEvent.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.doorAccessEvent.eventId') }}</span>
          </dt>
          <dd>
            <span>{{ doorAccessEvent.eventId }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.doorAccessEvent.eventName') }}</span>
          </dt>
          <dd>
            <span>{{ doorAccessEvent.eventName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.doorAccessEvent.eventTime') }}</span>
          </dt>
          <dd>
            <span v-if="doorAccessEvent.eventTime">{{ formatDateLong(doorAccessEvent.eventTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.doorAccessEvent.personId') }}</span>
          </dt>
          <dd>
            <span>{{ doorAccessEvent.personId }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.doorAccessEvent.cardNo') }}</span>
          </dt>
          <dd>
            <span>{{ doorAccessEvent.cardNo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.doorAccessEvent.personName') }}</span>
          </dt>
          <dd>
            <span>{{ doorAccessEvent.personName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.doorAccessEvent.orgIndexCode') }}</span>
          </dt>
          <dd>
            <span>{{ doorAccessEvent.orgIndexCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.doorAccessEvent.orgName') }}</span>
          </dt>
          <dd>
            <span>{{ doorAccessEvent.orgName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.doorAccessEvent.doorName') }}</span>
          </dt>
          <dd>
            <span>{{ doorAccessEvent.doorName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.doorAccessEvent.doorIndexCode') }}</span>
          </dt>
          <dd>
            <span>{{ doorAccessEvent.doorIndexCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.doorAccessEvent.doorRegionIndexCode') }}</span>
          </dt>
          <dd>
            <span>{{ doorAccessEvent.doorRegionIndexCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.doorAccessEvent.eventType') }}</span>
          </dt>
          <dd>
            <span>{{ doorAccessEvent.eventType }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.doorAccessEvent.readerDevIndexCode') }}</span>
          </dt>
          <dd>
            <span>{{ doorAccessEvent.readerDevIndexCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.doorAccessEvent.readerDevName') }}</span>
          </dt>
          <dd>
            <span>{{ doorAccessEvent.readerDevName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.doorAccessEvent.devIndexCode') }}</span>
          </dt>
          <dd>
            <span>{{ doorAccessEvent.devIndexCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.doorAccessEvent.jobNo') }}</span>
          </dt>
          <dd>
            <span>{{ doorAccessEvent.jobNo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.doorAccessEvent.alarm') }}</span>
          </dt>
          <dd>
            <span>{{ doorAccessEvent.alarm }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.doorAccessEvent.receiveTime') }}</span>
          </dt>
          <dd>
            <span v-if="doorAccessEvent.receiveTime">{{ formatDateLong(doorAccessEvent.receiveTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.doorAccessEvent.eventAlarm') }}</span>
          </dt>
          <dd>
            <span>{{ doorAccessEvent.eventAlarm }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.doorAccessEvent.inAndOutType') }}</span>
          </dt>
          <dd>
            <span>{{ doorAccessEvent.inAndOutType }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.doorAccessEvent.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ doorAccessEvent.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.doorAccessEvent.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="doorAccessEvent.createdDate">{{ formatDateLong(doorAccessEvent.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.doorAccessEvent.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ doorAccessEvent.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.doorAccessEvent.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="doorAccessEvent.lastModifiedDate">{{ formatDateLong(doorAccessEvent.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="doorAccessEvent.id"
          :to="{ name: 'DoorAccessEventEdit', params: { doorAccessEventId: doorAccessEvent.id } }"
          custom
          v-slot="{ navigate }"
        >
          <button @click="navigate" class="btn btn-primary">
            <font-awesome-icon icon="pencil-alt"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.edit') }}</span>
          </button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./door-access-event-details.component.ts"></script>
