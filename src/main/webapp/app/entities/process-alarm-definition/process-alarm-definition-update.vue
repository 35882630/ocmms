<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.processAlarmDefinition.home.createOrEditLabel" data-cy="ProcessAlarmDefinitionCreateUpdateHeading">
          {{ t$('ocmmsApp.processAlarmDefinition.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="processAlarmDefinition.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="processAlarmDefinition.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-definition-setValue">{{
              t$('ocmmsApp.processAlarmDefinition.setValue')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="setValue"
              id="process-alarm-definition-setValue"
              data-cy="setValue"
              :class="{ valid: !v$.setValue.$invalid, invalid: v$.setValue.$invalid }"
              v-model.number="v$.setValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-definition-lowLow">{{
              t$('ocmmsApp.processAlarmDefinition.lowLow')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="lowLow"
              id="process-alarm-definition-lowLow"
              data-cy="lowLow"
              :class="{ valid: !v$.lowLow.$invalid, invalid: v$.lowLow.$invalid }"
              v-model.number="v$.lowLow.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-definition-low">{{ t$('ocmmsApp.processAlarmDefinition.low') }}</label>
            <input
              type="number"
              class="form-control"
              name="low"
              id="process-alarm-definition-low"
              data-cy="low"
              :class="{ valid: !v$.low.$invalid, invalid: v$.low.$invalid }"
              v-model.number="v$.low.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-definition-high">{{ t$('ocmmsApp.processAlarmDefinition.high') }}</label>
            <input
              type="number"
              class="form-control"
              name="high"
              id="process-alarm-definition-high"
              data-cy="high"
              :class="{ valid: !v$.high.$invalid, invalid: v$.high.$invalid }"
              v-model.number="v$.high.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-definition-highHigh">{{
              t$('ocmmsApp.processAlarmDefinition.highHigh')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="highHigh"
              id="process-alarm-definition-highHigh"
              data-cy="highHigh"
              :class="{ valid: !v$.highHigh.$invalid, invalid: v$.highHigh.$invalid }"
              v-model.number="v$.highHigh.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-definition-description">{{
              t$('ocmmsApp.processAlarmDefinition.description')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="process-alarm-definition-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-definition-alarmDeadband">{{
              t$('ocmmsApp.processAlarmDefinition.alarmDeadband')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="alarmDeadband"
              id="process-alarm-definition-alarmDeadband"
              data-cy="alarmDeadband"
              :class="{ valid: !v$.alarmDeadband.$invalid, invalid: v$.alarmDeadband.$invalid }"
              v-model.number="v$.alarmDeadband.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-definition-onDelay">{{
              t$('ocmmsApp.processAlarmDefinition.onDelay')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="onDelay"
              id="process-alarm-definition-onDelay"
              data-cy="onDelay"
              :class="{ valid: !v$.onDelay.$invalid, invalid: v$.onDelay.$invalid }"
              v-model.number="v$.onDelay.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-definition-offDelay">{{
              t$('ocmmsApp.processAlarmDefinition.offDelay')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="offDelay"
              id="process-alarm-definition-offDelay"
              data-cy="offDelay"
              :class="{ valid: !v$.offDelay.$invalid, invalid: v$.offDelay.$invalid }"
              v-model.number="v$.offDelay.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-definition-alarmGroup">{{
              t$('ocmmsApp.processAlarmDefinition.alarmGroup')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="alarmGroup"
              id="process-alarm-definition-alarmGroup"
              data-cy="alarmGroup"
              :class="{ valid: !v$.alarmGroup.$invalid, invalid: v$.alarmGroup.$invalid }"
              v-model="v$.alarmGroup.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-definition-alarmMessage">{{
              t$('ocmmsApp.processAlarmDefinition.alarmMessage')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="alarmMessage"
              id="process-alarm-definition-alarmMessage"
              data-cy="alarmMessage"
              :class="{ valid: !v$.alarmMessage.$invalid, invalid: v$.alarmMessage.$invalid }"
              v-model="v$.alarmMessage.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-definition-interlockAction">{{
              t$('ocmmsApp.processAlarmDefinition.interlockAction')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="interlockAction"
              id="process-alarm-definition-interlockAction"
              data-cy="interlockAction"
              :class="{ valid: !v$.interlockAction.$invalid, invalid: v$.interlockAction.$invalid }"
              v-model="v$.interlockAction.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-definition-recommendAction">{{
              t$('ocmmsApp.processAlarmDefinition.recommendAction')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="recommendAction"
              id="process-alarm-definition-recommendAction"
              data-cy="recommendAction"
              :class="{ valid: !v$.recommendAction.$invalid, invalid: v$.recommendAction.$invalid }"
              v-model="v$.recommendAction.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-definition-memo">{{ t$('ocmmsApp.processAlarmDefinition.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="process-alarm-definition-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-definition-alarmAction">{{
              t$('ocmmsApp.processAlarmDefinition.alarmAction')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="alarmAction"
              id="process-alarm-definition-alarmAction"
              data-cy="alarmAction"
              :class="{ valid: !v$.alarmAction.$invalid, invalid: v$.alarmAction.$invalid }"
              v-model="v$.alarmAction.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-definition-createdBy">{{
              t$('ocmmsApp.processAlarmDefinition.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="process-alarm-definition-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-definition-createdDate">{{
              t$('ocmmsApp.processAlarmDefinition.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="process-alarm-definition-createdDate"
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
            <label class="form-control-label" for="process-alarm-definition-lastModifiedBy">{{
              t$('ocmmsApp.processAlarmDefinition.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="process-alarm-definition-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-definition-lastModifiedDate">{{
              t$('ocmmsApp.processAlarmDefinition.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="process-alarm-definition-lastModifiedDate"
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
            <label class="form-control-label" for="process-alarm-definition">{{ t$('ocmmsApp.processAlarmDefinition.otDevice') }}</label>
            <select
              class="form-select"
              id="process-alarm-definition-otDevice"
              data-cy="otDevice"
              name="otDevice"
              v-model="processAlarmDefinition.otDevice"
            >
              <option :value="null"></option>
              <option
                :value="
                  processAlarmDefinition.otDevice && otDeviceOption.id === processAlarmDefinition.otDevice.id
                    ? processAlarmDefinition.otDevice
                    : otDeviceOption
                "
                v-for="otDeviceOption in otDevices"
                :key="otDeviceOption.id"
              >
                {{ otDeviceOption.name }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-definition">{{ t$('ocmmsApp.processAlarmDefinition.equipment') }}</label>
            <select
              class="form-select"
              id="process-alarm-definition-equipment"
              data-cy="equipment"
              name="equipment"
              v-model="processAlarmDefinition.equipment"
            >
              <option :value="null"></option>
              <option
                :value="
                  processAlarmDefinition.equipment && equipmentOption.id === processAlarmDefinition.equipment.id
                    ? processAlarmDefinition.equipment
                    : equipmentOption
                "
                v-for="equipmentOption in equipments"
                :key="equipmentOption.id"
              >
                {{ equipmentOption.tag }}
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
<script lang="ts" src="./process-alarm-definition-update.component.ts"></script>
