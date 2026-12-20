<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.artemisConfiguration.home.createOrEditLabel" data-cy="ArtemisConfigurationCreateUpdateHeading">
          {{ t$('ocmmsApp.artemisConfiguration.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="artemisConfiguration.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="artemisConfiguration.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="artemis-configuration-path">{{ t$('ocmmsApp.artemisConfiguration.path') }}</label>
            <input
              type="text"
              class="form-control"
              name="path"
              id="artemis-configuration-path"
              data-cy="path"
              :class="{ valid: !v$.path.$invalid, invalid: v$.path.$invalid }"
              v-model="v$.path.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="artemis-configuration-host">{{ t$('ocmmsApp.artemisConfiguration.host') }}</label>
            <input
              type="text"
              class="form-control"
              name="host"
              id="artemis-configuration-host"
              data-cy="host"
              :class="{ valid: !v$.host.$invalid, invalid: v$.host.$invalid }"
              v-model="v$.host.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="artemis-configuration-appKey">{{ t$('ocmmsApp.artemisConfiguration.appKey') }}</label>
            <input
              type="text"
              class="form-control"
              name="appKey"
              id="artemis-configuration-appKey"
              data-cy="appKey"
              :class="{ valid: !v$.appKey.$invalid, invalid: v$.appKey.$invalid }"
              v-model="v$.appKey.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="artemis-configuration-appSecret">{{
              t$('ocmmsApp.artemisConfiguration.appSecret')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="appSecret"
              id="artemis-configuration-appSecret"
              data-cy="appSecret"
              :class="{ valid: !v$.appSecret.$invalid, invalid: v$.appSecret.$invalid }"
              v-model="v$.appSecret.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="artemis-configuration-pageSize">{{
              t$('ocmmsApp.artemisConfiguration.pageSize')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="pageSize"
              id="artemis-configuration-pageSize"
              data-cy="pageSize"
              :class="{ valid: !v$.pageSize.$invalid, invalid: v$.pageSize.$invalid }"
              v-model="v$.pageSize.$model"
            />
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="enabled"
              id="artemis-configuration-enabled"
              data-cy="enabled"
              :class="{ valid: !v$.enabled.$invalid, invalid: v$.enabled.$invalid }"
              v-model="v$.enabled.$model"
            />
            <label class="form-check-label" for="artemis-configuration-enabled">{{ t$('ocmmsApp.artemisConfiguration.enabled') }}</label>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="artemis-configuration-createdBy">{{
              t$('ocmmsApp.artemisConfiguration.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="artemis-configuration-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="artemis-configuration-createdDate">{{
              t$('ocmmsApp.artemisConfiguration.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="artemis-configuration-createdDate"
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
            <label class="form-control-label" for="artemis-configuration-lastModifiedBy">{{
              t$('ocmmsApp.artemisConfiguration.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="artemis-configuration-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="artemis-configuration-lastModifiedDate">{{
              t$('ocmmsApp.artemisConfiguration.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="artemis-configuration-lastModifiedDate"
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
<script lang="ts" src="./artemis-configuration-update.component.ts"></script>
