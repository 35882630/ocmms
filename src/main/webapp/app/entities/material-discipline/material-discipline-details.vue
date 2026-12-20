<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="materialDiscipline">
        <h2 class="jh-entity-heading" data-cy="materialDisciplineDetailsHeading">
          <span>{{ t$('ocmmsApp.materialDiscipline.detail.title') }}</span> {{ materialDiscipline.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.materialDiscipline.code') }}</span>
          </dt>
          <dd>
            <span>{{ materialDiscipline.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialDiscipline.description') }}</span>
          </dt>
          <dd>
            <span>{{ materialDiscipline.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialDiscipline.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ materialDiscipline.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialDiscipline.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="materialDiscipline.createdDate">{{ formatDateLong(materialDiscipline.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialDiscipline.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ materialDiscipline.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialDiscipline.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="materialDiscipline.lastModifiedDate">{{ formatDateLong(materialDiscipline.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="materialDiscipline.id"
          :to="{ name: 'MaterialDisciplineEdit', params: { materialDisciplineId: materialDiscipline.id } }"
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

<script lang="ts" src="./material-discipline-details.component.ts"></script>
