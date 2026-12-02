<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.workTaskCategory.home.createOrEditLabel" data-cy="WorkTaskCategoryCreateUpdateHeading">
          {{ t$('ocmmsApp.workTaskCategory.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="workTaskCategory.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="workTaskCategory.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-task-category-code">{{ t$('ocmmsApp.workTaskCategory.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="work-task-category-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-task-category-description">{{ t$('ocmmsApp.workTaskCategory.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="work-task-category-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label for="work-task-category">{{ t$('ocmmsApp.workTaskCategory.workTask') }}</label>
            <select
              class="form-select"
              id="work-task-category-workTasks"
              data-cy="workTask"
              multiple
              name="workTask"
              v-if="workTaskCategory.workTasks !== undefined"
              v-model="workTaskCategory.workTasks"
            >
              <option
                :value="getSelected(workTaskCategory.workTasks, workTaskOption, 'id')"
                v-for="workTaskOption in workTasks"
                :key="workTaskOption.id"
              >
                {{ workTaskOption.id }}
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
<script lang="ts" src="./work-task-category-update.component.ts"></script>
