<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.languageTranslation.home.createOrEditLabel" data-cy="LanguageTranslationCreateUpdateHeading">
          {{ t$('ocmmsApp.languageTranslation.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="languageTranslation.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="languageTranslation.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="language-translation-ket">{{ t$('ocmmsApp.languageTranslation.ket') }}</label>
            <input
              type="text"
              class="form-control"
              name="ket"
              id="language-translation-ket"
              data-cy="ket"
              :class="{ valid: !v$.ket.$invalid, invalid: v$.ket.$invalid }"
              v-model="v$.ket.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="language-translation-key">{{ t$('ocmmsApp.languageTranslation.key') }}</label>
            <input
              type="text"
              class="form-control"
              name="key"
              id="language-translation-key"
              data-cy="key"
              :class="{ valid: !v$.key.$invalid, invalid: v$.key.$invalid }"
              v-model="v$.key.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="language-translation-zh">{{ t$('ocmmsApp.languageTranslation.zh') }}</label>
            <input
              type="text"
              class="form-control"
              name="zh"
              id="language-translation-zh"
              data-cy="zh"
              :class="{ valid: !v$.zh.$invalid, invalid: v$.zh.$invalid }"
              v-model="v$.zh.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="language-translation-en">{{ t$('ocmmsApp.languageTranslation.en') }}</label>
            <input
              type="text"
              class="form-control"
              name="en"
              id="language-translation-en"
              data-cy="en"
              :class="{ valid: !v$.en.$invalid, invalid: v$.en.$invalid }"
              v-model="v$.en.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="language-translation-createdBy">{{
              t$('ocmmsApp.languageTranslation.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="language-translation-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="language-translation-createdDate">{{
              t$('ocmmsApp.languageTranslation.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="language-translation-createdDate"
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
            <label class="form-control-label" for="language-translation-lastModifiedBy">{{
              t$('ocmmsApp.languageTranslation.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="language-translation-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="language-translation-lastModifiedDate">{{
              t$('ocmmsApp.languageTranslation.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="language-translation-lastModifiedDate"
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
<script lang="ts" src="./language-translation-update.component.ts"></script>
