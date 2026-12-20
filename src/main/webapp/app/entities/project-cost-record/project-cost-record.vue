<template>
  <div>
    <h2 id="page-heading" data-cy="ProjectCostRecordHeading">
      <span id="project-cost-record">{{ t$('ocmmsApp.projectCostRecord.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.projectCostRecord.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ProjectCostRecordCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-project-cost-record"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.projectCostRecord.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && projectCostRecords?.length === 0">
      <span>{{ t$('ocmmsApp.projectCostRecord.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="projectCostRecords?.length > 0">
      <table class="table table-striped" aria-describedby="projectCostRecords">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('costCode')">
              <span>{{ t$('ocmmsApp.projectCostRecord.costCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="costCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('costType')">
              <span>{{ t$('ocmmsApp.projectCostRecord.costType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="costType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('incurredAt')">
              <span>{{ t$('ocmmsApp.projectCostRecord.incurredAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="incurredAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('amount')">
              <span>{{ t$('ocmmsApp.projectCostRecord.amount') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="amount"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('taxAmount')">
              <span>{{ t$('ocmmsApp.projectCostRecord.taxAmount') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="taxAmount"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('invoiceNumber')">
              <span>{{ t$('ocmmsApp.projectCostRecord.invoiceNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="invoiceNumber"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('vendorName')">
              <span>{{ t$('ocmmsApp.projectCostRecord.vendorName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="vendorName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.projectCostRecord.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('status')">
              <span>{{ t$('ocmmsApp.projectCostRecord.status') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="status"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('recordedAt')">
              <span>{{ t$('ocmmsApp.projectCostRecord.recordedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="recordedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.projectCostRecord.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.projectCostRecord.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.projectCostRecord.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.projectCostRecord.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('project.projectCode')">
              <span>{{ t$('ocmmsApp.projectCostRecord.project') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="project.projectCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('projectTask.taskCode')">
              <span>{{ t$('ocmmsApp.projectCostRecord.projectTask') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="projectTask.taskCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('resourceAllocation.allocationCode')">
              <span>{{ t$('ocmmsApp.projectCostRecord.resourceAllocation') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="resourceAllocation.allocationCode"
              ></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('currency.code')">
              <span>{{ t$('ocmmsApp.projectCostRecord.currency') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="currency.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('approvedBy.fullName')">
              <span>{{ t$('ocmmsApp.projectCostRecord.approvedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="approvedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="projectCostRecord in projectCostRecords" :key="projectCostRecord.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ProjectCostRecordView', params: { projectCostRecordId: projectCostRecord.id } }">{{
                projectCostRecord.id
              }}</router-link>
            </td>
            <td>{{ projectCostRecord.costCode }}</td>
            <td>{{ t$('ocmmsApp.ProjectCostType.' + projectCostRecord.costType) }}</td>
            <td>{{ projectCostRecord.incurredAt }}</td>
            <td>{{ projectCostRecord.amount }}</td>
            <td>{{ projectCostRecord.taxAmount }}</td>
            <td>{{ projectCostRecord.invoiceNumber }}</td>
            <td>{{ projectCostRecord.vendorName }}</td>
            <td>{{ projectCostRecord.description }}</td>
            <td>{{ t$('ocmmsApp.ProjectCostStatus.' + projectCostRecord.status) }}</td>
            <td>{{ formatDateShort(projectCostRecord.recordedAt) || '' }}</td>
            <td>{{ projectCostRecord.createdBy }}</td>
            <td>{{ formatDateShort(projectCostRecord.createdDate) || '' }}</td>
            <td>{{ projectCostRecord.lastModifiedBy }}</td>
            <td>{{ formatDateShort(projectCostRecord.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="projectCostRecord.project">
                <router-link :to="{ name: 'ProjectView', params: { projectId: projectCostRecord.project.id } }">{{
                  projectCostRecord.project.projectCode
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="projectCostRecord.projectTask">
                <router-link :to="{ name: 'ProjectTaskView', params: { projectTaskId: projectCostRecord.projectTask.id } }">{{
                  projectCostRecord.projectTask.taskCode
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="projectCostRecord.resourceAllocation">
                <router-link
                  :to="{
                    name: 'ProjectResourceAllocationView',
                    params: { projectResourceAllocationId: projectCostRecord.resourceAllocation.id },
                  }"
                  >{{ projectCostRecord.resourceAllocation.allocationCode }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="projectCostRecord.currency">
                <router-link :to="{ name: 'CurrencyView', params: { currencyId: projectCostRecord.currency.id } }">{{
                  projectCostRecord.currency.code
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="projectCostRecord.approvedBy">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: projectCostRecord.approvedBy.id } }">{{
                  projectCostRecord.approvedBy.fullName
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'ProjectCostRecordView', params: { projectCostRecordId: projectCostRecord.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'ProjectCostRecordEdit', params: { projectCostRecordId: projectCostRecord.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(projectCostRecord)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.projectCostRecord.delete.question" data-cy="projectCostRecordDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-projectCostRecord-heading">{{ t$('ocmmsApp.projectCostRecord.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-projectCostRecord"
            data-cy="entityConfirmDeleteButton"
            @click="removeProjectCostRecord"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="projectCostRecords?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./project-cost-record.component.ts"></script>
