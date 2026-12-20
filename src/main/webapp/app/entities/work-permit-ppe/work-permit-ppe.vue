<template>
  <div>
    <h2 id="page-heading" data-cy="WorkPermitPpeHeading">
      <span id="work-permit-ppe">{{ t$('ocmmsApp.workPermitPpe.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.workPermitPpe.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'WorkPermitPpeCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-work-permit-ppe"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.workPermitPpe.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && workPermitPpes?.length === 0">
      <span>{{ t$('ocmmsApp.workPermitPpe.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="workPermitPpes?.length > 0">
      <table class="table table-striped" aria-describedby="workPermitPpes">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('quantityRequired')">
              <span>{{ t$('ocmmsApp.workPermitPpe.quantityRequired') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="quantityRequired"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('verified')">
              <span>{{ t$('ocmmsApp.workPermitPpe.verified') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="verified"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('verificationNote')">
              <span>{{ t$('ocmmsApp.workPermitPpe.verificationNote') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="verificationNote"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('verifiedAt')">
              <span>{{ t$('ocmmsApp.workPermitPpe.verifiedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="verifiedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.workPermitPpe.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.workPermitPpe.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.workPermitPpe.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.workPermitPpe.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('workPermit.permitNumber')">
              <span>{{ t$('ocmmsApp.workPermitPpe.workPermit') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="workPermit.permitNumber"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ppeType.ppeCode')">
              <span>{{ t$('ocmmsApp.workPermitPpe.ppeType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="ppeType.ppeCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('verifiedBy.fullName')">
              <span>{{ t$('ocmmsApp.workPermitPpe.verifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="verifiedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="workPermitPpe in workPermitPpes" :key="workPermitPpe.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'WorkPermitPpeView', params: { workPermitPpeId: workPermitPpe.id } }">{{
                workPermitPpe.id
              }}</router-link>
            </td>
            <td>{{ workPermitPpe.quantityRequired }}</td>
            <td>{{ workPermitPpe.verified }}</td>
            <td>{{ workPermitPpe.verificationNote }}</td>
            <td>{{ formatDateShort(workPermitPpe.verifiedAt) || '' }}</td>
            <td>{{ workPermitPpe.createdBy }}</td>
            <td>{{ formatDateShort(workPermitPpe.createdDate) || '' }}</td>
            <td>{{ workPermitPpe.lastModifiedBy }}</td>
            <td>{{ formatDateShort(workPermitPpe.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="workPermitPpe.workPermit">
                <router-link :to="{ name: 'WorkPermitView', params: { workPermitId: workPermitPpe.workPermit.id } }">{{
                  workPermitPpe.workPermit.permitNumber
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="workPermitPpe.ppeType">
                <router-link :to="{ name: 'PpeTypeView', params: { ppeTypeId: workPermitPpe.ppeType.id } }">{{
                  workPermitPpe.ppeType.ppeCode
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="workPermitPpe.verifiedBy">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: workPermitPpe.verifiedBy.id } }">{{
                  workPermitPpe.verifiedBy.fullName
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'WorkPermitPpeView', params: { workPermitPpeId: workPermitPpe.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'WorkPermitPpeEdit', params: { workPermitPpeId: workPermitPpe.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(workPermitPpe)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.workPermitPpe.delete.question" data-cy="workPermitPpeDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-workPermitPpe-heading">{{ t$('ocmmsApp.workPermitPpe.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-workPermitPpe"
            data-cy="entityConfirmDeleteButton"
            @click="removeWorkPermitPpe"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="workPermitPpes?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./work-permit-ppe.component.ts"></script>
