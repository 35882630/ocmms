<template>
  <div>
    <h2 id="page-heading" data-cy="RfidReadRecordHeading">
      <span id="rfid-read-record">{{ t$('ocmmsApp.rfidReadRecord.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.rfidReadRecord.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'RfidReadRecordCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-rfid-read-record"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.rfidReadRecord.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && rfidReadRecords?.length === 0">
      <span>{{ t$('ocmmsApp.rfidReadRecord.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="rfidReadRecords?.length > 0">
      <table class="table table-striped" aria-describedby="rfidReadRecords">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('sourceEventId')">
              <span>{{ t$('ocmmsApp.rfidReadRecord.sourceEventId') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="sourceEventId"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('tagUid')">
              <span>{{ t$('ocmmsApp.rfidReadRecord.tagUid') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="tagUid"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('eventType')">
              <span>{{ t$('ocmmsApp.rfidReadRecord.eventType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="eventType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('readAt')">
              <span>{{ t$('ocmmsApp.rfidReadRecord.readAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="readAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('receivedAt')">
              <span>{{ t$('ocmmsApp.rfidReadRecord.receivedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="receivedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('antennaNumber')">
              <span>{{ t$('ocmmsApp.rfidReadRecord.antennaNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="antennaNumber"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('signalStrength')">
              <span>{{ t$('ocmmsApp.rfidReadRecord.signalStrength') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="signalStrength"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('frequencyMhz')">
              <span>{{ t$('ocmmsApp.rfidReadRecord.frequencyMhz') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="frequencyMhz"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('rawPayload')">
              <span>{{ t$('ocmmsApp.rfidReadRecord.rawPayload') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="rawPayload"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('processingStatus')">
              <span>{{ t$('ocmmsApp.rfidReadRecord.processingStatus') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="processingStatus"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('processingMessage')">
              <span>{{ t$('ocmmsApp.rfidReadRecord.processingMessage') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="processingMessage"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('trackingStatusSnapshot')">
              <span>{{ t$('ocmmsApp.rfidReadRecord.trackingStatusSnapshot') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="trackingStatusSnapshot"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('locationNameAtRead')">
              <span>{{ t$('ocmmsApp.rfidReadRecord.locationNameAtRead') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="locationNameAtRead"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.rfidReadRecord.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.rfidReadRecord.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.rfidReadRecord.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.rfidReadRecord.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('rfidTag.tagUid')">
              <span>{{ t$('ocmmsApp.rfidReadRecord.rfidTag') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="rfidTag.tagUid"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('functionalLocationAtRead.tag')">
              <span>{{ t$('ocmmsApp.rfidReadRecord.functionalLocationAtRead') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="functionalLocationAtRead.tag"
              ></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('warehouseAtRead.code')">
              <span>{{ t$('ocmmsApp.rfidReadRecord.warehouseAtRead') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="warehouseAtRead.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('terminal.terminalCode')">
              <span>{{ t$('ocmmsApp.rfidReadRecord.terminal') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="terminal.terminalCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('equipment.tag')">
              <span>{{ t$('ocmmsApp.rfidReadRecord.equipment') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="equipment.tag"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('member.fullName')">
              <span>{{ t$('ocmmsApp.rfidReadRecord.member') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="member.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('accessControlDoor.doorName')">
              <span>{{ t$('ocmmsApp.rfidReadRecord.accessControlDoor') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="accessControlDoor.doorName"
              ></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="rfidReadRecord in rfidReadRecords" :key="rfidReadRecord.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'RfidReadRecordView', params: { rfidReadRecordId: rfidReadRecord.id } }">{{
                rfidReadRecord.id
              }}</router-link>
            </td>
            <td>{{ rfidReadRecord.sourceEventId }}</td>
            <td>{{ rfidReadRecord.tagUid }}</td>
            <td>{{ t$('ocmmsApp.RfidEventType.' + rfidReadRecord.eventType) }}</td>
            <td>{{ formatDateShort(rfidReadRecord.readAt) || '' }}</td>
            <td>{{ formatDateShort(rfidReadRecord.receivedAt) || '' }}</td>
            <td>{{ rfidReadRecord.antennaNumber }}</td>
            <td>{{ rfidReadRecord.signalStrength }}</td>
            <td>{{ rfidReadRecord.frequencyMhz }}</td>
            <td>{{ rfidReadRecord.rawPayload }}</td>
            <td>{{ t$('ocmmsApp.RfidProcessingStatus.' + rfidReadRecord.processingStatus) }}</td>
            <td>{{ rfidReadRecord.processingMessage }}</td>
            <td>{{ t$('ocmmsApp.RfidTrackingStatus.' + rfidReadRecord.trackingStatusSnapshot) }}</td>
            <td>{{ rfidReadRecord.locationNameAtRead }}</td>
            <td>{{ rfidReadRecord.createdBy }}</td>
            <td>{{ formatDateShort(rfidReadRecord.createdDate) || '' }}</td>
            <td>{{ rfidReadRecord.lastModifiedBy }}</td>
            <td>{{ formatDateShort(rfidReadRecord.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="rfidReadRecord.rfidTag">
                <router-link :to="{ name: 'RfidTagView', params: { rfidTagId: rfidReadRecord.rfidTag.id } }">{{
                  rfidReadRecord.rfidTag.tagUid
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="rfidReadRecord.functionalLocationAtRead">
                <router-link
                  :to="{ name: 'FunctionalLocationView', params: { functionalLocationId: rfidReadRecord.functionalLocationAtRead.id } }"
                  >{{ rfidReadRecord.functionalLocationAtRead.tag }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="rfidReadRecord.warehouseAtRead">
                <router-link :to="{ name: 'WarehouseView', params: { warehouseId: rfidReadRecord.warehouseAtRead.id } }">{{
                  rfidReadRecord.warehouseAtRead.code
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="rfidReadRecord.terminal">
                <router-link :to="{ name: 'RfidReaderTerminalView', params: { rfidReaderTerminalId: rfidReadRecord.terminal.id } }">{{
                  rfidReadRecord.terminal.terminalCode
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="rfidReadRecord.equipment">
                <router-link :to="{ name: 'EquipmentView', params: { equipmentId: rfidReadRecord.equipment.id } }">{{
                  rfidReadRecord.equipment.tag
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="rfidReadRecord.member">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: rfidReadRecord.member.id } }">{{
                  rfidReadRecord.member.fullName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="rfidReadRecord.accessControlDoor">
                <router-link
                  :to="{ name: 'AccessControlDoorView', params: { accessControlDoorId: rfidReadRecord.accessControlDoor.id } }"
                  >{{ rfidReadRecord.accessControlDoor.doorName }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'RfidReadRecordView', params: { rfidReadRecordId: rfidReadRecord.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'RfidReadRecordEdit', params: { rfidReadRecordId: rfidReadRecord.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(rfidReadRecord)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.rfidReadRecord.delete.question" data-cy="rfidReadRecordDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-rfidReadRecord-heading">{{ t$('ocmmsApp.rfidReadRecord.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-rfidReadRecord"
            data-cy="entityConfirmDeleteButton"
            @click="removeRfidReadRecord"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="rfidReadRecords?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./rfid-read-record.component.ts"></script>
