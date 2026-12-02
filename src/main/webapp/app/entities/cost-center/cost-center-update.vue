<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.costCenter.home.createOrEditLabel" data-cy="CostCenterCreateUpdateHeading">
          {{ t$('ocmmsApp.costCenter.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="costCenter.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="costCenter.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="cost-center-code">{{ t$('ocmmsApp.costCenter.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="cost-center-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
              required
            />
            <div v-if="v$.code.$anyDirty && v$.code.$invalid">
              <small class="form-text text-danger" v-for="error of v$.code.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="cost-center-description">{{ t$('ocmmsApp.costCenter.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="cost-center-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="cost-center">{{ t$('ocmmsApp.costCenter.organization') }}</label>
            <select
              class="form-select"
              id="cost-center-organization"
              data-cy="organization"
              name="organization"
              v-model="costCenter.organization"
            >
              <option :value="null"></option>
              <option
                :value="
                  costCenter.organization && organizationOption.id === costCenter.organization.id
                    ? costCenter.organization
                    : organizationOption
                "
                v-for="organizationOption in organizations"
                :key="organizationOption.id"
              >
                {{ organizationOption.description }}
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
<script lang="ts" src="./cost-center-update.component.ts"></script>
