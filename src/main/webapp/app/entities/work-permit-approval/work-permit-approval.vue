<template>
  <div>
    <h2 id="page-heading" data-cy="WorkPermitApprovalHeading">
      <span id="work-permit-approval">{{ t$('ocmmsApp.workPermitApproval.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.workPermitApproval.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'WorkPermitApprovalCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-work-permit-approval"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.workPermitApproval.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && workPermitApprovals?.length === 0">
      <span>{{ t$('ocmmsApp.workPermitApproval.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="workPermitApprovals?.length > 0">
      <table class="table table-striped" aria-describedby="workPermitApprovals">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('stepNumber')">
              <span>{{ t$('ocmmsApp.workPermitApproval.stepNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="stepNumber"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('stage')">
              <span>{{ t$('ocmmsApp.workPermitApproval.stage') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="stage"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('status')">
              <span>{{ t$('ocmmsApp.workPermitApproval.status') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="status"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('comment')">
              <span>{{ t$('ocmmsApp.workPermitApproval.comment') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="comment"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('assignedAt')">
              <span>{{ t$('ocmmsApp.workPermitApproval.assignedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="assignedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('decidedAt')">
              <span>{{ t$('ocmmsApp.workPermitApproval.decidedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="decidedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.workPermitApproval.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.workPermitApproval.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.workPermitApproval.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.workPermitApproval.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('workPermit.permitNumber')">
              <span>{{ t$('ocmmsApp.workPermitApproval.workPermit') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="workPermit.permitNumber"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('reviewer.fullName')">
              <span>{{ t$('ocmmsApp.workPermitApproval.reviewer') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="reviewer.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('actionBy.fullName')">
              <span>{{ t$('ocmmsApp.workPermitApproval.actionBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="actionBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="workPermitApproval in workPermitApprovals" :key="workPermitApproval.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'WorkPermitApprovalView', params: { workPermitApprovalId: workPermitApproval.id } }">{{
                workPermitApproval.id
              }}</router-link>
            </td>
            <td>{{ workPermitApproval.stepNumber }}</td>
            <td>{{ t$('ocmmsApp.PermitApprovalStage.' + workPermitApproval.stage) }}</td>
            <td>{{ t$('ocmmsApp.PermitApprovalStatus.' + workPermitApproval.status) }}</td>
            <td>{{ workPermitApproval.comment }}</td>
            <td>{{ formatDateShort(workPermitApproval.assignedAt) || '' }}</td>
            <td>{{ formatDateShort(workPermitApproval.decidedAt) || '' }}</td>
            <td>{{ workPermitApproval.createdBy }}</td>
            <td>{{ formatDateShort(workPermitApproval.createdDate) || '' }}</td>
            <td>{{ workPermitApproval.lastModifiedBy }}</td>
            <td>{{ formatDateShort(workPermitApproval.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="workPermitApproval.workPermit">
                <router-link :to="{ name: 'WorkPermitView', params: { workPermitId: workPermitApproval.workPermit.id } }">{{
                  workPermitApproval.workPermit.permitNumber
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="workPermitApproval.reviewer">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: workPermitApproval.reviewer.id } }">{{
                  workPermitApproval.reviewer.fullName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="workPermitApproval.actionBy">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: workPermitApproval.actionBy.id } }">{{
                  workPermitApproval.actionBy.fullName
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'WorkPermitApprovalView', params: { workPermitApprovalId: workPermitApproval.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'WorkPermitApprovalEdit', params: { workPermitApprovalId: workPermitApproval.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(workPermitApproval)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.workPermitApproval.delete.question" data-cy="workPermitApprovalDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-workPermitApproval-heading">{{ t$('ocmmsApp.workPermitApproval.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-workPermitApproval"
            data-cy="entityConfirmDeleteButton"
            @click="removeWorkPermitApproval"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="workPermitApprovals?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./work-permit-approval.component.ts"></script>
