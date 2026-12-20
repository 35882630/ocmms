<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.dashboardTopic.home.createOrEditLabel" data-cy="DashboardTopicCreateUpdateHeading">
          {{ t$('ocmmsApp.dashboardTopic.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="dashboardTopic.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="dashboardTopic.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-topic-title">{{ t$('ocmmsApp.dashboardTopic.title') }}</label>
            <input
              type="text"
              class="form-control"
              name="title"
              id="dashboard-topic-title"
              data-cy="title"
              :class="{ valid: !v$.title.$invalid, invalid: v$.title.$invalid }"
              v-model="v$.title.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-topic-department">{{ t$('ocmmsApp.dashboardTopic.department') }}</label>
            <input
              type="text"
              class="form-control"
              name="department"
              id="dashboard-topic-department"
              data-cy="department"
              :class="{ valid: !v$.department.$invalid, invalid: v$.department.$invalid }"
              v-model="v$.department.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-topic-description">{{ t$('ocmmsApp.dashboardTopic.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="dashboard-topic-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-topic-topic">{{ t$('ocmmsApp.dashboardTopic.topic') }}</label>
            <select
              class="form-select"
              name="topic"
              :class="{ valid: !v$.topic.$invalid, invalid: v$.topic.$invalid }"
              v-model="v$.topic.$model"
              id="dashboard-topic-topic"
              data-cy="topic"
            >
              <option v-for="topic in topicValues" :key="topic" :value="topic" :label="t$('ocmmsApp.Topic.' + topic)">{{ topic }}</option>
            </select>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="enabled"
              id="dashboard-topic-enabled"
              data-cy="enabled"
              :class="{ valid: !v$.enabled.$invalid, invalid: v$.enabled.$invalid }"
              v-model="v$.enabled.$model"
            />
            <label class="form-check-label" for="dashboard-topic-enabled">{{ t$('ocmmsApp.dashboardTopic.enabled') }}</label>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-topic-cronExpression">{{
              t$('ocmmsApp.dashboardTopic.cronExpression')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="cronExpression"
              id="dashboard-topic-cronExpression"
              data-cy="cronExpression"
              :class="{ valid: !v$.cronExpression.$invalid, invalid: v$.cronExpression.$invalid }"
              v-model="v$.cronExpression.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-topic-createdBy">{{ t$('ocmmsApp.dashboardTopic.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="dashboard-topic-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-topic-createdDate">{{ t$('ocmmsApp.dashboardTopic.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="dashboard-topic-createdDate"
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
            <label class="form-control-label" for="dashboard-topic-lastModifiedBy">{{
              t$('ocmmsApp.dashboardTopic.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="dashboard-topic-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-topic-lastModifiedDate">{{
              t$('ocmmsApp.dashboardTopic.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="dashboard-topic-lastModifiedDate"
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
<script lang="ts" src="./dashboard-topic-update.component.ts"></script>
