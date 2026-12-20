<template>
  <div>
    <h2 id="page-heading" data-cy="VisitorRegistrationHeading">
      <span id="visitor-registration">{{ t$('ocmmsApp.visitorRegistration.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.visitorRegistration.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'VisitorRegistrationCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-visitor-registration"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.visitorRegistration.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && visitorRegistrations?.length === 0">
      <span>{{ t$('ocmmsApp.visitorRegistration.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="visitorRegistrations?.length > 0">
      <table class="table table-striped" aria-describedby="visitorRegistrations">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('visitorPhone')">
              <span>{{ t$('ocmmsApp.visitorRegistration.visitorPhone') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="visitorPhone"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('visitorName')">
              <span>{{ t$('ocmmsApp.visitorRegistration.visitorName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="visitorName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('purpose')">
              <span>{{ t$('ocmmsApp.visitorRegistration.purpose') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="purpose"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.visitorRegistration.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.visitorRegistration.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.visitorRegistration.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.visitorRegistration.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('baggeNumber.personName')">
              <span>{{ t$('ocmmsApp.visitorRegistration.baggeNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="baggeNumber.personName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('host.personName')">
              <span>{{ t$('ocmmsApp.visitorRegistration.host') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="host.personName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="visitorRegistration in visitorRegistrations" :key="visitorRegistration.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'VisitorRegistrationView', params: { visitorRegistrationId: visitorRegistration.id } }">{{
                visitorRegistration.id
              }}</router-link>
            </td>
            <td>{{ visitorRegistration.visitorPhone }}</td>
            <td>{{ visitorRegistration.visitorName }}</td>
            <td>{{ visitorRegistration.purpose }}</td>
            <td>{{ visitorRegistration.createdBy }}</td>
            <td>{{ formatDateShort(visitorRegistration.createdDate) || '' }}</td>
            <td>{{ visitorRegistration.lastModifiedBy }}</td>
            <td>{{ formatDateShort(visitorRegistration.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="visitorRegistration.baggeNumber">
                <router-link :to="{ name: 'AccessMemberView', params: { accessMemberId: visitorRegistration.baggeNumber.id } }">{{
                  visitorRegistration.baggeNumber.personName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="visitorRegistration.host">
                <router-link :to="{ name: 'AccessMemberView', params: { accessMemberId: visitorRegistration.host.id } }">{{
                  visitorRegistration.host.personName
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'VisitorRegistrationView', params: { visitorRegistrationId: visitorRegistration.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'VisitorRegistrationEdit', params: { visitorRegistrationId: visitorRegistration.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(visitorRegistration)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.visitorRegistration.delete.question" data-cy="visitorRegistrationDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-visitorRegistration-heading">{{ t$('ocmmsApp.visitorRegistration.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-visitorRegistration"
            data-cy="entityConfirmDeleteButton"
            @click="removeVisitorRegistration"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="visitorRegistrations?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./visitor-registration.component.ts"></script>
