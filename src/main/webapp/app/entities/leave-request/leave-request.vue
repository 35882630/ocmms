<template>
  <div>
    <h2 id="page-heading" data-cy="LeaveRequestHeading">
      <span id="leave-request">{{ t$('ocmmsApp.leaveRequest.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.leaveRequest.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'LeaveRequestCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-leave-request"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.leaveRequest.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && leaveRequests?.length === 0">
      <span>{{ t$('ocmmsApp.leaveRequest.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="leaveRequests?.length > 0">
      <table class="table table-striped" aria-describedby="leaveRequests">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('requestCode')">
              <span>{{ t$('ocmmsApp.leaveRequest.requestCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="requestCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('leaveType')">
              <span>{{ t$('ocmmsApp.leaveRequest.leaveType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="leaveType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('startDateTime')">
              <span>{{ t$('ocmmsApp.leaveRequest.startDateTime') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="startDateTime"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('endDateTime')">
              <span>{{ t$('ocmmsApp.leaveRequest.endDateTime') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="endDateTime"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('approveDateTime')">
              <span>{{ t$('ocmmsApp.leaveRequest.approveDateTime') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="approveDateTime"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('requestDate')">
              <span>{{ t$('ocmmsApp.leaveRequest.requestDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="requestDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('durationHours')">
              <span>{{ t$('ocmmsApp.leaveRequest.durationHours') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="durationHours"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.leaveRequest.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('attachments')">
              <span>{{ t$('ocmmsApp.leaveRequest.attachments') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="attachments"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('status')">
              <span>{{ t$('ocmmsApp.leaveRequest.status') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="status"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('submittedAt')">
              <span>{{ t$('ocmmsApp.leaveRequest.submittedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="submittedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('decisionComment')">
              <span>{{ t$('ocmmsApp.leaveRequest.decisionComment') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="decisionComment"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.leaveRequest.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.leaveRequest.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.leaveRequest.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.leaveRequest.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('requestor.fullName')">
              <span>{{ t$('ocmmsApp.leaveRequest.requestor') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="requestor.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('approver.fullName')">
              <span>{{ t$('ocmmsApp.leaveRequest.approver') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="approver.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="leaveRequest in leaveRequests" :key="leaveRequest.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'LeaveRequestView', params: { leaveRequestId: leaveRequest.id } }">{{
                leaveRequest.id
              }}</router-link>
            </td>
            <td>{{ leaveRequest.requestCode }}</td>
            <td>{{ t$('ocmmsApp.LeaveType.' + leaveRequest.leaveType) }}</td>
            <td>{{ formatDateShort(leaveRequest.startDateTime) || '' }}</td>
            <td>{{ formatDateShort(leaveRequest.endDateTime) || '' }}</td>
            <td>{{ formatDateShort(leaveRequest.approveDateTime) || '' }}</td>
            <td>{{ leaveRequest.requestDate }}</td>
            <td>{{ leaveRequest.durationHours }}</td>
            <td>{{ leaveRequest.description }}</td>
            <td>{{ leaveRequest.attachments }}</td>
            <td>{{ t$('ocmmsApp.LeaveRequestStatus.' + leaveRequest.status) }}</td>
            <td>{{ formatDateShort(leaveRequest.submittedAt) || '' }}</td>
            <td>{{ leaveRequest.decisionComment }}</td>
            <td>{{ leaveRequest.createdBy }}</td>
            <td>{{ formatDateShort(leaveRequest.createdDate) || '' }}</td>
            <td>{{ leaveRequest.lastModifiedBy }}</td>
            <td>{{ formatDateShort(leaveRequest.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="leaveRequest.requestor">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: leaveRequest.requestor.id } }">{{
                  leaveRequest.requestor.fullName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="leaveRequest.approver">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: leaveRequest.approver.id } }">{{
                  leaveRequest.approver.fullName
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'LeaveRequestView', params: { leaveRequestId: leaveRequest.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'LeaveRequestEdit', params: { leaveRequestId: leaveRequest.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(leaveRequest)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.leaveRequest.delete.question" data-cy="leaveRequestDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-leaveRequest-heading">{{ t$('ocmmsApp.leaveRequest.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-leaveRequest"
            data-cy="entityConfirmDeleteButton"
            @click="removeLeaveRequest"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="leaveRequests?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./leave-request.component.ts"></script>
