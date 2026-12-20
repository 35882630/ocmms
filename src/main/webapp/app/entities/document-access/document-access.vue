<template>
  <div>
    <h2 id="page-heading" data-cy="DocumentAccessHeading">
      <span id="document-access">{{ t$('ocmmsApp.documentAccess.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.documentAccess.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'DocumentAccessCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-document-access"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.documentAccess.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && documentAccesses?.length === 0">
      <span>{{ t$('ocmmsApp.documentAccess.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="documentAccesses?.length > 0">
      <table class="table table-striped" aria-describedby="documentAccesses">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('permission')">
              <span>{{ t$('ocmmsApp.documentAccess.permission') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="permission"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('grantedAt')">
              <span>{{ t$('ocmmsApp.documentAccess.grantedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="grantedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.documentAccess.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.documentAccess.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.documentAccess.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.documentAccess.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('document.title')">
              <span>{{ t$('ocmmsApp.documentAccess.document') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="document.title"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('member.fullName')">
              <span>{{ t$('ocmmsApp.documentAccess.member') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="member.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('grantedBy.fullName')">
              <span>{{ t$('ocmmsApp.documentAccess.grantedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="grantedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="documentAccess in documentAccesses" :key="documentAccess.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'DocumentAccessView', params: { documentAccessId: documentAccess.id } }">{{
                documentAccess.id
              }}</router-link>
            </td>
            <td>{{ t$('ocmmsApp.AccessPermission.' + documentAccess.permission) }}</td>
            <td>{{ formatDateShort(documentAccess.grantedAt) || '' }}</td>
            <td>{{ documentAccess.createdBy }}</td>
            <td>{{ formatDateShort(documentAccess.createdDate) || '' }}</td>
            <td>{{ documentAccess.lastModifiedBy }}</td>
            <td>{{ formatDateShort(documentAccess.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="documentAccess.document">
                <router-link :to="{ name: 'DocumentView', params: { documentId: documentAccess.document.id } }">{{
                  documentAccess.document.title
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="documentAccess.member">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: documentAccess.member.id } }">{{
                  documentAccess.member.fullName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="documentAccess.grantedBy">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: documentAccess.grantedBy.id } }">{{
                  documentAccess.grantedBy.fullName
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'DocumentAccessView', params: { documentAccessId: documentAccess.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'DocumentAccessEdit', params: { documentAccessId: documentAccess.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(documentAccess)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.documentAccess.delete.question" data-cy="documentAccessDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-documentAccess-heading">{{ t$('ocmmsApp.documentAccess.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-documentAccess"
            data-cy="entityConfirmDeleteButton"
            @click="removeDocumentAccess"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="documentAccesses?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./document-access.component.ts"></script>
