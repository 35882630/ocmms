<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="productionShiftSchedule">
        <h2 class="jh-entity-heading" data-cy="productionShiftScheduleDetailsHeading">
          <span>{{ t$('ocmmsApp.productionShiftSchedule.detail.title') }}</span> {{ productionShiftSchedule.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.productionShiftSchedule.scheduleCode') }}</span>
          </dt>
          <dd>
            <span>{{ productionShiftSchedule.scheduleCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionShiftSchedule.workDate') }}</span>
          </dt>
          <dd>
            <span>{{ productionShiftSchedule.workDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionShiftSchedule.plannedStart') }}</span>
          </dt>
          <dd>
            <span v-if="productionShiftSchedule.plannedStart">{{ formatDateLong(productionShiftSchedule.plannedStart) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionShiftSchedule.plannedEnd') }}</span>
          </dt>
          <dd>
            <span v-if="productionShiftSchedule.plannedEnd">{{ formatDateLong(productionShiftSchedule.plannedEnd) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionShiftSchedule.plannedQuantity') }}</span>
          </dt>
          <dd>
            <span>{{ productionShiftSchedule.plannedQuantity }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionShiftSchedule.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.ShiftScheduleStatus.' + productionShiftSchedule.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionShiftSchedule.memo') }}</span>
          </dt>
          <dd>
            <span>{{ productionShiftSchedule.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionShiftSchedule.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ productionShiftSchedule.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionShiftSchedule.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="productionShiftSchedule.createdDate">{{ formatDateLong(productionShiftSchedule.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionShiftSchedule.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ productionShiftSchedule.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionShiftSchedule.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="productionShiftSchedule.lastModifiedDate">{{ formatDateLong(productionShiftSchedule.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionShiftSchedule.workShift') }}</span>
          </dt>
          <dd>
            <div v-if="productionShiftSchedule.workShift">
              <router-link :to="{ name: 'WorkShiftView', params: { workShiftId: productionShiftSchedule.workShift.id } }">{{
                productionShiftSchedule.workShift.shiftCode
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionShiftSchedule.plantSection') }}</span>
          </dt>
          <dd>
            <div v-if="productionShiftSchedule.plantSection">
              <router-link :to="{ name: 'PlantSectionView', params: { plantSectionId: productionShiftSchedule.plantSection.id } }">{{
                productionShiftSchedule.plantSection.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionShiftSchedule.processOrder') }}</span>
          </dt>
          <dd>
            <div v-if="productionShiftSchedule.processOrder">
              <router-link :to="{ name: 'ProcessOrderView', params: { processOrderId: productionShiftSchedule.processOrder.id } }">{{
                productionShiftSchedule.processOrder.processOrder
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="productionShiftSchedule.id"
          :to="{ name: 'ProductionShiftScheduleEdit', params: { productionShiftScheduleId: productionShiftSchedule.id } }"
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

<script lang="ts" src="./production-shift-schedule-details.component.ts"></script>
