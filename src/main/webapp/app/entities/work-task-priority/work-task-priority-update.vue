<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.workTaskPriority.home.createOrEditLabel" data-cy="WorkTaskPriorityCreateUpdateHeading">
          {{ t$('ocmmsApp.workTaskPriority.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="workTaskPriority.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="workTaskPriority.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-task-priority-priority">{{ t$('ocmmsApp.workTaskPriority.priority') }}</label>
            <input
              type="text"
              class="form-control"
              name="priority"
              id="work-task-priority-priority"
              data-cy="priority"
              :class="{ valid: !v$.priority.$invalid, invalid: v$.priority.$invalid }"
              v-model="v$.priority.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-task-priority-schedule">{{ t$('ocmmsApp.workTaskPriority.schedule') }}</label>
            <input
              type="text"
              class="form-control"
              name="schedule"
              id="work-task-priority-schedule"
              data-cy="schedule"
              :class="{ valid: !v$.schedule.$invalid, invalid: v$.schedule.$invalid }"
              v-model="v$.schedule.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-task-priority-complete">{{ t$('ocmmsApp.workTaskPriority.complete') }}</label>
            <input
              type="text"
              class="form-control"
              name="complete"
              id="work-task-priority-complete"
              data-cy="complete"
              :class="{ valid: !v$.complete.$invalid, invalid: v$.complete.$invalid }"
              v-model="v$.complete.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-task-priority-description">{{ t$('ocmmsApp.workTaskPriority.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="work-task-priority-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-task-priority-createdBy">{{ t$('ocmmsApp.workTaskPriority.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="work-task-priority-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-task-priority-createdDate">{{ t$('ocmmsApp.workTaskPriority.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="work-task-priority-createdDate"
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
            <label class="form-control-label" for="work-task-priority-lastModifiedBy">{{
              t$('ocmmsApp.workTaskPriority.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="work-task-priority-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-task-priority-lastModifiedDate">{{
              t$('ocmmsApp.workTaskPriority.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="work-task-priority-lastModifiedDate"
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
<script lang="ts" src="./work-task-priority-update.component.ts"></script>
