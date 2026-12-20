<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.stockLocation.home.createOrEditLabel" data-cy="StockLocationCreateUpdateHeading">
          {{ t$('ocmmsApp.stockLocation.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="stockLocation.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="stockLocation.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="stock-location-code">{{ t$('ocmmsApp.stockLocation.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="stock-location-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
              required
            />
            <div v-if="v$.code.$anyDirty && v$.code.$invalid">
              <small class="form-text text-danger" v-for="error of v$.code.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="stock-location-description">{{ t$('ocmmsApp.stockLocation.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="stock-location-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="stock-location-createdBy">{{ t$('ocmmsApp.stockLocation.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="stock-location-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="stock-location-createdDate">{{ t$('ocmmsApp.stockLocation.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="stock-location-createdDate"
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
            <label class="form-control-label" for="stock-location-lastModifiedBy">{{ t$('ocmmsApp.stockLocation.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="stock-location-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="stock-location-lastModifiedDate">{{
              t$('ocmmsApp.stockLocation.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="stock-location-lastModifiedDate"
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
          <div class="mb-3">
            <label class="form-control-label" for="stock-location">{{ t$('ocmmsApp.stockLocation.warehouse') }}</label>
            <select
              class="form-select"
              id="stock-location-warehouse"
              data-cy="warehouse"
              name="warehouse"
              v-model="stockLocation.warehouse"
              required
            >
              <option v-if="!stockLocation.warehouse" :value="null" selected></option>
              <option
                :value="
                  stockLocation.warehouse && warehouseOption.id === stockLocation.warehouse.id ? stockLocation.warehouse : warehouseOption
                "
                v-for="warehouseOption in warehouses"
                :key="warehouseOption.id"
              >
                {{ warehouseOption.code }}
              </option>
            </select>
          </div>
          <div v-if="v$.warehouse.$anyDirty && v$.warehouse.$invalid">
            <small class="form-text text-danger" v-for="error of v$.warehouse.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./stock-location-update.component.ts"></script>
