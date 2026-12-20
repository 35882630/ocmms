<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.observationStatus.home.createOrEditLabel" data-cy="ObservationStatusCreateUpdateHeading">
          {{ t$('ocmmsApp.observationStatus.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="observationStatus.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="observationStatus.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="observation-status-code">{{ t$('ocmmsApp.observationStatus.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="observation-status-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="observation-status-description">{{
              t$('ocmmsApp.observationStatus.description')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="observation-status-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="observation-status-createdBy">{{ t$('ocmmsApp.observationStatus.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="observation-status-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="observation-status-createdDate">{{
              t$('ocmmsApp.observationStatus.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="observation-status-createdDate"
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
            <label class="form-control-label" for="observation-status-lastModifiedBy">{{
              t$('ocmmsApp.observationStatus.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="observation-status-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="observation-status-lastModifiedDate">{{
              t$('ocmmsApp.observationStatus.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="observation-status-lastModifiedDate"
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
<script lang="ts" src="./observation-status-update.component.ts"></script>
