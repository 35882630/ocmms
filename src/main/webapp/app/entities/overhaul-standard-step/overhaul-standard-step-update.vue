<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.overhaulStandardStep.home.createOrEditLabel" data-cy="OverhaulStandardStepCreateUpdateHeading">
          {{ t$('ocmmsApp.overhaulStandardStep.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="overhaulStandardStep.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="overhaulStandardStep.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overhaul-standard-step-stepCode">{{
              t$('ocmmsApp.overhaulStandardStep.stepCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="stepCode"
              id="overhaul-standard-step-stepCode"
              data-cy="stepCode"
              :class="{ valid: !v$.stepCode.$invalid, invalid: v$.stepCode.$invalid }"
              v-model="v$.stepCode.$model"
              required
            />
            <div v-if="v$.stepCode.$anyDirty && v$.stepCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.stepCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overhaul-standard-step-sequenceNumber">{{
              t$('ocmmsApp.overhaulStandardStep.sequenceNumber')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="sequenceNumber"
              id="overhaul-standard-step-sequenceNumber"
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
            <label class="form-control-label" for="overhaul-standard-step-name">{{ t$('ocmmsApp.overhaulStandardStep.name') }}</label>
            <input
              type="text"
              class="form-control"
              name="name"
              id="overhaul-standard-step-name"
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
            <label class="form-control-label" for="overhaul-standard-step-description">{{
              t$('ocmmsApp.overhaulStandardStep.description')
            }}</label>
            <textarea
              class="form-control"
              name="description"
              id="overhaul-standard-step-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overhaul-standard-step-acceptanceCriteria">{{
              t$('ocmmsApp.overhaulStandardStep.acceptanceCriteria')
            }}</label>
            <textarea
              class="form-control"
              name="acceptanceCriteria"
              id="overhaul-standard-step-acceptanceCriteria"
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
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="mandatory"
              id="overhaul-standard-step-mandatory"
              data-cy="mandatory"
              :class="{ valid: !v$.mandatory.$invalid, invalid: v$.mandatory.$invalid }"
              v-model="v$.mandatory.$model"
              required
            />
            <label class="form-check-label" for="overhaul-standard-step-mandatory">{{
              t$('ocmmsApp.overhaulStandardStep.mandatory')
            }}</label>
            <div v-if="v$.mandatory.$anyDirty && v$.mandatory.$invalid">
              <small class="form-text text-danger" v-for="error of v$.mandatory.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overhaul-standard-step-estimatedDurationHours">{{
              t$('ocmmsApp.overhaulStandardStep.estimatedDurationHours')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="estimatedDurationHours"
              id="overhaul-standard-step-estimatedDurationHours"
              data-cy="estimatedDurationHours"
              :class="{ valid: !v$.estimatedDurationHours.$invalid, invalid: v$.estimatedDurationHours.$invalid }"
              v-model.number="v$.estimatedDurationHours.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overhaul-standard-step-createdBy">{{
              t$('ocmmsApp.overhaulStandardStep.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="overhaul-standard-step-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overhaul-standard-step-createdDate">{{
              t$('ocmmsApp.overhaulStandardStep.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="overhaul-standard-step-createdDate"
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
            <label class="form-control-label" for="overhaul-standard-step-lastModifiedBy">{{
              t$('ocmmsApp.overhaulStandardStep.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="overhaul-standard-step-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="overhaul-standard-step-lastModifiedDate">{{
              t$('ocmmsApp.overhaulStandardStep.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="overhaul-standard-step-lastModifiedDate"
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
            <label class="form-control-label" for="overhaul-standard-step">{{ t$('ocmmsApp.overhaulStandardStep.standard') }}</label>
            <select
              class="form-select"
              id="overhaul-standard-step-standard"
              data-cy="standard"
              name="standard"
              v-model="overhaulStandardStep.standard"
              required
            >
              <option v-if="!overhaulStandardStep.standard" :value="null" selected></option>
              <option
                :value="
                  overhaulStandardStep.standard && overhaulStandardOption.id === overhaulStandardStep.standard.id
                    ? overhaulStandardStep.standard
                    : overhaulStandardOption
                "
                v-for="overhaulStandardOption in overhaulStandards"
                :key="overhaulStandardOption.id"
              >
                {{ overhaulStandardOption.standardCode }}
              </option>
            </select>
          </div>
          <div v-if="v$.standard.$anyDirty && v$.standard.$invalid">
            <small class="form-text text-danger" v-for="error of v$.standard.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./overhaul-standard-step-update.component.ts"></script>
