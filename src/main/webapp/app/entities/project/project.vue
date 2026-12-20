<template>
  <div>
    <h2 id="page-heading" data-cy="ProjectHeading">
      <span id="project">{{ t$('ocmmsApp.project.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.project.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ProjectCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-project"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.project.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && projects?.length === 0">
      <span>{{ t$('ocmmsApp.project.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="projects?.length > 0">
      <table class="table table-striped" aria-describedby="projects">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('projectCode')">
              <span>{{ t$('ocmmsApp.project.projectCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="projectCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('name')">
              <span>{{ t$('ocmmsApp.project.name') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="name"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('projectType')">
              <span>{{ t$('ocmmsApp.project.projectType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="projectType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('status')">
              <span>{{ t$('ocmmsApp.project.status') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="status"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('priority')">
              <span>{{ t$('ocmmsApp.project.priority') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="priority"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.project.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plannedStart')">
              <span>{{ t$('ocmmsApp.project.plannedStart') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plannedStart"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plannedFinish')">
              <span>{{ t$('ocmmsApp.project.plannedFinish') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plannedFinish"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('actualStart')">
              <span>{{ t$('ocmmsApp.project.actualStart') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="actualStart"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('actualFinish')">
              <span>{{ t$('ocmmsApp.project.actualFinish') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="actualFinish"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('approvedBudget')">
              <span>{{ t$('ocmmsApp.project.approvedBudget') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="approvedBudget"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('forecastCost')">
              <span>{{ t$('ocmmsApp.project.forecastCost') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="forecastCost"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('actualCost')">
              <span>{{ t$('ocmmsApp.project.actualCost') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="actualCost"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.project.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.project.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.project.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.project.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('manager.fullName')">
              <span>{{ t$('ocmmsApp.project.manager') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="manager.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('sponsor.fullName')">
              <span>{{ t$('ocmmsApp.project.sponsor') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="sponsor.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('customer.orgName')">
              <span>{{ t$('ocmmsApp.project.customer') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="customer.orgName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="project in projects" :key="project.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ProjectView', params: { projectId: project.id } }">{{ project.id }}</router-link>
            </td>
            <td>{{ project.projectCode }}</td>
            <td>{{ project.name }}</td>
            <td>{{ t$('ocmmsApp.ProjectType.' + project.projectType) }}</td>
            <td>{{ t$('ocmmsApp.ProjectStatus.' + project.status) }}</td>
            <td>{{ t$('ocmmsApp.ProjectPriority.' + project.priority) }}</td>
            <td>{{ project.description }}</td>
            <td>{{ project.plannedStart }}</td>
            <td>{{ project.plannedFinish }}</td>
            <td>{{ project.actualStart }}</td>
            <td>{{ project.actualFinish }}</td>
            <td>{{ project.approvedBudget }}</td>
            <td>{{ project.forecastCost }}</td>
            <td>{{ project.actualCost }}</td>
            <td>{{ project.createdBy }}</td>
            <td>{{ formatDateShort(project.createdDate) || '' }}</td>
            <td>{{ project.lastModifiedBy }}</td>
            <td>{{ formatDateShort(project.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="project.manager">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: project.manager.id } }">{{
                  project.manager.fullName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="project.sponsor">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: project.sponsor.id } }">{{
                  project.sponsor.fullName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="project.customer">
                <router-link :to="{ name: 'OrganizationView', params: { organizationId: project.customer.id } }">{{
                  project.customer.orgName
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'ProjectView', params: { projectId: project.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'ProjectEdit', params: { projectId: project.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(project)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
                  <font-awesome-icon icon="times"></font-awesome-icon>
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
        <span id="ocmmsApp.project.delete.question" data-cy="projectDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-project-heading">{{ t$('ocmmsApp.project.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-project"
            data-cy="entityConfirmDeleteButton"
            @click="removeProject"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="projects?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./project.component.ts"></script>
