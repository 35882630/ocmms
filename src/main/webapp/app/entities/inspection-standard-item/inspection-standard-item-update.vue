<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.inspectionStandardItem.home.createOrEditLabel" data-cy="InspectionStandardItemCreateUpdateHeading">
          {{ t$('ocmmsApp.inspectionStandardItem.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="inspectionStandardItem.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="inspectionStandardItem.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="inspection-standard-item-itemCode">{{
              t$('ocmmsApp.inspectionStandardItem.itemCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="itemCode"
              id="inspection-standard-item-itemCode"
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
            <label class="form-control-label" for="inspection-standard-item-itemName">{{
              t$('ocmmsApp.inspectionStandardItem.itemName')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="itemName"
              id="inspection-standard-item-itemName"
              data-cy="itemName"
              :class="{ valid: !v$.itemName.$invalid, invalid: v$.itemName.$invalid }"
              v-model="v$.itemName.$model"
              required
            />
            <div v-if="v$.itemName.$anyDirty && v$.itemName.$invalid">
              <small class="form-text text-danger" v-for="error of v$.itemName.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="inspection-standard-item-inspectionPoint">{{
              t$('ocmmsApp.inspectionStandardItem.inspectionPoint')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="inspectionPoint"
              id="inspection-standard-item-inspectionPoint"
              data-cy="inspectionPoint"
              :class="{ valid: !v$.inspectionPoint.$invalid, invalid: v$.inspectionPoint.$invalid }"
              v-model="v$.inspectionPoint.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="inspection-standard-item-inspectionMethod">{{
              t$('ocmmsApp.inspectionStandardItem.inspectionMethod')
            }}</label>
            <select
              class="form-select"
              name="inspectionMethod"
              :class="{ valid: !v$.inspectionMethod.$invalid, invalid: v$.inspectionMethod.$invalid }"
              v-model="v$.inspectionMethod.$model"
              id="inspection-standard-item-inspectionMethod"
              data-cy="inspectionMethod"
              required
            >
              <option
                v-for="inspectionMethod in inspectionMethodValues"
                :key="inspectionMethod"
                :value="inspectionMethod"
                :label="t$('ocmmsApp.InspectionMethod.' + inspectionMethod)"
              >
                {{ inspectionMethod }}
              </option>
            </select>
            <div v-if="v$.inspectionMethod.$anyDirty && v$.inspectionMethod.$invalid">
              <small class="form-text text-danger" v-for="error of v$.inspectionMethod.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="inspection-standard-item-acceptanceCriteria">{{
              t$('ocmmsApp.inspectionStandardItem.acceptanceCriteria')
            }}</label>
            <textarea
              class="form-control"
              name="acceptanceCriteria"
              id="inspection-standard-item-acceptanceCriteria"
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
            <label class="form-control-label" for="inspection-standard-item-unit">{{ t$('ocmmsApp.inspectionStandardItem.unit') }}</label>
            <input
              type="text"
              class="form-control"
              name="unit"
              id="inspection-standard-item-unit"
              data-cy="unit"
              :class="{ valid: !v$.unit.$invalid, invalid: v$.unit.$invalid }"
              v-model="v$.unit.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="inspection-standard-item-lowerLimit">{{
              t$('ocmmsApp.inspectionStandardItem.lowerLimit')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="lowerLimit"
              id="inspection-standard-item-lowerLimit"
              data-cy="lowerLimit"
              :class="{ valid: !v$.lowerLimit.$invalid, invalid: v$.lowerLimit.$invalid }"
              v-model.number="v$.lowerLimit.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="inspection-standard-item-upperLimit">{{
              t$('ocmmsApp.inspectionStandardItem.upperLimit')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="upperLimit"
              id="inspection-standard-item-upperLimit"
              data-cy="upperLimit"
              :class="{ valid: !v$.upperLimit.$invalid, invalid: v$.upperLimit.$invalid }"
              v-model.number="v$.upperLimit.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="inspection-standard-item-sequenceNumber">{{
              t$('ocmmsApp.inspectionStandardItem.sequenceNumber')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="sequenceNumber"
              id="inspection-standard-item-sequenceNumber"
              data-cy="sequenceNumber"
              :class="{ valid: !v$.sequenceNumber.$invalid, invalid: v$.sequenceNumber.$invalid }"
              v-model.number="v$.sequenceNumber.$model"
              required
            />
            <div v-if="v$.sequenceNumber.$anyDirty && v$.sequenceNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.sequenceNumber.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="mandatory"
              id="inspection-standard-item-mandatory"
              data-cy="mandatory"
              :class="{ valid: !v$.mandatory.$invalid, invalid: v$.mandatory.$invalid }"
              v-model="v$.mandatory.$model"
              required
            />
            <label class="form-check-label" for="inspection-standard-item-mandatory">{{
              t$('ocmmsApp.inspectionStandardItem.mandatory')
            }}</label>
            <div v-if="v$.mandatory.$anyDirty && v$.mandatory.$invalid">
              <small class="form-text text-danger" v-for="error of v$.mandatory.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="inspection-standard-item-createdBy">{{
              t$('ocmmsApp.inspectionStandardItem.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="inspection-standard-item-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="inspection-standard-item-createdDate">{{
              t$('ocmmsApp.inspectionStandardItem.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="inspection-standard-item-createdDate"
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
            <label class="form-control-label" for="inspection-standard-item-lastModifiedBy">{{
              t$('ocmmsApp.inspectionStandardItem.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="inspection-standard-item-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="inspection-standard-item-lastModifiedDate">{{
              t$('ocmmsApp.inspectionStandardItem.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="inspection-standard-item-lastModifiedDate"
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
            <label class="form-control-label" for="inspection-standard-item">{{ t$('ocmmsApp.inspectionStandardItem.standard') }}</label>
            <select
              class="form-select"
              id="inspection-standard-item-standard"
              data-cy="standard"
              name="standard"
              v-model="inspectionStandardItem.standard"
              required
            >
              <option v-if="!inspectionStandardItem.standard" :value="null" selected></option>
              <option
                :value="
                  inspectionStandardItem.standard && inspectionStandardOption.id === inspectionStandardItem.standard.id
                    ? inspectionStandardItem.standard
                    : inspectionStandardOption
                "
                v-for="inspectionStandardOption in inspectionStandards"
                :key="inspectionStandardOption.id"
              >
                {{ inspectionStandardOption.standardCode }}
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
<script lang="ts" src="./inspection-standard-item-update.component.ts"></script>
