<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.maintenanceStandardItem.home.createOrEditLabel" data-cy="MaintenanceStandardItemCreateUpdateHeading">
          {{ t$('ocmmsApp.maintenanceStandardItem.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="maintenanceStandardItem.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="maintenanceStandardItem.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-standard-item-itemCode">{{
              t$('ocmmsApp.maintenanceStandardItem.itemCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="itemCode"
              id="maintenance-standard-item-itemCode"
              data-cy="itemCode"
              :class="{ valid: !v$.itemCode.$invalid, invalid: v$.itemCode.$invalid }"
              v-model="v$.itemCode.$model"
              required
            />
            <div v-if="v$.itemCode.$anyDirty && v$.itemCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.itemCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-standard-item-sequenceNumber">{{
              t$('ocmmsApp.maintenanceStandardItem.sequenceNumber')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="sequenceNumber"
              id="maintenance-standard-item-sequenceNumber"
              data-cy="sequenceNumber"
              :class="{ valid: !v$.sequenceNumber.$invalid, invalid: v$.sequenceNumber.$invalid }"
              v-model.number="v$.sequenceNumber.$model"
              required
            />
            <div v-if="v$.sequenceNumber.$anyDirty && v$.sequenceNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.sequenceNumber.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-standard-item-action">{{
              t$('ocmmsApp.maintenanceStandardItem.action')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="action"
              id="maintenance-standard-item-action"
              data-cy="action"
              :class="{ valid: !v$.action.$invalid, invalid: v$.action.$invalid }"
              v-model="v$.action.$model"
              required
            />
            <div v-if="v$.action.$anyDirty && v$.action.$invalid">
              <small class="form-text text-danger" v-for="error of v$.action.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-standard-item-acceptanceCriteria">{{
              t$('ocmmsApp.maintenanceStandardItem.acceptanceCriteria')
            }}</label>
            <textarea
              class="form-control"
              name="acceptanceCriteria"
              id="maintenance-standard-item-acceptanceCriteria"
              data-cy="acceptanceCriteria"
              :class="{ valid: !v$.acceptanceCriteria.$invalid, invalid: v$.acceptanceCriteria.$invalid }"
              v-model="v$.acceptanceCriteria.$model"
            ></textarea>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="mandatory"
              id="maintenance-standard-item-mandatory"
              data-cy="mandatory"
              :class="{ valid: !v$.mandatory.$invalid, invalid: v$.mandatory.$invalid }"
              v-model="v$.mandatory.$model"
              required
            />
            <label class="form-check-label" for="maintenance-standard-item-mandatory">{{
              t$('ocmmsApp.maintenanceStandardItem.mandatory')
            }}</label>
            <div v-if="v$.mandatory.$anyDirty && v$.mandatory.$invalid">
              <small class="form-text text-danger" v-for="error of v$.mandatory.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-standard-item-estimatedDurationHours">{{
              t$('ocmmsApp.maintenanceStandardItem.estimatedDurationHours')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="estimatedDurationHours"
              id="maintenance-standard-item-estimatedDurationHours"
              data-cy="estimatedDurationHours"
              :class="{ valid: !v$.estimatedDurationHours.$invalid, invalid: v$.estimatedDurationHours.$invalid }"
              v-model.number="v$.estimatedDurationHours.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-standard-item-createdBy">{{
              t$('ocmmsApp.maintenanceStandardItem.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="maintenance-standard-item-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-standard-item-createdDate">{{
              t$('ocmmsApp.maintenanceStandardItem.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="maintenance-standard-item-createdDate"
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
            <label class="form-control-label" for="maintenance-standard-item-lastModifiedBy">{{
              t$('ocmmsApp.maintenanceStandardItem.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="maintenance-standard-item-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-standard-item-lastModifiedDate">{{
              t$('ocmmsApp.maintenanceStandardItem.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="maintenance-standard-item-lastModifiedDate"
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
            <label class="form-control-label" for="maintenance-standard-item">{{ t$('ocmmsApp.maintenanceStandardItem.standard') }}</label>
            <select
              class="form-select"
              id="maintenance-standard-item-standard"
              data-cy="standard"
              name="standard"
              v-model="maintenanceStandardItem.standard"
              required
            >
              <option v-if="!maintenanceStandardItem.standard" :value="null" selected></option>
              <option
                :value="
                  maintenanceStandardItem.standard && maintenanceStandardOption.id === maintenanceStandardItem.standard.id
                    ? maintenanceStandardItem.standard
                    : maintenanceStandardOption
                "
                v-for="maintenanceStandardOption in maintenanceStandards"
                :key="maintenanceStandardOption.id"
              >
                {{ maintenanceStandardOption.standardCode }}
              </option>
            </select>
          </div>
          <div v-if="v$.standard.$anyDirty && v$.standard.$invalid">
            <small class="form-text text-danger" v-for="error of v$.standard.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./maintenance-standard-item-update.component.ts"></script>
