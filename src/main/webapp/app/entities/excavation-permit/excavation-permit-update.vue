<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.excavationPermit.home.createOrEditLabel" data-cy="ExcavationPermitCreateUpdateHeading">
          {{ t$('ocmmsApp.excavationPermit.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="excavationPermit.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="excavationPermit.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="excavation-permit-depthMeters">{{ t$('ocmmsApp.excavationPermit.depthMeters') }}</label>
            <input
              type="number"
              class="form-control"
              name="depthMeters"
              id="excavation-permit-depthMeters"
              data-cy="depthMeters"
              :class="{ valid: !v$.depthMeters.$invalid, invalid: v$.depthMeters.$invalid }"
              v-model.number="v$.depthMeters.$model"
              required
            />
            <div v-if="v$.depthMeters.$anyDirty && v$.depthMeters.$invalid">
              <small class="form-text text-danger" v-for="error of v$.depthMeters.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="excavation-permit-soilType">{{ t$('ocmmsApp.excavationPermit.soilType') }}</label>
            <input
              type="text"
              class="form-control"
              name="soilType"
              id="excavation-permit-soilType"
              data-cy="soilType"
              :class="{ valid: !v$.soilType.$invalid, invalid: v$.soilType.$invalid }"
              v-model="v$.soilType.$model"
              required
            />
            <div v-if="v$.soilType.$anyDirty && v$.soilType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.soilType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="undergroundUtilitiesLocated"
              id="excavation-permit-undergroundUtilitiesLocated"
              data-cy="undergroundUtilitiesLocated"
              :class="{ valid: !v$.undergroundUtilitiesLocated.$invalid, invalid: v$.undergroundUtilitiesLocated.$invalid }"
              v-model="v$.undergroundUtilitiesLocated.$model"
              required
            />
            <label class="form-check-label" for="excavation-permit-undergroundUtilitiesLocated">{{
              t$('ocmmsApp.excavationPermit.undergroundUtilitiesLocated')
            }}</label>
            <div v-if="v$.undergroundUtilitiesLocated.$anyDirty && v$.undergroundUtilitiesLocated.$invalid">
              <small class="form-text text-danger" v-for="error of v$.undergroundUtilitiesLocated.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="shoringRequired"
              id="excavation-permit-shoringRequired"
              data-cy="shoringRequired"
              :class="{ valid: !v$.shoringRequired.$invalid, invalid: v$.shoringRequired.$invalid }"
              v-model="v$.shoringRequired.$model"
              required
            />
            <label class="form-check-label" for="excavation-permit-shoringRequired">{{
              t$('ocmmsApp.excavationPermit.shoringRequired')
            }}</label>
            <div v-if="v$.shoringRequired.$anyDirty && v$.shoringRequired.$invalid">
              <small class="form-text text-danger" v-for="error of v$.shoringRequired.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="shoringInstalled"
              id="excavation-permit-shoringInstalled"
              data-cy="shoringInstalled"
              :class="{ valid: !v$.shoringInstalled.$invalid, invalid: v$.shoringInstalled.$invalid }"
              v-model="v$.shoringInstalled.$model"
              required
            />
            <label class="form-check-label" for="excavation-permit-shoringInstalled">{{
              t$('ocmmsApp.excavationPermit.shoringInstalled')
            }}</label>
            <div v-if="v$.shoringInstalled.$anyDirty && v$.shoringInstalled.$invalid">
              <small class="form-text text-danger" v-for="error of v$.shoringInstalled.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="barricadesInstalled"
              id="excavation-permit-barricadesInstalled"
              data-cy="barricadesInstalled"
              :class="{ valid: !v$.barricadesInstalled.$invalid, invalid: v$.barricadesInstalled.$invalid }"
              v-model="v$.barricadesInstalled.$model"
              required
            />
            <label class="form-check-label" for="excavation-permit-barricadesInstalled">{{
              t$('ocmmsApp.excavationPermit.barricadesInstalled')
            }}</label>
            <div v-if="v$.barricadesInstalled.$anyDirty && v$.barricadesInstalled.$invalid">
              <small class="form-text text-danger" v-for="error of v$.barricadesInstalled.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="permitToDigObtained"
              id="excavation-permit-permitToDigObtained"
              data-cy="permitToDigObtained"
              :class="{ valid: !v$.permitToDigObtained.$invalid, invalid: v$.permitToDigObtained.$invalid }"
              v-model="v$.permitToDigObtained.$model"
              required
            />
            <label class="form-check-label" for="excavation-permit-permitToDigObtained">{{
              t$('ocmmsApp.excavationPermit.permitToDigObtained')
            }}</label>
            <div v-if="v$.permitToDigObtained.$anyDirty && v$.permitToDigObtained.$invalid">
              <small class="form-text text-danger" v-for="error of v$.permitToDigObtained.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="excavation-permit-createdBy">{{ t$('ocmmsApp.excavationPermit.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="excavation-permit-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="excavation-permit-createdDate">{{ t$('ocmmsApp.excavationPermit.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="excavation-permit-createdDate"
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
            <label class="form-control-label" for="excavation-permit-lastModifiedBy">{{
              t$('ocmmsApp.excavationPermit.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="excavation-permit-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="excavation-permit-lastModifiedDate">{{
              t$('ocmmsApp.excavationPermit.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="excavation-permit-lastModifiedDate"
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
            <label class="form-control-label" for="excavation-permit">{{ t$('ocmmsApp.excavationPermit.workPermit') }}</label>
            <select
              class="form-select"
              id="excavation-permit-workPermit"
              data-cy="workPermit"
              name="workPermit"
              v-model="excavationPermit.workPermit"
              required
            >
              <option v-if="!excavationPermit.workPermit" :value="null" selected></option>
              <option
                :value="
                  excavationPermit.workPermit && workPermitOption.id === excavationPermit.workPermit.id
                    ? excavationPermit.workPermit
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
          <button type="button" id="cancel-save" data-cy="entityCreateCancelButton" class="btn btn-secondary" @click="previousState()">
            <font-awesome-icon icon="ban"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.cancel') }}</span>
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
<script lang="ts" src="./excavation-permit-update.component.ts"></script>
