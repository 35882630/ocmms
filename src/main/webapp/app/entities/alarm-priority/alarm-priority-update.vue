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
          <div class="mb-3">
            <label class="form-control-label" for="alarm-priority-createdBy">{{ t$('ocmmsApp.alarmPriority.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="alarm-priority-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="alarm-priority-createdDate">{{ t$('ocmmsApp.alarmPriority.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="alarm-priority-createdDate"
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
            <label class="form-control-label" for="alarm-priority-lastModifiedBy">{{ t$('ocmmsApp.alarmPriority.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="alarm-priority-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="alarm-priority-lastModifiedDate">{{
              t$('ocmmsApp.alarmPriority.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="alarm-priority-lastModifiedDate"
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
