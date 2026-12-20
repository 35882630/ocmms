<template>
  <div>
    <h2 id="page-heading" data-cy="DocumentHeading">
      <span id="document">{{ t$('ocmmsApp.document.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.document.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'DocumentCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-document"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.document.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && documents?.length === 0">
      <span>{{ t$('ocmmsApp.document.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="documents?.length > 0">
      <table class="table table-striped" aria-describedby="documents">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('documentCode')">
              <span>{{ t$('ocmmsApp.document.documentCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="documentCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('title')">
              <span>{{ t$('ocmmsApp.document.title') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="title"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.document.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('category')">
              <span>{{ t$('ocmmsApp.document.category') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="category"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('status')">
              <span>{{ t$('ocmmsApp.document.status') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="status"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('nodeType')">
              <span>{{ t$('ocmmsApp.document.nodeType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="nodeType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('sortOrder')">
              <span>{{ t$('ocmmsApp.document.sortOrder') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="sortOrder"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('currentVersion')">
              <span>{{ t$('ocmmsApp.document.currentVersion') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="currentVersion"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.document.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.document.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.document.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.document.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('parent.title')">
              <span>{{ t$('ocmmsApp.document.parent') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="parent.title"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('owner.fullName')">
              <span>{{ t$('ocmmsApp.document.owner') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="owner.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="document in documents" :key="document.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'DocumentView', params: { documentId: document.id } }">{{ document.id }}</router-link>
            </td>
            <td>{{ document.documentCode }}</td>
            <td>{{ document.title }}</td>
            <td>{{ document.description }}</td>
            <td>{{ document.category }}</td>
            <td>{{ t$('ocmmsApp.DocumentStatus.' + document.status) }}</td>
            <td>{{ t$('ocmmsApp.DocumentNodeType.' + document.nodeType) }}</td>
            <td>{{ document.sortOrder }}</td>
            <td>{{ document.currentVersion }}</td>
            <td>{{ document.createdBy }}</td>
            <td>{{ formatDateShort(document.createdDate) || '' }}</td>
            <td>{{ document.lastModifiedBy }}</td>
            <td>{{ formatDateShort(document.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="document.parent">
                <router-link :to="{ name: 'DocumentView', params: { documentId: document.parent.id } }">{{
                  document.parent.title
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="document.owner">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: document.owner.id } }">{{
                  document.owner.fullName
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'DocumentView', params: { documentId: document.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'DocumentEdit', params: { documentId: document.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(document)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.document.delete.question" data-cy="documentDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-document-heading">{{ t$('ocmmsApp.document.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-document"
            data-cy="entityConfirmDeleteButton"
            @click="removeDocument"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="documents?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./document.component.ts"></script>
