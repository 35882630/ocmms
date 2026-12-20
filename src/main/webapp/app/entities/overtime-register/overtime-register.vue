<template>
  <div>
    <h2 id="page-heading" data-cy="OvertimeRegisterHeading">
      <span id="overtime-register">{{ t$('ocmmsApp.overtimeRegister.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.overtimeRegister.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'OvertimeRegisterCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-overtime-register"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.overtimeRegister.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && overtimeRegisters?.length === 0">
      <span>{{ t$('ocmmsApp.overtimeRegister.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="overtimeRegisters?.length > 0">
      <table class="table table-striped" aria-describedby="overtimeRegisters">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('requestCode')">
              <span>{{ t$('ocmmsApp.overtimeRegister.requestCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="requestCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('startDateTime')">
              <span>{{ t$('ocmmsApp.overtimeRegister.startDateTime') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="startDateTime"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('endDateTime')">
              <span>{{ t$('ocmmsApp.overtimeRegister.endDateTime') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="endDateTime"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.overtimeRegister.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('overtimeHours')">
              <span>{{ t$('ocmmsApp.overtimeRegister.overtimeHours') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="overtimeHours"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('approvedHours')">
              <span>{{ t$('ocmmsApp.overtimeRegister.approvedHours') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="approvedHours"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('confirmedHours')">
              <span>{{ t$('ocmmsApp.overtimeRegister.confirmedHours') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="confirmedHours"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('payroll')">
              <span>{{ t$('ocmmsApp.overtimeRegister.payroll') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="payroll"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('overtimeType')">
              <span>{{ t$('ocmmsApp.overtimeRegister.overtimeType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="overtimeType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('compensationType')">
              <span>{{ t$('ocmmsApp.overtimeRegister.compensationType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="compensationType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('status')">
              <span>{{ t$('ocmmsApp.overtimeRegister.status') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="status"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('submittedAt')">
              <span>{{ t$('ocmmsApp.overtimeRegister.submittedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="submittedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('requestDate')">
              <span>{{ t$('ocmmsApp.overtimeRegister.requestDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="requestDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('requestApproveDate')">
              <span>{{ t$('ocmmsApp.overtimeRegister.requestApproveDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="requestApproveDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('confirmApproveDate')">
              <span>{{ t$('ocmmsApp.overtimeRegister.confirmApproveDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="confirmApproveDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.overtimeRegister.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.overtimeRegister.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.overtimeRegister.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.overtimeRegister.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.overtimeRegister.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('requester.id')">
              <span>{{ t$('ocmmsApp.overtimeRegister.requester') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="requester.id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('approvedBy.fullName')">
              <span>{{ t$('ocmmsApp.overtimeRegister.approvedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="approvedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('confirmedBy.fullName')">
              <span>{{ t$('ocmmsApp.overtimeRegister.confirmedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="confirmedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="overtimeRegister in overtimeRegisters" :key="overtimeRegister.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'OvertimeRegisterView', params: { overtimeRegisterId: overtimeRegister.id } }">{{
                overtimeRegister.id
              }}</router-link>
            </td>
            <td>{{ overtimeRegister.requestCode }}</td>
            <td>{{ formatDateShort(overtimeRegister.startDateTime) || '' }}</td>
            <td>{{ formatDateShort(overtimeRegister.endDateTime) || '' }}</td>
            <td>{{ overtimeRegister.description }}</td>
            <td>{{ overtimeRegister.overtimeHours }}</td>
            <td>{{ overtimeRegister.approvedHours }}</td>
            <td>{{ overtimeRegister.confirmedHours }}</td>
            <td>{{ t$('ocmmsApp.OvertimeRate.' + overtimeRegister.payroll) }}</td>
            <td>{{ t$('ocmmsApp.OvertimeType.' + overtimeRegister.overtimeType) }}</td>
            <td>{{ t$('ocmmsApp.CompensationType.' + overtimeRegister.compensationType) }}</td>
            <td>{{ t$('ocmmsApp.OvertimeRequestStatus.' + overtimeRegister.status) }}</td>
            <td>{{ formatDateShort(overtimeRegister.submittedAt) || '' }}</td>
            <td>{{ overtimeRegister.requestDate }}</td>
            <td>{{ overtimeRegister.requestApproveDate }}</td>
            <td>{{ overtimeRegister.confirmApproveDate }}</td>
            <td>{{ overtimeRegister.memo }}</td>
            <td>{{ overtimeRegister.createdBy }}</td>
            <td>{{ formatDateShort(overtimeRegister.createdDate) || '' }}</td>
            <td>{{ overtimeRegister.lastModifiedBy }}</td>
            <td>{{ formatDateShort(overtimeRegister.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="overtimeRegister.requester">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: overtimeRegister.requester.id } }">{{
                  overtimeRegister.requester.id
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="overtimeRegister.approvedBy">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: overtimeRegister.approvedBy.id } }">{{
                  overtimeRegister.approvedBy.fullName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="overtimeRegister.confirmedBy">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: overtimeRegister.confirmedBy.id } }">{{
                  overtimeRegister.confirmedBy.fullName
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'OvertimeRegisterView', params: { overtimeRegisterId: overtimeRegister.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'OvertimeRegisterEdit', params: { overtimeRegisterId: overtimeRegister.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(overtimeRegister)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.overtimeRegister.delete.question" data-cy="overtimeRegisterDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-overtimeRegister-heading">{{ t$('ocmmsApp.overtimeRegister.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-overtimeRegister"
            data-cy="entityConfirmDeleteButton"
            @click="removeOvertimeRegister"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="overtimeRegisters?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./overtime-register.component.ts"></script>
