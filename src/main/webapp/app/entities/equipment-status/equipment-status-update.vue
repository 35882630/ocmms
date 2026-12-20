<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.equipmentStatus.home.createOrEditLabel" data-cy="EquipmentStatusCreateUpdateHeading">
          {{ t$('ocmmsApp.equipmentStatus.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="equipmentStatus.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="equipmentStatus.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-status-code">{{ t$('ocmmsApp.equipmentStatus.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="equipment-status-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-status-description">{{ t$('ocmmsApp.equipmentStatus.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="equipment-status-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-status-memo">{{ t$('ocmmsApp.equipmentStatus.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="equipment-status-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-status-createdBy">{{ t$('ocmmsApp.equipmentStatus.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="equipment-status-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-status-createdDate">{{ t$('ocmmsApp.equipmentStatus.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="equipment-status-createdDate"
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
            <label class="form-control-label" for="equipment-status-lastModifiedBy">{{
              t$('ocmmsApp.equipmentStatus.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="equipment-status-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-status-lastModifiedDate">{{
              t$('ocmmsApp.equipmentStatus.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="equipment-status-lastModifiedDate"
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
<script lang="ts" src="./equipment-status-update.component.ts"></script>
