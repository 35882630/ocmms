<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="outputPerManHour">
        <h2 class="jh-entity-heading" data-cy="outputPerManHourDetailsHeading">
          <span>{{ t$('ocmmsApp.outputPerManHour.detail.title') }}</span> {{ outputPerManHour.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.outputPerManHour.dataRecordTime') }}</span>
          </dt>
          <dd>
            <span v-if="outputPerManHour.dataRecordTime">{{ formatDateLong(outputPerManHour.dataRecordTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.outputPerManHour.resultValue') }}</span>
          </dt>
          <dd>
            <span>{{ outputPerManHour.resultValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.outputPerManHour.memo') }}</span>
          </dt>
          <dd>
            <span>{{ outputPerManHour.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.outputPerManHour.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ outputPerManHour.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.outputPerManHour.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="outputPerManHour.createdDate">{{ formatDateLong(outputPerManHour.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.outputPerManHour.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ outputPerManHour.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.outputPerManHour.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="outputPerManHour.lastModifiedDate">{{ formatDateLong(outputPerManHour.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.outputPerManHour.uom') }}</span>
          </dt>
          <dd>
            <div v-if="outputPerManHour.uom">
              <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: outputPerManHour.uom.id } }">{{
                outputPerManHour.uom.measurement
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.outputPerManHour.dashboardSubTopic') }}</span>
          </dt>
          <dd>
            <div v-if="outputPerManHour.dashboardSubTopic">
              <router-link
                :to="{ name: 'DashboardSubTopicView', params: { dashboardSubTopicId: outputPerManHour.dashboardSubTopic.id } }"
                >{{ outputPerManHour.dashboardSubTopic.subTopic }}</router-link
              >
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="outputPerManHour.id"
          :to="{ name: 'OutputPerManHourEdit', params: { outputPerManHourId: outputPerManHour.id } }"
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

<script lang="ts" src="./output-per-man-hour-details.component.ts"></script>
