<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="organizationMember">
        <h2 class="jh-entity-heading" data-cy="organizationMemberDetailsHeading">
          <span>{{ t$('ocmmsApp.organizationMember.detail.title') }}</span> {{ organizationMember.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.organizationMember.personId') }}</span>
          </dt>
          <dd>
            <span>{{ organizationMember.personId }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organizationMember.department') }}</span>
          </dt>
          <dd>
            <span>{{ organizationMember.department }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organizationMember.fullName') }}</span>
          </dt>
          <dd>
            <span>{{ organizationMember.fullName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organizationMember.phone') }}</span>
          </dt>
          <dd>
            <span>{{ organizationMember.phone }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organizationMember.enrollmentDate') }}</span>
          </dt>
          <dd>
            <span v-if="organizationMember.enrollmentDate">{{ formatDateLong(organizationMember.enrollmentDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organizationMember.resignationDate') }}</span>
          </dt>
          <dd>
            <span v-if="organizationMember.resignationDate">{{ formatDateLong(organizationMember.resignationDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organizationMember.memo') }}</span>
          </dt>
          <dd>
            <span>{{ organizationMember.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organizationMember.memberType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.MemberType.' + organizationMember.memberType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organizationMember.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ organizationMember.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organizationMember.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="organizationMember.createdDate">{{ formatDateLong(organizationMember.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organizationMember.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ organizationMember.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organizationMember.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="organizationMember.lastModifiedDate">{{ formatDateLong(organizationMember.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organizationMember.user') }}</span>
          </dt>
          <dd>
            {{ organizationMember.user ? organizationMember.user.login : '' }}
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.organizationMember.organization') }}</span>
          </dt>
          <dd>
            <div v-if="organizationMember.organization">
              <router-link :to="{ name: 'OrganizationView', params: { organizationId: organizationMember.organization.id } }">{{
                organizationMember.organization.orgName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="organizationMember.id"
          :to="{ name: 'OrganizationMemberEdit', params: { organizationMemberId: organizationMember.id } }"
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

<script lang="ts" src="./organization-member-details.component.ts"></script>
