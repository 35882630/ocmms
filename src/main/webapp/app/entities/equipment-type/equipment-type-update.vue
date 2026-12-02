<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.equipmentType.home.createOrEditLabel" data-cy="EquipmentTypeCreateUpdateHeading">
          {{ t$('ocmmsApp.equipmentType.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="equipmentType.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="equipmentType.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-type-code">{{ t$('ocmmsApp.equipmentType.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="equipment-type-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-type-description">{{ t$('ocmmsApp.equipmentType.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="equipment-type-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="root"
              id="equipment-type-root"
              data-cy="root"
              :class="{ valid: !v$.root.$invalid, invalid: v$.root.$invalid }"
              v-model="v$.root.$model"
            />
            <label class="form-check-label" for="equipment-type-root">{{ t$('ocmmsApp.equipmentType.root') }}</label>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-type-memo">{{ t$('ocmmsApp.equipmentType.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="equipment-type-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-type">{{ t$('ocmmsApp.equipmentType.parentEquipmentType') }}</label>
            <select
              class="form-select"
              id="equipment-type-parentEquipmentType"
              data-cy="parentEquipmentType"
              name="parentEquipmentType"
              v-model="equipmentType.parentEquipmentType"
            >
              <option :value="null"></option>
              <option
                :value="
                  equipmentType.parentEquipmentType && equipmentTypeOption.id === equipmentType.parentEquipmentType.id
                    ? equipmentType.parentEquipmentType
                    : equipmentTypeOption
                "
                v-for="equipmentTypeOption in equipmentTypes"
                :key="equipmentTypeOption.id"
              >
                {{ equipmentTypeOption.description }}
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
<script lang="ts" src="./equipment-type-update.component.ts"></script>
