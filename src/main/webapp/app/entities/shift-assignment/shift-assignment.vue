<template>
  <div>
    <h2 id="page-heading" data-cy="ShiftAssignmentHeading">
      <span id="shift-assignment">{{ t$('ocmmsApp.shiftAssignment.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.shiftAssignment.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ShiftAssignmentCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-shift-assignment"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.shiftAssignment.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && shiftAssignments?.length === 0">
      <span>{{ t$('ocmmsApp.shiftAssignment.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="shiftAssignments?.length > 0">
      <table class="table table-striped" aria-describedby="shiftAssignments">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('assignmentCode')">
              <span>{{ t$('ocmmsApp.shiftAssignment.assignmentCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="assignmentCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('assignmentRole')">
              <span>{{ t$('ocmmsApp.shiftAssignment.assignmentRole') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="assignmentRole"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('status')">
              <span>{{ t$('ocmmsApp.shiftAssignment.status') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="status"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('assignedAt')">
              <span>{{ t$('ocmmsApp.shiftAssignment.assignedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="assignedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.shiftAssignment.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.shiftAssignment.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.shiftAssignment.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.shiftAssignment.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.shiftAssignment.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('schedule.scheduleCode')">
              <span>{{ t$('ocmmsApp.shiftAssignment.schedule') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="schedule.scheduleCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('member.fullName')">
              <span>{{ t$('ocmmsApp.shiftAssignment.member') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="member.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="shiftAssignment in shiftAssignments" :key="shiftAssignment.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ShiftAssignmentView', params: { shiftAssignmentId: shiftAssignment.id } }">{{
                shiftAssignment.id
              }}</router-link>
            </td>
            <td>{{ shiftAssignment.assignmentCode }}</td>
            <td>{{ shiftAssignment.assignmentRole }}</td>
            <td>{{ t$('ocmmsApp.ShiftAssignmentStatus.' + shiftAssignment.status) }}</td>
            <td>{{ formatDateShort(shiftAssignment.assignedAt) || '' }}</td>
            <td>{{ shiftAssignment.memo }}</td>
            <td>{{ shiftAssignment.createdBy }}</td>
            <td>{{ formatDateShort(shiftAssignment.createdDate) || '' }}</td>
            <td>{{ shiftAssignment.lastModifiedBy }}</td>
            <td>{{ formatDateShort(shiftAssignment.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="shiftAssignment.schedule">
                <router-link
                  :to="{ name: 'ProductionShiftScheduleView', params: { productionShiftScheduleId: shiftAssignment.schedule.id } }"
                  >{{ shiftAssignment.schedule.scheduleCode }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="shiftAssignment.member">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: shiftAssignment.member.id } }">{{
                  shiftAssignment.member.fullName
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'ShiftAssignmentView', params: { shiftAssignmentId: shiftAssignment.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'ShiftAssignmentEdit', params: { shiftAssignmentId: shiftAssignment.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(shiftAssignment)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.shiftAssignment.delete.question" data-cy="shiftAssignmentDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-shiftAssignment-heading">{{ t$('ocmmsApp.shiftAssignment.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-shiftAssignment"
            data-cy="entityConfirmDeleteButton"
            @click="removeShiftAssignment"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="shiftAssignments?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./shift-assignment.component.ts"></script>
