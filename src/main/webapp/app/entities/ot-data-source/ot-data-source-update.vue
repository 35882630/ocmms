<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.otDataSource.home.createOrEditLabel" data-cy="OtDataSourceCreateUpdateHeading">
          {{ t$('ocmmsApp.otDataSource.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="otDataSource.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="otDataSource.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-data-source-name">{{ t$('ocmmsApp.otDataSource.name') }}</label>
            <input
              type="text"
              class="form-control"
              name="name"
              id="ot-data-source-name"
              data-cy="name"
              :class="{ valid: !v$.name.$invalid, invalid: v$.name.$invalid }"
              v-model="v$.name.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-data-source-connectionString">{{
              t$('ocmmsApp.otDataSource.connectionString')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="connectionString"
              id="ot-data-source-connectionString"
              data-cy="connectionString"
              :class="{ valid: !v$.connectionString.$invalid, invalid: v$.connectionString.$invalid }"
              v-model="v$.connectionString.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-data-source-description">{{ t$('ocmmsApp.otDataSource.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="ot-data-source-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-data-source-createdBy">{{ t$('ocmmsApp.otDataSource.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="ot-data-source-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-data-source-createdDate">{{ t$('ocmmsApp.otDataSource.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="ot-data-source-createdDate"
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
            <label class="form-control-label" for="ot-data-source-lastModifiedBy">{{ t$('ocmmsApp.otDataSource.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="ot-data-source-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-data-source-lastModifiedDate">{{
              t$('ocmmsApp.otDataSource.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="ot-data-source-lastModifiedDate"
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
            <label class="form-control-label" for="ot-data-source">{{ t$('ocmmsApp.otDataSource.otDevice') }}</label>
            <select class="form-select" id="ot-data-source-otDevice" data-cy="otDevice" name="otDevice" v-model="otDataSource.otDevice">
              <option :value="null"></option>
              <option
                :value="otDataSource.otDevice && otDeviceOption.id === otDataSource.otDevice.id ? otDataSource.otDevice : otDeviceOption"
                v-for="otDeviceOption in otDevices"
                :key="otDeviceOption.id"
              >
                {{ otDeviceOption.name }}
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
<script lang="ts" src="./ot-data-source-update.component.ts"></script>
