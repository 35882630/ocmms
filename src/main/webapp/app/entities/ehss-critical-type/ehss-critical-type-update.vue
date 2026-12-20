<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.ehssCriticalType.home.createOrEditLabel" data-cy="EhssCriticalTypeCreateUpdateHeading">
          {{ t$('ocmmsApp.ehssCriticalType.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="ehssCriticalType.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="ehssCriticalType.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ehss-critical-type-code">{{ t$('ocmmsApp.ehssCriticalType.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="ehss-critical-type-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
            />
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="root"
              id="ehss-critical-type-root"
              data-cy="root"
              :class="{ valid: !v$.root.$invalid, invalid: v$.root.$invalid }"
              v-model="v$.root.$model"
            />
            <label class="form-check-label" for="ehss-critical-type-root">{{ t$('ocmmsApp.ehssCriticalType.root') }}</label>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ehss-critical-type-description">{{ t$('ocmmsApp.ehssCriticalType.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="ehss-critical-type-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ehss-critical-type-riskMatrix">{{ t$('ocmmsApp.ehssCriticalType.riskMatrix') }}</label>
            <input
              type="text"
              class="form-control"
              name="riskMatrix"
              id="ehss-critical-type-riskMatrix"
              data-cy="riskMatrix"
              :class="{ valid: !v$.riskMatrix.$invalid, invalid: v$.riskMatrix.$invalid }"
              v-model="v$.riskMatrix.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ehss-critical-type-memo">{{ t$('ocmmsApp.ehssCriticalType.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="ehss-critical-type-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ehss-critical-type-createdBy">{{ t$('ocmmsApp.ehssCriticalType.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="ehss-critical-type-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ehss-critical-type-createdDate">{{ t$('ocmmsApp.ehssCriticalType.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="ehss-critical-type-createdDate"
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
            <label class="form-control-label" for="ehss-critical-type-lastModifiedBy">{{
              t$('ocmmsApp.ehssCriticalType.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="ehss-critical-type-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ehss-critical-type-lastModifiedDate">{{
              t$('ocmmsApp.ehssCriticalType.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="ehss-critical-type-lastModifiedDate"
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
            <label class="form-control-label" for="ehss-critical-type">{{ t$('ocmmsApp.ehssCriticalType.parentCriticalType') }}</label>
            <select
              class="form-select"
              id="ehss-critical-type-parentCriticalType"
              data-cy="parentCriticalType"
              name="parentCriticalType"
              v-model="ehssCriticalType.parentCriticalType"
            >
              <option :value="null"></option>
              <option
                :value="
                  ehssCriticalType.parentCriticalType && ehssCriticalTypeOption.id === ehssCriticalType.parentCriticalType.id
                    ? ehssCriticalType.parentCriticalType
                    : ehssCriticalTypeOption
                "
                v-for="ehssCriticalTypeOption in ehssCriticalTypes"
                :key="ehssCriticalTypeOption.id"
              >
                {{ ehssCriticalTypeOption.description }}
              </option>
            </select>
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
<script lang="ts" src="./ehss-critical-type-update.component.ts"></script>
