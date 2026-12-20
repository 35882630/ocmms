<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.materialStockLine.home.createOrEditLabel" data-cy="MaterialStockLineCreateUpdateHeading">
          {{ t$('ocmmsApp.materialStockLine.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="materialStockLine.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="materialStockLine.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-line-quantity">{{ t$('ocmmsApp.materialStockLine.quantity') }}</label>
            <input
              type="number"
              class="form-control"
              name="quantity"
              id="material-stock-line-quantity"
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
            <label class="form-control-label" for="material-stock-line-snapshotQuantity">{{
              t$('ocmmsApp.materialStockLine.snapshotQuantity')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="snapshotQuantity"
              id="material-stock-line-snapshotQuantity"
              data-cy="snapshotQuantity"
              :class="{ valid: !v$.snapshotQuantity.$invalid, invalid: v$.snapshotQuantity.$invalid }"
              v-model.number="v$.snapshotQuantity.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-line-snapshotRevision">{{
              t$('ocmmsApp.materialStockLine.snapshotRevision')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="snapshotRevision"
              id="material-stock-line-snapshotRevision"
              data-cy="snapshotRevision"
              :class="{ valid: !v$.snapshotRevision.$invalid, invalid: v$.snapshotRevision.$invalid }"
              v-model.number="v$.snapshotRevision.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-line-postedDelta">{{
              t$('ocmmsApp.materialStockLine.postedDelta')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="postedDelta"
              id="material-stock-line-postedDelta"
              data-cy="postedDelta"
              :class="{ valid: !v$.postedDelta.$invalid, invalid: v$.postedDelta.$invalid }"
              v-model.number="v$.postedDelta.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-line-createdBy">{{ t$('ocmmsApp.materialStockLine.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="material-stock-line-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-line-createdDate">{{
              t$('ocmmsApp.materialStockLine.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="material-stock-line-createdDate"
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
            <label class="form-control-label" for="material-stock-line-lastModifiedBy">{{
              t$('ocmmsApp.materialStockLine.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="material-stock-line-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-line-lastModifiedDate">{{
              t$('ocmmsApp.materialStockLine.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="material-stock-line-lastModifiedDate"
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
            <label class="form-control-label" for="material-stock-line">{{ t$('ocmmsApp.materialStockLine.document') }}</label>
            <select
              class="form-select"
              id="material-stock-line-document"
              data-cy="document"
              name="document"
              v-model="materialStockLine.document"
              required
            >
              <option v-if="!materialStockLine.document" :value="null" selected></option>
              <option
                :value="
                  materialStockLine.document && materialStockDocumentOption.id === materialStockLine.document.id
                    ? materialStockLine.document
                    : materialStockDocumentOption
                "
                v-for="materialStockDocumentOption in materialStockDocuments"
                :key="materialStockDocumentOption.id"
              >
                {{ materialStockDocumentOption.id }}
              </option>
            </select>
          </div>
          <div v-if="v$.document.$anyDirty && v$.document.$invalid">
            <small class="form-text text-danger" v-for="error of v$.document.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-line">{{ t$('ocmmsApp.materialStockLine.material') }}</label>
            <select
              class="form-select"
              id="material-stock-line-material"
              data-cy="material"
              name="material"
              v-model="materialStockLine.material"
              required
            >
              <option v-if="!materialStockLine.material" :value="null" selected></option>
              <option
                :value="
                  materialStockLine.material && materialInventoryOption.id === materialStockLine.material.id
                    ? materialStockLine.material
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
            <label class="form-control-label" for="material-stock-line">{{ t$('ocmmsApp.materialStockLine.location') }}</label>
            <select
              class="form-select"
              id="material-stock-line-location"
              data-cy="location"
              name="location"
              v-model="materialStockLine.location"
              required
            >
              <option v-if="!materialStockLine.location" :value="null" selected></option>
              <option
                :value="
                  materialStockLine.location && stockLocationOption.id === materialStockLine.location.id
                    ? materialStockLine.location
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
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-line">{{ t$('ocmmsApp.materialStockLine.procurement') }}</label>
            <select
              class="form-select"
              id="material-stock-line-procurement"
              data-cy="procurement"
              name="procurement"
              v-model="materialStockLine.procurement"
            >
              <option :value="null"></option>
              <option
                :value="
                  materialStockLine.procurement && procurementInformationOption.id === materialStockLine.procurement.id
                    ? materialStockLine.procurement
                    : procurementInformationOption
                "
                v-for="procurementInformationOption in procurementInformations"
                :key="procurementInformationOption.id"
              >
                {{ procurementInformationOption.requisition }}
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
<script lang="ts" src="./material-stock-line-update.component.ts"></script>
