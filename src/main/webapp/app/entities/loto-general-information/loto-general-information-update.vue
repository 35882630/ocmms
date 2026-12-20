<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.lotoGeneralInformation.home.createOrEditLabel" data-cy="LotoGeneralInformationCreateUpdateHeading">
          {{ t$('ocmmsApp.lotoGeneralInformation.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="lotoGeneralInformation.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="lotoGeneralInformation.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-general-information-logoUrl">{{
              t$('ocmmsApp.lotoGeneralInformation.logoUrl')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="logoUrl"
              id="loto-general-information-logoUrl"
              data-cy="logoUrl"
              :class="{ valid: !v$.logoUrl.$invalid, invalid: v$.logoUrl.$invalid }"
              v-model="v$.logoUrl.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-general-information-preparation">{{
              t$('ocmmsApp.lotoGeneralInformation.preparation')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="preparation"
              id="loto-general-information-preparation"
              data-cy="preparation"
              :class="{ valid: !v$.preparation.$invalid, invalid: v$.preparation.$invalid }"
              v-model="v$.preparation.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-general-information-restorationEnergySource">{{
              t$('ocmmsApp.lotoGeneralInformation.restorationEnergySource')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="restorationEnergySource"
              id="loto-general-information-restorationEnergySource"
              data-cy="restorationEnergySource"
              :class="{ valid: !v$.restorationEnergySource.$invalid, invalid: v$.restorationEnergySource.$invalid }"
              v-model="v$.restorationEnergySource.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-general-information-safetyReminder">{{
              t$('ocmmsApp.lotoGeneralInformation.safetyReminder')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="safetyReminder"
              id="loto-general-information-safetyReminder"
              data-cy="safetyReminder"
              :class="{ valid: !v$.safetyReminder.$invalid, invalid: v$.safetyReminder.$invalid }"
              v-model="v$.safetyReminder.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-general-information-shutdown">{{
              t$('ocmmsApp.lotoGeneralInformation.shutdown')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="shutdown"
              id="loto-general-information-shutdown"
              data-cy="shutdown"
              :class="{ valid: !v$.shutdown.$invalid, invalid: v$.shutdown.$invalid }"
              v-model="v$.shutdown.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-general-information-title">{{ t$('ocmmsApp.lotoGeneralInformation.title') }}</label>
            <input
              type="text"
              class="form-control"
              name="title"
              id="loto-general-information-title"
              data-cy="title"
              :class="{ valid: !v$.title.$invalid, invalid: v$.title.$invalid }"
              v-model="v$.title.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-general-information-execution">{{
              t$('ocmmsApp.lotoGeneralInformation.execution')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="execution"
              id="loto-general-information-execution"
              data-cy="execution"
              :class="{ valid: !v$.execution.$invalid, invalid: v$.execution.$invalid }"
              v-model="v$.execution.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-general-information-pointReminder">{{
              t$('ocmmsApp.lotoGeneralInformation.pointReminder')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="pointReminder"
              id="loto-general-information-pointReminder"
              data-cy="pointReminder"
              :class="{ valid: !v$.pointReminder.$invalid, invalid: v$.pointReminder.$invalid }"
              v-model="v$.pointReminder.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-general-information-createdBy">{{
              t$('ocmmsApp.lotoGeneralInformation.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="loto-general-information-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-general-information-createdDate">{{
              t$('ocmmsApp.lotoGeneralInformation.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="loto-general-information-createdDate"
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
            <label class="form-control-label" for="loto-general-information-lastModifiedBy">{{
              t$('ocmmsApp.lotoGeneralInformation.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="loto-general-information-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-general-information-lastModifiedDate">{{
              t$('ocmmsApp.lotoGeneralInformation.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="loto-general-information-lastModifiedDate"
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
<script lang="ts" src="./loto-general-information-update.component.ts"></script>
