<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.specialEquipment.home.createOrEditLabel" data-cy="SpecialEquipmentCreateUpdateHeading">
          {{ t$('ocmmsApp.specialEquipment.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="specialEquipment.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="specialEquipment.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="special-equipment-buildDate">{{ t$('ocmmsApp.specialEquipment.buildDate') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="special-equipment-buildDate"
                  v-model="v$.buildDate.$model"
                  name="buildDate"
                  class="form-control"
                  :locale="currentLanguage"
                  button-only
                  today-button
                  reset-button
                  close-button
                >
                </b-form-datepicker>
              </b-input-group-prepend>
              <b-form-input
                id="special-equipment-buildDate"
                data-cy="buildDate"
                type="text"
                class="form-control"
                name="buildDate"
                :class="{ valid: !v$.buildDate.$invalid, invalid: v$.buildDate.$invalid }"
                v-model="v$.buildDate.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="special-equipment-buildUnitName">{{
              t$('ocmmsApp.specialEquipment.buildUnitName')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="buildUnitName"
              id="special-equipment-buildUnitName"
              data-cy="buildUnitName"
              :class="{ valid: !v$.buildUnitName.$invalid, invalid: v$.buildUnitName.$invalid }"
              v-model="v$.buildUnitName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="special-equipment-buildUnitUnitCode">{{
              t$('ocmmsApp.specialEquipment.buildUnitUnitCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="buildUnitUnitCode"
              id="special-equipment-buildUnitUnitCode"
              data-cy="buildUnitUnitCode"
              :class="{ valid: !v$.buildUnitUnitCode.$invalid, invalid: v$.buildUnitUnitCode.$invalid }"
              v-model="v$.buildUnitUnitCode.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="special-equipment-unitName">{{ t$('ocmmsApp.specialEquipment.unitName') }}</label>
            <input
              type="text"
              class="form-control"
              name="unitName"
              id="special-equipment-unitName"
              data-cy="unitName"
              :class="{ valid: !v$.unitName.$invalid, invalid: v$.unitName.$invalid }"
              v-model="v$.unitName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="special-equipment-desUseDate">{{ t$('ocmmsApp.specialEquipment.desUseDate') }}</label>
            <input
              type="number"
              class="form-control"
              name="desUseDate"
              id="special-equipment-desUseDate"
              data-cy="desUseDate"
              :class="{ valid: !v$.desUseDate.$invalid, invalid: v$.desUseDate.$invalid }"
              v-model.number="v$.desUseDate.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="special-equipment-createdBy">{{ t$('ocmmsApp.specialEquipment.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="special-equipment-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="special-equipment-createdDate">{{ t$('ocmmsApp.specialEquipment.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="special-equipment-createdDate"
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
            <label class="form-control-label" for="special-equipment-lastModifiedBy">{{
              t$('ocmmsApp.specialEquipment.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="special-equipment-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="special-equipment-lastModifiedDate">{{
              t$('ocmmsApp.specialEquipment.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="special-equipment-lastModifiedDate"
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
<script lang="ts" src="./special-equipment-update.component.ts"></script>
