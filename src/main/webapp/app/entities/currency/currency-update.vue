<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.currency.home.createOrEditLabel" data-cy="CurrencyCreateUpdateHeading">
          {{ t$('ocmmsApp.currency.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="currency.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="currency.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="currency-code">{{ t$('ocmmsApp.currency.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="currency-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
              required
            />
            <div v-if="v$.code.$anyDirty && v$.code.$invalid">
              <small class="form-text text-danger" v-for="error of v$.code.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="showabled"
              id="currency-showabled"
              data-cy="showabled"
              :class="{ valid: !v$.showabled.$invalid, invalid: v$.showabled.$invalid }"
              v-model="v$.showabled.$model"
            />
            <label class="form-check-label" for="currency-showabled">{{ t$('ocmmsApp.currency.showabled') }}</label>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="currency-description">{{ t$('ocmmsApp.currency.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="currency-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="currency-createdBy">{{ t$('ocmmsApp.currency.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="currency-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="currency-createdDate">{{ t$('ocmmsApp.currency.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="currency-createdDate"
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
            <label class="form-control-label" for="currency-lastModifiedBy">{{ t$('ocmmsApp.currency.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="currency-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="currency-lastModifiedDate">{{ t$('ocmmsApp.currency.lastModifiedDate') }}</label>
            <div class="d-flex">
              <input
                id="currency-lastModifiedDate"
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
<script lang="ts" src="./currency-update.component.ts"></script>
