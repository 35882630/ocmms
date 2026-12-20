<template>
  <div>
    <h2 id="page-heading" data-cy="ProjectSummaryHeading">
      <span id="project-summary">{{ t$('ocmmsApp.projectSummary.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.projectSummary.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ProjectSummaryCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-project-summary"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.projectSummary.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && projectSummaries?.length === 0">
      <span>{{ t$('ocmmsApp.projectSummary.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="projectSummaries?.length > 0">
      <table class="table table-striped" aria-describedby="projectSummaries">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('summaryCode')">
              <span>{{ t$('ocmmsApp.projectSummary.summaryCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="summaryCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('summaryType')">
              <span>{{ t$('ocmmsApp.projectSummary.summaryType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="summaryType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('periodStart')">
              <span>{{ t$('ocmmsApp.projectSummary.periodStart') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="periodStart"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('periodEnd')">
              <span>{{ t$('ocmmsApp.projectSummary.periodEnd') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="periodEnd"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('overallStatus')">
              <span>{{ t$('ocmmsApp.projectSummary.overallStatus') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="overallStatus"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('executiveSummary')">
              <span>{{ t$('ocmmsApp.projectSummary.executiveSummary') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="executiveSummary"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('completedMilestones')">
              <span>{{ t$('ocmmsApp.projectSummary.completedMilestones') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="completedMilestones"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('risksAndIssues')">
              <span>{{ t$('ocmmsApp.projectSummary.risksAndIssues') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="risksAndIssues"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lessonsLearned')">
              <span>{{ t$('ocmmsApp.projectSummary.lessonsLearned') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lessonsLearned"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('nextSteps')">
              <span>{{ t$('ocmmsApp.projectSummary.nextSteps') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="nextSteps"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('finalCost')">
              <span>{{ t$('ocmmsApp.projectSummary.finalCost') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="finalCost"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('reportedAt')">
              <span>{{ t$('ocmmsApp.projectSummary.reportedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="reportedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.projectSummary.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.projectSummary.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.projectSummary.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.projectSummary.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('project.projectCode')">
              <span>{{ t$('ocmmsApp.projectSummary.project') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="project.projectCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('reportedBy.fullName')">
              <span>{{ t$('ocmmsApp.projectSummary.reportedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="reportedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="projectSummary in projectSummaries" :key="projectSummary.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ProjectSummaryView', params: { projectSummaryId: projectSummary.id } }">{{
                projectSummary.id
              }}</router-link>
            </td>
            <td>{{ projectSummary.summaryCode }}</td>
            <td>{{ t$('ocmmsApp.ProjectSummaryType.' + projectSummary.summaryType) }}</td>
            <td>{{ projectSummary.periodStart }}</td>
            <td>{{ projectSummary.periodEnd }}</td>
            <td>{{ t$('ocmmsApp.ProjectStatus.' + projectSummary.overallStatus) }}</td>
            <td>{{ projectSummary.executiveSummary }}</td>
            <td>{{ projectSummary.completedMilestones }}</td>
            <td>{{ projectSummary.risksAndIssues }}</td>
            <td>{{ projectSummary.lessonsLearned }}</td>
            <td>{{ projectSummary.nextSteps }}</td>
            <td>{{ projectSummary.finalCost }}</td>
            <td>{{ formatDateShort(projectSummary.reportedAt) || '' }}</td>
            <td>{{ projectSummary.createdBy }}</td>
            <td>{{ formatDateShort(projectSummary.createdDate) || '' }}</td>
            <td>{{ projectSummary.lastModifiedBy }}</td>
            <td>{{ formatDateShort(projectSummary.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="projectSummary.project">
                <router-link :to="{ name: 'ProjectView', params: { projectId: projectSummary.project.id } }">{{
                  projectSummary.project.projectCode
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="projectSummary.reportedBy">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: projectSummary.reportedBy.id } }">{{
                  projectSummary.reportedBy.fullName
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'ProjectSummaryView', params: { projectSummaryId: projectSummary.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'ProjectSummaryEdit', params: { projectSummaryId: projectSummary.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(projectSummary)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.projectSummary.delete.question" data-cy="projectSummaryDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-projectSummary-heading">{{ t$('ocmmsApp.projectSummary.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-projectSummary"
            data-cy="entityConfirmDeleteButton"
            @click="removeProjectSummary"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="projectSummaries?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./project-summary.component.ts"></script>
