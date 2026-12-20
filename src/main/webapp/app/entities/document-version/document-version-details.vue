<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="documentVersion">
        <h2 class="jh-entity-heading" data-cy="documentVersionDetailsHeading">
          <span>{{ t$('ocmmsApp.documentVersion.detail.title') }}</span> {{ documentVersion.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.documentVersion.versionNumber') }}</span>
          </dt>
          <dd>
            <span>{{ documentVersion.versionNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentVersion.versionLabel') }}</span>
          </dt>
          <dd>
            <span>{{ documentVersion.versionLabel }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentVersion.changeType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.DocumentVersionChangeType.' + documentVersion.changeType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentVersion.previousVersionNumber') }}</span>
          </dt>
          <dd>
            <span>{{ documentVersion.previousVersionNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentVersion.originalFileName') }}</span>
          </dt>
          <dd>
            <span>{{ documentVersion.originalFileName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentVersion.storageKey') }}</span>
          </dt>
          <dd>
            <span>{{ documentVersion.storageKey }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentVersion.contentType') }}</span>
          </dt>
          <dd>
            <span>{{ documentVersion.contentType }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentVersion.sizeBytes') }}</span>
          </dt>
          <dd>
            <span>{{ documentVersion.sizeBytes }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentVersion.sha256') }}</span>
          </dt>
          <dd>
            <span>{{ documentVersion.sha256 }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentVersion.changeSummary') }}</span>
          </dt>
          <dd>
            <span>{{ documentVersion.changeSummary }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentVersion.createdAt') }}</span>
          </dt>
          <dd>
            <span v-if="documentVersion.createdAt">{{ formatDateLong(documentVersion.createdAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentVersion.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ documentVersion.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentVersion.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="documentVersion.createdDate">{{ formatDateLong(documentVersion.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentVersion.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ documentVersion.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentVersion.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="documentVersion.lastModifiedDate">{{ formatDateLong(documentVersion.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentVersion.document') }}</span>
          </dt>
          <dd>
            <div v-if="documentVersion.document">
              <router-link :to="{ name: 'DocumentView', params: { documentId: documentVersion.document.id } }">{{
                documentVersion.document.title
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentVersion.uploadedBy') }}</span>
          </dt>
          <dd>
            <div v-if="documentVersion.uploadedBy">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: documentVersion.uploadedBy.id } }">{{
                documentVersion.uploadedBy.fullName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="documentVersion.id"
          :to="{ name: 'DocumentVersionEdit', params: { documentVersionId: documentVersion.id } }"
          custom
          v-slot="{ navigate }"
        >
          <button @click="navigate" class="btn btn-primary">
            <font-awesome-icon icon="pencil-alt"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.edit') }}</span>
          </button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./document-version-details.component.ts"></script>
