<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.reportDefine.home.createOrEditLabel" data-cy="ReportDefineCreateUpdateHeading">
          {{ t$('ocmmsApp.reportDefine.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="reportDefine.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="reportDefine.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-define-name">{{ t$('ocmmsApp.reportDefine.name') }}</label>
            <input
              type="text"
              class="form-control"
              name="name"
              id="report-define-name"
              data-cy="name"
              :class="{ valid: !v$.name.$invalid, invalid: v$.name.$invalid }"
              v-model="v$.name.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-define-parameters">{{ t$('ocmmsApp.reportDefine.parameters') }}</label>
            <input
              type="text"
              class="form-control"
              name="parameters"
              id="report-define-parameters"
              data-cy="parameters"
              :class="{ valid: !v$.parameters.$invalid, invalid: v$.parameters.$invalid }"
              v-model="v$.parameters.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-define-title">{{ t$('ocmmsApp.reportDefine.title') }}</label>
            <input
              type="text"
              class="form-control"
              name="title"
              id="report-define-title"
              data-cy="title"
              :class="{ valid: !v$.title.$invalid, invalid: v$.title.$invalid }"
              v-model="v$.title.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-define-entityName">{{ t$('ocmmsApp.reportDefine.entityName') }}</label>
            <input
              type="text"
              class="form-control"
              name="entityName"
              id="report-define-entityName"
              data-cy="entityName"
              :class="{ valid: !v$.entityName.$invalid, invalid: v$.entityName.$invalid }"
              v-model="v$.entityName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-define-createdBy">{{ t$('ocmmsApp.reportDefine.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="report-define-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-define-createdDate">{{ t$('ocmmsApp.reportDefine.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="report-define-createdDate"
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
            <label class="form-control-label" for="report-define-lastModifiedBy">{{ t$('ocmmsApp.reportDefine.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="report-define-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-define-lastModifiedDate">{{
              t$('ocmmsApp.reportDefine.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="report-define-lastModifiedDate"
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
            <label for="report-define">{{ t$('ocmmsApp.reportDefine.reportTemplate') }}</label>
            <select
              class="form-select"
              id="report-define-reportTemplates"
              data-cy="reportTemplate"
              multiple
              name="reportTemplate"
              v-if="reportDefine.reportTemplates !== undefined"
              v-model="reportDefine.reportTemplates"
            >
              <option
                :value="getSelected(reportDefine.reportTemplates, reportTemplateOption, 'id')"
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
<script lang="ts" src="./report-define-update.component.ts"></script>
