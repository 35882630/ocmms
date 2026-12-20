<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.lotoPotentialHazardous.home.createOrEditLabel" data-cy="LotoPotentialHazardousCreateUpdateHeading">
          {{ t$('ocmmsApp.lotoPotentialHazardous.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="lotoPotentialHazardous.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="lotoPotentialHazardous.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-potential-hazardous-code">{{ t$('ocmmsApp.lotoPotentialHazardous.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="loto-potential-hazardous-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-potential-hazardous-description">{{
              t$('ocmmsApp.lotoPotentialHazardous.description')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="loto-potential-hazardous-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-potential-hazardous-createdBy">{{
              t$('ocmmsApp.lotoPotentialHazardous.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="loto-potential-hazardous-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-potential-hazardous-createdDate">{{
              t$('ocmmsApp.lotoPotentialHazardous.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="loto-potential-hazardous-createdDate"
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
            <label class="form-control-label" for="loto-potential-hazardous-lastModifiedBy">{{
              t$('ocmmsApp.lotoPotentialHazardous.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="loto-potential-hazardous-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-potential-hazardous-lastModifiedDate">{{
              t$('ocmmsApp.lotoPotentialHazardous.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="loto-potential-hazardous-lastModifiedDate"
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
<script lang="ts" src="./loto-potential-hazardous-update.component.ts"></script>
