<template>
  <div>
    <h2 id="page-heading" data-cy="AccessMemberHeading">
      <span id="access-member">{{ t$('ocmmsApp.accessMember.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.accessMember.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'AccessMemberCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-access-member"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.accessMember.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && accessMembers?.length === 0">
      <span>{{ t$('ocmmsApp.accessMember.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="accessMembers?.length > 0">
      <table class="table table-striped" aria-describedby="accessMembers">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('orgIndexCode')">
              <span>{{ t$('ocmmsApp.accessMember.orgIndexCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="orgIndexCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('orgName')">
              <span>{{ t$('ocmmsApp.accessMember.orgName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="orgName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('personId')">
              <span>{{ t$('ocmmsApp.accessMember.personId') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="personId"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('personName')">
              <span>{{ t$('ocmmsApp.accessMember.personName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="personName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('inAndOutType')">
              <span>{{ t$('ocmmsApp.accessMember.inAndOutType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="inAndOutType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastEventTime')">
              <span>{{ t$('ocmmsApp.accessMember.lastEventTime') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastEventTime"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.accessMember.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.accessMember.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.accessMember.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.accessMember.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('isHost')">
              <span>{{ t$('ocmmsApp.accessMember.isHost') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="isHost"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="accessMember in accessMembers" :key="accessMember.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'AccessMemberView', params: { accessMemberId: accessMember.id } }">{{
                accessMember.id
              }}</router-link>
            </td>
            <td>{{ accessMember.orgIndexCode }}</td>
            <td>{{ accessMember.orgName }}</td>
            <td>{{ accessMember.personId }}</td>
            <td>{{ accessMember.personName }}</td>
            <td>{{ accessMember.inAndOutType }}</td>
            <td>{{ formatDateShort(accessMember.lastEventTime) || '' }}</td>
            <td>{{ accessMember.createdBy }}</td>
            <td>{{ formatDateShort(accessMember.createdDate) || '' }}</td>
            <td>{{ accessMember.lastModifiedBy }}</td>
            <td>{{ formatDateShort(accessMember.lastModifiedDate) || '' }}</td>
            <td>{{ accessMember.isHost }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'AccessMemberView', params: { accessMemberId: accessMember.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'AccessMemberEdit', params: { accessMemberId: accessMember.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(accessMember)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.accessMember.delete.question" data-cy="accessMemberDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-accessMember-heading">{{ t$('ocmmsApp.accessMember.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-accessMember"
            data-cy="entityConfirmDeleteButton"
            @click="removeAccessMember"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="accessMembers?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./access-member.component.ts"></script>
