<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.liftingWorkPermit.home.createOrEditLabel" data-cy="LiftingWorkPermitCreateUpdateHeading">
          {{ t$('ocmmsApp.liftingWorkPermit.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="liftingWorkPermit.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="liftingWorkPermit.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="lifting-work-permit-liftingPlanNumber">{{
              t$('ocmmsApp.liftingWorkPermit.liftingPlanNumber')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="liftingPlanNumber"
              id="lifting-work-permit-liftingPlanNumber"
              data-cy="liftingPlanNumber"
              :class="{ valid: !v$.liftingPlanNumber.$invalid, invalid: v$.liftingPlanNumber.$invalid }"
              v-model="v$.liftingPlanNumber.$model"
              required
            />
            <div v-if="v$.liftingPlanNumber.$anyDirty && v$.liftingPlanNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.liftingPlanNumber.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="lifting-work-permit-loadDescription">{{
              t$('ocmmsApp.liftingWorkPermit.loadDescription')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="loadDescription"
              id="lifting-work-permit-loadDescription"
              data-cy="loadDescription"
              :class="{ valid: !v$.loadDescription.$invalid, invalid: v$.loadDescription.$invalid }"
              v-model="v$.loadDescription.$model"
              required
            />
            <div v-if="v$.loadDescription.$anyDirty && v$.loadDescription.$invalid">
              <small class="form-text text-danger" v-for="error of v$.loadDescription.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="lifting-work-permit-loadWeightTons">{{
              t$('ocmmsApp.liftingWorkPermit.loadWeightTons')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="loadWeightTons"
              id="lifting-work-permit-loadWeightTons"
              data-cy="loadWeightTons"
              :class="{ valid: !v$.loadWeightTons.$invalid, invalid: v$.loadWeightTons.$invalid }"
              v-model.number="v$.loadWeightTons.$model"
              required
            />
            <div v-if="v$.loadWeightTons.$anyDirty && v$.loadWeightTons.$invalid">
              <small class="form-text text-danger" v-for="error of v$.loadWeightTons.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="lifting-work-permit-liftingEquipment">{{
              t$('ocmmsApp.liftingWorkPermit.liftingEquipment')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="liftingEquipment"
              id="lifting-work-permit-liftingEquipment"
              data-cy="liftingEquipment"
              :class="{ valid: !v$.liftingEquipment.$invalid, invalid: v$.liftingEquipment.$invalid }"
              v-model="v$.liftingEquipment.$model"
              required
            />
            <div v-if="v$.liftingEquipment.$anyDirty && v$.liftingEquipment.$invalid">
              <small class="form-text text-danger" v-for="error of v$.liftingEquipment.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="equipmentInspectionValid"
              id="lifting-work-permit-equipmentInspectionValid"
              data-cy="equipmentInspectionValid"
              :class="{ valid: !v$.equipmentInspectionValid.$invalid, invalid: v$.equipmentInspectionValid.$invalid }"
              v-model="v$.equipmentInspectionValid.$model"
              required
            />
            <label class="form-check-label" for="lifting-work-permit-equipmentInspectionValid">{{
              t$('ocmmsApp.liftingWorkPermit.equipmentInspectionValid')
            }}</label>
            <div v-if="v$.equipmentInspectionValid.$anyDirty && v$.equipmentInspectionValid.$invalid">
              <small class="form-text text-danger" v-for="error of v$.equipmentInspectionValid.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="operatorQualified"
              id="lifting-work-permit-operatorQualified"
              data-cy="operatorQualified"
              :class="{ valid: !v$.operatorQualified.$invalid, invalid: v$.operatorQualified.$invalid }"
              v-model="v$.operatorQualified.$model"
              required
            />
            <label class="form-check-label" for="lifting-work-permit-operatorQualified">{{
              t$('ocmmsApp.liftingWorkPermit.operatorQualified')
            }}</label>
            <div v-if="v$.operatorQualified.$anyDirty && v$.operatorQualified.$invalid">
              <small class="form-text text-danger" v-for="error of v$.operatorQualified.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="riggingInspected"
              id="lifting-work-permit-riggingInspected"
              data-cy="riggingInspected"
              :class="{ valid: !v$.riggingInspected.$invalid, invalid: v$.riggingInspected.$invalid }"
              v-model="v$.riggingInspected.$model"
              required
            />
            <label class="form-check-label" for="lifting-work-permit-riggingInspected">{{
              t$('ocmmsApp.liftingWorkPermit.riggingInspected')
            }}</label>
            <div v-if="v$.riggingInspected.$anyDirty && v$.riggingInspected.$invalid">
              <small class="form-text text-danger" v-for="error of v$.riggingInspected.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="groundBearingChecked"
              id="lifting-work-permit-groundBearingChecked"
              data-cy="groundBearingChecked"
              :class="{ valid: !v$.groundBearingChecked.$invalid, invalid: v$.groundBearingChecked.$invalid }"
              v-model="v$.groundBearingChecked.$model"
              required
            />
            <label class="form-check-label" for="lifting-work-permit-groundBearingChecked">{{
              t$('ocmmsApp.liftingWorkPermit.groundBearingChecked')
            }}</label>
            <div v-if="v$.groundBearingChecked.$anyDirty && v$.groundBearingChecked.$invalid">
              <small class="form-text text-danger" v-for="error of v$.groundBearingChecked.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="exclusionZoneEstablished"
              id="lifting-work-permit-exclusionZoneEstablished"
              data-cy="exclusionZoneEstablished"
              :class="{ valid: !v$.exclusionZoneEstablished.$invalid, invalid: v$.exclusionZoneEstablished.$invalid }"
              v-model="v$.exclusionZoneEstablished.$model"
              required
            />
            <label class="form-check-label" for="lifting-work-permit-exclusionZoneEstablished">{{
              t$('ocmmsApp.liftingWorkPermit.exclusionZoneEstablished')
            }}</label>
            <div v-if="v$.exclusionZoneEstablished.$anyDirty && v$.exclusionZoneEstablished.$invalid">
              <small class="form-text text-danger" v-for="error of v$.exclusionZoneEstablished.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="lifting-work-permit-signalPersonName">{{
              t$('ocmmsApp.liftingWorkPermit.signalPersonName')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="signalPersonName"
              id="lifting-work-permit-signalPersonName"
              data-cy="signalPersonName"
              :class="{ valid: !v$.signalPersonName.$invalid, invalid: v$.signalPersonName.$invalid }"
              v-model="v$.signalPersonName.$model"
              required
            />
            <div v-if="v$.signalPersonName.$anyDirty && v$.signalPersonName.$invalid">
              <small class="form-text text-danger" v-for="error of v$.signalPersonName.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="lifting-work-permit-createdBy">{{ t$('ocmmsApp.liftingWorkPermit.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="lifting-work-permit-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="lifting-work-permit-createdDate">{{
              t$('ocmmsApp.liftingWorkPermit.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="lifting-work-permit-createdDate"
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
            <label class="form-control-label" for="lifting-work-permit-lastModifiedBy">{{
              t$('ocmmsApp.liftingWorkPermit.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="lifting-work-permit-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="lifting-work-permit-lastModifiedDate">{{
              t$('ocmmsApp.liftingWorkPermit.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="lifting-work-permit-lastModifiedDate"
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
            <label class="form-control-label" for="lifting-work-permit">{{ t$('ocmmsApp.liftingWorkPermit.workPermit') }}</label>
            <select
              class="form-select"
              id="lifting-work-permit-workPermit"
              data-cy="workPermit"
              name="workPermit"
              v-model="liftingWorkPermit.workPermit"
              required
            >
              <option v-if="!liftingWorkPermit.workPermit" :value="null" selected></option>
              <option
                :value="
                  liftingWorkPermit.workPermit && workPermitOption.id === liftingWorkPermit.workPermit.id
                    ? liftingWorkPermit.workPermit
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
<script lang="ts" src="./lifting-work-permit-update.component.ts"></script>
