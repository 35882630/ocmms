<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="workTaskCategory">
        <h2 class="jh-entity-heading" data-cy="workTaskCategoryDetailsHeading">
          <span>{{ t$('ocmmsApp.workTaskCategory.detail.title') }}</span> {{ workTaskCategory.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.workTaskCategory.code') }}</span>
          </dt>
          <dd>
            <span>{{ workTaskCategory.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTaskCategory.description') }}</span>
          </dt>
          <dd>
            <span>{{ workTaskCategory.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTaskCategory.showInDropdown') }}</span>
          </dt>
          <dd>
            <span>{{ workTaskCategory.showInDropdown }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTaskCategory.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ workTaskCategory.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTaskCategory.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="workTaskCategory.createdDate">{{ formatDateLong(workTaskCategory.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTaskCategory.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ workTaskCategory.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTaskCategory.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="workTaskCategory.lastModifiedDate">{{ formatDateLong(workTaskCategory.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTaskCategory.workTask') }}</span>
          </dt>
          <dd>
            <span v-for="(workTask, i) in workTaskCategory.workTasks" :key="workTask.id"
              >{{ i > 0 ? ', ' : '' }}
              <router-link :to="{ name: 'WorkTaskView', params: { workTaskId: workTask.id } }">{{ workTask.id }}</router-link>
            </span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="workTaskCategory.id"
          :to="{ name: 'WorkTaskCategoryEdit', params: { workTaskCategoryId: workTaskCategory.id } }"
          custom
          v-slot="{ navigate }"
        >
          <button @click="navigate" class="btn btn-primary">
            <font-awesome-icon icon="pencil-alt"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.edit') }}</span>
          </button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./work-task-category-details.component.ts"></script>
