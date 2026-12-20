<template>
  <div>
    <h2 id="page-heading" data-cy="DocumentVersionHeading">
      <span id="document-version">{{ t$('ocmmsApp.documentVersion.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.documentVersion.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'DocumentVersionCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-document-version"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.documentVersion.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && documentVersions?.length === 0">
      <span>{{ t$('ocmmsApp.documentVersion.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="documentVersions?.length > 0">
      <table class="table table-striped" aria-describedby="documentVersions">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('versionNumber')">
              <span>{{ t$('ocmmsApp.documentVersion.versionNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="versionNumber"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('versionLabel')">
              <span>{{ t$('ocmmsApp.documentVersion.versionLabel') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="versionLabel"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('changeType')">
              <span>{{ t$('ocmmsApp.documentVersion.changeType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="changeType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('previousVersionNumber')">
              <span>{{ t$('ocmmsApp.documentVersion.previousVersionNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="previousVersionNumber"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('originalFileName')">
              <span>{{ t$('ocmmsApp.documentVersion.originalFileName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="originalFileName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('storageKey')">
              <span>{{ t$('ocmmsApp.documentVersion.storageKey') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="storageKey"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('contentType')">
              <span>{{ t$('ocmmsApp.documentVersion.contentType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="contentType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('sizeBytes')">
              <span>{{ t$('ocmmsApp.documentVersion.sizeBytes') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="sizeBytes"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('sha256')">
              <span>{{ t$('ocmmsApp.documentVersion.sha256') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="sha256"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('changeSummary')">
              <span>{{ t$('ocmmsApp.documentVersion.changeSummary') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="changeSummary"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdAt')">
              <span>{{ t$('ocmmsApp.documentVersion.createdAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.documentVersion.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.documentVersion.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.documentVersion.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.documentVersion.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('document.title')">
              <span>{{ t$('ocmmsApp.documentVersion.document') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="document.title"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('uploadedBy.fullName')">
              <span>{{ t$('ocmmsApp.documentVersion.uploadedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="uploadedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="documentVersion in documentVersions" :key="documentVersion.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'DocumentVersionView', params: { documentVersionId: documentVersion.id } }">{{
                documentVersion.id
              }}</router-link>
            </td>
            <td>{{ documentVersion.versionNumber }}</td>
            <td>{{ documentVersion.versionLabel }}</td>
            <td>{{ t$('ocmmsApp.DocumentVersionChangeType.' + documentVersion.changeType) }}</td>
            <td>{{ documentVersion.previousVersionNumber }}</td>
            <td>{{ documentVersion.originalFileName }}</td>
            <td>{{ documentVersion.storageKey }}</td>
            <td>{{ documentVersion.contentType }}</td>
            <td>{{ documentVersion.sizeBytes }}</td>
            <td>{{ documentVersion.sha256 }}</td>
            <td>{{ documentVersion.changeSummary }}</td>
            <td>{{ formatDateShort(documentVersion.createdAt) || '' }}</td>
            <td>{{ documentVersion.createdBy }}</td>
            <td>{{ formatDateShort(documentVersion.createdDate) || '' }}</td>
            <td>{{ documentVersion.lastModifiedBy }}</td>
            <td>{{ formatDateShort(documentVersion.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="documentVersion.document">
                <router-link :to="{ name: 'DocumentView', params: { documentId: documentVersion.document.id } }">{{
                  documentVersion.document.title
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="documentVersion.uploadedBy">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: documentVersion.uploadedBy.id } }">{{
                  documentVersion.uploadedBy.fullName
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'DocumentVersionView', params: { documentVersionId: documentVersion.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'DocumentVersionEdit', params: { documentVersionId: documentVersion.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(documentVersion)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.documentVersion.delete.question" data-cy="documentVersionDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-documentVersion-heading">{{ t$('ocmmsApp.documentVersion.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-documentVersion"
            data-cy="entityConfirmDeleteButton"
            @click="removeDocumentVersion"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="documentVersions?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./document-version.component.ts"></script>
