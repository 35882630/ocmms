<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="regulatoryType">
        <h2 class="jh-entity-heading" data-cy="regulatoryTypeDetailsHeading">
          <span>{{ t$('ocmmsApp.regulatoryType.detail.title') }}</span> {{ regulatoryType.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.regulatoryType.code') }}</span>
          </dt>
          <dd>
            <span>{{ regulatoryType.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.regulatoryType.description') }}</span>
          </dt>
          <dd>
            <span>{{ regulatoryType.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.regulatoryType.root') }}</span>
          </dt>
          <dd>
            <span>{{ regulatoryType.root }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.regulatoryType.memo') }}</span>
          </dt>
          <dd>
            <span>{{ regulatoryType.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.regulatoryType.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ regulatoryType.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.regulatoryType.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="regulatoryType.createdDate">{{ formatDateLong(regulatoryType.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.regulatoryType.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ regulatoryType.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.regulatoryType.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="regulatoryType.lastModifiedDate">{{ formatDateLong(regulatoryType.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.regulatoryType.parentType') }}</span>
          </dt>
          <dd>
            <div v-if="regulatoryType.parentType">
              <router-link :to="{ name: 'RegulatoryTypeView', params: { regulatoryTypeId: regulatoryType.parentType.id } }">{{
                regulatoryType.parentType.description
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="regulatoryType.id"
          :to="{ name: 'RegulatoryTypeEdit', params: { regulatoryTypeId: regulatoryType.id } }"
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

<script lang="ts" src="./regulatory-type-details.component.ts"></script>
