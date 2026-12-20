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
            <label class="form-control-label" for="cost-center-createdBy">{{ t$('ocmmsApp.costCenter.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="cost-center-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="cost-center-createdDate">{{ t$('ocmmsApp.costCenter.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="cost-center-createdDate"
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
            <label class="form-control-label" for="cost-center-lastModifiedBy">{{ t$('ocmmsApp.costCenter.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="cost-center-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="cost-center-lastModifiedDate">{{ t$('ocmmsApp.costCenter.lastModifiedDate') }}</label>
            <div class="d-flex">
              <input
                id="cost-center-lastModifiedDate"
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
                {{ organizationOption.orgName }}
              </option>
            </select>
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
<script lang="ts" src="./cost-center-update.component.ts"></script>
