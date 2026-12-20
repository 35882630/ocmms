<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.unitOfMeasure.home.createOrEditLabel" data-cy="UnitOfMeasureCreateUpdateHeading">
          {{ t$('ocmmsApp.unitOfMeasure.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="unitOfMeasure.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="unitOfMeasure.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="unit-of-measure-symbol">{{ t$('ocmmsApp.unitOfMeasure.symbol') }}</label>
            <input
              type="text"
              class="form-control"
              name="symbol"
              id="unit-of-measure-symbol"
              data-cy="symbol"
              :class="{ valid: !v$.symbol.$invalid, invalid: v$.symbol.$invalid }"
              v-model="v$.symbol.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="unit-of-measure-unit">{{ t$('ocmmsApp.unitOfMeasure.unit') }}</label>
            <input
              type="text"
              class="form-control"
              name="unit"
              id="unit-of-measure-unit"
              data-cy="unit"
              :class="{ valid: !v$.unit.$invalid, invalid: v$.unit.$invalid }"
              v-model="v$.unit.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="unit-of-measure-system">{{ t$('ocmmsApp.unitOfMeasure.system') }}</label>
            <input
              type="text"
              class="form-control"
              name="system"
              id="unit-of-measure-system"
              data-cy="system"
              :class="{ valid: !v$.system.$invalid, invalid: v$.system.$invalid }"
              v-model="v$.system.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="unit-of-measure-type">{{ t$('ocmmsApp.unitOfMeasure.type') }}</label>
            <input
              type="text"
              class="form-control"
              name="type"
              id="unit-of-measure-type"
              data-cy="type"
              :class="{ valid: !v$.type.$invalid, invalid: v$.type.$invalid }"
              v-model="v$.type.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="unit-of-measure-description">{{ t$('ocmmsApp.unitOfMeasure.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="unit-of-measure-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="unit-of-measure-measurement">{{ t$('ocmmsApp.unitOfMeasure.measurement') }}</label>
            <input
              type="text"
              class="form-control"
              name="measurement"
              id="unit-of-measure-measurement"
              data-cy="measurement"
              :class="{ valid: !v$.measurement.$invalid, invalid: v$.measurement.$invalid }"
              v-model="v$.measurement.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="unit-of-measure-createdBy">{{ t$('ocmmsApp.unitOfMeasure.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="unit-of-measure-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="unit-of-measure-createdDate">{{ t$('ocmmsApp.unitOfMeasure.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="unit-of-measure-createdDate"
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
            <label class="form-control-label" for="unit-of-measure-lastModifiedBy">{{ t$('ocmmsApp.unitOfMeasure.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="unit-of-measure-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="unit-of-measure-lastModifiedDate">{{
              t$('ocmmsApp.unitOfMeasure.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="unit-of-measure-lastModifiedDate"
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
<script lang="ts" src="./unit-of-measure-update.component.ts"></script>
