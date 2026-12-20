<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.overhaulStandard.home.createOrEditLabel" data-cy="OverhaulStandardCreateUpdateHeading">
          {{ t$('ocmmsApp.overhaulStandard.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="overhaulStandard.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="overhaulStandard.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overhaul-standard-standardCode">{{
              t$('ocmmsApp.overhaulStandard.standardCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="standardCode"
              id="overhaul-standard-standardCode"
              data-cy="standardCode"
              :class="{ valid: !v$.standardCode.$invalid, invalid: v$.standardCode.$invalid }"
              v-model="v$.standardCode.$model"
              required
            />
            <div v-if="v$.standardCode.$anyDirty && v$.standardCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.standardCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overhaul-standard-name">{{ t$('ocmmsApp.overhaulStandard.name') }}</label>
            <input
              type="text"
              class="form-control"
              name="name"
              id="overhaul-standard-name"
              data-cy="name"
              :class="{ valid: !v$.name.$invalid, invalid: v$.name.$invalid }"
              v-model="v$.name.$model"
              required
            />
            <div v-if="v$.name.$anyDirty && v$.name.$invalid">
              <small class="form-text text-danger" v-for="error of v$.name.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overhaul-standard-version">{{ t$('ocmmsApp.overhaulStandard.version') }}</label>
            <input
              type="number"
              class="form-control"
              name="version"
              id="overhaul-standard-version"
              data-cy="version"
              :class="{ valid: !v$.version.$invalid, invalid: v$.version.$invalid }"
              v-model.number="v$.version.$model"
              required
            />
            <div v-if="v$.version.$anyDirty && v$.version.$invalid">
              <small class="form-text text-danger" v-for="error of v$.version.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overhaul-standard-status">{{ t$('ocmmsApp.overhaulStandard.status') }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="overhaul-standard-status"
              data-cy="status"
              required
            >
              <option
                v-for="maintenanceStandardStatus in maintenanceStandardStatusValues"
                :key="maintenanceStandardStatus"
                :value="maintenanceStandardStatus"
                :label="t$('ocmmsApp.MaintenanceStandardStatus.' + maintenanceStandardStatus)"
              >
                {{ maintenanceStandardStatus }}
              </option>
            </select>
            <div v-if="v$.status.$anyDirty && v$.status.$invalid">
              <small class="form-text text-danger" v-for="error of v$.status.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overhaul-standard-scope">{{ t$('ocmmsApp.overhaulStandard.scope') }}</label>
            <textarea
              class="form-control"
              name="scope"
              id="overhaul-standard-scope"
              data-cy="scope"
              :class="{ valid: !v$.scope.$invalid, invalid: v$.scope.$invalid }"
              v-model="v$.scope.$model"
              required
            ></textarea>
            <div v-if="v$.scope.$anyDirty && v$.scope.$invalid">
              <small class="form-text text-danger" v-for="error of v$.scope.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overhaul-standard-acceptanceCriteria">{{
              t$('ocmmsApp.overhaulStandard.acceptanceCriteria')
            }}</label>
            <textarea
              class="form-control"
              name="acceptanceCriteria"
              id="overhaul-standard-acceptanceCriteria"
              data-cy="acceptanceCriteria"
              :class="{ valid: !v$.acceptanceCriteria.$invalid, invalid: v$.acceptanceCriteria.$invalid }"
              v-model="v$.acceptanceCriteria.$model"
              required
            ></textarea>
            <div v-if="v$.acceptanceCriteria.$anyDirty && v$.acceptanceCriteria.$invalid">
              <small class="form-text text-danger" v-for="error of v$.acceptanceCriteria.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overhaul-standard-safetyRequirements">{{
              t$('ocmmsApp.overhaulStandard.safetyRequirements')
            }}</label>
            <textarea
              class="form-control"
              name="safetyRequirements"
              id="overhaul-standard-safetyRequirements"
              data-cy="safetyRequirements"
              :class="{ valid: !v$.safetyRequirements.$invalid, invalid: v$.safetyRequirements.$invalid }"
              v-model="v$.safetyRequirements.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overhaul-standard-estimatedDurationHours">{{
              t$('ocmmsApp.overhaulStandard.estimatedDurationHours')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="estimatedDurationHours"
              id="overhaul-standard-estimatedDurationHours"
              data-cy="estimatedDurationHours"
              :class="{ valid: !v$.estimatedDurationHours.$invalid, invalid: v$.estimatedDurationHours.$invalid }"
              v-model.number="v$.estimatedDurationHours.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overhaul-standard-validFrom">{{ t$('ocmmsApp.overhaulStandard.validFrom') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="overhaul-standard-validFrom"
                  v-model="v$.validFrom.$model"
                  name="validFrom"
                  class="form-control"
                  :locale="currentLanguage"
                  button-only
                  today-button
                  reset-button
                  close-button
                >
                </b-form-datepicker>
              </b-input-group-prepend>
              <b-form-input
                id="overhaul-standard-validFrom"
                data-cy="validFrom"
                type="text"
                class="form-control"
                name="validFrom"
                :class="{ valid: !v$.validFrom.$invalid, invalid: v$.validFrom.$invalid }"
                v-model="v$.validFrom.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overhaul-standard-validTo">{{ t$('ocmmsApp.overhaulStandard.validTo') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="overhaul-standard-validTo"
                  v-model="v$.validTo.$model"
                  name="validTo"
                  class="form-control"
                  :locale="currentLanguage"
                  button-only
                  today-button
                  reset-button
                  close-button
                >
                </b-form-datepicker>
              </b-input-group-prepend>
              <b-form-input
                id="overhaul-standard-validTo"
                data-cy="validTo"
                type="text"
                class="form-control"
                name="validTo"
                :class="{ valid: !v$.validTo.$invalid, invalid: v$.validTo.$invalid }"
                v-model="v$.validTo.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overhaul-standard-approvedAt">{{ t$('ocmmsApp.overhaulStandard.approvedAt') }}</label>
            <div class="d-flex">
              <input
                id="overhaul-standard-approvedAt"
                data-cy="approvedAt"
                type="datetime-local"
                class="form-control"
                name="approvedAt"
                :class="{ valid: !v$.approvedAt.$invalid, invalid: v$.approvedAt.$invalid }"
                :value="convertDateTimeFromServer(v$.approvedAt.$model)"
                @change="updateZonedDateTimeField('approvedAt', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overhaul-standard-notes">{{ t$('ocmmsApp.overhaulStandard.notes') }}</label>
            <textarea
              class="form-control"
              name="notes"
              id="overhaul-standard-notes"
              data-cy="notes"
              :class="{ valid: !v$.notes.$invalid, invalid: v$.notes.$invalid }"
              v-model="v$.notes.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overhaul-standard-createdBy">{{ t$('ocmmsApp.overhaulStandard.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="overhaul-standard-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overhaul-standard-createdDate">{{ t$('ocmmsApp.overhaulStandard.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="overhaul-standard-createdDate"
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
            <label class="form-control-label" for="overhaul-standard-lastModifiedBy">{{
              t$('ocmmsApp.overhaulStandard.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="overhaul-standard-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overhaul-standard-lastModifiedDate">{{
              t$('ocmmsApp.overhaulStandard.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="overhaul-standard-lastModifiedDate"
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
<script lang="ts" src="./overhaul-standard-update.component.ts"></script>
