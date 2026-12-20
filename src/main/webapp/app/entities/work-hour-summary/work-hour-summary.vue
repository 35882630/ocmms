<template>
  <div>
    <h2 id="page-heading" data-cy="WorkHourSummaryHeading">
      <span id="work-hour-summary">{{ t$('ocmmsApp.workHourSummary.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.workHourSummary.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'WorkHourSummaryCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-work-hour-summary"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.workHourSummary.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && workHourSummaries?.length === 0">
      <span>{{ t$('ocmmsApp.workHourSummary.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="workHourSummaries?.length > 0">
      <table class="table table-striped" aria-describedby="workHourSummaries">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('periodType')">
              <span>{{ t$('ocmmsApp.workHourSummary.periodType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="periodType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('periodStart')">
              <span>{{ t$('ocmmsApp.workHourSummary.periodStart') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="periodStart"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('periodEnd')">
              <span>{{ t$('ocmmsApp.workHourSummary.periodEnd') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="periodEnd"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('scheduledHours')">
              <span>{{ t$('ocmmsApp.workHourSummary.scheduledHours') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="scheduledHours"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('actualHours')">
              <span>{{ t$('ocmmsApp.workHourSummary.actualHours') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="actualHours"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('regularHours')">
              <span>{{ t$('ocmmsApp.workHourSummary.regularHours') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="regularHours"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('overtimeHours')">
              <span>{{ t$('ocmmsApp.workHourSummary.overtimeHours') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="overtimeHours"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('approvedOvertimeHours')">
              <span>{{ t$('ocmmsApp.workHourSummary.approvedOvertimeHours') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="approvedOvertimeHours"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('leaveHours')">
              <span>{{ t$('ocmmsApp.workHourSummary.leaveHours') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="leaveHours"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('absenceHours')">
              <span>{{ t$('ocmmsApp.workHourSummary.absenceHours') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="absenceHours"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lateCount')">
              <span>{{ t$('ocmmsApp.workHourSummary.lateCount') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lateCount"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('calculatedAt')">
              <span>{{ t$('ocmmsApp.workHourSummary.calculatedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="calculatedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.workHourSummary.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.workHourSummary.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.workHourSummary.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.workHourSummary.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('member.fullName')">
              <span>{{ t$('ocmmsApp.workHourSummary.member') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="member.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plantSection.code')">
              <span>{{ t$('ocmmsApp.workHourSummary.plantSection') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plantSection.code"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="workHourSummary in workHourSummaries" :key="workHourSummary.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'WorkHourSummaryView', params: { workHourSummaryId: workHourSummary.id } }">{{
                workHourSummary.id
              }}</router-link>
            </td>
            <td>{{ t$('ocmmsApp.WorkHourPeriodType.' + workHourSummary.periodType) }}</td>
            <td>{{ workHourSummary.periodStart }}</td>
            <td>{{ workHourSummary.periodEnd }}</td>
            <td>{{ workHourSummary.scheduledHours }}</td>
            <td>{{ workHourSummary.actualHours }}</td>
            <td>{{ workHourSummary.regularHours }}</td>
            <td>{{ workHourSummary.overtimeHours }}</td>
            <td>{{ workHourSummary.approvedOvertimeHours }}</td>
            <td>{{ workHourSummary.leaveHours }}</td>
            <td>{{ workHourSummary.absenceHours }}</td>
            <td>{{ workHourSummary.lateCount }}</td>
            <td>{{ formatDateShort(workHourSummary.calculatedAt) || '' }}</td>
            <td>{{ workHourSummary.createdBy }}</td>
            <td>{{ formatDateShort(workHourSummary.createdDate) || '' }}</td>
            <td>{{ workHourSummary.lastModifiedBy }}</td>
            <td>{{ formatDateShort(workHourSummary.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="workHourSummary.member">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: workHourSummary.member.id } }">{{
                  workHourSummary.member.fullName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="workHourSummary.plantSection">
                <router-link :to="{ name: 'PlantSectionView', params: { plantSectionId: workHourSummary.plantSection.id } }">{{
                  workHourSummary.plantSection.code
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'WorkHourSummaryView', params: { workHourSummaryId: workHourSummary.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'WorkHourSummaryEdit', params: { workHourSummaryId: workHourSummary.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(workHourSummary)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.workHourSummary.delete.question" data-cy="workHourSummaryDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-workHourSummary-heading">{{ t$('ocmmsApp.workHourSummary.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-workHourSummary"
            data-cy="entityConfirmDeleteButton"
            @click="removeWorkHourSummary"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="workHourSummaries?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./work-hour-summary.component.ts"></script>
