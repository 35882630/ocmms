<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.regulatoryType.home.createOrEditLabel" data-cy="RegulatoryTypeCreateUpdateHeading">
          {{ t$('ocmmsApp.regulatoryType.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="regulatoryType.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="regulatoryType.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="regulatory-type-code">{{ t$('ocmmsApp.regulatoryType.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="regulatory-type-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="regulatory-type-description">{{ t$('ocmmsApp.regulatoryType.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="regulatory-type-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="root"
              id="regulatory-type-root"
              data-cy="root"
              :class="{ valid: !v$.root.$invalid, invalid: v$.root.$invalid }"
              v-model="v$.root.$model"
            />
            <label class="form-check-label" for="regulatory-type-root">{{ t$('ocmmsApp.regulatoryType.root') }}</label>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="regulatory-type-memo">{{ t$('ocmmsApp.regulatoryType.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="regulatory-type-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="regulatory-type">{{ t$('ocmmsApp.regulatoryType.parentType') }}</label>
            <select
              class="form-select"
              id="regulatory-type-parentType"
              data-cy="parentType"
              name="parentType"
              v-model="regulatoryType.parentType"
            >
              <option :value="null"></option>
              <option
                :value="
                  regulatoryType.parentType && regulatoryTypeOption.id === regulatoryType.parentType.id
                    ? regulatoryType.parentType
                    : regulatoryTypeOption
                "
                v-for="regulatoryTypeOption in regulatoryTypes"
                :key="regulatoryTypeOption.id"
              >
                {{ regulatoryTypeOption.description }}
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
<script lang="ts" src="./regulatory-type-update.component.ts"></script>
