<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.otTagConfiguration.home.createOrEditLabel" data-cy="OtTagConfigurationCreateUpdateHeading">
          {{ t$('ocmmsApp.otTagConfiguration.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="otTagConfiguration.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="otTagConfiguration.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-tag-configuration-tagName">{{ t$('ocmmsApp.otTagConfiguration.tagName') }}</label>
            <input
              type="text"
              class="form-control"
              name="tagName"
              id="ot-tag-configuration-tagName"
              data-cy="tagName"
              :class="{ valid: !v$.tagName.$invalid, invalid: v$.tagName.$invalid }"
              v-model="v$.tagName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-tag-configuration-tagAddress">{{
              t$('ocmmsApp.otTagConfiguration.tagAddress')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="tagAddress"
              id="ot-tag-configuration-tagAddress"
              data-cy="tagAddress"
              :class="{ valid: !v$.tagAddress.$invalid, invalid: v$.tagAddress.$invalid }"
              v-model="v$.tagAddress.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-tag-configuration-tagType">{{ t$('ocmmsApp.otTagConfiguration.tagType') }}</label>
            <select
              class="form-select"
              name="tagType"
              :class="{ valid: !v$.tagType.$invalid, invalid: v$.tagType.$invalid }"
              v-model="v$.tagType.$model"
              id="ot-tag-configuration-tagType"
              data-cy="tagType"
            >
              <option
                v-for="otTagType in otTagTypeValues"
                :key="otTagType"
                :value="otTagType"
                :label="t$('ocmmsApp.OtTagType.' + otTagType)"
              >
                {{ otTagType }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-tag-configuration-unit">{{ t$('ocmmsApp.otTagConfiguration.unit') }}</label>
            <input
              type="text"
              class="form-control"
              name="unit"
              id="ot-tag-configuration-unit"
              data-cy="unit"
              :class="{ valid: !v$.unit.$invalid, invalid: v$.unit.$invalid }"
              v-model="v$.unit.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-tag-configuration-gain">{{ t$('ocmmsApp.otTagConfiguration.gain') }}</label>
            <input
              type="number"
              class="form-control"
              name="gain"
              id="ot-tag-configuration-gain"
              data-cy="gain"
              :class="{ valid: !v$.gain.$invalid, invalid: v$.gain.$invalid }"
              v-model.number="v$.gain.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-tag-configuration-quantity">{{ t$('ocmmsApp.otTagConfiguration.quantity') }}</label>
            <input
              type="number"
              class="form-control"
              name="quantity"
              id="ot-tag-configuration-quantity"
              data-cy="quantity"
              :class="{ valid: !v$.quantity.$invalid, invalid: v$.quantity.$invalid }"
              v-model.number="v$.quantity.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-tag-configuration-valueRange">{{
              t$('ocmmsApp.otTagConfiguration.valueRange')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="valueRange"
              id="ot-tag-configuration-valueRange"
              data-cy="valueRange"
              :class="{ valid: !v$.valueRange.$invalid, invalid: v$.valueRange.$invalid }"
              v-model="v$.valueRange.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-tag-configuration-description">{{
              t$('ocmmsApp.otTagConfiguration.description')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="ot-tag-configuration-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-tag-configuration-singleValue">{{
              t$('ocmmsApp.otTagConfiguration.singleValue')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="singleValue"
              id="ot-tag-configuration-singleValue"
              data-cy="singleValue"
              :class="{ valid: !v$.singleValue.$invalid, invalid: v$.singleValue.$invalid }"
              v-model="v$.singleValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-tag-configuration-capacity">{{ t$('ocmmsApp.otTagConfiguration.capacity') }}</label>
            <input
              type="text"
              class="form-control"
              name="capacity"
              id="ot-tag-configuration-capacity"
              data-cy="capacity"
              :class="{ valid: !v$.capacity.$invalid, invalid: v$.capacity.$invalid }"
              v-model="v$.capacity.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-tag-configuration-dataType">{{ t$('ocmmsApp.otTagConfiguration.dataType') }}</label>
            <input
              type="text"
              class="form-control"
              name="dataType"
              id="ot-tag-configuration-dataType"
              data-cy="dataType"
              :class="{ valid: !v$.dataType.$invalid, invalid: v$.dataType.$invalid }"
              v-model="v$.dataType.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-tag-configuration-createdBy">{{ t$('ocmmsApp.otTagConfiguration.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="ot-tag-configuration-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-tag-configuration-createdDate">{{
              t$('ocmmsApp.otTagConfiguration.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="ot-tag-configuration-createdDate"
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
            <label class="form-control-label" for="ot-tag-configuration-lastModifiedBy">{{
              t$('ocmmsApp.otTagConfiguration.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="ot-tag-configuration-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-tag-configuration-lastModifiedDate">{{
              t$('ocmmsApp.otTagConfiguration.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="ot-tag-configuration-lastModifiedDate"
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
            <label class="form-control-label" for="ot-tag-configuration">{{ t$('ocmmsApp.otTagConfiguration.dataSource') }}</label>
            <select
              class="form-select"
              id="ot-tag-configuration-dataSource"
              data-cy="dataSource"
              name="dataSource"
              v-model="otTagConfiguration.dataSource"
            >
              <option :value="null"></option>
              <option
                :value="
                  otTagConfiguration.dataSource && otDataSourceOption.id === otTagConfiguration.dataSource.id
                    ? otTagConfiguration.dataSource
                    : otDataSourceOption
                "
                v-for="otDataSourceOption in otDataSources"
                :key="otDataSourceOption.id"
              >
                {{ otDataSourceOption.name }}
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
<script lang="ts" src="./ot-tag-configuration-update.component.ts"></script>
