<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.materialStockBalance.home.createOrEditLabel" data-cy="MaterialStockBalanceCreateUpdateHeading">
          {{ t$('ocmmsApp.materialStockBalance.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="materialStockBalance.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="materialStockBalance.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-balance-quantity">{{
              t$('ocmmsApp.materialStockBalance.quantity')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="quantity"
              id="material-stock-balance-quantity"
              data-cy="quantity"
              :class="{ valid: !v$.quantity.$invalid, invalid: v$.quantity.$invalid }"
              v-model.number="v$.quantity.$model"
              required
            />
            <div v-if="v$.quantity.$anyDirty && v$.quantity.$invalid">
              <small class="form-text text-danger" v-for="error of v$.quantity.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-balance-revision">{{
              t$('ocmmsApp.materialStockBalance.revision')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="revision"
              id="material-stock-balance-revision"
              data-cy="revision"
              :class="{ valid: !v$.revision.$invalid, invalid: v$.revision.$invalid }"
              v-model.number="v$.revision.$model"
              required
            />
            <div v-if="v$.revision.$anyDirty && v$.revision.$invalid">
              <small class="form-text text-danger" v-for="error of v$.revision.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-balance-createdBy">{{
              t$('ocmmsApp.materialStockBalance.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="material-stock-balance-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-balance-createdDate">{{
              t$('ocmmsApp.materialStockBalance.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="material-stock-balance-createdDate"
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
            <label class="form-control-label" for="material-stock-balance-lastModifiedBy">{{
              t$('ocmmsApp.materialStockBalance.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="material-stock-balance-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-balance-lastModifiedDate">{{
              t$('ocmmsApp.materialStockBalance.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="material-stock-balance-lastModifiedDate"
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
            <label class="form-control-label" for="material-stock-balance">{{ t$('ocmmsApp.materialStockBalance.material') }}</label>
            <select
              class="form-select"
              id="material-stock-balance-material"
              data-cy="material"
              name="material"
              v-model="materialStockBalance.material"
              required
            >
              <option v-if="!materialStockBalance.material" :value="null" selected></option>
              <option
                :value="
                  materialStockBalance.material && materialInventoryOption.id === materialStockBalance.material.id
                    ? materialStockBalance.material
                    : materialInventoryOption
                "
                v-for="materialInventoryOption in materialInventories"
                :key="materialInventoryOption.id"
              >
                {{ materialInventoryOption.code }}
              </option>
            </select>
          </div>
          <div v-if="v$.material.$anyDirty && v$.material.$invalid">
            <small class="form-text text-danger" v-for="error of v$.material.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-balance">{{ t$('ocmmsApp.materialStockBalance.location') }}</label>
            <select
              class="form-select"
              id="material-stock-balance-location"
              data-cy="location"
              name="location"
              v-model="materialStockBalance.location"
              required
            >
              <option v-if="!materialStockBalance.location" :value="null" selected></option>
              <option
                :value="
                  materialStockBalance.location && stockLocationOption.id === materialStockBalance.location.id
                    ? materialStockBalance.location
                    : stockLocationOption
                "
                v-for="stockLocationOption in stockLocations"
                :key="stockLocationOption.id"
              >
                {{ stockLocationOption.code }}
              </option>
            </select>
          </div>
          <div v-if="v$.location.$anyDirty && v$.location.$invalid">
            <small class="form-text text-danger" v-for="error of v$.location.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./material-stock-balance-update.component.ts"></script>
