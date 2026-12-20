<template>
  <div>
    <h2 id="page-heading" data-cy="DocumentChangeHeading">
      <span id="document-change">{{ t$('ocmmsApp.documentChange.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.documentChange.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'DocumentChangeCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-document-change"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.documentChange.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && documentChanges?.length === 0">
      <span>{{ t$('ocmmsApp.documentChange.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="documentChanges?.length > 0">
      <table class="table table-striped" aria-describedby="documentChanges">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('changeType')">
              <span>{{ t$('ocmmsApp.documentChange.changeType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="changeType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('changedAt')">
              <span>{{ t$('ocmmsApp.documentChange.changedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="changedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('summary')">
              <span>{{ t$('ocmmsApp.documentChange.summary') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="summary"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('changedFields')">
              <span>{{ t$('ocmmsApp.documentChange.changedFields') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="changedFields"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('previousTitle')">
              <span>{{ t$('ocmmsApp.documentChange.previousTitle') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="previousTitle"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('currentTitle')">
              <span>{{ t$('ocmmsApp.documentChange.currentTitle') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="currentTitle"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('previousParentCode')">
              <span>{{ t$('ocmmsApp.documentChange.previousParentCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="previousParentCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('currentParentCode')">
              <span>{{ t$('ocmmsApp.documentChange.currentParentCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="currentParentCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('previousVersionNumber')">
              <span>{{ t$('ocmmsApp.documentChange.previousVersionNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="previousVersionNumber"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('currentVersionNumber')">
              <span>{{ t$('ocmmsApp.documentChange.currentVersionNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="currentVersionNumber"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('previousContentHash')">
              <span>{{ t$('ocmmsApp.documentChange.previousContentHash') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="previousContentHash"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('currentContentHash')">
              <span>{{ t$('ocmmsApp.documentChange.currentContentHash') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="currentContentHash"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('beforeMetadata')">
              <span>{{ t$('ocmmsApp.documentChange.beforeMetadata') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="beforeMetadata"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('afterMetadata')">
              <span>{{ t$('ocmmsApp.documentChange.afterMetadata') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="afterMetadata"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.documentChange.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.documentChange.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.documentChange.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.documentChange.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('document.documentCode')">
              <span>{{ t$('ocmmsApp.documentChange.document') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="document.documentCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('documentVersion.versionNumber')">
              <span>{{ t$('ocmmsApp.documentChange.documentVersion') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="documentVersion.versionNumber"
              ></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('changedBy.fullName')">
              <span>{{ t$('ocmmsApp.documentChange.changedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="changedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="documentChange in documentChanges" :key="documentChange.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'DocumentChangeView', params: { documentChangeId: documentChange.id } }">{{
                documentChange.id
              }}</router-link>
            </td>
            <td>{{ t$('ocmmsApp.DocumentChangeType.' + documentChange.changeType) }}</td>
            <td>{{ formatDateShort(documentChange.changedAt) || '' }}</td>
            <td>{{ documentChange.summary }}</td>
            <td>{{ documentChange.changedFields }}</td>
            <td>{{ documentChange.previousTitle }}</td>
            <td>{{ documentChange.currentTitle }}</td>
            <td>{{ documentChange.previousParentCode }}</td>
            <td>{{ documentChange.currentParentCode }}</td>
            <td>{{ documentChange.previousVersionNumber }}</td>
            <td>{{ documentChange.currentVersionNumber }}</td>
            <td>{{ documentChange.previousContentHash }}</td>
            <td>{{ documentChange.currentContentHash }}</td>
            <td>{{ documentChange.beforeMetadata }}</td>
            <td>{{ documentChange.afterMetadata }}</td>
            <td>{{ documentChange.createdBy }}</td>
            <td>{{ formatDateShort(documentChange.createdDate) || '' }}</td>
            <td>{{ documentChange.lastModifiedBy }}</td>
            <td>{{ formatDateShort(documentChange.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="documentChange.document">
                <router-link :to="{ name: 'DocumentView', params: { documentId: documentChange.document.id } }">{{
                  documentChange.document.documentCode
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="documentChange.documentVersion">
                <router-link :to="{ name: 'DocumentVersionView', params: { documentVersionId: documentChange.documentVersion.id } }">{{
                  documentChange.documentVersion.versionNumber
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="documentChange.changedBy">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: documentChange.changedBy.id } }">{{
                  documentChange.changedBy.fullName
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'DocumentChangeView', params: { documentChangeId: documentChange.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'DocumentChangeEdit', params: { documentChangeId: documentChange.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(documentChange)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.documentChange.delete.question" data-cy="documentChangeDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-documentChange-heading">{{ t$('ocmmsApp.documentChange.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-documentChange"
            data-cy="entityConfirmDeleteButton"
            @click="removeDocumentChange"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="documentChanges?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./document-change.component.ts"></script>
