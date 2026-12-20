<template>
  <div>
    <h2 id="page-heading" data-cy="ProjectPlanHeading">
      <span id="project-plan">{{ t$('ocmmsApp.projectPlan.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.projectPlan.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ProjectPlanCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-project-plan"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.projectPlan.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && projectPlans?.length === 0">
      <span>{{ t$('ocmmsApp.projectPlan.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="projectPlans?.length > 0">
      <table class="table table-striped" aria-describedby="projectPlans">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('planCode')">
              <span>{{ t$('ocmmsApp.projectPlan.planCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="planCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('versionNumber')">
              <span>{{ t$('ocmmsApp.projectPlan.versionNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="versionNumber"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('planType')">
              <span>{{ t$('ocmmsApp.projectPlan.planType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="planType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('status')">
              <span>{{ t$('ocmmsApp.projectPlan.status') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="status"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plannedStart')">
              <span>{{ t$('ocmmsApp.projectPlan.plannedStart') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plannedStart"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plannedFinish')">
              <span>{{ t$('ocmmsApp.projectPlan.plannedFinish') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plannedFinish"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('baselineStart')">
              <span>{{ t$('ocmmsApp.projectPlan.baselineStart') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="baselineStart"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('baselineFinish')">
              <span>{{ t$('ocmmsApp.projectPlan.baselineFinish') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="baselineFinish"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('budgetBaseline')">
              <span>{{ t$('ocmmsApp.projectPlan.budgetBaseline') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="budgetBaseline"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('approvedAt')">
              <span>{{ t$('ocmmsApp.projectPlan.approvedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="approvedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('changeSummary')">
              <span>{{ t$('ocmmsApp.projectPlan.changeSummary') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="changeSummary"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.projectPlan.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.projectPlan.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.projectPlan.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.projectPlan.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('project.projectCode')">
              <span>{{ t$('ocmmsApp.projectPlan.project') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="project.projectCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('approvedBy.fullName')">
              <span>{{ t$('ocmmsApp.projectPlan.approvedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="approvedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="projectPlan in projectPlans" :key="projectPlan.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ProjectPlanView', params: { projectPlanId: projectPlan.id } }">{{ projectPlan.id }}</router-link>
            </td>
            <td>{{ projectPlan.planCode }}</td>
            <td>{{ projectPlan.versionNumber }}</td>
            <td>{{ t$('ocmmsApp.ProjectPlanType.' + projectPlan.planType) }}</td>
            <td>{{ t$('ocmmsApp.ProjectPlanStatus.' + projectPlan.status) }}</td>
            <td>{{ projectPlan.plannedStart }}</td>
            <td>{{ projectPlan.plannedFinish }}</td>
            <td>{{ projectPlan.baselineStart }}</td>
            <td>{{ projectPlan.baselineFinish }}</td>
            <td>{{ projectPlan.budgetBaseline }}</td>
            <td>{{ formatDateShort(projectPlan.approvedAt) || '' }}</td>
            <td>{{ projectPlan.changeSummary }}</td>
            <td>{{ projectPlan.createdBy }}</td>
            <td>{{ formatDateShort(projectPlan.createdDate) || '' }}</td>
            <td>{{ projectPlan.lastModifiedBy }}</td>
            <td>{{ formatDateShort(projectPlan.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="projectPlan.project">
                <router-link :to="{ name: 'ProjectView', params: { projectId: projectPlan.project.id } }">{{
                  projectPlan.project.projectCode
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="projectPlan.approvedBy">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: projectPlan.approvedBy.id } }">{{
                  projectPlan.approvedBy.fullName
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'ProjectPlanView', params: { projectPlanId: projectPlan.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'ProjectPlanEdit', params: { projectPlanId: projectPlan.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(projectPlan)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.projectPlan.delete.question" data-cy="projectPlanDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-projectPlan-heading">{{ t$('ocmmsApp.projectPlan.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-projectPlan"
            data-cy="entityConfirmDeleteButton"
            @click="removeProjectPlan"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="projectPlans?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./project-plan.component.ts"></script>
