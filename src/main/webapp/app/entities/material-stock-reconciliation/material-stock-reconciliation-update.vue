<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.materialStockReconciliation.home.createOrEditLabel" data-cy="MaterialStockReconciliationCreateUpdateHeading">
          {{ t$('ocmmsApp.materialStockReconciliation.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="materialStockReconciliation.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="materialStockReconciliation.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-reconciliation-entityType">{{
              t$('ocmmsApp.materialStockReconciliation.entityType')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="entityType"
              id="material-stock-reconciliation-entityType"
              data-cy="entityType"
              :class="{ valid: !v$.entityType.$invalid, invalid: v$.entityType.$invalid }"
              v-model="v$.entityType.$model"
              required
            />
            <div v-if="v$.entityType.$anyDirty && v$.entityType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.entityType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-reconciliation-entityId">{{
              t$('ocmmsApp.materialStockReconciliation.entityId')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="entityId"
              id="material-stock-reconciliation-entityId"
              data-cy="entityId"
              :class="{ valid: !v$.entityId.$invalid, invalid: v$.entityId.$invalid }"
              v-model.number="v$.entityId.$model"
              required
            />
            <div v-if="v$.entityId.$anyDirty && v$.entityId.$invalid">
              <small class="form-text text-danger" v-for="error of v$.entityId.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="previousValueKnown"
              id="material-stock-reconciliation-previousValueKnown"
              data-cy="previousValueKnown"
              :class="{ valid: !v$.previousValueKnown.$invalid, invalid: v$.previousValueKnown.$invalid }"
              v-model="v$.previousValueKnown.$model"
              required
            />
            <label class="form-check-label" for="material-stock-reconciliation-previousValueKnown">{{
              t$('ocmmsApp.materialStockReconciliation.previousValueKnown')
            }}</label>
            <div v-if="v$.previousValueKnown.$anyDirty && v$.previousValueKnown.$invalid">
              <small class="form-text text-danger" v-for="error of v$.previousValueKnown.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-reconciliation-previousQuantity">{{
              t$('ocmmsApp.materialStockReconciliation.previousQuantity')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="previousQuantity"
              id="material-stock-reconciliation-previousQuantity"
              data-cy="previousQuantity"
              :class="{ valid: !v$.previousQuantity.$invalid, invalid: v$.previousQuantity.$invalid }"
              v-model.number="v$.previousQuantity.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-reconciliation-quantity">{{
              t$('ocmmsApp.materialStockReconciliation.quantity')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="quantity"
              id="material-stock-reconciliation-quantity"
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
            <label class="form-control-label" for="material-stock-reconciliation-reconciledBy">{{
              t$('ocmmsApp.materialStockReconciliation.reconciledBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="reconciledBy"
              id="material-stock-reconciliation-reconciledBy"
              data-cy="reconciledBy"
              :class="{ valid: !v$.reconciledBy.$invalid, invalid: v$.reconciledBy.$invalid }"
              v-model="v$.reconciledBy.$model"
              required
            />
            <div v-if="v$.reconciledBy.$anyDirty && v$.reconciledBy.$invalid">
              <small class="form-text text-danger" v-for="error of v$.reconciledBy.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-reconciliation-reconciledAt">{{
              t$('ocmmsApp.materialStockReconciliation.reconciledAt')
            }}</label>
            <div class="d-flex">
              <input
                id="material-stock-reconciliation-reconciledAt"
                data-cy="reconciledAt"
                type="datetime-local"
                class="form-control"
                name="reconciledAt"
                :class="{ valid: !v$.reconciledAt.$invalid, invalid: v$.reconciledAt.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.reconciledAt.$model)"
                @change="updateInstantField('reconciledAt', $event)"
              />
            </div>
            <div v-if="v$.reconciledAt.$anyDirty && v$.reconciledAt.$invalid">
              <small class="form-text text-danger" v-for="error of v$.reconciledAt.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-reconciliation-createdBy">{{
              t$('ocmmsApp.materialStockReconciliation.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="material-stock-reconciliation-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-reconciliation-createdDate">{{
              t$('ocmmsApp.materialStockReconciliation.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="material-stock-reconciliation-createdDate"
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
            <label class="form-control-label" for="material-stock-reconciliation-lastModifiedBy">{{
              t$('ocmmsApp.materialStockReconciliation.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="material-stock-reconciliation-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-reconciliation-lastModifiedDate">{{
              t$('ocmmsApp.materialStockReconciliation.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="material-stock-reconciliation-lastModifiedDate"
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
<script lang="ts" src="./material-stock-reconciliation-update.component.ts"></script>
