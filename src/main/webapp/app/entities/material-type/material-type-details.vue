<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="materialType">
        <h2 class="jh-entity-heading" data-cy="materialTypeDetailsHeading">
          <span>{{ t$('ocmmsApp.materialType.detail.title') }}</span> {{ materialType.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.materialType.code') }}</span>
          </dt>
          <dd>
            <span>{{ materialType.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialType.description') }}</span>
          </dt>
          <dd>
            <span>{{ materialType.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialType.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ materialType.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialType.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="materialType.createdDate">{{ formatDateLong(materialType.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialType.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ materialType.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialType.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="materialType.lastModifiedDate">{{ formatDateLong(materialType.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="materialType.id"
          :to="{ name: 'MaterialTypeEdit', params: { materialTypeId: materialType.id } }"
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

<script lang="ts" src="./material-type-details.component.ts"></script>
