<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="workTaskPriority">
        <h2 class="jh-entity-heading" data-cy="workTaskPriorityDetailsHeading">
          <span>{{ t$('ocmmsApp.workTaskPriority.detail.title') }}</span> {{ workTaskPriority.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.workTaskPriority.priority') }}</span>
          </dt>
          <dd>
            <span>{{ workTaskPriority.priority }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTaskPriority.schedule') }}</span>
          </dt>
          <dd>
            <span>{{ workTaskPriority.schedule }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTaskPriority.complete') }}</span>
          </dt>
          <dd>
            <span>{{ workTaskPriority.complete }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTaskPriority.description') }}</span>
          </dt>
          <dd>
            <span>{{ workTaskPriority.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTaskPriority.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ workTaskPriority.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTaskPriority.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="workTaskPriority.createdDate">{{ formatDateLong(workTaskPriority.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTaskPriority.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ workTaskPriority.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTaskPriority.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="workTaskPriority.lastModifiedDate">{{ formatDateLong(workTaskPriority.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="workTaskPriority.id"
          :to="{ name: 'WorkTaskPriorityEdit', params: { workTaskPriorityId: workTaskPriority.id } }"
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

<script lang="ts" src="./work-task-priority-details.component.ts"></script>
