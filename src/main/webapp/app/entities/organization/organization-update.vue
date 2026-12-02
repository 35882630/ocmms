<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.organization.home.createOrEditLabel" data-cy="OrganizationCreateUpdateHeading">
          {{ t$('ocmmsApp.organization.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="organization.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="organization.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization-code">{{ t$('ocmmsApp.organization.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="organization-code"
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
            <label class="form-control-label" for="organization-description">{{ t$('ocmmsApp.organization.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="organization-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization-address">{{ t$('ocmmsApp.organization.address') }}</label>
            <input
              type="text"
              class="form-control"
              name="address"
              id="organization-address"
              data-cy="address"
              :class="{ valid: !v$.address.$invalid, invalid: v$.address.$invalid }"
              v-model="v$.address.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization-phone">{{ t$('ocmmsApp.organization.phone') }}</label>
            <input
              type="text"
              class="form-control"
              name="phone"
              id="organization-phone"
              data-cy="phone"
              :class="{ valid: !v$.phone.$invalid, invalid: v$.phone.$invalid }"
              v-model="v$.phone.$model"
            />
            <div v-if="v$.phone.$anyDirty && v$.phone.$invalid">
              <small class="form-text text-danger" v-for="error of v$.phone.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization-mail">{{ t$('ocmmsApp.organization.mail') }}</label>
            <input
              type="text"
              class="form-control"
              name="mail"
              id="organization-mail"
              data-cy="mail"
              :class="{ valid: !v$.mail.$invalid, invalid: v$.mail.$invalid }"
              v-model="v$.mail.$model"
            />
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="disabled"
              id="organization-disabled"
              data-cy="disabled"
              :class="{ valid: !v$.disabled.$invalid, invalid: v$.disabled.$invalid }"
              v-model="v$.disabled.$model"
            />
            <label class="form-check-label" for="organization-disabled">{{ t$('ocmmsApp.organization.disabled') }}</label>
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
<script lang="ts" src="./organization-update.component.ts"></script>
