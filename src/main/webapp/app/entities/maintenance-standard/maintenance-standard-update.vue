<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.maintenanceStandard.home.createOrEditLabel" data-cy="MaintenanceStandardCreateUpdateHeading">
          {{ t$('ocmmsApp.maintenanceStandard.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="maintenanceStandard.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="maintenanceStandard.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-standard-standardCode">{{
              t$('ocmmsApp.maintenanceStandard.standardCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="standardCode"
              id="maintenance-standard-standardCode"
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
            <label class="form-control-label" for="maintenance-standard-name">{{ t$('ocmmsApp.maintenanceStandard.name') }}</label>
            <input
              type="text"
              class="form-control"
              name="name"
              id="maintenance-standard-name"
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
            <label class="form-control-label" for="maintenance-standard-version">{{ t$('ocmmsApp.maintenanceStandard.version') }}</label>
            <input
              type="number"
              class="form-control"
              name="version"
              id="maintenance-standard-version"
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
            <label class="form-control-label" for="maintenance-standard-strategy">{{ t$('ocmmsApp.maintenanceStandard.strategy') }}</label>
            <select
              class="form-select"
              name="strategy"
              :class="{ valid: !v$.strategy.$invalid, invalid: v$.strategy.$invalid }"
              v-model="v$.strategy.$model"
              id="maintenance-standard-strategy"
              data-cy="strategy"
              required
            >
              <option
                v-for="maintenanceStrategy in maintenanceStrategyValues"
                :key="maintenanceStrategy"
                :value="maintenanceStrategy"
                :label="t$('ocmmsApp.MaintenanceStrategy.' + maintenanceStrategy)"
              >
                {{ maintenanceStrategy }}
              </option>
            </select>
            <div v-if="v$.strategy.$anyDirty && v$.strategy.$invalid">
              <small class="form-text text-danger" v-for="error of v$.strategy.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-standard-status">{{ t$('ocmmsApp.maintenanceStandard.status') }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="maintenance-standard-status"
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
            <label class="form-control-label" for="maintenance-standard-description">{{
              t$('ocmmsApp.maintenanceStandard.description')
            }}</label>
            <textarea
              class="form-control"
              name="description"
              id="maintenance-standard-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-standard-intervalValue">{{
              t$('ocmmsApp.maintenanceStandard.intervalValue')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="intervalValue"
              id="maintenance-standard-intervalValue"
              data-cy="intervalValue"
              :class="{ valid: !v$.intervalValue.$invalid, invalid: v$.intervalValue.$invalid }"
              v-model.number="v$.intervalValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-standard-intervalUnit">{{
              t$('ocmmsApp.maintenanceStandard.intervalUnit')
            }}</label>
            <select
              class="form-select"
              name="intervalUnit"
              :class="{ valid: !v$.intervalUnit.$invalid, invalid: v$.intervalUnit.$invalid }"
              v-model="v$.intervalUnit.$model"
              id="maintenance-standard-intervalUnit"
              data-cy="intervalUnit"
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
            <label class="form-control-label" for="maintenance-standard-recommendedAction">{{
              t$('ocmmsApp.maintenanceStandard.recommendedAction')
            }}</label>
            <textarea
              class="form-control"
              name="recommendedAction"
              id="maintenance-standard-recommendedAction"
              data-cy="recommendedAction"
              :class="{ valid: !v$.recommendedAction.$invalid, invalid: v$.recommendedAction.$invalid }"
              v-model="v$.recommendedAction.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-standard-validFrom">{{
              t$('ocmmsApp.maintenanceStandard.validFrom')
            }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="maintenance-standard-validFrom"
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
                id="maintenance-standard-validFrom"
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
            <label class="form-control-label" for="maintenance-standard-validTo">{{ t$('ocmmsApp.maintenanceStandard.validTo') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="maintenance-standard-validTo"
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
                id="maintenance-standard-validTo"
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
            <label class="form-control-label" for="maintenance-standard-approvedAt">{{
              t$('ocmmsApp.maintenanceStandard.approvedAt')
            }}</label>
            <div class="d-flex">
              <input
                id="maintenance-standard-approvedAt"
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
            <label class="form-control-label" for="maintenance-standard-notes">{{ t$('ocmmsApp.maintenanceStandard.notes') }}</label>
            <textarea
              class="form-control"
              name="notes"
              id="maintenance-standard-notes"
              data-cy="notes"
              :class="{ valid: !v$.notes.$invalid, invalid: v$.notes.$invalid }"
              v-model="v$.notes.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-standard-createdBy">{{
              t$('ocmmsApp.maintenanceStandard.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="maintenance-standard-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-standard-createdDate">{{
              t$('ocmmsApp.maintenanceStandard.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="maintenance-standard-createdDate"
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
            <label class="form-control-label" for="maintenance-standard-lastModifiedBy">{{
              t$('ocmmsApp.maintenanceStandard.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="maintenance-standard-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-standard-lastModifiedDate">{{
              t$('ocmmsApp.maintenanceStandard.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="maintenance-standard-lastModifiedDate"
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
<script lang="ts" src="./maintenance-standard-update.component.ts"></script>
