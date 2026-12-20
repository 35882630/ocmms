<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="accessMember">
        <h2 class="jh-entity-heading" data-cy="accessMemberDetailsHeading">
          <span>{{ t$('ocmmsApp.accessMember.detail.title') }}</span> {{ accessMember.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.accessMember.orgIndexCode') }}</span>
          </dt>
          <dd>
            <span>{{ accessMember.orgIndexCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.accessMember.orgName') }}</span>
          </dt>
          <dd>
            <span>{{ accessMember.orgName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.accessMember.personId') }}</span>
          </dt>
          <dd>
            <span>{{ accessMember.personId }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.accessMember.personName') }}</span>
          </dt>
          <dd>
            <span>{{ accessMember.personName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.accessMember.inAndOutType') }}</span>
          </dt>
          <dd>
            <span>{{ accessMember.inAndOutType }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.accessMember.lastEventTime') }}</span>
          </dt>
          <dd>
            <span v-if="accessMember.lastEventTime">{{ formatDateLong(accessMember.lastEventTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.accessMember.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ accessMember.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.accessMember.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="accessMember.createdDate">{{ formatDateLong(accessMember.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.accessMember.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ accessMember.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.accessMember.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="accessMember.lastModifiedDate">{{ formatDateLong(accessMember.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.accessMember.isHost') }}</span>
          </dt>
          <dd>
            <span>{{ accessMember.isHost }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="accessMember.id"
          :to="{ name: 'AccessMemberEdit', params: { accessMemberId: accessMember.id } }"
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

<script lang="ts" src="./access-member-details.component.ts"></script>
