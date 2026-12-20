<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.purchaseRequestCategory.home.createOrEditLabel" data-cy="PurchaseRequestCategoryCreateUpdateHeading">
          {{ t$('ocmmsApp.purchaseRequestCategory.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="purchaseRequestCategory.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="purchaseRequestCategory.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="purchase-request-category-code">{{ t$('ocmmsApp.purchaseRequestCategory.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="purchase-request-category-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="purchase-request-category-description">{{
              t$('ocmmsApp.purchaseRequestCategory.description')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="purchase-request-category-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="purchase-request-category-createdBy">{{
              t$('ocmmsApp.purchaseRequestCategory.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="purchase-request-category-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="purchase-request-category-createdDate">{{
              t$('ocmmsApp.purchaseRequestCategory.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="purchase-request-category-createdDate"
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
            <label class="form-control-label" for="purchase-request-category-lastModifiedBy">{{
              t$('ocmmsApp.purchaseRequestCategory.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="purchase-request-category-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="purchase-request-category-lastModifiedDate">{{
              t$('ocmmsApp.purchaseRequestCategory.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="purchase-request-category-lastModifiedDate"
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
<script lang="ts" src="./purchase-request-category-update.component.ts"></script>
