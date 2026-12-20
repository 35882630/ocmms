<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.confinedSpacePermit.home.createOrEditLabel" data-cy="ConfinedSpacePermitCreateUpdateHeading">
          {{ t$('ocmmsApp.confinedSpacePermit.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="confinedSpacePermit.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="confinedSpacePermit.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="confined-space-permit-spaceDescription">{{
              t$('ocmmsApp.confinedSpacePermit.spaceDescription')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="spaceDescription"
              id="confined-space-permit-spaceDescription"
              data-cy="spaceDescription"
              :class="{ valid: !v$.spaceDescription.$invalid, invalid: v$.spaceDescription.$invalid }"
              v-model="v$.spaceDescription.$model"
              required
            />
            <div v-if="v$.spaceDescription.$anyDirty && v$.spaceDescription.$invalid">
              <small class="form-text text-danger" v-for="error of v$.spaceDescription.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="confined-space-permit-oxygenPercent">{{
              t$('ocmmsApp.confinedSpacePermit.oxygenPercent')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="oxygenPercent"
              id="confined-space-permit-oxygenPercent"
              data-cy="oxygenPercent"
              :class="{ valid: !v$.oxygenPercent.$invalid, invalid: v$.oxygenPercent.$invalid }"
              v-model.number="v$.oxygenPercent.$model"
              required
            />
            <div v-if="v$.oxygenPercent.$anyDirty && v$.oxygenPercent.$invalid">
              <small class="form-text text-danger" v-for="error of v$.oxygenPercent.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="confined-space-permit-combustibleGasPercentLEL">{{
              t$('ocmmsApp.confinedSpacePermit.combustibleGasPercentLEL')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="combustibleGasPercentLEL"
              id="confined-space-permit-combustibleGasPercentLEL"
              data-cy="combustibleGasPercentLEL"
              :class="{ valid: !v$.combustibleGasPercentLEL.$invalid, invalid: v$.combustibleGasPercentLEL.$invalid }"
              v-model.number="v$.combustibleGasPercentLEL.$model"
              required
            />
            <div v-if="v$.combustibleGasPercentLEL.$anyDirty && v$.combustibleGasPercentLEL.$invalid">
              <small class="form-text text-danger" v-for="error of v$.combustibleGasPercentLEL.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="confined-space-permit-toxicGasPpm">{{
              t$('ocmmsApp.confinedSpacePermit.toxicGasPpm')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="toxicGasPpm"
              id="confined-space-permit-toxicGasPpm"
              data-cy="toxicGasPpm"
              :class="{ valid: !v$.toxicGasPpm.$invalid, invalid: v$.toxicGasPpm.$invalid }"
              v-model.number="v$.toxicGasPpm.$model"
              required
            />
            <div v-if="v$.toxicGasPpm.$anyDirty && v$.toxicGasPpm.$invalid">
              <small class="form-text text-danger" v-for="error of v$.toxicGasPpm.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="ventilationProvided"
              id="confined-space-permit-ventilationProvided"
              data-cy="ventilationProvided"
              :class="{ valid: !v$.ventilationProvided.$invalid, invalid: v$.ventilationProvided.$invalid }"
              v-model="v$.ventilationProvided.$model"
              required
            />
            <label class="form-check-label" for="confined-space-permit-ventilationProvided">{{
              t$('ocmmsApp.confinedSpacePermit.ventilationProvided')
            }}</label>
            <div v-if="v$.ventilationProvided.$anyDirty && v$.ventilationProvided.$invalid">
              <small class="form-text text-danger" v-for="error of v$.ventilationProvided.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="confined-space-permit-attendantName">{{
              t$('ocmmsApp.confinedSpacePermit.attendantName')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="attendantName"
              id="confined-space-permit-attendantName"
              data-cy="attendantName"
              :class="{ valid: !v$.attendantName.$invalid, invalid: v$.attendantName.$invalid }"
              v-model="v$.attendantName.$model"
              required
            />
            <div v-if="v$.attendantName.$anyDirty && v$.attendantName.$invalid">
              <small class="form-text text-danger" v-for="error of v$.attendantName.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="confined-space-permit-rescuePlan">{{
              t$('ocmmsApp.confinedSpacePermit.rescuePlan')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="rescuePlan"
              id="confined-space-permit-rescuePlan"
              data-cy="rescuePlan"
              :class="{ valid: !v$.rescuePlan.$invalid, invalid: v$.rescuePlan.$invalid }"
              v-model="v$.rescuePlan.$model"
              required
            />
            <div v-if="v$.rescuePlan.$anyDirty && v$.rescuePlan.$invalid">
              <small class="form-text text-danger" v-for="error of v$.rescuePlan.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="isolationVerified"
              id="confined-space-permit-isolationVerified"
              data-cy="isolationVerified"
              :class="{ valid: !v$.isolationVerified.$invalid, invalid: v$.isolationVerified.$invalid }"
              v-model="v$.isolationVerified.$model"
              required
            />
            <label class="form-check-label" for="confined-space-permit-isolationVerified">{{
              t$('ocmmsApp.confinedSpacePermit.isolationVerified')
            }}</label>
            <div v-if="v$.isolationVerified.$anyDirty && v$.isolationVerified.$invalid">
              <small class="form-text text-danger" v-for="error of v$.isolationVerified.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="confined-space-permit-createdBy">{{
              t$('ocmmsApp.confinedSpacePermit.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="confined-space-permit-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="confined-space-permit-createdDate">{{
              t$('ocmmsApp.confinedSpacePermit.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="confined-space-permit-createdDate"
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
            <label class="form-control-label" for="confined-space-permit-lastModifiedBy">{{
              t$('ocmmsApp.confinedSpacePermit.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="confined-space-permit-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="confined-space-permit-lastModifiedDate">{{
              t$('ocmmsApp.confinedSpacePermit.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="confined-space-permit-lastModifiedDate"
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
            <label class="form-control-label" for="confined-space-permit">{{ t$('ocmmsApp.confinedSpacePermit.workPermit') }}</label>
            <select
              class="form-select"
              id="confined-space-permit-workPermit"
              data-cy="workPermit"
              name="workPermit"
              v-model="confinedSpacePermit.workPermit"
              required
            >
              <option v-if="!confinedSpacePermit.workPermit" :value="null" selected></option>
              <option
                :value="
                  confinedSpacePermit.workPermit && workPermitOption.id === confinedSpacePermit.workPermit.id
                    ? confinedSpacePermit.workPermit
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
<script lang="ts" src="./confined-space-permit-update.component.ts"></script>
