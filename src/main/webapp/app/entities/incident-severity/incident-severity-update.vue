<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.incidentSeverity.home.createOrEditLabel" data-cy="IncidentSeverityCreateUpdateHeading">
          {{ t$('ocmmsApp.incidentSeverity.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="incidentSeverity.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="incidentSeverity.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="incident-severity-code">{{ t$('ocmmsApp.incidentSeverity.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="incident-severity-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="incident-severity-description">{{ t$('ocmmsApp.incidentSeverity.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="incident-severity-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="incident-severity-createdBy">{{ t$('ocmmsApp.incidentSeverity.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="incident-severity-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="incident-severity-createdDate">{{ t$('ocmmsApp.incidentSeverity.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="incident-severity-createdDate"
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
            <label class="form-control-label" for="incident-severity-lastModifiedBy">{{
              t$('ocmmsApp.incidentSeverity.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="incident-severity-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="incident-severity-lastModifiedDate">{{
              t$('ocmmsApp.incidentSeverity.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="incident-severity-lastModifiedDate"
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
<script lang="ts" src="./incident-severity-update.component.ts"></script>
