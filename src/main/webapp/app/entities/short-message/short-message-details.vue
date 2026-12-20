<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="shortMessage">
        <h2 class="jh-entity-heading" data-cy="shortMessageDetailsHeading">
          <span>{{ t$('ocmmsApp.shortMessage.detail.title') }}</span> {{ shortMessage.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.shortMessage.message') }}</span>
          </dt>
          <dd>
            <span>{{ shortMessage.message }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.shortMessage.messageType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.MessageType.' + shortMessage.messageType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.shortMessage.enabled') }}</span>
          </dt>
          <dd>
            <span>{{ shortMessage.enabled }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.shortMessage.startDay') }}</span>
          </dt>
          <dd>
            <span v-if="shortMessage.startDay">{{ formatDateLong(shortMessage.startDay) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.shortMessage.endDate') }}</span>
          </dt>
          <dd>
            <span v-if="shortMessage.endDate">{{ formatDateLong(shortMessage.endDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.shortMessage.memo') }}</span>
          </dt>
          <dd>
            <span>{{ shortMessage.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.shortMessage.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ shortMessage.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.shortMessage.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="shortMessage.createdDate">{{ formatDateLong(shortMessage.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.shortMessage.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ shortMessage.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.shortMessage.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="shortMessage.lastModifiedDate">{{ formatDateLong(shortMessage.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.shortMessage.submitter') }}</span>
          </dt>
          <dd>
            <div v-if="shortMessage.submitter">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: shortMessage.submitter.id } }">{{
                shortMessage.submitter.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.shortMessage.approver') }}</span>
          </dt>
          <dd>
            <div v-if="shortMessage.approver">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: shortMessage.approver.id } }">{{
                shortMessage.approver.fullName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="shortMessage.id"
          :to="{ name: 'ShortMessageEdit', params: { shortMessageId: shortMessage.id } }"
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

<script lang="ts" src="./short-message-details.component.ts"></script>
