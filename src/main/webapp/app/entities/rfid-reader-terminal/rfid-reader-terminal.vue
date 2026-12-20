<template>
  <div>
    <h2 id="page-heading" data-cy="RfidReaderTerminalHeading">
      <span id="rfid-reader-terminal">{{ t$('ocmmsApp.rfidReaderTerminal.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.rfidReaderTerminal.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'RfidReaderTerminalCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-rfid-reader-terminal"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.rfidReaderTerminal.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && rfidReaderTerminals?.length === 0">
      <span>{{ t$('ocmmsApp.rfidReaderTerminal.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="rfidReaderTerminals?.length > 0">
      <table class="table table-striped" aria-describedby="rfidReaderTerminals">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('terminalCode')">
              <span>{{ t$('ocmmsApp.rfidReaderTerminal.terminalCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="terminalCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('name')">
              <span>{{ t$('ocmmsApp.rfidReaderTerminal.name') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="name"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('manufacturer')">
              <span>{{ t$('ocmmsApp.rfidReaderTerminal.manufacturer') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="manufacturer"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('model')">
              <span>{{ t$('ocmmsApp.rfidReaderTerminal.model') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="model"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('serialNumber')">
              <span>{{ t$('ocmmsApp.rfidReaderTerminal.serialNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="serialNumber"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('terminalType')">
              <span>{{ t$('ocmmsApp.rfidReaderTerminal.terminalType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="terminalType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('protocol')">
              <span>{{ t$('ocmmsApp.rfidReaderTerminal.protocol') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="protocol"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('endpointUrl')">
              <span>{{ t$('ocmmsApp.rfidReaderTerminal.endpointUrl') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="endpointUrl"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('credentialReference')">
              <span>{{ t$('ocmmsApp.rfidReaderTerminal.credentialReference') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="credentialReference"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('decoderKey')">
              <span>{{ t$('ocmmsApp.rfidReaderTerminal.decoderKey') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="decoderKey"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('configuration')">
              <span>{{ t$('ocmmsApp.rfidReaderTerminal.configuration') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="configuration"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('antennaCount')">
              <span>{{ t$('ocmmsApp.rfidReaderTerminal.antennaCount') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="antennaCount"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('firmwareVersion')">
              <span>{{ t$('ocmmsApp.rfidReaderTerminal.firmwareVersion') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="firmwareVersion"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('enabled')">
              <span>{{ t$('ocmmsApp.rfidReaderTerminal.enabled') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="enabled"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastHeartbeatAt')">
              <span>{{ t$('ocmmsApp.rfidReaderTerminal.lastHeartbeatAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastHeartbeatAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.rfidReaderTerminal.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.rfidReaderTerminal.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.rfidReaderTerminal.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.rfidReaderTerminal.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('warehouse.code')">
              <span>{{ t$('ocmmsApp.rfidReaderTerminal.warehouse') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="warehouse.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('functionalLocation.tag')">
              <span>{{ t$('ocmmsApp.rfidReaderTerminal.functionalLocation') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="functionalLocation.tag"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="rfidReaderTerminal in rfidReaderTerminals" :key="rfidReaderTerminal.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'RfidReaderTerminalView', params: { rfidReaderTerminalId: rfidReaderTerminal.id } }">{{
                rfidReaderTerminal.id
              }}</router-link>
            </td>
            <td>{{ rfidReaderTerminal.terminalCode }}</td>
            <td>{{ rfidReaderTerminal.name }}</td>
            <td>{{ rfidReaderTerminal.manufacturer }}</td>
            <td>{{ rfidReaderTerminal.model }}</td>
            <td>{{ rfidReaderTerminal.serialNumber }}</td>
            <td>{{ t$('ocmmsApp.RfidTerminalType.' + rfidReaderTerminal.terminalType) }}</td>
            <td>{{ t$('ocmmsApp.RfidProtocol.' + rfidReaderTerminal.protocol) }}</td>
            <td>{{ rfidReaderTerminal.endpointUrl }}</td>
            <td>{{ rfidReaderTerminal.credentialReference }}</td>
            <td>{{ rfidReaderTerminal.decoderKey }}</td>
            <td>{{ rfidReaderTerminal.configuration }}</td>
            <td>{{ rfidReaderTerminal.antennaCount }}</td>
            <td>{{ rfidReaderTerminal.firmwareVersion }}</td>
            <td>{{ rfidReaderTerminal.enabled }}</td>
            <td>{{ formatDateShort(rfidReaderTerminal.lastHeartbeatAt) || '' }}</td>
            <td>{{ rfidReaderTerminal.createdBy }}</td>
            <td>{{ formatDateShort(rfidReaderTerminal.createdDate) || '' }}</td>
            <td>{{ rfidReaderTerminal.lastModifiedBy }}</td>
            <td>{{ formatDateShort(rfidReaderTerminal.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="rfidReaderTerminal.warehouse">
                <router-link :to="{ name: 'WarehouseView', params: { warehouseId: rfidReaderTerminal.warehouse.id } }">{{
                  rfidReaderTerminal.warehouse.code
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="rfidReaderTerminal.functionalLocation">
                <router-link
                  :to="{ name: 'FunctionalLocationView', params: { functionalLocationId: rfidReaderTerminal.functionalLocation.id } }"
                  >{{ rfidReaderTerminal.functionalLocation.tag }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'RfidReaderTerminalView', params: { rfidReaderTerminalId: rfidReaderTerminal.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'RfidReaderTerminalEdit', params: { rfidReaderTerminalId: rfidReaderTerminal.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(rfidReaderTerminal)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.rfidReaderTerminal.delete.question" data-cy="rfidReaderTerminalDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-rfidReaderTerminal-heading">{{ t$('ocmmsApp.rfidReaderTerminal.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-rfidReaderTerminal"
            data-cy="entityConfirmDeleteButton"
            @click="removeRfidReaderTerminal"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="rfidReaderTerminals?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./rfid-reader-terminal.component.ts"></script>
