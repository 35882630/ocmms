<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="documentChange">
        <h2 class="jh-entity-heading" data-cy="documentChangeDetailsHeading">
          <span>{{ t$('ocmmsApp.documentChange.detail.title') }}</span> {{ documentChange.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.documentChange.changeType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.DocumentChangeType.' + documentChange.changeType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentChange.changedAt') }}</span>
          </dt>
          <dd>
            <span v-if="documentChange.changedAt">{{ formatDateLong(documentChange.changedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentChange.summary') }}</span>
          </dt>
          <dd>
            <span>{{ documentChange.summary }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentChange.changedFields') }}</span>
          </dt>
          <dd>
            <span>{{ documentChange.changedFields }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentChange.previousTitle') }}</span>
          </dt>
          <dd>
            <span>{{ documentChange.previousTitle }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentChange.currentTitle') }}</span>
          </dt>
          <dd>
            <span>{{ documentChange.currentTitle }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentChange.previousParentCode') }}</span>
          </dt>
          <dd>
            <span>{{ documentChange.previousParentCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentChange.currentParentCode') }}</span>
          </dt>
          <dd>
            <span>{{ documentChange.currentParentCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentChange.previousVersionNumber') }}</span>
          </dt>
          <dd>
            <span>{{ documentChange.previousVersionNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentChange.currentVersionNumber') }}</span>
          </dt>
          <dd>
            <span>{{ documentChange.currentVersionNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentChange.previousContentHash') }}</span>
          </dt>
          <dd>
            <span>{{ documentChange.previousContentHash }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentChange.currentContentHash') }}</span>
          </dt>
          <dd>
            <span>{{ documentChange.currentContentHash }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentChange.beforeMetadata') }}</span>
          </dt>
          <dd>
            <span>{{ documentChange.beforeMetadata }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentChange.afterMetadata') }}</span>
          </dt>
          <dd>
            <span>{{ documentChange.afterMetadata }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentChange.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ documentChange.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentChange.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="documentChange.createdDate">{{ formatDateLong(documentChange.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentChange.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ documentChange.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentChange.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="documentChange.lastModifiedDate">{{ formatDateLong(documentChange.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentChange.document') }}</span>
          </dt>
          <dd>
            <div v-if="documentChange.document">
              <router-link :to="{ name: 'DocumentView', params: { documentId: documentChange.document.id } }">{{
                documentChange.document.documentCode
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentChange.documentVersion') }}</span>
          </dt>
          <dd>
            <div v-if="documentChange.documentVersion">
              <router-link :to="{ name: 'DocumentVersionView', params: { documentVersionId: documentChange.documentVersion.id } }">{{
                documentChange.documentVersion.versionNumber
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentChange.changedBy') }}</span>
          </dt>
          <dd>
            <div v-if="documentChange.changedBy">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: documentChange.changedBy.id } }">{{
                documentChange.changedBy.fullName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="documentChange.id"
          :to="{ name: 'DocumentChangeEdit', params: { documentChangeId: documentChange.id } }"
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

<script lang="ts" src="./document-change-details.component.ts"></script>
