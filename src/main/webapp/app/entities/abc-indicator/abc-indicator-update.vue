<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.abcIndicator.home.createOrEditLabel" data-cy="AbcIndicatorCreateUpdateHeading">
          {{ t$('ocmmsApp.abcIndicator.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="abcIndicator.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="abcIndicator.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="abc-indicator-riskLevel">{{ t$('ocmmsApp.abcIndicator.riskLevel') }}</label>
            <input
              type="text"
              class="form-control"
              name="riskLevel"
              id="abc-indicator-riskLevel"
              data-cy="riskLevel"
              :class="{ valid: !v$.riskLevel.$invalid, invalid: v$.riskLevel.$invalid }"
              v-model="v$.riskLevel.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="abc-indicator-description">{{ t$('ocmmsApp.abcIndicator.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="abc-indicator-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="abc-indicator-status">{{ t$('ocmmsApp.abcIndicator.status') }}</label>
            <input
              type="text"
              class="form-control"
              name="status"
              id="abc-indicator-status"
              data-cy="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="abc-indicator-indicator">{{ t$('ocmmsApp.abcIndicator.indicator') }}</label>
            <input
              type="text"
              class="form-control"
              name="indicator"
              id="abc-indicator-indicator"
              data-cy="indicator"
              :class="{ valid: !v$.indicator.$invalid, invalid: v$.indicator.$invalid }"
              v-model="v$.indicator.$model"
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
<script lang="ts" src="./abc-indicator-update.component.ts"></script>
