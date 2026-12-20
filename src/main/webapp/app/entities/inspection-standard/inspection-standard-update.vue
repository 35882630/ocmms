<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.inspectionStandard.home.createOrEditLabel" data-cy="InspectionStandardCreateUpdateHeading">
          {{ t$('ocmmsApp.inspectionStandard.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="inspectionStandard.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="inspectionStandard.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="inspection-standard-standardCode">{{
              t$('ocmmsApp.inspectionStandard.standardCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="standardCode"
              id="inspection-standard-standardCode"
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
            <label class="form-control-label" for="inspection-standard-name">{{ t$('ocmmsApp.inspectionStandard.name') }}</label>
            <input
              type="text"
              class="form-control"
              name="name"
              id="inspection-standard-name"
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
            <label class="form-control-label" for="inspection-standard-version">{{ t$('ocmmsApp.inspectionStandard.version') }}</label>
            <input
              type="number"
              class="form-control"
              name="version"
              id="inspection-standard-version"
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
            <label class="form-control-label" for="inspection-standard-status">{{ t$('ocmmsApp.inspectionStandard.status') }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="inspection-standard-status"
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
            <label class="form-control-label" for="inspection-standard-description">{{
              t$('ocmmsApp.inspectionStandard.description')
            }}</label>
            <textarea
              class="form-control"
              name="description"
              id="inspection-standard-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="inspection-standard-frequencyValue">{{
              t$('ocmmsApp.inspectionStandard.frequencyValue')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="frequencyValue"
              id="inspection-standard-frequencyValue"
              data-cy="frequencyValue"
              :class="{ valid: !v$.frequencyValue.$invalid, invalid: v$.frequencyValue.$invalid }"
              v-model.number="v$.frequencyValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="inspection-standard-frequencyUnit">{{
              t$('ocmmsApp.inspectionStandard.frequencyUnit')
            }}</label>
            <select
              class="form-select"
              name="frequencyUnit"
              :class="{ valid: !v$.frequencyUnit.$invalid, invalid: v$.frequencyUnit.$invalid }"
              v-model="v$.frequencyUnit.$model"
              id="inspection-standard-frequencyUnit"
              data-cy="frequencyUnit"
            >
              <option
                v-for="maintenanceIntervalUnit in maintenanceIntervalUnitValues"
                :key="maintenanceIntervalUnit"
                :value="maintenanceIntervalUnit"
                :label="t$('ocmmsApp.MaintenanceIntervalUnit.' + maintenanceIntervalUnit)"
              >
                {{ maintenanceIntervalUnit }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="inspection-standard-validFrom">{{ t$('ocmmsApp.inspectionStandard.validFrom') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="inspection-standard-validFrom"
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
                id="inspection-standard-validFrom"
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
            <label class="form-control-label" for="inspection-standard-validTo">{{ t$('ocmmsApp.inspectionStandard.validTo') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="inspection-standard-validTo"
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
                id="inspection-standard-validTo"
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
            <label class="form-control-label" for="inspection-standard-approvedAt">{{
              t$('ocmmsApp.inspectionStandard.approvedAt')
            }}</label>
            <div class="d-flex">
              <input
                id="inspection-standard-approvedAt"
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
            <label class="form-control-label" for="inspection-standard-notes">{{ t$('ocmmsApp.inspectionStandard.notes') }}</label>
            <textarea
              class="form-control"
              name="notes"
              id="inspection-standard-notes"
              data-cy="notes"
              :class="{ valid: !v$.notes.$invalid, invalid: v$.notes.$invalid }"
              v-model="v$.notes.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="inspection-standard-createdBy">{{ t$('ocmmsApp.inspectionStandard.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="inspection-standard-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="inspection-standard-createdDate">{{
              t$('ocmmsApp.inspectionStandard.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="inspection-standard-createdDate"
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
            <label class="form-control-label" for="inspection-standard-lastModifiedBy">{{
              t$('ocmmsApp.inspectionStandard.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="inspection-standard-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="inspection-standard-lastModifiedDate">{{
              t$('ocmmsApp.inspectionStandard.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="inspection-standard-lastModifiedDate"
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
<script lang="ts" src="./inspection-standard-update.component.ts"></script>
