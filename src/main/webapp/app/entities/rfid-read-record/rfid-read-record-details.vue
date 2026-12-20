<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="rfidReadRecord">
        <h2 class="jh-entity-heading" data-cy="rfidReadRecordDetailsHeading">
          <span>{{ t$('ocmmsApp.rfidReadRecord.detail.title') }}</span> {{ rfidReadRecord.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.rfidReadRecord.sourceEventId') }}</span>
          </dt>
          <dd>
            <span>{{ rfidReadRecord.sourceEventId }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReadRecord.tagUid') }}</span>
          </dt>
          <dd>
            <span>{{ rfidReadRecord.tagUid }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReadRecord.eventType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.RfidEventType.' + rfidReadRecord.eventType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReadRecord.readAt') }}</span>
          </dt>
          <dd>
            <span v-if="rfidReadRecord.readAt">{{ formatDateLong(rfidReadRecord.readAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReadRecord.receivedAt') }}</span>
          </dt>
          <dd>
            <span v-if="rfidReadRecord.receivedAt">{{ formatDateLong(rfidReadRecord.receivedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReadRecord.antennaNumber') }}</span>
          </dt>
          <dd>
            <span>{{ rfidReadRecord.antennaNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReadRecord.signalStrength') }}</span>
          </dt>
          <dd>
            <span>{{ rfidReadRecord.signalStrength }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReadRecord.frequencyMhz') }}</span>
          </dt>
          <dd>
            <span>{{ rfidReadRecord.frequencyMhz }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReadRecord.rawPayload') }}</span>
          </dt>
          <dd>
            <span>{{ rfidReadRecord.rawPayload }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReadRecord.processingStatus') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.RfidProcessingStatus.' + rfidReadRecord.processingStatus) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReadRecord.processingMessage') }}</span>
          </dt>
          <dd>
            <span>{{ rfidReadRecord.processingMessage }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReadRecord.trackingStatusSnapshot') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.RfidTrackingStatus.' + rfidReadRecord.trackingStatusSnapshot) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReadRecord.locationNameAtRead') }}</span>
          </dt>
          <dd>
            <span>{{ rfidReadRecord.locationNameAtRead }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReadRecord.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ rfidReadRecord.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReadRecord.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="rfidReadRecord.createdDate">{{ formatDateLong(rfidReadRecord.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReadRecord.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ rfidReadRecord.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReadRecord.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="rfidReadRecord.lastModifiedDate">{{ formatDateLong(rfidReadRecord.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReadRecord.rfidTag') }}</span>
          </dt>
          <dd>
            <div v-if="rfidReadRecord.rfidTag">
              <router-link :to="{ name: 'RfidTagView', params: { rfidTagId: rfidReadRecord.rfidTag.id } }">{{
                rfidReadRecord.rfidTag.tagUid
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReadRecord.functionalLocationAtRead') }}</span>
          </dt>
          <dd>
            <div v-if="rfidReadRecord.functionalLocationAtRead">
              <router-link
                :to="{ name: 'FunctionalLocationView', params: { functionalLocationId: rfidReadRecord.functionalLocationAtRead.id } }"
                >{{ rfidReadRecord.functionalLocationAtRead.tag }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReadRecord.warehouseAtRead') }}</span>
          </dt>
          <dd>
            <div v-if="rfidReadRecord.warehouseAtRead">
              <router-link :to="{ name: 'WarehouseView', params: { warehouseId: rfidReadRecord.warehouseAtRead.id } }">{{
                rfidReadRecord.warehouseAtRead.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReadRecord.terminal') }}</span>
          </dt>
          <dd>
            <div v-if="rfidReadRecord.terminal">
              <router-link :to="{ name: 'RfidReaderTerminalView', params: { rfidReaderTerminalId: rfidReadRecord.terminal.id } }">{{
                rfidReadRecord.terminal.terminalCode
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReadRecord.equipment') }}</span>
          </dt>
          <dd>
            <div v-if="rfidReadRecord.equipment">
              <router-link :to="{ name: 'EquipmentView', params: { equipmentId: rfidReadRecord.equipment.id } }">{{
                rfidReadRecord.equipment.tag
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReadRecord.member') }}</span>
          </dt>
          <dd>
            <div v-if="rfidReadRecord.member">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: rfidReadRecord.member.id } }">{{
                rfidReadRecord.member.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReadRecord.accessControlDoor') }}</span>
          </dt>
          <dd>
            <div v-if="rfidReadRecord.accessControlDoor">
              <router-link :to="{ name: 'AccessControlDoorView', params: { accessControlDoorId: rfidReadRecord.accessControlDoor.id } }">{{
                rfidReadRecord.accessControlDoor.doorName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="rfidReadRecord.id"
          :to="{ name: 'RfidReadRecordEdit', params: { rfidReadRecordId: rfidReadRecord.id } }"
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

<script lang="ts" src="./rfid-read-record-details.component.ts"></script>
