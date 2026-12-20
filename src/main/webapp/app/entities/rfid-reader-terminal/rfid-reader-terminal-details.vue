<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="rfidReaderTerminal">
        <h2 class="jh-entity-heading" data-cy="rfidReaderTerminalDetailsHeading">
          <span>{{ t$('ocmmsApp.rfidReaderTerminal.detail.title') }}</span> {{ rfidReaderTerminal.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.rfidReaderTerminal.terminalCode') }}</span>
          </dt>
          <dd>
            <span>{{ rfidReaderTerminal.terminalCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReaderTerminal.name') }}</span>
          </dt>
          <dd>
            <span>{{ rfidReaderTerminal.name }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReaderTerminal.manufacturer') }}</span>
          </dt>
          <dd>
            <span>{{ rfidReaderTerminal.manufacturer }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReaderTerminal.model') }}</span>
          </dt>
          <dd>
            <span>{{ rfidReaderTerminal.model }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReaderTerminal.serialNumber') }}</span>
          </dt>
          <dd>
            <span>{{ rfidReaderTerminal.serialNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReaderTerminal.terminalType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.RfidTerminalType.' + rfidReaderTerminal.terminalType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReaderTerminal.protocol') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.RfidProtocol.' + rfidReaderTerminal.protocol) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReaderTerminal.endpointUrl') }}</span>
          </dt>
          <dd>
            <span>{{ rfidReaderTerminal.endpointUrl }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReaderTerminal.credentialReference') }}</span>
          </dt>
          <dd>
            <span>{{ rfidReaderTerminal.credentialReference }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReaderTerminal.decoderKey') }}</span>
          </dt>
          <dd>
            <span>{{ rfidReaderTerminal.decoderKey }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReaderTerminal.configuration') }}</span>
          </dt>
          <dd>
            <span>{{ rfidReaderTerminal.configuration }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReaderTerminal.antennaCount') }}</span>
          </dt>
          <dd>
            <span>{{ rfidReaderTerminal.antennaCount }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReaderTerminal.firmwareVersion') }}</span>
          </dt>
          <dd>
            <span>{{ rfidReaderTerminal.firmwareVersion }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReaderTerminal.enabled') }}</span>
          </dt>
          <dd>
            <span>{{ rfidReaderTerminal.enabled }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReaderTerminal.lastHeartbeatAt') }}</span>
          </dt>
          <dd>
            <span v-if="rfidReaderTerminal.lastHeartbeatAt">{{ formatDateLong(rfidReaderTerminal.lastHeartbeatAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReaderTerminal.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ rfidReaderTerminal.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReaderTerminal.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="rfidReaderTerminal.createdDate">{{ formatDateLong(rfidReaderTerminal.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReaderTerminal.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ rfidReaderTerminal.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReaderTerminal.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="rfidReaderTerminal.lastModifiedDate">{{ formatDateLong(rfidReaderTerminal.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReaderTerminal.warehouse') }}</span>
          </dt>
          <dd>
            <div v-if="rfidReaderTerminal.warehouse">
              <router-link :to="{ name: 'WarehouseView', params: { warehouseId: rfidReaderTerminal.warehouse.id } }">{{
                rfidReaderTerminal.warehouse.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rfidReaderTerminal.functionalLocation') }}</span>
          </dt>
          <dd>
            <div v-if="rfidReaderTerminal.functionalLocation">
              <router-link
                :to="{ name: 'FunctionalLocationView', params: { functionalLocationId: rfidReaderTerminal.functionalLocation.id } }"
                >{{ rfidReaderTerminal.functionalLocation.tag }}</router-link
              >
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="rfidReaderTerminal.id"
          :to="{ name: 'RfidReaderTerminalEdit', params: { rfidReaderTerminalId: rfidReaderTerminal.id } }"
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

<script lang="ts" src="./rfid-reader-terminal-details.component.ts"></script>
