<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="instockType">
        <h2 class="jh-entity-heading" data-cy="instockTypeDetailsHeading">
          <span>{{ t$('ocmmsApp.instockType.detail.title') }}</span> {{ instockType.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.instockType.code') }}</span>
          </dt>
          <dd>
            <span>{{ instockType.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.instockType.description') }}</span>
          </dt>
          <dd>
            <span>{{ instockType.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.instockType.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ instockType.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.instockType.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="instockType.createdDate">{{ formatDateLong(instockType.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.instockType.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ instockType.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.instockType.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="instockType.lastModifiedDate">{{ formatDateLong(instockType.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="instockType.id"
          :to="{ name: 'InstockTypeEdit', params: { instockTypeId: instockType.id } }"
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

<script lang="ts" src="./instock-type-details.component.ts"></script>
