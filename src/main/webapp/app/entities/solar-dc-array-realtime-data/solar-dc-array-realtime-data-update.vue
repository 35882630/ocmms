<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.solarDcArrayRealtimeData.home.createOrEditLabel" data-cy="SolarDcArrayRealtimeDataCreateUpdateHeading">
          {{ t$('ocmmsApp.solarDcArrayRealtimeData.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="solarDcArrayRealtimeData.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="solarDcArrayRealtimeData.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-dc-array-realtime-data-sampledAt">{{
              t$('ocmmsApp.solarDcArrayRealtimeData.sampledAt')
            }}</label>
            <div class="d-flex">
              <input
                id="solar-dc-array-realtime-data-sampledAt"
                data-cy="sampledAt"
                type="datetime-local"
                class="form-control"
                name="sampledAt"
                :class="{ valid: !v$.sampledAt.$invalid, invalid: v$.sampledAt.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.sampledAt.$model)"
                @change="updateZonedDateTimeField('sampledAt', $event)"
              />
            </div>
            <div v-if="v$.sampledAt.$anyDirty && v$.sampledAt.$invalid">
              <small class="form-text text-danger" v-for="error of v$.sampledAt.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-dc-array-realtime-data-voltageV">{{
              t$('ocmmsApp.solarDcArrayRealtimeData.voltageV')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="voltageV"
              id="solar-dc-array-realtime-data-voltageV"
              data-cy="voltageV"
              :class="{ valid: !v$.voltageV.$invalid, invalid: v$.voltageV.$invalid }"
              v-model.number="v$.voltageV.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-dc-array-realtime-data-currentA">{{
              t$('ocmmsApp.solarDcArrayRealtimeData.currentA')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="currentA"
              id="solar-dc-array-realtime-data-currentA"
              data-cy="currentA"
              :class="{ valid: !v$.currentA.$invalid, invalid: v$.currentA.$invalid }"
              v-model.number="v$.currentA.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-dc-array-realtime-data-powerKw">{{
              t$('ocmmsApp.solarDcArrayRealtimeData.powerKw')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="powerKw"
              id="solar-dc-array-realtime-data-powerKw"
              data-cy="powerKw"
              :class="{ valid: !v$.powerKw.$invalid, invalid: v$.powerKw.$invalid }"
              v-model.number="v$.powerKw.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-dc-array-realtime-data-normalizedOutputPct">{{
              t$('ocmmsApp.solarDcArrayRealtimeData.normalizedOutputPct')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="normalizedOutputPct"
              id="solar-dc-array-realtime-data-normalizedOutputPct"
              data-cy="normalizedOutputPct"
              :class="{ valid: !v$.normalizedOutputPct.$invalid, invalid: v$.normalizedOutputPct.$invalid }"
              v-model.number="v$.normalizedOutputPct.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-dc-array-realtime-data-alarmCode">{{
              t$('ocmmsApp.solarDcArrayRealtimeData.alarmCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="alarmCode"
              id="solar-dc-array-realtime-data-alarmCode"
              data-cy="alarmCode"
              :class="{ valid: !v$.alarmCode.$invalid, invalid: v$.alarmCode.$invalid }"
              v-model="v$.alarmCode.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-dc-array-realtime-data-createdBy">{{
              t$('ocmmsApp.solarDcArrayRealtimeData.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="solar-dc-array-realtime-data-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-dc-array-realtime-data-createdDate">{{
              t$('ocmmsApp.solarDcArrayRealtimeData.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="solar-dc-array-realtime-data-createdDate"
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
            <label class="form-control-label" for="solar-dc-array-realtime-data-lastModifiedBy">{{
              t$('ocmmsApp.solarDcArrayRealtimeData.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="solar-dc-array-realtime-data-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="solar-dc-array-realtime-data-lastModifiedDate">{{
              t$('ocmmsApp.solarDcArrayRealtimeData.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="solar-dc-array-realtime-data-lastModifiedDate"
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
            <label class="form-control-label" for="solar-dc-array-realtime-data">{{
              t$('ocmmsApp.solarDcArrayRealtimeData.dcArray')
            }}</label>
            <select
              class="form-select"
              id="solar-dc-array-realtime-data-dcArray"
              data-cy="dcArray"
              name="dcArray"
              v-model="solarDcArrayRealtimeData.dcArray"
              required
            >
              <option v-if="!solarDcArrayRealtimeData.dcArray" :value="null" selected></option>
              <option
                :value="
                  solarDcArrayRealtimeData.dcArray && solarDcArrayOption.id === solarDcArrayRealtimeData.dcArray.id
                    ? solarDcArrayRealtimeData.dcArray
                    : solarDcArrayOption
                "
                v-for="solarDcArrayOption in solarDcArrays"
                :key="solarDcArrayOption.id"
              >
                {{ solarDcArrayOption.arrayCode }}
              </option>
            </select>
          </div>
          <div v-if="v$.dcArray.$anyDirty && v$.dcArray.$invalid">
            <small class="form-text text-danger" v-for="error of v$.dcArray.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./solar-dc-array-realtime-data-update.component.ts"></script>
