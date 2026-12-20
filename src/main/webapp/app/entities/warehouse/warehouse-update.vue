<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.warehouse.home.createOrEditLabel" data-cy="WarehouseCreateUpdateHeading">
          {{ t$('ocmmsApp.warehouse.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="warehouse.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="warehouse.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="warehouse-code">{{ t$('ocmmsApp.warehouse.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="warehouse-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="warehouse-description">{{ t$('ocmmsApp.warehouse.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="warehouse-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="warehouse-memo">{{ t$('ocmmsApp.warehouse.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="warehouse-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="warehouse-createdBy">{{ t$('ocmmsApp.warehouse.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="warehouse-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="warehouse-createdDate">{{ t$('ocmmsApp.warehouse.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="warehouse-createdDate"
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
            <label class="form-control-label" for="warehouse-lastModifiedBy">{{ t$('ocmmsApp.warehouse.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="warehouse-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="warehouse-lastModifiedDate">{{ t$('ocmmsApp.warehouse.lastModifiedDate') }}</label>
            <div class="d-flex">
              <input
                id="warehouse-lastModifiedDate"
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
<script lang="ts" src="./warehouse-update.component.ts"></script>
