<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.dashboardSubTopic.home.createOrEditLabel" data-cy="DashboardSubTopicCreateUpdateHeading">
          {{ t$('ocmmsApp.dashboardSubTopic.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="dashboardSubTopic.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="dashboardSubTopic.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-sub-topic-department">{{ t$('ocmmsApp.dashboardSubTopic.department') }}</label>
            <input
              type="text"
              class="form-control"
              name="department"
              id="dashboard-sub-topic-department"
              data-cy="department"
              :class="{ valid: !v$.department.$invalid, invalid: v$.department.$invalid }"
              v-model="v$.department.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-sub-topic-title">{{ t$('ocmmsApp.dashboardSubTopic.title') }}</label>
            <input
              type="text"
              class="form-control"
              name="title"
              id="dashboard-sub-topic-title"
              data-cy="title"
              :class="{ valid: !v$.title.$invalid, invalid: v$.title.$invalid }"
              v-model="v$.title.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-sub-topic-subTopic">{{ t$('ocmmsApp.dashboardSubTopic.subTopic') }}</label>
            <input
              type="text"
              class="form-control"
              name="subTopic"
              id="dashboard-sub-topic-subTopic"
              data-cy="subTopic"
              :class="{ valid: !v$.subTopic.$invalid, invalid: v$.subTopic.$invalid }"
              v-model="v$.subTopic.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-sub-topic-description">{{
              t$('ocmmsApp.dashboardSubTopic.description')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="dashboard-sub-topic-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-sub-topic-sequence">{{ t$('ocmmsApp.dashboardSubTopic.sequence') }}</label>
            <input
              type="number"
              class="form-control"
              name="sequence"
              id="dashboard-sub-topic-sequence"
              data-cy="sequence"
              :class="{ valid: !v$.sequence.$invalid, invalid: v$.sequence.$invalid }"
              v-model.number="v$.sequence.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-sub-topic-periodCount">{{
              t$('ocmmsApp.dashboardSubTopic.periodCount')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="periodCount"
              id="dashboard-sub-topic-periodCount"
              data-cy="periodCount"
              :class="{ valid: !v$.periodCount.$invalid, invalid: v$.periodCount.$invalid }"
              v-model.number="v$.periodCount.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-sub-topic-uom">{{ t$('ocmmsApp.dashboardSubTopic.uom') }}</label>
            <input
              type="text"
              class="form-control"
              name="uom"
              id="dashboard-sub-topic-uom"
              data-cy="uom"
              :class="{ valid: !v$.uom.$invalid, invalid: v$.uom.$invalid }"
              v-model="v$.uom.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-sub-topic-format">{{ t$('ocmmsApp.dashboardSubTopic.format') }}</label>
            <input
              type="text"
              class="form-control"
              name="format"
              id="dashboard-sub-topic-format"
              data-cy="format"
              :class="{ valid: !v$.format.$invalid, invalid: v$.format.$invalid }"
              v-model="v$.format.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-sub-topic-legend">{{ t$('ocmmsApp.dashboardSubTopic.legend') }}</label>
            <input
              type="text"
              class="form-control"
              name="legend"
              id="dashboard-sub-topic-legend"
              data-cy="legend"
              :class="{ valid: !v$.legend.$invalid, invalid: v$.legend.$invalid }"
              v-model="v$.legend.$model"
            />
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="enabled"
              id="dashboard-sub-topic-enabled"
              data-cy="enabled"
              :class="{ valid: !v$.enabled.$invalid, invalid: v$.enabled.$invalid }"
              v-model="v$.enabled.$model"
            />
            <label class="form-check-label" for="dashboard-sub-topic-enabled">{{ t$('ocmmsApp.dashboardSubTopic.enabled') }}</label>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-sub-topic-serviceClass">{{
              t$('ocmmsApp.dashboardSubTopic.serviceClass')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="serviceClass"
              id="dashboard-sub-topic-serviceClass"
              data-cy="serviceClass"
              :class="{ valid: !v$.serviceClass.$invalid, invalid: v$.serviceClass.$invalid }"
              v-model="v$.serviceClass.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-sub-topic-periodType">{{ t$('ocmmsApp.dashboardSubTopic.periodType') }}</label>
            <select
              class="form-select"
              name="periodType"
              :class="{ valid: !v$.periodType.$invalid, invalid: v$.periodType.$invalid }"
              v-model="v$.periodType.$model"
              id="dashboard-sub-topic-periodType"
              data-cy="periodType"
            >
              <option
                v-for="periodType in periodTypeValues"
                :key="periodType"
                :value="periodType"
                :label="t$('ocmmsApp.PeriodType.' + periodType)"
              >
                {{ periodType }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-sub-topic-chartType">{{ t$('ocmmsApp.dashboardSubTopic.chartType') }}</label>
            <select
              class="form-select"
              name="chartType"
              :class="{ valid: !v$.chartType.$invalid, invalid: v$.chartType.$invalid }"
              v-model="v$.chartType.$model"
              id="dashboard-sub-topic-chartType"
              data-cy="chartType"
            >
              <option
                v-for="chartType in chartTypeValues"
                :key="chartType"
                :value="chartType"
                :label="t$('ocmmsApp.ChartType.' + chartType)"
              >
                {{ chartType }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-sub-topic-createdBy">{{ t$('ocmmsApp.dashboardSubTopic.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="dashboard-sub-topic-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-sub-topic-createdDate">{{
              t$('ocmmsApp.dashboardSubTopic.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="dashboard-sub-topic-createdDate"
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
            <label class="form-control-label" for="dashboard-sub-topic-lastModifiedBy">{{
              t$('ocmmsApp.dashboardSubTopic.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="dashboard-sub-topic-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-sub-topic-lastModifiedDate">{{
              t$('ocmmsApp.dashboardSubTopic.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="dashboard-sub-topic-lastModifiedDate"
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
            <label class="form-control-label" for="dashboard-sub-topic">{{ t$('ocmmsApp.dashboardSubTopic.dashboardTopic') }}</label>
            <select
              class="form-select"
              id="dashboard-sub-topic-dashboardTopic"
              data-cy="dashboardTopic"
              name="dashboardTopic"
              v-model="dashboardSubTopic.dashboardTopic"
            >
              <option :value="null"></option>
              <option
                :value="
                  dashboardSubTopic.dashboardTopic && dashboardTopicOption.id === dashboardSubTopic.dashboardTopic.id
                    ? dashboardSubTopic.dashboardTopic
                    : dashboardTopicOption
                "
                v-for="dashboardTopicOption in dashboardTopics"
                :key="dashboardTopicOption.id"
              >
                {{ dashboardTopicOption.topic }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-sub-topic">{{ t$('ocmmsApp.dashboardSubTopic.owner') }}</label>
            <select class="form-select" id="dashboard-sub-topic-owner" data-cy="owner" name="owner" v-model="dashboardSubTopic.owner">
              <option :value="null"></option>
              <option
                :value="
                  dashboardSubTopic.owner && organizationMemberOption.id === dashboardSubTopic.owner.id
                    ? dashboardSubTopic.owner
                    : organizationMemberOption
                "
                v-for="organizationMemberOption in organizationMembers"
                :key="organizationMemberOption.id"
              >
                {{ organizationMemberOption.fullName }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-sub-topic">{{ t$('ocmmsApp.dashboardSubTopic.otTagName') }}</label>
            <select
              class="form-select"
              id="dashboard-sub-topic-otTagName"
              data-cy="otTagName"
              name="otTagName"
              v-model="dashboardSubTopic.otTagName"
            >
              <option :value="null"></option>
              <option
                :value="
                  dashboardSubTopic.otTagName && otTagConfigurationOption.id === dashboardSubTopic.otTagName.id
                    ? dashboardSubTopic.otTagName
                    : otTagConfigurationOption
                "
                v-for="otTagConfigurationOption in otTagConfigurations"
                :key="otTagConfigurationOption.id"
              >
                {{ otTagConfigurationOption.tagName }}
              </option>
            </select>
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
<script lang="ts" src="./dashboard-sub-topic-update.component.ts"></script>
