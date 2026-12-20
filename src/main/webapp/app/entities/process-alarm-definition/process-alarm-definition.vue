<template>
  <div>
    <h2 id="page-heading" data-cy="ProcessAlarmDefinitionHeading">
      <span id="process-alarm-definition">{{ t$('ocmmsApp.processAlarmDefinition.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.processAlarmDefinition.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ProcessAlarmDefinitionCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-process-alarm-definition"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.processAlarmDefinition.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && processAlarmDefinitions?.length === 0">
      <span>{{ t$('ocmmsApp.processAlarmDefinition.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="processAlarmDefinitions?.length > 0">
      <table class="table table-striped" aria-describedby="processAlarmDefinitions">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('setValue')">
              <span>{{ t$('ocmmsApp.processAlarmDefinition.setValue') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="setValue"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lowLow')">
              <span>{{ t$('ocmmsApp.processAlarmDefinition.lowLow') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lowLow"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('low')">
              <span>{{ t$('ocmmsApp.processAlarmDefinition.low') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="low"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('high')">
              <span>{{ t$('ocmmsApp.processAlarmDefinition.high') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="high"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('highHigh')">
              <span>{{ t$('ocmmsApp.processAlarmDefinition.highHigh') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="highHigh"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.processAlarmDefinition.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('alarmDeadband')">
              <span>{{ t$('ocmmsApp.processAlarmDefinition.alarmDeadband') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="alarmDeadband"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('onDelay')">
              <span>{{ t$('ocmmsApp.processAlarmDefinition.onDelay') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="onDelay"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('offDelay')">
              <span>{{ t$('ocmmsApp.processAlarmDefinition.offDelay') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="offDelay"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('alarmGroup')">
              <span>{{ t$('ocmmsApp.processAlarmDefinition.alarmGroup') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="alarmGroup"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('alarmMessage')">
              <span>{{ t$('ocmmsApp.processAlarmDefinition.alarmMessage') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="alarmMessage"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('interlockAction')">
              <span>{{ t$('ocmmsApp.processAlarmDefinition.interlockAction') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="interlockAction"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('recommendAction')">
              <span>{{ t$('ocmmsApp.processAlarmDefinition.recommendAction') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="recommendAction"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.processAlarmDefinition.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('alarmAction')">
              <span>{{ t$('ocmmsApp.processAlarmDefinition.alarmAction') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="alarmAction"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.processAlarmDefinition.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.processAlarmDefinition.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.processAlarmDefinition.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.processAlarmDefinition.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('otDevice.name')">
              <span>{{ t$('ocmmsApp.processAlarmDefinition.otDevice') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="otDevice.name"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('equipment.tag')">
              <span>{{ t$('ocmmsApp.processAlarmDefinition.equipment') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="equipment.tag"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="processAlarmDefinition in processAlarmDefinitions" :key="processAlarmDefinition.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ProcessAlarmDefinitionView', params: { processAlarmDefinitionId: processAlarmDefinition.id } }">{{
                processAlarmDefinition.id
              }}</router-link>
            </td>
            <td>{{ processAlarmDefinition.setValue }}</td>
            <td>{{ processAlarmDefinition.lowLow }}</td>
            <td>{{ processAlarmDefinition.low }}</td>
            <td>{{ processAlarmDefinition.high }}</td>
            <td>{{ processAlarmDefinition.highHigh }}</td>
            <td>{{ processAlarmDefinition.description }}</td>
            <td>{{ processAlarmDefinition.alarmDeadband }}</td>
            <td>{{ processAlarmDefinition.onDelay }}</td>
            <td>{{ processAlarmDefinition.offDelay }}</td>
            <td>{{ processAlarmDefinition.alarmGroup }}</td>
            <td>{{ processAlarmDefinition.alarmMessage }}</td>
            <td>{{ processAlarmDefinition.interlockAction }}</td>
            <td>{{ processAlarmDefinition.recommendAction }}</td>
            <td>{{ processAlarmDefinition.memo }}</td>
            <td>{{ processAlarmDefinition.alarmAction }}</td>
            <td>{{ processAlarmDefinition.createdBy }}</td>
            <td>{{ formatDateShort(processAlarmDefinition.createdDate) || '' }}</td>
            <td>{{ processAlarmDefinition.lastModifiedBy }}</td>
            <td>{{ formatDateShort(processAlarmDefinition.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="processAlarmDefinition.otDevice">
                <router-link :to="{ name: 'OtDeviceView', params: { otDeviceId: processAlarmDefinition.otDevice.id } }">{{
                  processAlarmDefinition.otDevice.name
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="processAlarmDefinition.equipment">
                <router-link :to="{ name: 'EquipmentView', params: { equipmentId: processAlarmDefinition.equipment.id } }">{{
                  processAlarmDefinition.equipment.tag
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'ProcessAlarmDefinitionView', params: { processAlarmDefinitionId: processAlarmDefinition.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'ProcessAlarmDefinitionEdit', params: { processAlarmDefinitionId: processAlarmDefinition.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(processAlarmDefinition)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.processAlarmDefinition.delete.question" data-cy="processAlarmDefinitionDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-processAlarmDefinition-heading">{{ t$('ocmmsApp.processAlarmDefinition.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-processAlarmDefinition"
            data-cy="entityConfirmDeleteButton"
            @click="removeProcessAlarmDefinition"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="processAlarmDefinitions?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./process-alarm-definition.component.ts"></script>
