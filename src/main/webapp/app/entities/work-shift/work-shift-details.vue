<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="workShift">
        <h2 class="jh-entity-heading" data-cy="workShiftDetailsHeading">
          <span>{{ t$('ocmmsApp.workShift.detail.title') }}</span> {{ workShift.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.workShift.shiftCode') }}</span>
          </dt>
          <dd>
            <span>{{ workShift.shiftCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workShift.name') }}</span>
          </dt>
          <dd>
            <span>{{ workShift.name }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workShift.shiftType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.WorkShiftType.' + workShift.shiftType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workShift.startTime') }}</span>
          </dt>
          <dd>
            <span v-if="workShift.startTime">{{ formatDateLong(workShift.startTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workShift.endTime') }}</span>
          </dt>
          <dd>
            <span v-if="workShift.endTime">{{ formatDateLong(workShift.endTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workShift.breakMinutes') }}</span>
          </dt>
          <dd>
            <span>{{ workShift.breakMinutes }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workShift.crossesMidnight') }}</span>
          </dt>
          <dd>
            <span>{{ workShift.crossesMidnight }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workShift.active') }}</span>
          </dt>
          <dd>
            <span>{{ workShift.active }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workShift.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ workShift.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workShift.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="workShift.createdDate">{{ formatDateLong(workShift.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workShift.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ workShift.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workShift.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="workShift.lastModifiedDate">{{ formatDateLong(workShift.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="workShift.id"
          :to="{ name: 'WorkShiftEdit', params: { workShiftId: workShift.id } }"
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

<script lang="ts" src="./work-shift-details.component.ts"></script>
