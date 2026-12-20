<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.otDevice.home.createOrEditLabel" data-cy="OtDeviceCreateUpdateHeading">
          {{ t$('ocmmsApp.otDevice.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="otDevice.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="otDevice.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-device-description">{{ t$('ocmmsApp.otDevice.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="ot-device-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-device-name">{{ t$('ocmmsApp.otDevice.name') }}</label>
            <input
              type="text"
              class="form-control"
              name="name"
              id="ot-device-name"
              data-cy="name"
              :class="{ valid: !v$.name.$invalid, invalid: v$.name.$invalid }"
              v-model="v$.name.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-device-ipAddress">{{ t$('ocmmsApp.otDevice.ipAddress') }}</label>
            <input
              type="text"
              class="form-control"
              name="ipAddress"
              id="ot-device-ipAddress"
              data-cy="ipAddress"
              :class="{ valid: !v$.ipAddress.$invalid, invalid: v$.ipAddress.$invalid }"
              v-model="v$.ipAddress.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-device-memo">{{ t$('ocmmsApp.otDevice.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="ot-device-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-device-model">{{ t$('ocmmsApp.otDevice.model') }}</label>
            <input
              type="text"
              class="form-control"
              name="model"
              id="ot-device-model"
              data-cy="model"
              :class="{ valid: !v$.model.$invalid, invalid: v$.model.$invalid }"
              v-model="v$.model.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-device-location">{{ t$('ocmmsApp.otDevice.location') }}</label>
            <input
              type="text"
              class="form-control"
              name="location"
              id="ot-device-location"
              data-cy="location"
              :class="{ valid: !v$.location.$invalid, invalid: v$.location.$invalid }"
              v-model="v$.location.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-device-subnetMask">{{ t$('ocmmsApp.otDevice.subnetMask') }}</label>
            <input
              type="text"
              class="form-control"
              name="subnetMask"
              id="ot-device-subnetMask"
              data-cy="subnetMask"
              :class="{ valid: !v$.subnetMask.$invalid, invalid: v$.subnetMask.$invalid }"
              v-model="v$.subnetMask.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-device-userName">{{ t$('ocmmsApp.otDevice.userName') }}</label>
            <input
              type="text"
              class="form-control"
              name="userName"
              id="ot-device-userName"
              data-cy="userName"
              :class="{ valid: !v$.userName.$invalid, invalid: v$.userName.$invalid }"
              v-model="v$.userName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-device-password">{{ t$('ocmmsApp.otDevice.password') }}</label>
            <input
              type="text"
              class="form-control"
              name="password"
              id="ot-device-password"
              data-cy="password"
              :class="{ valid: !v$.password.$invalid, invalid: v$.password.$invalid }"
              v-model="v$.password.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-device-createdBy">{{ t$('ocmmsApp.otDevice.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="ot-device-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-device-createdDate">{{ t$('ocmmsApp.otDevice.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="ot-device-createdDate"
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
            <label class="form-control-label" for="ot-device-lastModifiedBy">{{ t$('ocmmsApp.otDevice.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="ot-device-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ot-device-lastModifiedDate">{{ t$('ocmmsApp.otDevice.lastModifiedDate') }}</label>
            <div class="d-flex">
              <input
                id="ot-device-lastModifiedDate"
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
<script lang="ts" src="./ot-device-update.component.ts"></script>
