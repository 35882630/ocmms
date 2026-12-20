<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.electricalWorkPermit.home.createOrEditLabel" data-cy="ElectricalWorkPermitCreateUpdateHeading">
          {{ t$('ocmmsApp.electricalWorkPermit.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="electricalWorkPermit.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="electricalWorkPermit.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electrical-work-permit-equipmentOrCircuit">{{
              t$('ocmmsApp.electricalWorkPermit.equipmentOrCircuit')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="equipmentOrCircuit"
              id="electrical-work-permit-equipmentOrCircuit"
              data-cy="equipmentOrCircuit"
              :class="{ valid: !v$.equipmentOrCircuit.$invalid, invalid: v$.equipmentOrCircuit.$invalid }"
              v-model="v$.equipmentOrCircuit.$model"
              required
            />
            <div v-if="v$.equipmentOrCircuit.$anyDirty && v$.equipmentOrCircuit.$invalid">
              <small class="form-text text-danger" v-for="error of v$.equipmentOrCircuit.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electrical-work-permit-voltage">{{ t$('ocmmsApp.electricalWorkPermit.voltage') }}</label>
            <input
              type="number"
              class="form-control"
              name="voltage"
              id="electrical-work-permit-voltage"
              data-cy="voltage"
              :class="{ valid: !v$.voltage.$invalid, invalid: v$.voltage.$invalid }"
              v-model.number="v$.voltage.$model"
              required
            />
            <div v-if="v$.voltage.$anyDirty && v$.voltage.$invalid">
              <small class="form-text text-danger" v-for="error of v$.voltage.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="isolationVerified"
              id="electrical-work-permit-isolationVerified"
              data-cy="isolationVerified"
              :class="{ valid: !v$.isolationVerified.$invalid, invalid: v$.isolationVerified.$invalid }"
              v-model="v$.isolationVerified.$model"
              required
            />
            <label class="form-check-label" for="electrical-work-permit-isolationVerified">{{
              t$('ocmmsApp.electricalWorkPermit.isolationVerified')
            }}</label>
            <div v-if="v$.isolationVerified.$anyDirty && v$.isolationVerified.$invalid">
              <small class="form-text text-danger" v-for="error of v$.isolationVerified.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="lotoApplied"
              id="electrical-work-permit-lotoApplied"
              data-cy="lotoApplied"
              :class="{ valid: !v$.lotoApplied.$invalid, invalid: v$.lotoApplied.$invalid }"
              v-model="v$.lotoApplied.$model"
              required
            />
            <label class="form-check-label" for="electrical-work-permit-lotoApplied">{{
              t$('ocmmsApp.electricalWorkPermit.lotoApplied')
            }}</label>
            <div v-if="v$.lotoApplied.$anyDirty && v$.lotoApplied.$invalid">
              <small class="form-text text-danger" v-for="error of v$.lotoApplied.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="absenceOfVoltageVerified"
              id="electrical-work-permit-absenceOfVoltageVerified"
              data-cy="absenceOfVoltageVerified"
              :class="{ valid: !v$.absenceOfVoltageVerified.$invalid, invalid: v$.absenceOfVoltageVerified.$invalid }"
              v-model="v$.absenceOfVoltageVerified.$model"
              required
            />
            <label class="form-check-label" for="electrical-work-permit-absenceOfVoltageVerified">{{
              t$('ocmmsApp.electricalWorkPermit.absenceOfVoltageVerified')
            }}</label>
            <div v-if="v$.absenceOfVoltageVerified.$anyDirty && v$.absenceOfVoltageVerified.$invalid">
              <small class="form-text text-danger" v-for="error of v$.absenceOfVoltageVerified.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="groundingApplied"
              id="electrical-work-permit-groundingApplied"
              data-cy="groundingApplied"
              :class="{ valid: !v$.groundingApplied.$invalid, invalid: v$.groundingApplied.$invalid }"
              v-model="v$.groundingApplied.$model"
              required
            />
            <label class="form-check-label" for="electrical-work-permit-groundingApplied">{{
              t$('ocmmsApp.electricalWorkPermit.groundingApplied')
            }}</label>
            <div v-if="v$.groundingApplied.$anyDirty && v$.groundingApplied.$invalid">
              <small class="form-text text-danger" v-for="error of v$.groundingApplied.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="arcFlashPpeAvailable"
              id="electrical-work-permit-arcFlashPpeAvailable"
              data-cy="arcFlashPpeAvailable"
              :class="{ valid: !v$.arcFlashPpeAvailable.$invalid, invalid: v$.arcFlashPpeAvailable.$invalid }"
              v-model="v$.arcFlashPpeAvailable.$model"
              required
            />
            <label class="form-check-label" for="electrical-work-permit-arcFlashPpeAvailable">{{
              t$('ocmmsApp.electricalWorkPermit.arcFlashPpeAvailable')
            }}</label>
            <div v-if="v$.arcFlashPpeAvailable.$anyDirty && v$.arcFlashPpeAvailable.$invalid">
              <small class="form-text text-danger" v-for="error of v$.arcFlashPpeAvailable.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electrical-work-permit-createdBy">{{
              t$('ocmmsApp.electricalWorkPermit.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="electrical-work-permit-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electrical-work-permit-createdDate">{{
              t$('ocmmsApp.electricalWorkPermit.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="electrical-work-permit-createdDate"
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
            <label class="form-control-label" for="electrical-work-permit-lastModifiedBy">{{
              t$('ocmmsApp.electricalWorkPermit.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="electrical-work-permit-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="electrical-work-permit-lastModifiedDate">{{
              t$('ocmmsApp.electricalWorkPermit.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="electrical-work-permit-lastModifiedDate"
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
            <label class="form-control-label" for="electrical-work-permit">{{ t$('ocmmsApp.electricalWorkPermit.workPermit') }}</label>
            <select
              class="form-select"
              id="electrical-work-permit-workPermit"
              data-cy="workPermit"
              name="workPermit"
              v-model="electricalWorkPermit.workPermit"
              required
            >
              <option v-if="!electricalWorkPermit.workPermit" :value="null" selected></option>
              <option
                :value="
                  electricalWorkPermit.workPermit && workPermitOption.id === electricalWorkPermit.workPermit.id
                    ? electricalWorkPermit.workPermit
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
<script lang="ts" src="./electrical-work-permit-update.component.ts"></script>
