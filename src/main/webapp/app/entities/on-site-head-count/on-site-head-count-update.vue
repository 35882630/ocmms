<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.onSiteHeadCount.home.createOrEditLabel" data-cy="OnSiteHeadCountCreateUpdateHeading">
          {{ t$('ocmmsApp.onSiteHeadCount.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="onSiteHeadCount.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="onSiteHeadCount.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="on-site-head-count-orgIndexCode">{{
              t$('ocmmsApp.onSiteHeadCount.orgIndexCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="orgIndexCode"
              id="on-site-head-count-orgIndexCode"
              data-cy="orgIndexCode"
              :class="{ valid: !v$.orgIndexCode.$invalid, invalid: v$.orgIndexCode.$invalid }"
              v-model="v$.orgIndexCode.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="on-site-head-count-orgGroupName">{{
              t$('ocmmsApp.onSiteHeadCount.orgGroupName')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="orgGroupName"
              id="on-site-head-count-orgGroupName"
              data-cy="orgGroupName"
              :class="{ valid: !v$.orgGroupName.$invalid, invalid: v$.orgGroupName.$invalid }"
              v-model="v$.orgGroupName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="on-site-head-count-orgName">{{ t$('ocmmsApp.onSiteHeadCount.orgName') }}</label>
            <input
              type="text"
              class="form-control"
              name="orgName"
              id="on-site-head-count-orgName"
              data-cy="orgName"
              :class="{ valid: !v$.orgName.$invalid, invalid: v$.orgName.$invalid }"
              v-model="v$.orgName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="on-site-head-count-personType">{{ t$('ocmmsApp.onSiteHeadCount.personType') }}</label>
            <select
              class="form-select"
              name="personType"
              :class="{ valid: !v$.personType.$invalid, invalid: v$.personType.$invalid }"
              v-model="v$.personType.$model"
              id="on-site-head-count-personType"
              data-cy="personType"
              required
            >
              <option
                v-for="personType in personTypeValues"
                :key="personType"
                :value="personType"
                :label="t$('ocmmsApp.PersonType.' + personType)"
              >
                {{ personType }}
              </option>
            </select>
            <div v-if="v$.personType.$anyDirty && v$.personType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.personType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="on-site-head-count-orgCount">{{ t$('ocmmsApp.onSiteHeadCount.orgCount') }}</label>
            <input
              type="number"
              class="form-control"
              name="orgCount"
              id="on-site-head-count-orgCount"
              data-cy="orgCount"
              :class="{ valid: !v$.orgCount.$invalid, invalid: v$.orgCount.$invalid }"
              v-model.number="v$.orgCount.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="on-site-head-count-memo">{{ t$('ocmmsApp.onSiteHeadCount.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="on-site-head-count-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="on-site-head-count-createdBy">{{ t$('ocmmsApp.onSiteHeadCount.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="on-site-head-count-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="on-site-head-count-createdDate">{{ t$('ocmmsApp.onSiteHeadCount.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="on-site-head-count-createdDate"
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
            <label class="form-control-label" for="on-site-head-count-lastModifiedBy">{{
              t$('ocmmsApp.onSiteHeadCount.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="on-site-head-count-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="on-site-head-count-lastModifiedDate">{{
              t$('ocmmsApp.onSiteHeadCount.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="on-site-head-count-lastModifiedDate"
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
<script lang="ts" src="./on-site-head-count-update.component.ts"></script>
