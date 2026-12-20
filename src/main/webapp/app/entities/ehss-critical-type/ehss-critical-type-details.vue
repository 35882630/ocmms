<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="ehssCriticalType">
        <h2 class="jh-entity-heading" data-cy="ehssCriticalTypeDetailsHeading">
          <span>{{ t$('ocmmsApp.ehssCriticalType.detail.title') }}</span> {{ ehssCriticalType.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.ehssCriticalType.code') }}</span>
          </dt>
          <dd>
            <span>{{ ehssCriticalType.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ehssCriticalType.root') }}</span>
          </dt>
          <dd>
            <span>{{ ehssCriticalType.root }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ehssCriticalType.description') }}</span>
          </dt>
          <dd>
            <span>{{ ehssCriticalType.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ehssCriticalType.riskMatrix') }}</span>
          </dt>
          <dd>
            <span>{{ ehssCriticalType.riskMatrix }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ehssCriticalType.memo') }}</span>
          </dt>
          <dd>
            <span>{{ ehssCriticalType.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ehssCriticalType.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ ehssCriticalType.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ehssCriticalType.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="ehssCriticalType.createdDate">{{ formatDateLong(ehssCriticalType.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ehssCriticalType.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ ehssCriticalType.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ehssCriticalType.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="ehssCriticalType.lastModifiedDate">{{ formatDateLong(ehssCriticalType.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ehssCriticalType.parentCriticalType') }}</span>
          </dt>
          <dd>
            <div v-if="ehssCriticalType.parentCriticalType">
              <router-link :to="{ name: 'EhssCriticalTypeView', params: { ehssCriticalTypeId: ehssCriticalType.parentCriticalType.id } }">{{
                ehssCriticalType.parentCriticalType.description
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="ehssCriticalType.id"
          :to="{ name: 'EhssCriticalTypeEdit', params: { ehssCriticalTypeId: ehssCriticalType.id } }"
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

<script lang="ts" src="./ehss-critical-type-details.component.ts"></script>
