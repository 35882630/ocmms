<template>
  <div>
    <h2 id="page-heading" data-cy="OrganizationMemberHeading">
      <span id="organization-member">{{ t$('ocmmsApp.organizationMember.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.organizationMember.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'OrganizationMemberCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-organization-member"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.organizationMember.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && organizationMembers?.length === 0">
      <span>{{ t$('ocmmsApp.organizationMember.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="organizationMembers?.length > 0">
      <table class="table table-striped" aria-describedby="organizationMembers">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('personId')">
              <span>{{ t$('ocmmsApp.organizationMember.personId') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="personId"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('department')">
              <span>{{ t$('ocmmsApp.organizationMember.department') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="department"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('fullName')">
              <span>{{ t$('ocmmsApp.organizationMember.fullName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('phone')">
              <span>{{ t$('ocmmsApp.organizationMember.phone') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="phone"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('enrollmentDate')">
              <span>{{ t$('ocmmsApp.organizationMember.enrollmentDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="enrollmentDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('resignationDate')">
              <span>{{ t$('ocmmsApp.organizationMember.resignationDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="resignationDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.organizationMember.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memberType')">
              <span>{{ t$('ocmmsApp.organizationMember.memberType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memberType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.organizationMember.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.organizationMember.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.organizationMember.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.organizationMember.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('user.login')">
              <span>{{ t$('ocmmsApp.organizationMember.user') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="user.login"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('organization.orgName')">
              <span>{{ t$('ocmmsApp.organizationMember.organization') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="organization.orgName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="organizationMember in organizationMembers" :key="organizationMember.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: organizationMember.id } }">{{
                organizationMember.id
              }}</router-link>
            </td>
            <td>{{ organizationMember.personId }}</td>
            <td>{{ organizationMember.department }}</td>
            <td>{{ organizationMember.fullName }}</td>
            <td>{{ organizationMember.phone }}</td>
            <td>{{ formatDateShort(organizationMember.enrollmentDate) || '' }}</td>
            <td>{{ formatDateShort(organizationMember.resignationDate) || '' }}</td>
            <td>{{ organizationMember.memo }}</td>
            <td>{{ t$('ocmmsApp.MemberType.' + organizationMember.memberType) }}</td>
            <td>{{ organizationMember.createdBy }}</td>
            <td>{{ formatDateShort(organizationMember.createdDate) || '' }}</td>
            <td>{{ organizationMember.lastModifiedBy }}</td>
            <td>{{ formatDateShort(organizationMember.lastModifiedDate) || '' }}</td>
            <td>
              {{ organizationMember.user ? organizationMember.user.login : '' }}
            </td>
            <td>
              <div v-if="organizationMember.organization">
                <router-link :to="{ name: 'OrganizationView', params: { organizationId: organizationMember.organization.id } }">{{
                  organizationMember.organization.orgName
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: organizationMember.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'OrganizationMemberEdit', params: { organizationMemberId: organizationMember.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(organizationMember)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.organizationMember.delete.question" data-cy="organizationMemberDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-organizationMember-heading">{{ t$('ocmmsApp.organizationMember.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-organizationMember"
            data-cy="entityConfirmDeleteButton"
            @click="removeOrganizationMember"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="organizationMembers?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./organization-member.component.ts"></script>
