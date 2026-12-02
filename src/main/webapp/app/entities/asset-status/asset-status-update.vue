<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.assetStatus.home.createOrEditLabel" data-cy="AssetStatusCreateUpdateHeading">
          {{ t$('ocmmsApp.assetStatus.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="assetStatus.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="assetStatus.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="asset-status-code">{{ t$('ocmmsApp.assetStatus.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="asset-status-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="asset-status-description">{{ t$('ocmmsApp.assetStatus.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="asset-status-description"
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
<script lang="ts" src="./asset-status-update.component.ts"></script>
