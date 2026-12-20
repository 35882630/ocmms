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
            <label class="form-control-label" for="organization-orgName">{{ t$('ocmmsApp.organization.orgName') }}</label>
            <input
              type="text"
              class="form-control"
              name="orgName"
              id="organization-orgName"
              data-cy="orgName"
              :class="{ valid: !v$.orgName.$invalid, invalid: v$.orgName.$invalid }"
              v-model="v$.orgName.$model"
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
              name="isSubOrg"
              id="organization-isSubOrg"
              data-cy="isSubOrg"
              :class="{ valid: !v$.isSubOrg.$invalid, invalid: v$.isSubOrg.$invalid }"
              v-model="v$.isSubOrg.$model"
            />
            <label class="form-check-label" for="organization-isSubOrg">{{ t$('ocmmsApp.organization.isSubOrg') }}</label>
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
          <div class="mb-3">
            <label class="form-control-label" for="organization-organizationLevel">{{
              t$('ocmmsApp.organization.organizationLevel')
            }}</label>
            <select
              class="form-select"
              name="organizationLevel"
              :class="{ valid: !v$.organizationLevel.$invalid, invalid: v$.organizationLevel.$invalid }"
              v-model="v$.organizationLevel.$model"
              id="organization-organizationLevel"
              data-cy="organizationLevel"
            >
              <option
                v-for="organizationLevel in organizationLevelValues"
                :key="organizationLevel"
                :value="organizationLevel"
                :label="t$('ocmmsApp.OrganizationLevel.' + organizationLevel)"
              >
                {{ organizationLevel }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization-organizationType">{{ t$('ocmmsApp.organization.organizationType') }}</label>
            <select
              class="form-select"
              name="organizationType"
              :class="{ valid: !v$.organizationType.$invalid, invalid: v$.organizationType.$invalid }"
              v-model="v$.organizationType.$model"
              id="organization-organizationType"
              data-cy="organizationType"
            >
              <option
                v-for="organizationType in organizationTypeValues"
                :key="organizationType"
                :value="organizationType"
                :label="t$('ocmmsApp.OrganizationType.' + organizationType)"
              >
                {{ organizationType }}
              </option>
            </select>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="root"
              id="organization-root"
              data-cy="root"
              :class="{ valid: !v$.root.$invalid, invalid: v$.root.$invalid }"
              v-model="v$.root.$model"
            />
            <label class="form-check-label" for="organization-root">{{ t$('ocmmsApp.organization.root') }}</label>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization-createdBy">{{ t$('ocmmsApp.organization.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="organization-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization-createdDate">{{ t$('ocmmsApp.organization.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="organization-createdDate"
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
            <label class="form-control-label" for="organization-lastModifiedBy">{{ t$('ocmmsApp.organization.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="organization-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization-lastModifiedDate">{{ t$('ocmmsApp.organization.lastModifiedDate') }}</label>
            <div class="d-flex">
              <input
                id="organization-lastModifiedDate"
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
            <label class="form-control-label" for="organization">{{ t$('ocmmsApp.organization.parentOrganization') }}</label>
            <select
              class="form-select"
              id="organization-parentOrganization"
              data-cy="parentOrganization"
              name="parentOrganization"
              v-model="organization.parentOrganization"
            >
              <option :value="null"></option>
              <option
                :value="
                  organization.parentOrganization && organizationOption.id === organization.parentOrganization.id
                    ? organization.parentOrganization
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
<script lang="ts" src="./organization-update.component.ts"></script>
