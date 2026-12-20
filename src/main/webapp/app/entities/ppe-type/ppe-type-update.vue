<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.ppeType.home.createOrEditLabel" data-cy="PpeTypeCreateUpdateHeading">
          {{ t$('ocmmsApp.ppeType.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="ppeType.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="ppeType.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ppe-type-ppeCode">{{ t$('ocmmsApp.ppeType.ppeCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="ppeCode"
              id="ppe-type-ppeCode"
              data-cy="ppeCode"
              :class="{ valid: !v$.ppeCode.$invalid, invalid: v$.ppeCode.$invalid }"
              v-model="v$.ppeCode.$model"
              required
            />
            <div v-if="v$.ppeCode.$anyDirty && v$.ppeCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.ppeCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ppe-type-name">{{ t$('ocmmsApp.ppeType.name') }}</label>
            <input
              type="text"
              class="form-control"
              name="name"
              id="ppe-type-name"
              data-cy="name"
              :class="{ valid: !v$.name.$invalid, invalid: v$.name.$invalid }"
              v-model="v$.name.$model"
              required
            />
            <div v-if="v$.name.$anyDirty && v$.name.$invalid">
              <small class="form-text text-danger" v-for="error of v$.name.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ppe-type-category">{{ t$('ocmmsApp.ppeType.category') }}</label>
            <select
              class="form-select"
              name="category"
              :class="{ valid: !v$.category.$invalid, invalid: v$.category.$invalid }"
              v-model="v$.category.$model"
              id="ppe-type-category"
              data-cy="category"
              required
            >
              <option
                v-for="ppeCategory in ppeCategoryValues"
                :key="ppeCategory"
                :value="ppeCategory"
                :label="t$('ocmmsApp.PpeCategory.' + ppeCategory)"
              >
                {{ ppeCategory }}
              </option>
            </select>
            <div v-if="v$.category.$anyDirty && v$.category.$invalid">
              <small class="form-text text-danger" v-for="error of v$.category.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ppe-type-description">{{ t$('ocmmsApp.ppeType.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="ppe-type-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ppe-type-standard">{{ t$('ocmmsApp.ppeType.standard') }}</label>
            <input
              type="text"
              class="form-control"
              name="standard"
              id="ppe-type-standard"
              data-cy="standard"
              :class="{ valid: !v$.standard.$invalid, invalid: v$.standard.$invalid }"
              v-model="v$.standard.$model"
            />
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="active"
              id="ppe-type-active"
              data-cy="active"
              :class="{ valid: !v$.active.$invalid, invalid: v$.active.$invalid }"
              v-model="v$.active.$model"
              required
            />
            <label class="form-check-label" for="ppe-type-active">{{ t$('ocmmsApp.ppeType.active') }}</label>
            <div v-if="v$.active.$anyDirty && v$.active.$invalid">
              <small class="form-text text-danger" v-for="error of v$.active.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ppe-type-createdBy">{{ t$('ocmmsApp.ppeType.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="ppe-type-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ppe-type-createdDate">{{ t$('ocmmsApp.ppeType.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="ppe-type-createdDate"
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
            <label class="form-control-label" for="ppe-type-lastModifiedBy">{{ t$('ocmmsApp.ppeType.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="ppe-type-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ppe-type-lastModifiedDate">{{ t$('ocmmsApp.ppeType.lastModifiedDate') }}</label>
            <div class="d-flex">
              <input
                id="ppe-type-lastModifiedDate"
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
<script lang="ts" src="./ppe-type-update.component.ts"></script>
