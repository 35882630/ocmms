<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.unspscCode.home.createOrEditLabel" data-cy="UnspscCodeCreateUpdateHeading">
          {{ t$('ocmmsApp.unspscCode.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="unspscCode.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="unspscCode.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="unspsc-code-code">{{ t$('ocmmsApp.unspscCode.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="unspsc-code-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="unspsc-code-chineseDescription">{{
              t$('ocmmsApp.unspscCode.chineseDescription')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="chineseDescription"
              id="unspsc-code-chineseDescription"
              data-cy="chineseDescription"
              :class="{ valid: !v$.chineseDescription.$invalid, invalid: v$.chineseDescription.$invalid }"
              v-model="v$.chineseDescription.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="unspsc-code-englishDescription">{{
              t$('ocmmsApp.unspscCode.englishDescription')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="englishDescription"
              id="unspsc-code-englishDescription"
              data-cy="englishDescription"
              :class="{ valid: !v$.englishDescription.$invalid, invalid: v$.englishDescription.$invalid }"
              v-model="v$.englishDescription.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="unspsc-code-memo">{{ t$('ocmmsApp.unspscCode.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="unspsc-code-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="root"
              id="unspsc-code-root"
              data-cy="root"
              :class="{ valid: !v$.root.$invalid, invalid: v$.root.$invalid }"
              v-model="v$.root.$model"
            />
            <label class="form-check-label" for="unspsc-code-root">{{ t$('ocmmsApp.unspscCode.root') }}</label>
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
<script lang="ts" src="./unspsc-code-update.component.ts"></script>
