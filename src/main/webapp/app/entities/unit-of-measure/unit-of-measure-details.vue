<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="unitOfMeasure">
        <h2 class="jh-entity-heading" data-cy="unitOfMeasureDetailsHeading">
          <span>{{ t$('ocmmsApp.unitOfMeasure.detail.title') }}</span> {{ unitOfMeasure.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.unitOfMeasure.symbol') }}</span>
          </dt>
          <dd>
            <span>{{ unitOfMeasure.symbol }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.unitOfMeasure.unit') }}</span>
          </dt>
          <dd>
            <span>{{ unitOfMeasure.unit }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.unitOfMeasure.system') }}</span>
          </dt>
          <dd>
            <span>{{ unitOfMeasure.system }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.unitOfMeasure.type') }}</span>
          </dt>
          <dd>
            <span>{{ unitOfMeasure.type }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.unitOfMeasure.description') }}</span>
          </dt>
          <dd>
            <span>{{ unitOfMeasure.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.unitOfMeasure.measurement') }}</span>
          </dt>
          <dd>
            <span>{{ unitOfMeasure.measurement }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.unitOfMeasure.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ unitOfMeasure.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.unitOfMeasure.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="unitOfMeasure.createdDate">{{ formatDateLong(unitOfMeasure.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.unitOfMeasure.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ unitOfMeasure.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.unitOfMeasure.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="unitOfMeasure.lastModifiedDate">{{ formatDateLong(unitOfMeasure.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="unitOfMeasure.id"
          :to="{ name: 'UnitOfMeasureEdit', params: { unitOfMeasureId: unitOfMeasure.id } }"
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

<script lang="ts" src="./unit-of-measure-details.component.ts"></script>
