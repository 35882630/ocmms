<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.lowTemperatureWorkPermit.home.createOrEditLabel" data-cy="LowTemperatureWorkPermitCreateUpdateHeading">
          {{ t$('ocmmsApp.lowTemperatureWorkPermit.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="lowTemperatureWorkPermit.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="lowTemperatureWorkPermit.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="low-temperature-work-permit-workTemperatureCelsius">{{
              t$('ocmmsApp.lowTemperatureWorkPermit.workTemperatureCelsius')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="workTemperatureCelsius"
              id="low-temperature-work-permit-workTemperatureCelsius"
              data-cy="workTemperatureCelsius"
              :class="{ valid: !v$.workTemperatureCelsius.$invalid, invalid: v$.workTemperatureCelsius.$invalid }"
              v-model.number="v$.workTemperatureCelsius.$model"
              required
            />
            <div v-if="v$.workTemperatureCelsius.$anyDirty && v$.workTemperatureCelsius.$invalid">
              <small class="form-text text-danger" v-for="error of v$.workTemperatureCelsius.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="low-temperature-work-permit-exposureDurationMinutes">{{
              t$('ocmmsApp.lowTemperatureWorkPermit.exposureDurationMinutes')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="exposureDurationMinutes"
              id="low-temperature-work-permit-exposureDurationMinutes"
              data-cy="exposureDurationMinutes"
              :class="{ valid: !v$.exposureDurationMinutes.$invalid, invalid: v$.exposureDurationMinutes.$invalid }"
              v-model.number="v$.exposureDurationMinutes.$model"
              required
            />
            <div v-if="v$.exposureDurationMinutes.$anyDirty && v$.exposureDurationMinutes.$invalid">
              <small class="form-text text-danger" v-for="error of v$.exposureDurationMinutes.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="thermalProtectionAvailable"
              id="low-temperature-work-permit-thermalProtectionAvailable"
              data-cy="thermalProtectionAvailable"
              :class="{ valid: !v$.thermalProtectionAvailable.$invalid, invalid: v$.thermalProtectionAvailable.$invalid }"
              v-model="v$.thermalProtectionAvailable.$model"
              required
            />
            <label class="form-check-label" for="low-temperature-work-permit-thermalProtectionAvailable">{{
              t$('ocmmsApp.lowTemperatureWorkPermit.thermalProtectionAvailable')
            }}</label>
            <div v-if="v$.thermalProtectionAvailable.$anyDirty && v$.thermalProtectionAvailable.$invalid">
              <small class="form-text text-danger" v-for="error of v$.thermalProtectionAvailable.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="low-temperature-work-permit-warmUpBreakPlan">{{
              t$('ocmmsApp.lowTemperatureWorkPermit.warmUpBreakPlan')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="warmUpBreakPlan"
              id="low-temperature-work-permit-warmUpBreakPlan"
              data-cy="warmUpBreakPlan"
              :class="{ valid: !v$.warmUpBreakPlan.$invalid, invalid: v$.warmUpBreakPlan.$invalid }"
              v-model="v$.warmUpBreakPlan.$model"
              required
            />
            <div v-if="v$.warmUpBreakPlan.$anyDirty && v$.warmUpBreakPlan.$invalid">
              <small class="form-text text-danger" v-for="error of v$.warmUpBreakPlan.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="low-temperature-work-permit-emergencyWarmingPlan">{{
              t$('ocmmsApp.lowTemperatureWorkPermit.emergencyWarmingPlan')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="emergencyWarmingPlan"
              id="low-temperature-work-permit-emergencyWarmingPlan"
              data-cy="emergencyWarmingPlan"
              :class="{ valid: !v$.emergencyWarmingPlan.$invalid, invalid: v$.emergencyWarmingPlan.$invalid }"
              v-model="v$.emergencyWarmingPlan.$model"
              required
            />
            <div v-if="v$.emergencyWarmingPlan.$anyDirty && v$.emergencyWarmingPlan.$invalid">
              <small class="form-text text-danger" v-for="error of v$.emergencyWarmingPlan.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="buddySystemRequired"
              id="low-temperature-work-permit-buddySystemRequired"
              data-cy="buddySystemRequired"
              :class="{ valid: !v$.buddySystemRequired.$invalid, invalid: v$.buddySystemRequired.$invalid }"
              v-model="v$.buddySystemRequired.$model"
              required
            />
            <label class="form-check-label" for="low-temperature-work-permit-buddySystemRequired">{{
              t$('ocmmsApp.lowTemperatureWorkPermit.buddySystemRequired')
            }}</label>
            <div v-if="v$.buddySystemRequired.$anyDirty && v$.buddySystemRequired.$invalid">
              <small class="form-text text-danger" v-for="error of v$.buddySystemRequired.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="buddyAssigned"
              id="low-temperature-work-permit-buddyAssigned"
              data-cy="buddyAssigned"
              :class="{ valid: !v$.buddyAssigned.$invalid, invalid: v$.buddyAssigned.$invalid }"
              v-model="v$.buddyAssigned.$model"
              required
            />
            <label class="form-check-label" for="low-temperature-work-permit-buddyAssigned">{{
              t$('ocmmsApp.lowTemperatureWorkPermit.buddyAssigned')
            }}</label>
            <div v-if="v$.buddyAssigned.$anyDirty && v$.buddyAssigned.$invalid">
              <small class="form-text text-danger" v-for="error of v$.buddyAssigned.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="low-temperature-work-permit-createdBy">{{
              t$('ocmmsApp.lowTemperatureWorkPermit.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="low-temperature-work-permit-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="low-temperature-work-permit-createdDate">{{
              t$('ocmmsApp.lowTemperatureWorkPermit.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="low-temperature-work-permit-createdDate"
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
            <label class="form-control-label" for="low-temperature-work-permit-lastModifiedBy">{{
              t$('ocmmsApp.lowTemperatureWorkPermit.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="low-temperature-work-permit-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="low-temperature-work-permit-lastModifiedDate">{{
              t$('ocmmsApp.lowTemperatureWorkPermit.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="low-temperature-work-permit-lastModifiedDate"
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
            <label class="form-control-label" for="low-temperature-work-permit">{{
              t$('ocmmsApp.lowTemperatureWorkPermit.workPermit')
            }}</label>
            <select
              class="form-select"
              id="low-temperature-work-permit-workPermit"
              data-cy="workPermit"
              name="workPermit"
              v-model="lowTemperatureWorkPermit.workPermit"
              required
            >
              <option v-if="!lowTemperatureWorkPermit.workPermit" :value="null" selected></option>
              <option
                :value="
                  lowTemperatureWorkPermit.workPermit && workPermitOption.id === lowTemperatureWorkPermit.workPermit.id
                    ? lowTemperatureWorkPermit.workPermit
                    : workPermitOption
                "
                v-for="workPermitOption in workPermits"
                :key="workPermitOption.id"
              >
                {{ workPermitOption.permitNumber }}
              </option>
            </select>
          </div>
          <div v-if="v$.workPermit.$anyDirty && v$.workPermit.$invalid">
            <small class="form-text text-danger" v-for="error of v$.workPermit.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./low-temperature-work-permit-update.component.ts"></script>
