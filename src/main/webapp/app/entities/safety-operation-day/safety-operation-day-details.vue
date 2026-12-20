<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="safetyOperationDay">
        <h2 class="jh-entity-heading" data-cy="safetyOperationDayDetailsHeading">
          <span>{{ t$('ocmmsApp.safetyOperationDay.detail.title') }}</span> {{ safetyOperationDay.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.safetyOperationDay.safetyDayType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.SafetyDayType.' + safetyOperationDay.safetyDayType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.safetyOperationDay.startDay') }}</span>
          </dt>
          <dd>
            <span v-if="safetyOperationDay.startDay">{{ formatDateLong(safetyOperationDay.startDay) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.safetyOperationDay.days') }}</span>
          </dt>
          <dd>
            <span>{{ safetyOperationDay.days }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.safetyOperationDay.endDay') }}</span>
          </dt>
          <dd>
            <span v-if="safetyOperationDay.endDay">{{ formatDateLong(safetyOperationDay.endDay) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.safetyOperationDay.memo') }}</span>
          </dt>
          <dd>
            <span>{{ safetyOperationDay.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.safetyOperationDay.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ safetyOperationDay.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.safetyOperationDay.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="safetyOperationDay.createdDate">{{ formatDateLong(safetyOperationDay.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.safetyOperationDay.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ safetyOperationDay.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.safetyOperationDay.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="safetyOperationDay.lastModifiedDate">{{ formatDateLong(safetyOperationDay.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="safetyOperationDay.id"
          :to="{ name: 'SafetyOperationDayEdit', params: { safetyOperationDayId: safetyOperationDay.id } }"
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

<script lang="ts" src="./safety-operation-day-details.component.ts"></script>
