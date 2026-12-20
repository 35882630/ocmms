<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="materialCategory">
        <h2 class="jh-entity-heading" data-cy="materialCategoryDetailsHeading">
          <span>{{ t$('ocmmsApp.materialCategory.detail.title') }}</span> {{ materialCategory.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.materialCategory.code') }}</span>
          </dt>
          <dd>
            <span>{{ materialCategory.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialCategory.description') }}</span>
          </dt>
          <dd>
            <span>{{ materialCategory.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialCategory.memo') }}</span>
          </dt>
          <dd>
            <span>{{ materialCategory.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialCategory.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ materialCategory.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialCategory.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="materialCategory.createdDate">{{ formatDateLong(materialCategory.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialCategory.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ materialCategory.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialCategory.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="materialCategory.lastModifiedDate">{{ formatDateLong(materialCategory.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="materialCategory.id"
          :to="{ name: 'MaterialCategoryEdit', params: { materialCategoryId: materialCategory.id } }"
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

<script lang="ts" src="./material-category-details.component.ts"></script>
