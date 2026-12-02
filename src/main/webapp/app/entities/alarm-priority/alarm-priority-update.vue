<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.alarmPriority.home.createOrEditLabel" data-cy="AlarmPriorityCreateUpdateHeading">
          {{ t$('ocmmsApp.alarmPriority.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="alarmPriority.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="alarmPriority.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="alarm-priority-code">{{ t$('ocmmsApp.alarmPriority.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="alarm-priority-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="alarm-priority-description">{{ t$('ocmmsApp.alarmPriority.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="alarm-priority-description"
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
<script lang="ts" src="./alarm-priority-update.component.ts"></script>
