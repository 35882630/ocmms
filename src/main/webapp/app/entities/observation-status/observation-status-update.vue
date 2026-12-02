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
<script lang="ts" src="./observation-status-update.component.ts"></script>
