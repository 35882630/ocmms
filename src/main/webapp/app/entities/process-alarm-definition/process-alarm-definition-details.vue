<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="processAlarmDefinition">
        <h2 class="jh-entity-heading" data-cy="processAlarmDefinitionDetailsHeading">
          <span>{{ t$('ocmmsApp.processAlarmDefinition.detail.title') }}</span> {{ processAlarmDefinition.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmDefinition.setValue') }}</span>
          </dt>
          <dd>
            <span>{{ processAlarmDefinition.setValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmDefinition.lowLow') }}</span>
          </dt>
          <dd>
            <span>{{ processAlarmDefinition.lowLow }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmDefinition.low') }}</span>
          </dt>
          <dd>
            <span>{{ processAlarmDefinition.low }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmDefinition.high') }}</span>
          </dt>
          <dd>
            <span>{{ processAlarmDefinition.high }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmDefinition.highHigh') }}</span>
          </dt>
          <dd>
            <span>{{ processAlarmDefinition.highHigh }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmDefinition.description') }}</span>
          </dt>
          <dd>
            <span>{{ processAlarmDefinition.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmDefinition.alarmDeadband') }}</span>
          </dt>
          <dd>
            <span>{{ processAlarmDefinition.alarmDeadband }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmDefinition.onDelay') }}</span>
          </dt>
          <dd>
            <span>{{ processAlarmDefinition.onDelay }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmDefinition.offDelay') }}</span>
          </dt>
          <dd>
            <span>{{ processAlarmDefinition.offDelay }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmDefinition.alarmGroup') }}</span>
          </dt>
          <dd>
            <span>{{ processAlarmDefinition.alarmGroup }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmDefinition.alarmMessage') }}</span>
          </dt>
          <dd>
            <span>{{ processAlarmDefinition.alarmMessage }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmDefinition.interlockAction') }}</span>
          </dt>
          <dd>
            <span>{{ processAlarmDefinition.interlockAction }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmDefinition.recommendAction') }}</span>
          </dt>
          <dd>
            <span>{{ processAlarmDefinition.recommendAction }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmDefinition.memo') }}</span>
          </dt>
          <dd>
            <span>{{ processAlarmDefinition.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmDefinition.alarmAction') }}</span>
          </dt>
          <dd>
            <span>{{ processAlarmDefinition.alarmAction }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmDefinition.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ processAlarmDefinition.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmDefinition.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="processAlarmDefinition.createdDate">{{ formatDateLong(processAlarmDefinition.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmDefinition.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ processAlarmDefinition.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmDefinition.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="processAlarmDefinition.lastModifiedDate">{{ formatDateLong(processAlarmDefinition.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmDefinition.otDevice') }}</span>
          </dt>
          <dd>
            <div v-if="processAlarmDefinition.otDevice">
              <router-link :to="{ name: 'OtDeviceView', params: { otDeviceId: processAlarmDefinition.otDevice.id } }">{{
                processAlarmDefinition.otDevice.name
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmDefinition.equipment') }}</span>
          </dt>
          <dd>
            <div v-if="processAlarmDefinition.equipment">
              <router-link :to="{ name: 'EquipmentView', params: { equipmentId: processAlarmDefinition.equipment.id } }">{{
                processAlarmDefinition.equipment.tag
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="processAlarmDefinition.id"
          :to="{ name: 'ProcessAlarmDefinitionEdit', params: { processAlarmDefinitionId: processAlarmDefinition.id } }"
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

<script lang="ts" src="./process-alarm-definition-details.component.ts"></script>
