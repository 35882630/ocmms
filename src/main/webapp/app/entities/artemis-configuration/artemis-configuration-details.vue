<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="artemisConfiguration">
        <h2 class="jh-entity-heading" data-cy="artemisConfigurationDetailsHeading">
          <span>{{ t$('ocmmsApp.artemisConfiguration.detail.title') }}</span> {{ artemisConfiguration.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.artemisConfiguration.path') }}</span>
          </dt>
          <dd>
            <span>{{ artemisConfiguration.path }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.artemisConfiguration.host') }}</span>
          </dt>
          <dd>
            <span>{{ artemisConfiguration.host }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.artemisConfiguration.appKey') }}</span>
          </dt>
          <dd>
            <span>{{ artemisConfiguration.appKey }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.artemisConfiguration.appSecret') }}</span>
          </dt>
          <dd>
            <span>{{ artemisConfiguration.appSecret }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.artemisConfiguration.pageSize') }}</span>
          </dt>
          <dd>
            <span>{{ artemisConfiguration.pageSize }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.artemisConfiguration.enabled') }}</span>
          </dt>
          <dd>
            <span>{{ artemisConfiguration.enabled }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.artemisConfiguration.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ artemisConfiguration.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.artemisConfiguration.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="artemisConfiguration.createdDate">{{ formatDateLong(artemisConfiguration.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.artemisConfiguration.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ artemisConfiguration.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.artemisConfiguration.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="artemisConfiguration.lastModifiedDate">{{ formatDateLong(artemisConfiguration.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="artemisConfiguration.id"
          :to="{ name: 'ArtemisConfigurationEdit', params: { artemisConfigurationId: artemisConfiguration.id } }"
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

<script lang="ts" src="./artemis-configuration-details.component.ts"></script>
