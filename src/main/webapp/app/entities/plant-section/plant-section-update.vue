<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.plantSection.home.createOrEditLabel" data-cy="PlantSectionCreateUpdateHeading">
          {{ t$('ocmmsApp.plantSection.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="plantSection.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="plantSection.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="plant-section-description">{{ t$('ocmmsApp.plantSection.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="plant-section-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="plant-section-code">{{ t$('ocmmsApp.plantSection.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="plant-section-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="plant-section-sectionPhoneNumber">{{
              t$('ocmmsApp.plantSection.sectionPhoneNumber')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="sectionPhoneNumber"
              id="plant-section-sectionPhoneNumber"
              data-cy="sectionPhoneNumber"
              :class="{ valid: !v$.sectionPhoneNumber.$invalid, invalid: v$.sectionPhoneNumber.$invalid }"
              v-model="v$.sectionPhoneNumber.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="plant-section-memo">{{ t$('ocmmsApp.plantSection.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="plant-section-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="plant-section-createdBy">{{ t$('ocmmsApp.plantSection.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="plant-section-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="plant-section-createdDate">{{ t$('ocmmsApp.plantSection.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="plant-section-createdDate"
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
            <label class="form-control-label" for="plant-section-lastModifiedBy">{{ t$('ocmmsApp.plantSection.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="plant-section-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="plant-section-lastModifiedDate">{{
              t$('ocmmsApp.plantSection.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="plant-section-lastModifiedDate"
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
            <label class="form-control-label" for="plant-section">{{ t$('ocmmsApp.plantSection.organization') }}</label>
            <select
              class="form-select"
              id="plant-section-organization"
              data-cy="organization"
              name="organization"
              v-model="plantSection.organization"
            >
              <option :value="null"></option>
              <option
                :value="
                  plantSection.organization && organizationOption.id === plantSection.organization.id
                    ? plantSection.organization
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
<script lang="ts" src="./plant-section-update.component.ts"></script>
