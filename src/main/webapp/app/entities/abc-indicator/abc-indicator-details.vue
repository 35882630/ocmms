<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="abcIndicator">
        <h2 class="jh-entity-heading" data-cy="abcIndicatorDetailsHeading">
          <span>{{ t$('ocmmsApp.abcIndicator.detail.title') }}</span> {{ abcIndicator.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.abcIndicator.riskLevel') }}</span>
          </dt>
          <dd>
            <span>{{ abcIndicator.riskLevel }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.abcIndicator.description') }}</span>
          </dt>
          <dd>
            <span>{{ abcIndicator.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.abcIndicator.status') }}</span>
          </dt>
          <dd>
            <span>{{ abcIndicator.status }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.abcIndicator.indicator') }}</span>
          </dt>
          <dd>
            <span>{{ abcIndicator.indicator }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.abcIndicator.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ abcIndicator.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.abcIndicator.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="abcIndicator.createdDate">{{ formatDateLong(abcIndicator.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.abcIndicator.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ abcIndicator.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.abcIndicator.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="abcIndicator.lastModifiedDate">{{ formatDateLong(abcIndicator.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="abcIndicator.id"
          :to="{ name: 'AbcIndicatorEdit', params: { abcIndicatorId: abcIndicator.id } }"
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

<script lang="ts" src="./abc-indicator-details.component.ts"></script>
