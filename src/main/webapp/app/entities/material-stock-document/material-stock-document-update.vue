<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.materialStockDocument.home.createOrEditLabel" data-cy="MaterialStockDocumentCreateUpdateHeading">
          {{ t$('ocmmsApp.materialStockDocument.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="materialStockDocument.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="materialStockDocument.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-document-kind">{{ t$('ocmmsApp.materialStockDocument.kind') }}</label>
            <input
              type="text"
              class="form-control"
              name="kind"
              id="material-stock-document-kind"
              data-cy="kind"
              :class="{ valid: !v$.kind.$invalid, invalid: v$.kind.$invalid }"
              v-model="v$.kind.$model"
              required
            />
            <div v-if="v$.kind.$anyDirty && v$.kind.$invalid">
              <small class="form-text text-danger" v-for="error of v$.kind.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-document-status">{{ t$('ocmmsApp.materialStockDocument.status') }}</label>
            <input
              type="text"
              class="form-control"
              name="status"
              id="material-stock-document-status"
              data-cy="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              required
            />
            <div v-if="v$.status.$anyDirty && v$.status.$invalid">
              <small class="form-text text-danger" v-for="error of v$.status.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-document-createdBy">{{
              t$('ocmmsApp.materialStockDocument.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="material-stock-document-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-document-createdDate">{{
              t$('ocmmsApp.materialStockDocument.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="material-stock-document-createdDate"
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
            <label class="form-control-label" for="material-stock-document-lastModifiedBy">{{
              t$('ocmmsApp.materialStockDocument.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="material-stock-document-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-stock-document-lastModifiedDate">{{
              t$('ocmmsApp.materialStockDocument.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="material-stock-document-lastModifiedDate"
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
            <label class="form-control-label" for="material-stock-document">{{
              t$('ocmmsApp.materialStockDocument.originalDocument')
            }}</label>
            <select
              class="form-select"
              id="material-stock-document-originalDocument"
              data-cy="originalDocument"
              name="originalDocument"
              v-model="materialStockDocument.originalDocument"
            >
              <option :value="null"></option>
              <option
                :value="
                  materialStockDocument.originalDocument && materialStockDocumentOption.id === materialStockDocument.originalDocument.id
                    ? materialStockDocument.originalDocument
                    : materialStockDocumentOption
                "
                v-for="materialStockDocumentOption in materialStockDocuments"
                :key="materialStockDocumentOption.id"
              >
                {{ materialStockDocumentOption.id }}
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
<script lang="ts" src="./material-stock-document-update.component.ts"></script>
