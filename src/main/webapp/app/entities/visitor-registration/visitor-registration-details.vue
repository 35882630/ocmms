<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="visitorRegistration">
        <h2 class="jh-entity-heading" data-cy="visitorRegistrationDetailsHeading">
          <span>{{ t$('ocmmsApp.visitorRegistration.detail.title') }}</span> {{ visitorRegistration.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.visitorRegistration.visitorPhone') }}</span>
          </dt>
          <dd>
            <span>{{ visitorRegistration.visitorPhone }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.visitorRegistration.visitorName') }}</span>
          </dt>
          <dd>
            <span>{{ visitorRegistration.visitorName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.visitorRegistration.purpose') }}</span>
          </dt>
          <dd>
            <span>{{ visitorRegistration.purpose }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.visitorRegistration.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ visitorRegistration.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.visitorRegistration.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="visitorRegistration.createdDate">{{ formatDateLong(visitorRegistration.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.visitorRegistration.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ visitorRegistration.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.visitorRegistration.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="visitorRegistration.lastModifiedDate">{{ formatDateLong(visitorRegistration.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.visitorRegistration.baggeNumber') }}</span>
          </dt>
          <dd>
            <div v-if="visitorRegistration.baggeNumber">
              <router-link :to="{ name: 'AccessMemberView', params: { accessMemberId: visitorRegistration.baggeNumber.id } }">{{
                visitorRegistration.baggeNumber.personName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.visitorRegistration.host') }}</span>
          </dt>
          <dd>
            <div v-if="visitorRegistration.host">
              <router-link :to="{ name: 'AccessMemberView', params: { accessMemberId: visitorRegistration.host.id } }">{{
                visitorRegistration.host.personName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="visitorRegistration.id"
          :to="{ name: 'VisitorRegistrationEdit', params: { visitorRegistrationId: visitorRegistration.id } }"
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

<script lang="ts" src="./visitor-registration-details.component.ts"></script>
