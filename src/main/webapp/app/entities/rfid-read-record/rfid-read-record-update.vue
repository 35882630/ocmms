<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.rfidReadRecord.home.createOrEditLabel" data-cy="RfidReadRecordCreateUpdateHeading">
          {{ t$('ocmmsApp.rfidReadRecord.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="rfidReadRecord.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="rfidReadRecord.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-read-record-sourceEventId">{{ t$('ocmmsApp.rfidReadRecord.sourceEventId') }}</label>
            <input
              type="text"
              class="form-control"
              name="sourceEventId"
              id="rfid-read-record-sourceEventId"
              data-cy="sourceEventId"
              :class="{ valid: !v$.sourceEventId.$invalid, invalid: v$.sourceEventId.$invalid }"
              v-model="v$.sourceEventId.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-read-record-tagUid">{{ t$('ocmmsApp.rfidReadRecord.tagUid') }}</label>
            <input
              type="text"
              class="form-control"
              name="tagUid"
              id="rfid-read-record-tagUid"
              data-cy="tagUid"
              :class="{ valid: !v$.tagUid.$invalid, invalid: v$.tagUid.$invalid }"
              v-model="v$.tagUid.$model"
              required
            />
            <div v-if="v$.tagUid.$anyDirty && v$.tagUid.$invalid">
              <small class="form-text text-danger" v-for="error of v$.tagUid.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-read-record-eventType">{{ t$('ocmmsApp.rfidReadRecord.eventType') }}</label>
            <select
              class="form-select"
              name="eventType"
              :class="{ valid: !v$.eventType.$invalid, invalid: v$.eventType.$invalid }"
              v-model="v$.eventType.$model"
              id="rfid-read-record-eventType"
              data-cy="eventType"
              required
            >
              <option
                v-for="rfidEventType in rfidEventTypeValues"
                :key="rfidEventType"
                :value="rfidEventType"
                :label="t$('ocmmsApp.RfidEventType.' + rfidEventType)"
              >
                {{ rfidEventType }}
              </option>
            </select>
            <div v-if="v$.eventType.$anyDirty && v$.eventType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.eventType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-read-record-readAt">{{ t$('ocmmsApp.rfidReadRecord.readAt') }}</label>
            <div class="d-flex">
              <input
                id="rfid-read-record-readAt"
                data-cy="readAt"
                type="datetime-local"
                class="form-control"
                name="readAt"
                :class="{ valid: !v$.readAt.$invalid, invalid: v$.readAt.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.readAt.$model)"
                @change="updateZonedDateTimeField('readAt', $event)"
              />
            </div>
            <div v-if="v$.readAt.$anyDirty && v$.readAt.$invalid">
              <small class="form-text text-danger" v-for="error of v$.readAt.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-read-record-receivedAt">{{ t$('ocmmsApp.rfidReadRecord.receivedAt') }}</label>
            <div class="d-flex">
              <input
                id="rfid-read-record-receivedAt"
                data-cy="receivedAt"
                type="datetime-local"
                class="form-control"
                name="receivedAt"
                :class="{ valid: !v$.receivedAt.$invalid, invalid: v$.receivedAt.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.receivedAt.$model)"
                @change="updateZonedDateTimeField('receivedAt', $event)"
              />
            </div>
            <div v-if="v$.receivedAt.$anyDirty && v$.receivedAt.$invalid">
              <small class="form-text text-danger" v-for="error of v$.receivedAt.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-read-record-antennaNumber">{{ t$('ocmmsApp.rfidReadRecord.antennaNumber') }}</label>
            <input
              type="number"
              class="form-control"
              name="antennaNumber"
              id="rfid-read-record-antennaNumber"
              data-cy="antennaNumber"
              :class="{ valid: !v$.antennaNumber.$invalid, invalid: v$.antennaNumber.$invalid }"
              v-model.number="v$.antennaNumber.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-read-record-signalStrength">{{
              t$('ocmmsApp.rfidReadRecord.signalStrength')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="signalStrength"
              id="rfid-read-record-signalStrength"
              data-cy="signalStrength"
              :class="{ valid: !v$.signalStrength.$invalid, invalid: v$.signalStrength.$invalid }"
              v-model.number="v$.signalStrength.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-read-record-frequencyMhz">{{ t$('ocmmsApp.rfidReadRecord.frequencyMhz') }}</label>
            <input
              type="number"
              class="form-control"
              name="frequencyMhz"
              id="rfid-read-record-frequencyMhz"
              data-cy="frequencyMhz"
              :class="{ valid: !v$.frequencyMhz.$invalid, invalid: v$.frequencyMhz.$invalid }"
              v-model.number="v$.frequencyMhz.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-read-record-rawPayload">{{ t$('ocmmsApp.rfidReadRecord.rawPayload') }}</label>
            <textarea
              class="form-control"
              name="rawPayload"
              id="rfid-read-record-rawPayload"
              data-cy="rawPayload"
              :class="{ valid: !v$.rawPayload.$invalid, invalid: v$.rawPayload.$invalid }"
              v-model="v$.rawPayload.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-read-record-processingStatus">{{
              t$('ocmmsApp.rfidReadRecord.processingStatus')
            }}</label>
            <select
              class="form-select"
              name="processingStatus"
              :class="{ valid: !v$.processingStatus.$invalid, invalid: v$.processingStatus.$invalid }"
              v-model="v$.processingStatus.$model"
              id="rfid-read-record-processingStatus"
              data-cy="processingStatus"
              required
            >
              <option
                v-for="rfidProcessingStatus in rfidProcessingStatusValues"
                :key="rfidProcessingStatus"
                :value="rfidProcessingStatus"
                :label="t$('ocmmsApp.RfidProcessingStatus.' + rfidProcessingStatus)"
              >
                {{ rfidProcessingStatus }}
              </option>
            </select>
            <div v-if="v$.processingStatus.$anyDirty && v$.processingStatus.$invalid">
              <small class="form-text text-danger" v-for="error of v$.processingStatus.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-read-record-processingMessage">{{
              t$('ocmmsApp.rfidReadRecord.processingMessage')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="processingMessage"
              id="rfid-read-record-processingMessage"
              data-cy="processingMessage"
              :class="{ valid: !v$.processingMessage.$invalid, invalid: v$.processingMessage.$invalid }"
              v-model="v$.processingMessage.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-read-record-trackingStatusSnapshot">{{
              t$('ocmmsApp.rfidReadRecord.trackingStatusSnapshot')
            }}</label>
            <select
              class="form-select"
              name="trackingStatusSnapshot"
              :class="{ valid: !v$.trackingStatusSnapshot.$invalid, invalid: v$.trackingStatusSnapshot.$invalid }"
              v-model="v$.trackingStatusSnapshot.$model"
              id="rfid-read-record-trackingStatusSnapshot"
              data-cy="trackingStatusSnapshot"
            >
              <option
                v-for="rfidTrackingStatus in rfidTrackingStatusValues"
                :key="rfidTrackingStatus"
                :value="rfidTrackingStatus"
                :label="t$('ocmmsApp.RfidTrackingStatus.' + rfidTrackingStatus)"
              >
                {{ rfidTrackingStatus }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-read-record-locationNameAtRead">{{
              t$('ocmmsApp.rfidReadRecord.locationNameAtRead')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="locationNameAtRead"
              id="rfid-read-record-locationNameAtRead"
              data-cy="locationNameAtRead"
              :class="{ valid: !v$.locationNameAtRead.$invalid, invalid: v$.locationNameAtRead.$invalid }"
              v-model="v$.locationNameAtRead.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-read-record-createdBy">{{ t$('ocmmsApp.rfidReadRecord.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="rfid-read-record-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-read-record-createdDate">{{ t$('ocmmsApp.rfidReadRecord.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="rfid-read-record-createdDate"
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
            <label class="form-control-label" for="rfid-read-record-lastModifiedBy">{{
              t$('ocmmsApp.rfidReadRecord.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="rfid-read-record-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-read-record-lastModifiedDate">{{
              t$('ocmmsApp.rfidReadRecord.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="rfid-read-record-lastModifiedDate"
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
          <div class="mb-3">
            <label class="form-control-label" for="rfid-read-record">{{ t$('ocmmsApp.rfidReadRecord.rfidTag') }}</label>
            <select class="form-select" id="rfid-read-record-rfidTag" data-cy="rfidTag" name="rfidTag" v-model="rfidReadRecord.rfidTag">
              <option :value="null"></option>
              <option
                :value="rfidReadRecord.rfidTag && rfidTagOption.id === rfidReadRecord.rfidTag.id ? rfidReadRecord.rfidTag : rfidTagOption"
                v-for="rfidTagOption in rfidTags"
                :key="rfidTagOption.id"
              >
                {{ rfidTagOption.tagUid }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-read-record">{{ t$('ocmmsApp.rfidReadRecord.functionalLocationAtRead') }}</label>
            <select
              class="form-select"
              id="rfid-read-record-functionalLocationAtRead"
              data-cy="functionalLocationAtRead"
              name="functionalLocationAtRead"
              v-model="rfidReadRecord.functionalLocationAtRead"
            >
              <option :value="null"></option>
              <option
                :value="
                  rfidReadRecord.functionalLocationAtRead && functionalLocationOption.id === rfidReadRecord.functionalLocationAtRead.id
                    ? rfidReadRecord.functionalLocationAtRead
                    : functionalLocationOption
                "
                v-for="functionalLocationOption in functionalLocations"
                :key="functionalLocationOption.id"
              >
                {{ functionalLocationOption.tag }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-read-record">{{ t$('ocmmsApp.rfidReadRecord.warehouseAtRead') }}</label>
            <select
              class="form-select"
              id="rfid-read-record-warehouseAtRead"
              data-cy="warehouseAtRead"
              name="warehouseAtRead"
              v-model="rfidReadRecord.warehouseAtRead"
            >
              <option :value="null"></option>
              <option
                :value="
                  rfidReadRecord.warehouseAtRead && warehouseOption.id === rfidReadRecord.warehouseAtRead.id
                    ? rfidReadRecord.warehouseAtRead
                    : warehouseOption
                "
                v-for="warehouseOption in warehouses"
                :key="warehouseOption.id"
              >
                {{ warehouseOption.code }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-read-record">{{ t$('ocmmsApp.rfidReadRecord.terminal') }}</label>
            <select
              class="form-select"
              id="rfid-read-record-terminal"
              data-cy="terminal"
              name="terminal"
              v-model="rfidReadRecord.terminal"
              required
            >
              <option v-if="!rfidReadRecord.terminal" :value="null" selected></option>
              <option
                :value="
                  rfidReadRecord.terminal && rfidReaderTerminalOption.id === rfidReadRecord.terminal.id
                    ? rfidReadRecord.terminal
                    : rfidReaderTerminalOption
                "
                v-for="rfidReaderTerminalOption in rfidReaderTerminals"
                :key="rfidReaderTerminalOption.id"
              >
                {{ rfidReaderTerminalOption.terminalCode }}
              </option>
            </select>
          </div>
          <div v-if="v$.terminal.$anyDirty && v$.terminal.$invalid">
            <small class="form-text text-danger" v-for="error of v$.terminal.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-read-record">{{ t$('ocmmsApp.rfidReadRecord.equipment') }}</label>
            <select
              class="form-select"
              id="rfid-read-record-equipment"
              data-cy="equipment"
              name="equipment"
              v-model="rfidReadRecord.equipment"
            >
              <option :value="null"></option>
              <option
                :value="
                  rfidReadRecord.equipment && equipmentOption.id === rfidReadRecord.equipment.id
                    ? rfidReadRecord.equipment
                    : equipmentOption
                "
                v-for="equipmentOption in equipments"
                :key="equipmentOption.id"
              >
                {{ equipmentOption.tag }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-read-record">{{ t$('ocmmsApp.rfidReadRecord.member') }}</label>
            <select class="form-select" id="rfid-read-record-member" data-cy="member" name="member" v-model="rfidReadRecord.member">
              <option :value="null"></option>
              <option
                :value="
                  rfidReadRecord.member && organizationMemberOption.id === rfidReadRecord.member.id
                    ? rfidReadRecord.member
                    : organizationMemberOption
                "
                v-for="organizationMemberOption in organizationMembers"
                :key="organizationMemberOption.id"
              >
                {{ organizationMemberOption.fullName }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-read-record">{{ t$('ocmmsApp.rfidReadRecord.accessControlDoor') }}</label>
            <select
              class="form-select"
              id="rfid-read-record-accessControlDoor"
              data-cy="accessControlDoor"
              name="accessControlDoor"
              v-model="rfidReadRecord.accessControlDoor"
            >
              <option :value="null"></option>
              <option
                :value="
                  rfidReadRecord.accessControlDoor && accessControlDoorOption.id === rfidReadRecord.accessControlDoor.id
                    ? rfidReadRecord.accessControlDoor
                    : accessControlDoorOption
                "
                v-for="accessControlDoorOption in accessControlDoors"
                :key="accessControlDoorOption.id"
              >
                {{ accessControlDoorOption.doorName }}
              </option>
            </select>
          </div>
        </div>
        <div>
          <button type="button" id="cancel-save" data-cy="entityCreateCancelButton" class="btn btn-info" @click="previousState()">
            <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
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
<script lang="ts" src="./rfid-read-record-update.component.ts"></script>
