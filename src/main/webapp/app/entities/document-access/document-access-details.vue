<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="documentAccess">
        <h2 class="jh-entity-heading" data-cy="documentAccessDetailsHeading">
          <span>{{ t$('ocmmsApp.documentAccess.detail.title') }}</span> {{ documentAccess.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.documentAccess.permission') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.AccessPermission.' + documentAccess.permission) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentAccess.grantedAt') }}</span>
          </dt>
          <dd>
            <span v-if="documentAccess.grantedAt">{{ formatDateLong(documentAccess.grantedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentAccess.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ documentAccess.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentAccess.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="documentAccess.createdDate">{{ formatDateLong(documentAccess.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentAccess.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ documentAccess.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentAccess.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="documentAccess.lastModifiedDate">{{ formatDateLong(documentAccess.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentAccess.document') }}</span>
          </dt>
          <dd>
            <div v-if="documentAccess.document">
              <router-link :to="{ name: 'DocumentView', params: { documentId: documentAccess.document.id } }">{{
                documentAccess.document.title
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentAccess.member') }}</span>
          </dt>
          <dd>
            <div v-if="documentAccess.member">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: documentAccess.member.id } }">{{
                documentAccess.member.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.documentAccess.grantedBy') }}</span>
          </dt>
          <dd>
            <div v-if="documentAccess.grantedBy">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: documentAccess.grantedBy.id } }">{{
                documentAccess.grantedBy.fullName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="documentAccess.id"
          :to="{ name: 'DocumentAccessEdit', params: { documentAccessId: documentAccess.id } }"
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

<script lang="ts" src="./document-access-details.component.ts"></script>
