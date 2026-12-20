<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="onSiteHeadCount">
        <h2 class="jh-entity-heading" data-cy="onSiteHeadCountDetailsHeading">
          <span>{{ t$('ocmmsApp.onSiteHeadCount.detail.title') }}</span> {{ onSiteHeadCount.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.onSiteHeadCount.orgIndexCode') }}</span>
          </dt>
          <dd>
            <span>{{ onSiteHeadCount.orgIndexCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.onSiteHeadCount.orgGroupName') }}</span>
          </dt>
          <dd>
            <span>{{ onSiteHeadCount.orgGroupName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.onSiteHeadCount.orgName') }}</span>
          </dt>
          <dd>
            <span>{{ onSiteHeadCount.orgName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.onSiteHeadCount.personType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.PersonType.' + onSiteHeadCount.personType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.onSiteHeadCount.orgCount') }}</span>
          </dt>
          <dd>
            <span>{{ onSiteHeadCount.orgCount }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.onSiteHeadCount.memo') }}</span>
          </dt>
          <dd>
            <span>{{ onSiteHeadCount.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.onSiteHeadCount.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ onSiteHeadCount.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.onSiteHeadCount.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="onSiteHeadCount.createdDate">{{ formatDateLong(onSiteHeadCount.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.onSiteHeadCount.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ onSiteHeadCount.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.onSiteHeadCount.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="onSiteHeadCount.lastModifiedDate">{{ formatDateLong(onSiteHeadCount.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="onSiteHeadCount.id"
          :to="{ name: 'OnSiteHeadCountEdit', params: { onSiteHeadCountId: onSiteHeadCount.id } }"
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

<script lang="ts" src="./on-site-head-count-details.component.ts"></script>
