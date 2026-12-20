<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.workAtHeightPermit.home.createOrEditLabel" data-cy="WorkAtHeightPermitCreateUpdateHeading">
          {{ t$('ocmmsApp.workAtHeightPermit.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="workAtHeightPermit.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="workAtHeightPermit.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-at-height-permit-workHeightMeters">{{
              t$('ocmmsApp.workAtHeightPermit.workHeightMeters')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="workHeightMeters"
              id="work-at-height-permit-workHeightMeters"
              data-cy="workHeightMeters"
              :class="{ valid: !v$.workHeightMeters.$invalid, invalid: v$.workHeightMeters.$invalid }"
              v-model.number="v$.workHeightMeters.$model"
              required
            />
            <div v-if="v$.workHeightMeters.$anyDirty && v$.workHeightMeters.$invalid">
              <small class="form-text text-danger" v-for="error of v$.workHeightMeters.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="fallProtectionRequired"
              id="work-at-height-permit-fallProtectionRequired"
              data-cy="fallProtectionRequired"
              :class="{ valid: !v$.fallProtectionRequired.$invalid, invalid: v$.fallProtectionRequired.$invalid }"
              v-model="v$.fallProtectionRequired.$model"
              required
            />
            <label class="form-check-label" for="work-at-height-permit-fallProtectionRequired">{{
              t$('ocmmsApp.workAtHeightPermit.fallProtectionRequired')
            }}</label>
            <div v-if="v$.fallProtectionRequired.$anyDirty && v$.fallProtectionRequired.$invalid">
              <small class="form-text text-danger" v-for="error of v$.fallProtectionRequired.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="fallProtectionInspected"
              id="work-at-height-permit-fallProtectionInspected"
              data-cy="fallProtectionInspected"
              :class="{ valid: !v$.fallProtectionInspected.$invalid, invalid: v$.fallProtectionInspected.$invalid }"
              v-model="v$.fallProtectionInspected.$model"
              required
            />
            <label class="form-check-label" for="work-at-height-permit-fallProtectionInspected">{{
              t$('ocmmsApp.workAtHeightPermit.fallProtectionInspected')
            }}</label>
            <div v-if="v$.fallProtectionInspected.$anyDirty && v$.fallProtectionInspected.$invalid">
              <small class="form-text text-danger" v-for="error of v$.fallProtectionInspected.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="scaffoldUsed"
              id="work-at-height-permit-scaffoldUsed"
              data-cy="scaffoldUsed"
              :class="{ valid: !v$.scaffoldUsed.$invalid, invalid: v$.scaffoldUsed.$invalid }"
              v-model="v$.scaffoldUsed.$model"
              required
            />
            <label class="form-check-label" for="work-at-height-permit-scaffoldUsed">{{
              t$('ocmmsApp.workAtHeightPermit.scaffoldUsed')
            }}</label>
            <div v-if="v$.scaffoldUsed.$anyDirty && v$.scaffoldUsed.$invalid">
              <small class="form-text text-danger" v-for="error of v$.scaffoldUsed.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="scaffoldInspectionValid"
              id="work-at-height-permit-scaffoldInspectionValid"
              data-cy="scaffoldInspectionValid"
              :class="{ valid: !v$.scaffoldInspectionValid.$invalid, invalid: v$.scaffoldInspectionValid.$invalid }"
              v-model="v$.scaffoldInspectionValid.$model"
              required
            />
            <label class="form-check-label" for="work-at-height-permit-scaffoldInspectionValid">{{
              t$('ocmmsApp.workAtHeightPermit.scaffoldInspectionValid')
            }}</label>
            <div v-if="v$.scaffoldInspectionValid.$anyDirty && v$.scaffoldInspectionValid.$invalid">
              <small class="form-text text-danger" v-for="error of v$.scaffoldInspectionValid.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-at-height-permit-rescuePlan">{{
              t$('ocmmsApp.workAtHeightPermit.rescuePlan')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="rescuePlan"
              id="work-at-height-permit-rescuePlan"
              data-cy="rescuePlan"
              :class="{ valid: !v$.rescuePlan.$invalid, invalid: v$.rescuePlan.$invalid }"
              v-model="v$.rescuePlan.$model"
              required
            />
            <div v-if="v$.rescuePlan.$anyDirty && v$.rescuePlan.$invalid">
              <small class="form-text text-danger" v-for="error of v$.rescuePlan.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-at-height-permit-createdBy">{{
              t$('ocmmsApp.workAtHeightPermit.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="work-at-height-permit-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-at-height-permit-createdDate">{{
              t$('ocmmsApp.workAtHeightPermit.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="work-at-height-permit-createdDate"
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
            <label class="form-control-label" for="work-at-height-permit-lastModifiedBy">{{
              t$('ocmmsApp.workAtHeightPermit.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="work-at-height-permit-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-at-height-permit-lastModifiedDate">{{
              t$('ocmmsApp.workAtHeightPermit.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="work-at-height-permit-lastModifiedDate"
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
            <label class="form-control-label" for="work-at-height-permit">{{ t$('ocmmsApp.workAtHeightPermit.workPermit') }}</label>
            <select
              class="form-select"
              id="work-at-height-permit-workPermit"
              data-cy="workPermit"
              name="workPermit"
              v-model="workAtHeightPermit.workPermit"
              required
            >
              <option v-if="!workAtHeightPermit.workPermit" :value="null" selected></option>
              <option
                :value="
                  workAtHeightPermit.workPermit && workPermitOption.id === workAtHeightPermit.workPermit.id
                    ? workAtHeightPermit.workPermit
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
<script lang="ts" src="./work-at-height-permit-update.component.ts"></script>
