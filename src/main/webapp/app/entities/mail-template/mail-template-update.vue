<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.mailTemplate.home.createOrEditLabel" data-cy="MailTemplateCreateUpdateHeading">
          {{ t$('ocmmsApp.mailTemplate.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="mailTemplate.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="mailTemplate.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="mail-template-content">{{ t$('ocmmsApp.mailTemplate.content') }}</label>
            <input
              type="text"
              class="form-control"
              name="content"
              id="mail-template-content"
              data-cy="content"
              :class="{ valid: !v$.content.$invalid, invalid: v$.content.$invalid }"
              v-model="v$.content.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="mail-template-title">{{ t$('ocmmsApp.mailTemplate.title') }}</label>
            <input
              type="text"
              class="form-control"
              name="title"
              id="mail-template-title"
              data-cy="title"
              :class="{ valid: !v$.title.$invalid, invalid: v$.title.$invalid }"
              v-model="v$.title.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="mail-template-template">{{ t$('ocmmsApp.mailTemplate.template') }}</label>
            <input
              type="text"
              class="form-control"
              name="template"
              id="mail-template-template"
              data-cy="template"
              :class="{ valid: !v$.template.$invalid, invalid: v$.template.$invalid }"
              v-model="v$.template.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="mail-template-name">{{ t$('ocmmsApp.mailTemplate.name') }}</label>
            <input
              type="text"
              class="form-control"
              name="name"
              id="mail-template-name"
              data-cy="name"
              :class="{ valid: !v$.name.$invalid, invalid: v$.name.$invalid }"
              v-model="v$.name.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="mail-template-recepientAddress">{{
              t$('ocmmsApp.mailTemplate.recepientAddress')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="recepientAddress"
              id="mail-template-recepientAddress"
              data-cy="recepientAddress"
              :class="{ valid: !v$.recepientAddress.$invalid, invalid: v$.recepientAddress.$invalid }"
              v-model="v$.recepientAddress.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="mail-template-copyAddress">{{ t$('ocmmsApp.mailTemplate.copyAddress') }}</label>
            <input
              type="text"
              class="form-control"
              name="copyAddress"
              id="mail-template-copyAddress"
              data-cy="copyAddress"
              :class="{ valid: !v$.copyAddress.$invalid, invalid: v$.copyAddress.$invalid }"
              v-model="v$.copyAddress.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="mail-template-createdBy">{{ t$('ocmmsApp.mailTemplate.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="mail-template-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="mail-template-createdDate">{{ t$('ocmmsApp.mailTemplate.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="mail-template-createdDate"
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
            <label class="form-control-label" for="mail-template-lastModifiedBy">{{ t$('ocmmsApp.mailTemplate.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="mail-template-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="mail-template-lastModifiedDate">{{
              t$('ocmmsApp.mailTemplate.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="mail-template-lastModifiedDate"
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
            <label for="mail-template">{{ t$('ocmmsApp.mailTemplate.reportTemplate') }}</label>
            <select
              class="form-select"
              id="mail-template-reportTemplates"
              data-cy="reportTemplate"
              multiple
              name="reportTemplate"
              v-if="mailTemplate.reportTemplates !== undefined"
              v-model="mailTemplate.reportTemplates"
            >
              <option
                :value="getSelected(mailTemplate.reportTemplates, reportTemplateOption, 'id')"
                v-for="reportTemplateOption in reportTemplates"
                :key="reportTemplateOption.id"
              >
                {{ reportTemplateOption.id }}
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
<script lang="ts" src="./mail-template-update.component.ts"></script>
