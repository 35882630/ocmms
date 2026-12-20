<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.rfidReaderTerminal.home.createOrEditLabel" data-cy="RfidReaderTerminalCreateUpdateHeading">
          {{ t$('ocmmsApp.rfidReaderTerminal.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="rfidReaderTerminal.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="rfidReaderTerminal.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-reader-terminal-terminalCode">{{
              t$('ocmmsApp.rfidReaderTerminal.terminalCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="terminalCode"
              id="rfid-reader-terminal-terminalCode"
              data-cy="terminalCode"
              :class="{ valid: !v$.terminalCode.$invalid, invalid: v$.terminalCode.$invalid }"
              v-model="v$.terminalCode.$model"
              required
            />
            <div v-if="v$.terminalCode.$anyDirty && v$.terminalCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.terminalCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-reader-terminal-name">{{ t$('ocmmsApp.rfidReaderTerminal.name') }}</label>
            <input
              type="text"
              class="form-control"
              name="name"
              id="rfid-reader-terminal-name"
              data-cy="name"
              :class="{ valid: !v$.name.$invalid, invalid: v$.name.$invalid }"
              v-model="v$.name.$model"
              required
            />
            <div v-if="v$.name.$anyDirty && v$.name.$invalid">
              <small class="form-text text-danger" v-for="error of v$.name.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-reader-terminal-manufacturer">{{
              t$('ocmmsApp.rfidReaderTerminal.manufacturer')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="manufacturer"
              id="rfid-reader-terminal-manufacturer"
              data-cy="manufacturer"
              :class="{ valid: !v$.manufacturer.$invalid, invalid: v$.manufacturer.$invalid }"
              v-model="v$.manufacturer.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-reader-terminal-model">{{ t$('ocmmsApp.rfidReaderTerminal.model') }}</label>
            <input
              type="text"
              class="form-control"
              name="model"
              id="rfid-reader-terminal-model"
              data-cy="model"
              :class="{ valid: !v$.model.$invalid, invalid: v$.model.$invalid }"
              v-model="v$.model.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-reader-terminal-serialNumber">{{
              t$('ocmmsApp.rfidReaderTerminal.serialNumber')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="serialNumber"
              id="rfid-reader-terminal-serialNumber"
              data-cy="serialNumber"
              :class="{ valid: !v$.serialNumber.$invalid, invalid: v$.serialNumber.$invalid }"
              v-model="v$.serialNumber.$model"
            />
            <div v-if="v$.serialNumber.$anyDirty && v$.serialNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.serialNumber.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-reader-terminal-terminalType">{{
              t$('ocmmsApp.rfidReaderTerminal.terminalType')
            }}</label>
            <select
              class="form-select"
              name="terminalType"
              :class="{ valid: !v$.terminalType.$invalid, invalid: v$.terminalType.$invalid }"
              v-model="v$.terminalType.$model"
              id="rfid-reader-terminal-terminalType"
              data-cy="terminalType"
              required
            >
              <option
                v-for="rfidTerminalType in rfidTerminalTypeValues"
                :key="rfidTerminalType"
                :value="rfidTerminalType"
                :label="t$('ocmmsApp.RfidTerminalType.' + rfidTerminalType)"
              >
                {{ rfidTerminalType }}
              </option>
            </select>
            <div v-if="v$.terminalType.$anyDirty && v$.terminalType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.terminalType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-reader-terminal-protocol">{{ t$('ocmmsApp.rfidReaderTerminal.protocol') }}</label>
            <select
              class="form-select"
              name="protocol"
              :class="{ valid: !v$.protocol.$invalid, invalid: v$.protocol.$invalid }"
              v-model="v$.protocol.$model"
              id="rfid-reader-terminal-protocol"
              data-cy="protocol"
              required
            >
              <option
                v-for="rfidProtocol in rfidProtocolValues"
                :key="rfidProtocol"
                :value="rfidProtocol"
                :label="t$('ocmmsApp.RfidProtocol.' + rfidProtocol)"
              >
                {{ rfidProtocol }}
              </option>
            </select>
            <div v-if="v$.protocol.$anyDirty && v$.protocol.$invalid">
              <small class="form-text text-danger" v-for="error of v$.protocol.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-reader-terminal-endpointUrl">{{
              t$('ocmmsApp.rfidReaderTerminal.endpointUrl')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="endpointUrl"
              id="rfid-reader-terminal-endpointUrl"
              data-cy="endpointUrl"
              :class="{ valid: !v$.endpointUrl.$invalid, invalid: v$.endpointUrl.$invalid }"
              v-model="v$.endpointUrl.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-reader-terminal-credentialReference">{{
              t$('ocmmsApp.rfidReaderTerminal.credentialReference')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="credentialReference"
              id="rfid-reader-terminal-credentialReference"
              data-cy="credentialReference"
              :class="{ valid: !v$.credentialReference.$invalid, invalid: v$.credentialReference.$invalid }"
              v-model="v$.credentialReference.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-reader-terminal-decoderKey">{{
              t$('ocmmsApp.rfidReaderTerminal.decoderKey')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="decoderKey"
              id="rfid-reader-terminal-decoderKey"
              data-cy="decoderKey"
              :class="{ valid: !v$.decoderKey.$invalid, invalid: v$.decoderKey.$invalid }"
              v-model="v$.decoderKey.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-reader-terminal-configuration">{{
              t$('ocmmsApp.rfidReaderTerminal.configuration')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="configuration"
              id="rfid-reader-terminal-configuration"
              data-cy="configuration"
              :class="{ valid: !v$.configuration.$invalid, invalid: v$.configuration.$invalid }"
              v-model="v$.configuration.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-reader-terminal-antennaCount">{{
              t$('ocmmsApp.rfidReaderTerminal.antennaCount')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="antennaCount"
              id="rfid-reader-terminal-antennaCount"
              data-cy="antennaCount"
              :class="{ valid: !v$.antennaCount.$invalid, invalid: v$.antennaCount.$invalid }"
              v-model.number="v$.antennaCount.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-reader-terminal-firmwareVersion">{{
              t$('ocmmsApp.rfidReaderTerminal.firmwareVersion')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="firmwareVersion"
              id="rfid-reader-terminal-firmwareVersion"
              data-cy="firmwareVersion"
              :class="{ valid: !v$.firmwareVersion.$invalid, invalid: v$.firmwareVersion.$invalid }"
              v-model="v$.firmwareVersion.$model"
            />
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="enabled"
              id="rfid-reader-terminal-enabled"
              data-cy="enabled"
              :class="{ valid: !v$.enabled.$invalid, invalid: v$.enabled.$invalid }"
              v-model="v$.enabled.$model"
              required
            />
            <label class="form-check-label" for="rfid-reader-terminal-enabled">{{ t$('ocmmsApp.rfidReaderTerminal.enabled') }}</label>
            <div v-if="v$.enabled.$anyDirty && v$.enabled.$invalid">
              <small class="form-text text-danger" v-for="error of v$.enabled.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-reader-terminal-lastHeartbeatAt">{{
              t$('ocmmsApp.rfidReaderTerminal.lastHeartbeatAt')
            }}</label>
            <div class="d-flex">
              <input
                id="rfid-reader-terminal-lastHeartbeatAt"
                data-cy="lastHeartbeatAt"
                type="datetime-local"
                class="form-control"
                name="lastHeartbeatAt"
                :class="{ valid: !v$.lastHeartbeatAt.$invalid, invalid: v$.lastHeartbeatAt.$invalid }"
                :value="convertDateTimeFromServer(v$.lastHeartbeatAt.$model)"
                @change="updateZonedDateTimeField('lastHeartbeatAt', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-reader-terminal-createdBy">{{ t$('ocmmsApp.rfidReaderTerminal.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="rfid-reader-terminal-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-reader-terminal-createdDate">{{
              t$('ocmmsApp.rfidReaderTerminal.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="rfid-reader-terminal-createdDate"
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
            <label class="form-control-label" for="rfid-reader-terminal-lastModifiedBy">{{
              t$('ocmmsApp.rfidReaderTerminal.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="rfid-reader-terminal-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="rfid-reader-terminal-lastModifiedDate">{{
              t$('ocmmsApp.rfidReaderTerminal.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="rfid-reader-terminal-lastModifiedDate"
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
            <label class="form-control-label" for="rfid-reader-terminal">{{ t$('ocmmsApp.rfidReaderTerminal.warehouse') }}</label>
            <select
              class="form-select"
              id="rfid-reader-terminal-warehouse"
              data-cy="warehouse"
              name="warehouse"
              v-model="rfidReaderTerminal.warehouse"
            >
              <option :value="null"></option>
              <option
                :value="
                  rfidReaderTerminal.warehouse && warehouseOption.id === rfidReaderTerminal.warehouse.id
                    ? rfidReaderTerminal.warehouse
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
            <label class="form-control-label" for="rfid-reader-terminal">{{ t$('ocmmsApp.rfidReaderTerminal.functionalLocation') }}</label>
            <select
              class="form-select"
              id="rfid-reader-terminal-functionalLocation"
              data-cy="functionalLocation"
              name="functionalLocation"
              v-model="rfidReaderTerminal.functionalLocation"
            >
              <option :value="null"></option>
              <option
                :value="
                  rfidReaderTerminal.functionalLocation && functionalLocationOption.id === rfidReaderTerminal.functionalLocation.id
                    ? rfidReaderTerminal.functionalLocation
                    : functionalLocationOption
                "
                v-for="functionalLocationOption in functionalLocations"
                :key="functionalLocationOption.id"
              >
                {{ functionalLocationOption.tag }}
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
<script lang="ts" src="./rfid-reader-terminal-update.component.ts"></script>
