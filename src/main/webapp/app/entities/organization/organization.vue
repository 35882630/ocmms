<template>
  <div>
    <h2 id="page-heading" data-cy="OrganizationHeading">
      <span id="organization">{{ t$('ocmmsApp.organization.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.organization.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'OrganizationCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-organization"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.organization.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && organizations?.length === 0">
      <span>{{ t$('ocmmsApp.organization.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="organizations?.length > 0">
      <table class="table table-striped" aria-describedby="organizations">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('code')">
              <span>{{ t$('ocmmsApp.organization.code') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('orgName')">
              <span>{{ t$('ocmmsApp.organization.orgName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="orgName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('address')">
              <span>{{ t$('ocmmsApp.organization.address') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="address"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('phone')">
              <span>{{ t$('ocmmsApp.organization.phone') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="phone"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('mail')">
              <span>{{ t$('ocmmsApp.organization.mail') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="mail"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('isSubOrg')">
              <span>{{ t$('ocmmsApp.organization.isSubOrg') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="isSubOrg"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('disabled')">
              <span>{{ t$('ocmmsApp.organization.disabled') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="disabled"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('organizationLevel')">
              <span>{{ t$('ocmmsApp.organization.organizationLevel') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="organizationLevel"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('organizationType')">
              <span>{{ t$('ocmmsApp.organization.organizationType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="organizationType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('root')">
              <span>{{ t$('ocmmsApp.organization.root') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="root"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.organization.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.organization.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.organization.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.organization.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('parentOrganization.orgName')">
              <span>{{ t$('ocmmsApp.organization.parentOrganization') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="parentOrganization.orgName"
              ></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="organization in organizations" :key="organization.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'OrganizationView', params: { organizationId: organization.id } }">{{
                organization.id
              }}</router-link>
            </td>
            <td>{{ organization.code }}</td>
            <td>{{ organization.orgName }}</td>
            <td>{{ organization.address }}</td>
            <td>{{ organization.phone }}</td>
            <td>{{ organization.mail }}</td>
            <td>{{ organization.isSubOrg }}</td>
            <td>{{ organization.disabled }}</td>
            <td>{{ t$('ocmmsApp.OrganizationLevel.' + organization.organizationLevel) }}</td>
            <td>{{ t$('ocmmsApp.OrganizationType.' + organization.organizationType) }}</td>
            <td>{{ organization.root }}</td>
            <td>{{ organization.createdBy }}</td>
            <td>{{ formatDateShort(organization.createdDate) || '' }}</td>
            <td>{{ organization.lastModifiedBy }}</td>
            <td>{{ formatDateShort(organization.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="organization.parentOrganization">
                <router-link :to="{ name: 'OrganizationView', params: { organizationId: organization.parentOrganization.id } }">{{
                  organization.parentOrganization.orgName
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'OrganizationView', params: { organizationId: organization.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'OrganizationEdit', params: { organizationId: organization.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(organization)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.organization.delete.question" data-cy="organizationDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-organization-heading">{{ t$('ocmmsApp.organization.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-organization"
            data-cy="entityConfirmDeleteButton"
            @click="removeOrganization"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="organizations?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./organization.component.ts"></script>
