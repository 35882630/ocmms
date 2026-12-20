<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.radiationWorkPermit.home.createOrEditLabel" data-cy="RadiationWorkPermitCreateUpdateHeading">
          {{ t$('ocmmsApp.radiationWorkPermit.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="radiationWorkPermit.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="radiationWorkPermit.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="radiation-work-permit-radiationSource">{{
              t$('ocmmsApp.radiationWorkPermit.radiationSource')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="radiationSource"
              id="radiation-work-permit-radiationSource"
              data-cy="radiationSource"
              :class="{ valid: !v$.radiationSource.$invalid, invalid: v$.radiationSource.$invalid }"
              v-model="v$.radiationSource.$model"
              required
            />
            <div v-if="v$.radiationSource.$anyDirty && v$.radiationSource.$invalid">
              <small class="form-text text-danger" v-for="error of v$.radiationSource.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="radiation-work-permit-radiationType">{{
              t$('ocmmsApp.radiationWorkPermit.radiationType')
            }}</label>
            <select
              class="form-select"
              name="radiationType"
              :class="{ valid: !v$.radiationType.$invalid, invalid: v$.radiationType.$invalid }"
              v-model="v$.radiationType.$model"
              id="radiation-work-permit-radiationType"
              data-cy="radiationType"
              required
            >
              <option
                v-for="radiationType in radiationTypeValues"
                :key="radiationType"
                :value="radiationType"
                :label="t$('ocmmsApp.RadiationType.' + radiationType)"
              >
                {{ radiationType }}
              </option>
            </select>
            <div v-if="v$.radiationType.$anyDirty && v$.radiationType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.radiationType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="radiation-work-permit-doseRateMicrosievertPerHour">{{
              t$('ocmmsApp.radiationWorkPermit.doseRateMicrosievertPerHour')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="doseRateMicrosievertPerHour"
              id="radiation-work-permit-doseRateMicrosievertPerHour"
              data-cy="doseRateMicrosievertPerHour"
              :class="{ valid: !v$.doseRateMicrosievertPerHour.$invalid, invalid: v$.doseRateMicrosievertPerHour.$invalid }"
              v-model.number="v$.doseRateMicrosievertPerHour.$model"
              required
            />
            <div v-if="v$.doseRateMicrosievertPerHour.$anyDirty && v$.doseRateMicrosievertPerHour.$invalid">
              <small class="form-text text-danger" v-for="error of v$.doseRateMicrosievertPerHour.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="dosimeterRequired"
              id="radiation-work-permit-dosimeterRequired"
              data-cy="dosimeterRequired"
              :class="{ valid: !v$.dosimeterRequired.$invalid, invalid: v$.dosimeterRequired.$invalid }"
              v-model="v$.dosimeterRequired.$model"
              required
            />
            <label class="form-check-label" for="radiation-work-permit-dosimeterRequired">{{
              t$('ocmmsApp.radiationWorkPermit.dosimeterRequired')
            }}</label>
            <div v-if="v$.dosimeterRequired.$anyDirty && v$.dosimeterRequired.$invalid">
              <small class="form-text text-danger" v-for="error of v$.dosimeterRequired.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="dosimeterAvailable"
              id="radiation-work-permit-dosimeterAvailable"
              data-cy="dosimeterAvailable"
              :class="{ valid: !v$.dosimeterAvailable.$invalid, invalid: v$.dosimeterAvailable.$invalid }"
              v-model="v$.dosimeterAvailable.$model"
              required
            />
            <label class="form-check-label" for="radiation-work-permit-dosimeterAvailable">{{
              t$('ocmmsApp.radiationWorkPermit.dosimeterAvailable')
            }}</label>
            <div v-if="v$.dosimeterAvailable.$anyDirty && v$.dosimeterAvailable.$invalid">
              <small class="form-text text-danger" v-for="error of v$.dosimeterAvailable.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="radiationSurveyCompleted"
              id="radiation-work-permit-radiationSurveyCompleted"
              data-cy="radiationSurveyCompleted"
              :class="{ valid: !v$.radiationSurveyCompleted.$invalid, invalid: v$.radiationSurveyCompleted.$invalid }"
              v-model="v$.radiationSurveyCompleted.$model"
              required
            />
            <label class="form-check-label" for="radiation-work-permit-radiationSurveyCompleted">{{
              t$('ocmmsApp.radiationWorkPermit.radiationSurveyCompleted')
            }}</label>
            <div v-if="v$.radiationSurveyCompleted.$anyDirty && v$.radiationSurveyCompleted.$invalid">
              <small class="form-text text-danger" v-for="error of v$.radiationSurveyCompleted.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="controlledAreaEstablished"
              id="radiation-work-permit-controlledAreaEstablished"
              data-cy="controlledAreaEstablished"
              :class="{ valid: !v$.controlledAreaEstablished.$invalid, invalid: v$.controlledAreaEstablished.$invalid }"
              v-model="v$.controlledAreaEstablished.$model"
              required
            />
            <label class="form-check-label" for="radiation-work-permit-controlledAreaEstablished">{{
              t$('ocmmsApp.radiationWorkPermit.controlledAreaEstablished')
            }}</label>
            <div v-if="v$.controlledAreaEstablished.$anyDirty && v$.controlledAreaEstablished.$invalid">
              <small class="form-text text-danger" v-for="error of v$.controlledAreaEstablished.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="radiation-work-permit-radiationSafetyOfficer">{{
              t$('ocmmsApp.radiationWorkPermit.radiationSafetyOfficer')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="radiationSafetyOfficer"
              id="radiation-work-permit-radiationSafetyOfficer"
              data-cy="radiationSafetyOfficer"
              :class="{ valid: !v$.radiationSafetyOfficer.$invalid, invalid: v$.radiationSafetyOfficer.$invalid }"
              v-model="v$.radiationSafetyOfficer.$model"
              required
            />
            <div v-if="v$.radiationSafetyOfficer.$anyDirty && v$.radiationSafetyOfficer.$invalid">
              <small class="form-text text-danger" v-for="error of v$.radiationSafetyOfficer.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="radiation-work-permit-emergencyPlan">{{
              t$('ocmmsApp.radiationWorkPermit.emergencyPlan')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="emergencyPlan"
              id="radiation-work-permit-emergencyPlan"
              data-cy="emergencyPlan"
              :class="{ valid: !v$.emergencyPlan.$invalid, invalid: v$.emergencyPlan.$invalid }"
              v-model="v$.emergencyPlan.$model"
              required
            />
            <div v-if="v$.emergencyPlan.$anyDirty && v$.emergencyPlan.$invalid">
              <small class="form-text text-danger" v-for="error of v$.emergencyPlan.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="radiation-work-permit-createdBy">{{
              t$('ocmmsApp.radiationWorkPermit.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="radiation-work-permit-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="radiation-work-permit-createdDate">{{
              t$('ocmmsApp.radiationWorkPermit.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="radiation-work-permit-createdDate"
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
            <label class="form-control-label" for="radiation-work-permit-lastModifiedBy">{{
              t$('ocmmsApp.radiationWorkPermit.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="radiation-work-permit-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="radiation-work-permit-lastModifiedDate">{{
              t$('ocmmsApp.radiationWorkPermit.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="radiation-work-permit-lastModifiedDate"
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
            <label class="form-control-label" for="radiation-work-permit">{{ t$('ocmmsApp.radiationWorkPermit.workPermit') }}</label>
            <select
              class="form-select"
              id="radiation-work-permit-workPermit"
              data-cy="workPermit"
              name="workPermit"
              v-model="radiationWorkPermit.workPermit"
              required
            >
              <option v-if="!radiationWorkPermit.workPermit" :value="null" selected></option>
              <option
                :value="
                  radiationWorkPermit.workPermit && workPermitOption.id === radiationWorkPermit.workPermit.id
                    ? radiationWorkPermit.workPermit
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
<script lang="ts" src="./radiation-work-permit-update.component.ts"></script>
