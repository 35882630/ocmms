<template>
  <div>
    <h2 id="page-heading" data-cy="ProcessAlarmChangeLogHeading">
      <span id="process-alarm-change-log">{{ t$('ocmmsApp.processAlarmChangeLog.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.processAlarmChangeLog.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ProcessAlarmChangeLogCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-process-alarm-change-log"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.processAlarmChangeLog.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && processAlarmChangeLogs?.length === 0">
      <span>{{ t$('ocmmsApp.processAlarmChangeLog.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="processAlarmChangeLogs?.length > 0">
      <table class="table table-striped" aria-describedby="processAlarmChangeLogs">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('changedAttribute')">
              <span>{{ t$('ocmmsApp.processAlarmChangeLog.changedAttribute') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="changedAttribute"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('beforeValue')">
              <span>{{ t$('ocmmsApp.processAlarmChangeLog.beforeValue') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="beforeValue"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('newValue')">
              <span>{{ t$('ocmmsApp.processAlarmChangeLog.newValue') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="newValue"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('changeReason')">
              <span>{{ t$('ocmmsApp.processAlarmChangeLog.changeReason') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="changeReason"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('changeDate')">
              <span>{{ t$('ocmmsApp.processAlarmChangeLog.changeDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="changeDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.processAlarmChangeLog.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.processAlarmChangeLog.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.processAlarmChangeLog.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.processAlarmChangeLog.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.processAlarmChangeLog.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('releasedBy.fullName')">
              <span>{{ t$('ocmmsApp.processAlarmChangeLog.releasedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="releasedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('reviewedBy.fullName')">
              <span>{{ t$('ocmmsApp.processAlarmChangeLog.reviewedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="reviewedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('developedBy.fullName')">
              <span>{{ t$('ocmmsApp.processAlarmChangeLog.developedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="developedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('processAlarmDefinition.description')">
              <span>{{ t$('ocmmsApp.processAlarmChangeLog.processAlarmDefinition') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="processAlarmDefinition.description"
              ></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="processAlarmChangeLog in processAlarmChangeLogs" :key="processAlarmChangeLog.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ProcessAlarmChangeLogView', params: { processAlarmChangeLogId: processAlarmChangeLog.id } }">{{
                processAlarmChangeLog.id
              }}</router-link>
            </td>
            <td>{{ processAlarmChangeLog.changedAttribute }}</td>
            <td>{{ processAlarmChangeLog.beforeValue }}</td>
            <td>{{ processAlarmChangeLog.newValue }}</td>
            <td>{{ processAlarmChangeLog.changeReason }}</td>
            <td>{{ processAlarmChangeLog.changeDate }}</td>
            <td>{{ processAlarmChangeLog.memo }}</td>
            <td>{{ processAlarmChangeLog.createdBy }}</td>
            <td>{{ formatDateShort(processAlarmChangeLog.createdDate) || '' }}</td>
            <td>{{ processAlarmChangeLog.lastModifiedBy }}</td>
            <td>{{ formatDateShort(processAlarmChangeLog.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="processAlarmChangeLog.releasedBy">
                <router-link
                  :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: processAlarmChangeLog.releasedBy.id } }"
                  >{{ processAlarmChangeLog.releasedBy.fullName }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="processAlarmChangeLog.reviewedBy">
                <router-link
                  :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: processAlarmChangeLog.reviewedBy.id } }"
                  >{{ processAlarmChangeLog.reviewedBy.fullName }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="processAlarmChangeLog.developedBy">
                <router-link
                  :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: processAlarmChangeLog.developedBy.id } }"
                  >{{ processAlarmChangeLog.developedBy.fullName }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="processAlarmChangeLog.processAlarmDefinition">
                <router-link
                  :to="{
                    name: 'ProcessAlarmDefinitionView',
                    params: { processAlarmDefinitionId: processAlarmChangeLog.processAlarmDefinition.id },
                  }"
                  >{{ processAlarmChangeLog.processAlarmDefinition.description }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'ProcessAlarmChangeLogView', params: { processAlarmChangeLogId: processAlarmChangeLog.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'ProcessAlarmChangeLogEdit', params: { processAlarmChangeLogId: processAlarmChangeLog.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(processAlarmChangeLog)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.processAlarmChangeLog.delete.question" data-cy="processAlarmChangeLogDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-processAlarmChangeLog-heading">{{ t$('ocmmsApp.processAlarmChangeLog.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-processAlarmChangeLog"
            data-cy="entityConfirmDeleteButton"
            @click="removeProcessAlarmChangeLog"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="processAlarmChangeLogs?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./process-alarm-change-log.component.ts"></script>
