<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.reportTemplate.home.createOrEditLabel" data-cy="ReportTemplateCreateUpdateHeading">
          {{ t$('ocmmsApp.reportTemplate.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="reportTemplate.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="reportTemplate.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-template-entityName">{{ t$('ocmmsApp.reportTemplate.entityName') }}</label>
            <input
              type="text"
              class="form-control"
              name="entityName"
              id="report-template-entityName"
              data-cy="entityName"
              :class="{ valid: !v$.entityName.$invalid, invalid: v$.entityName.$invalid }"
              v-model="v$.entityName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-template-description">{{ t$('ocmmsApp.reportTemplate.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="report-template-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-template-parameters">{{ t$('ocmmsApp.reportTemplate.parameters') }}</label>
            <input
              type="text"
              class="form-control"
              name="parameters"
              id="report-template-parameters"
              data-cy="parameters"
              :class="{ valid: !v$.parameters.$invalid, invalid: v$.parameters.$invalid }"
              v-model="v$.parameters.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-template-sqlQuery">{{ t$('ocmmsApp.reportTemplate.sqlQuery') }}</label>
            <input
              type="text"
              class="form-control"
              name="sqlQuery"
              id="report-template-sqlQuery"
              data-cy="sqlQuery"
              :class="{ valid: !v$.sqlQuery.$invalid, invalid: v$.sqlQuery.$invalid }"
              v-model="v$.sqlQuery.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-template-reportTemplate">{{
              t$('ocmmsApp.reportTemplate.reportTemplate')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="reportTemplate"
              id="report-template-reportTemplate"
              data-cy="reportTemplate"
              :class="{ valid: !v$.reportTemplate.$invalid, invalid: v$.reportTemplate.$invalid }"
              v-model="v$.reportTemplate.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-template-title">{{ t$('ocmmsApp.reportTemplate.title') }}</label>
            <input
              type="text"
              class="form-control"
              name="title"
              id="report-template-title"
              data-cy="title"
              :class="{ valid: !v$.title.$invalid, invalid: v$.title.$invalid }"
              v-model="v$.title.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-template-subReport">{{ t$('ocmmsApp.reportTemplate.subReport') }}</label>
            <input
              type="text"
              class="form-control"
              name="subReport"
              id="report-template-subReport"
              data-cy="subReport"
              :class="{ valid: !v$.subReport.$invalid, invalid: v$.subReport.$invalid }"
              v-model="v$.subReport.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-template-subReportEntityName">{{
              t$('ocmmsApp.reportTemplate.subReportEntityName')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="subReportEntityName"
              id="report-template-subReportEntityName"
              data-cy="subReportEntityName"
              :class="{ valid: !v$.subReportEntityName.$invalid, invalid: v$.subReportEntityName.$invalid }"
              v-model="v$.subReportEntityName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-template-createdBy">{{ t$('ocmmsApp.reportTemplate.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="report-template-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-template-createdDate">{{ t$('ocmmsApp.reportTemplate.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="report-template-createdDate"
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
            <label class="form-control-label" for="report-template-lastModifiedBy">{{
              t$('ocmmsApp.reportTemplate.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="report-template-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-template-lastModifiedDate">{{
              t$('ocmmsApp.reportTemplate.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="report-template-lastModifiedDate"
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
            <label for="report-template">{{ t$('ocmmsApp.reportTemplate.mailTemplate') }}</label>
            <select
              class="form-select"
              id="report-template-mailTemplates"
              data-cy="mailTemplate"
              multiple
              name="mailTemplate"
              v-if="reportTemplate.mailTemplates !== undefined"
              v-model="reportTemplate.mailTemplates"
            >
              <option
                :value="getSelected(reportTemplate.mailTemplates, mailTemplateOption, 'id')"
                v-for="mailTemplateOption in mailTemplates"
                :key="mailTemplateOption.id"
              >
                {{ mailTemplateOption.title }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label for="report-template">{{ t$('ocmmsApp.reportTemplate.reportDefine') }}</label>
            <select
              class="form-select"
              id="report-template-reportDefines"
              data-cy="reportDefine"
              multiple
              name="reportDefine"
              v-if="reportTemplate.reportDefines !== undefined"
              v-model="reportTemplate.reportDefines"
            >
              <option
                :value="getSelected(reportTemplate.reportDefines, reportDefineOption, 'id')"
                v-for="reportDefineOption in reportDefines"
                :key="reportDefineOption.id"
              >
                {{ reportDefineOption.title }}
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
<script lang="ts" src="./report-template-update.component.ts"></script>
