<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.plantLocation.home.createOrEditLabel" data-cy="PlantLocationCreateUpdateHeading">
          {{ t$('ocmmsApp.plantLocation.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="plantLocation.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="plantLocation.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="plant-location-code">{{ t$('ocmmsApp.plantLocation.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="plant-location-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="plant-location-description">{{ t$('ocmmsApp.plantLocation.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="plant-location-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="plant-location-createdBy">{{ t$('ocmmsApp.plantLocation.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="plant-location-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="plant-location-createdDate">{{ t$('ocmmsApp.plantLocation.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="plant-location-createdDate"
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
            <label class="form-control-label" for="plant-location-lastModifiedBy">{{ t$('ocmmsApp.plantLocation.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="plant-location-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="plant-location-lastModifiedDate">{{
              t$('ocmmsApp.plantLocation.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="plant-location-lastModifiedDate"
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
            <label class="form-control-label" for="plant-location">{{ t$('ocmmsApp.plantLocation.organization') }}</label>
            <select
              class="form-select"
              id="plant-location-organization"
              data-cy="organization"
              name="organization"
              v-model="plantLocation.organization"
            >
              <option :value="null"></option>
              <option
                :value="
                  plantLocation.organization && organizationOption.id === plantLocation.organization.id
                    ? plantLocation.organization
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
<script lang="ts" src="./plant-location-update.component.ts"></script>
