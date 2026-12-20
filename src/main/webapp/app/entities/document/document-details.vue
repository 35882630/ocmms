<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="document">
        <h2 class="jh-entity-heading" data-cy="documentDetailsHeading">
          <span>{{ t$('ocmmsApp.document.detail.title') }}</span> {{ document.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.document.documentCode') }}</span>
          </dt>
          <dd>
            <span>{{ document.documentCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.document.title') }}</span>
          </dt>
          <dd>
            <span>{{ document.title }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.document.description') }}</span>
          </dt>
          <dd>
            <span>{{ document.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.document.category') }}</span>
          </dt>
          <dd>
            <span>{{ document.category }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.document.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.DocumentStatus.' + document.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.document.nodeType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.DocumentNodeType.' + document.nodeType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.document.sortOrder') }}</span>
          </dt>
          <dd>
            <span>{{ document.sortOrder }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.document.currentVersion') }}</span>
          </dt>
          <dd>
            <span>{{ document.currentVersion }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.document.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ document.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.document.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="document.createdDate">{{ formatDateLong(document.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.document.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ document.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.document.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="document.lastModifiedDate">{{ formatDateLong(document.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.document.parent') }}</span>
          </dt>
          <dd>
            <div v-if="document.parent">
              <router-link :to="{ name: 'DocumentView', params: { documentId: document.parent.id } }">{{
                document.parent.title
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.document.owner') }}</span>
          </dt>
          <dd>
            <div v-if="document.owner">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: document.owner.id } }">{{
                document.owner.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.document.workPermit') }}</span>
          </dt>
          <dd>
            <span v-for="(workPermit, i) in document.workPermits" :key="workPermit.id"
              >{{ i > 0 ? ', ' : '' }}
              <router-link :to="{ name: 'WorkPermitView', params: { workPermitId: workPermit.id } }">{{ workPermit.id }}</router-link>
            </span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link v-if="document.id" :to="{ name: 'DocumentEdit', params: { documentId: document.id } }" custom v-slot="{ navigate }">
          <button @click="navigate" class="btn btn-primary">
            <font-awesome-icon icon="pencil-alt"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.edit') }}</span>
          </button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./document-details.component.ts"></script>
