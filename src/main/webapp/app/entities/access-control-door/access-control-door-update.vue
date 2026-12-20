<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.accessControlDoor.home.createOrEditLabel" data-cy="AccessControlDoorCreateUpdateHeading">
          {{ t$('ocmmsApp.accessControlDoor.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="accessControlDoor.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="accessControlDoor.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="access-control-door-doorIndexCode">{{
              t$('ocmmsApp.accessControlDoor.doorIndexCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="doorIndexCode"
              id="access-control-door-doorIndexCode"
              data-cy="doorIndexCode"
              :class="{ valid: !v$.doorIndexCode.$invalid, invalid: v$.doorIndexCode.$invalid }"
              v-model="v$.doorIndexCode.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="access-control-door-doorName">{{ t$('ocmmsApp.accessControlDoor.doorName') }}</label>
            <input
              type="text"
              class="form-control"
              name="doorName"
              id="access-control-door-doorName"
              data-cy="doorName"
              :class="{ valid: !v$.doorName.$invalid, invalid: v$.doorName.$invalid }"
              v-model="v$.doorName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="access-control-door-memo">{{ t$('ocmmsApp.accessControlDoor.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="access-control-door-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="access-control-door-description">{{
              t$('ocmmsApp.accessControlDoor.description')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="access-control-door-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="access-control-door-functionType">{{
              t$('ocmmsApp.accessControlDoor.functionType')
            }}</label>
            <select
              class="form-select"
              name="functionType"
              :class="{ valid: !v$.functionType.$invalid, invalid: v$.functionType.$invalid }"
              v-model="v$.functionType.$model"
              id="access-control-door-functionType"
              data-cy="functionType"
            >
              <option
                v-for="doorFunctionType in doorFunctionTypeValues"
                :key="doorFunctionType"
                :value="doorFunctionType"
                :label="t$('ocmmsApp.DoorFunctionType.' + doorFunctionType)"
              >
                {{ doorFunctionType }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="access-control-door-inAndOutType">{{
              t$('ocmmsApp.accessControlDoor.inAndOutType')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="inAndOutType"
              id="access-control-door-inAndOutType"
              data-cy="inAndOutType"
              :class="{ valid: !v$.inAndOutType.$invalid, invalid: v$.inAndOutType.$invalid }"
              v-model="v$.inAndOutType.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="access-control-door-createdBy">{{ t$('ocmmsApp.accessControlDoor.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="access-control-door-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="access-control-door-createdDate">{{
              t$('ocmmsApp.accessControlDoor.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="access-control-door-createdDate"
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
            <label class="form-control-label" for="access-control-door-lastModifiedBy">{{
              t$('ocmmsApp.accessControlDoor.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="access-control-door-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="access-control-door-lastModifiedDate">{{
              t$('ocmmsApp.accessControlDoor.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="access-control-door-lastModifiedDate"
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
<script lang="ts" src="./access-control-door-update.component.ts"></script>
