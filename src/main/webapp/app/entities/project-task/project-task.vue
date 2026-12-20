<template>
  <div>
    <h2 id="page-heading" data-cy="ProjectTaskHeading">
      <span id="project-task">{{ t$('ocmmsApp.projectTask.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.projectTask.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ProjectTaskCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-project-task"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.projectTask.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && projectTasks?.length === 0">
      <span>{{ t$('ocmmsApp.projectTask.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="projectTasks?.length > 0">
      <table class="table table-striped" aria-describedby="projectTasks">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('taskCode')">
              <span>{{ t$('ocmmsApp.projectTask.taskCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="taskCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('wbsCode')">
              <span>{{ t$('ocmmsApp.projectTask.wbsCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="wbsCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('name')">
              <span>{{ t$('ocmmsApp.projectTask.name') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="name"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.projectTask.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('taskType')">
              <span>{{ t$('ocmmsApp.projectTask.taskType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="taskType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('status')">
              <span>{{ t$('ocmmsApp.projectTask.status') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="status"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('priority')">
              <span>{{ t$('ocmmsApp.projectTask.priority') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="priority"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('sortOrder')">
              <span>{{ t$('ocmmsApp.projectTask.sortOrder') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="sortOrder"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plannedStart')">
              <span>{{ t$('ocmmsApp.projectTask.plannedStart') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plannedStart"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plannedFinish')">
              <span>{{ t$('ocmmsApp.projectTask.plannedFinish') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plannedFinish"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('baselineStart')">
              <span>{{ t$('ocmmsApp.projectTask.baselineStart') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="baselineStart"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('baselineFinish')">
              <span>{{ t$('ocmmsApp.projectTask.baselineFinish') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="baselineFinish"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('actualStart')">
              <span>{{ t$('ocmmsApp.projectTask.actualStart') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="actualStart"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('actualFinish')">
              <span>{{ t$('ocmmsApp.projectTask.actualFinish') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="actualFinish"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('progressPct')">
              <span>{{ t$('ocmmsApp.projectTask.progressPct') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="progressPct"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('estimatedHours')">
              <span>{{ t$('ocmmsApp.projectTask.estimatedHours') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="estimatedHours"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('actualHours')">
              <span>{{ t$('ocmmsApp.projectTask.actualHours') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="actualHours"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plannedCost')">
              <span>{{ t$('ocmmsApp.projectTask.plannedCost') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plannedCost"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('actualCost')">
              <span>{{ t$('ocmmsApp.projectTask.actualCost') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="actualCost"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.projectTask.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.projectTask.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.projectTask.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.projectTask.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('project.projectCode')">
              <span>{{ t$('ocmmsApp.projectTask.project') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="project.projectCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plan.planCode')">
              <span>{{ t$('ocmmsApp.projectTask.plan') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plan.planCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('parent.wbsCode')">
              <span>{{ t$('ocmmsApp.projectTask.parent') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="parent.wbsCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('assignee.fullName')">
              <span>{{ t$('ocmmsApp.projectTask.assignee') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="assignee.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="projectTask in projectTasks" :key="projectTask.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ProjectTaskView', params: { projectTaskId: projectTask.id } }">{{ projectTask.id }}</router-link>
            </td>
            <td>{{ projectTask.taskCode }}</td>
            <td>{{ projectTask.wbsCode }}</td>
            <td>{{ projectTask.name }}</td>
            <td>{{ projectTask.description }}</td>
            <td>{{ t$('ocmmsApp.ProjectTaskType.' + projectTask.taskType) }}</td>
            <td>{{ t$('ocmmsApp.ProjectTaskStatus.' + projectTask.status) }}</td>
            <td>{{ t$('ocmmsApp.ProjectPriority.' + projectTask.priority) }}</td>
            <td>{{ projectTask.sortOrder }}</td>
            <td>{{ projectTask.plannedStart }}</td>
            <td>{{ projectTask.plannedFinish }}</td>
            <td>{{ projectTask.baselineStart }}</td>
            <td>{{ projectTask.baselineFinish }}</td>
            <td>{{ projectTask.actualStart }}</td>
            <td>{{ projectTask.actualFinish }}</td>
            <td>{{ projectTask.progressPct }}</td>
            <td>{{ projectTask.estimatedHours }}</td>
            <td>{{ projectTask.actualHours }}</td>
            <td>{{ projectTask.plannedCost }}</td>
            <td>{{ projectTask.actualCost }}</td>
            <td>{{ projectTask.createdBy }}</td>
            <td>{{ formatDateShort(projectTask.createdDate) || '' }}</td>
            <td>{{ projectTask.lastModifiedBy }}</td>
            <td>{{ formatDateShort(projectTask.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="projectTask.project">
                <router-link :to="{ name: 'ProjectView', params: { projectId: projectTask.project.id } }">{{
                  projectTask.project.projectCode
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="projectTask.plan">
                <router-link :to="{ name: 'ProjectPlanView', params: { projectPlanId: projectTask.plan.id } }">{{
                  projectTask.plan.planCode
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="projectTask.parent">
                <router-link :to="{ name: 'ProjectTaskView', params: { projectTaskId: projectTask.parent.id } }">{{
                  projectTask.parent.wbsCode
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="projectTask.assignee">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: projectTask.assignee.id } }">{{
                  projectTask.assignee.fullName
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'ProjectTaskView', params: { projectTaskId: projectTask.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'ProjectTaskEdit', params: { projectTaskId: projectTask.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(projectTask)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
                  <font-awesome-icon icon="trash"></font-awesome-icon>
                  <span class="d-none d-md-inline">{{ t$('entity.action.delete') }}</span>
                </b-button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
    <b-modal ref="removeEntity" id="removeEntity">
      <template #title>
        <span id="ocmmsApp.projectTask.delete.question" data-cy="projectTaskDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-projectTask-heading">{{ t$('ocmmsApp.projectTask.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-projectTask"
            data-cy="entityConfirmDeleteButton"
            @click="removeProjectTask"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="projectTasks?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./project-task.component.ts"></script>
