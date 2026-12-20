<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="onStreamFactor">
        <h2 class="jh-entity-heading" data-cy="onStreamFactorDetailsHeading">
          <span>{{ t$('ocmmsApp.onStreamFactor.detail.title') }}</span> {{ onStreamFactor.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.onStreamFactor.dataRecordTime') }}</span>
          </dt>
          <dd>
            <span v-if="onStreamFactor.dataRecordTime">{{ formatDateLong(onStreamFactor.dataRecordTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.onStreamFactor.resultValue') }}</span>
          </dt>
          <dd>
            <span>{{ onStreamFactor.resultValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.onStreamFactor.memo') }}</span>
          </dt>
          <dd>
            <span>{{ onStreamFactor.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.onStreamFactor.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ onStreamFactor.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.onStreamFactor.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="onStreamFactor.createdDate">{{ formatDateLong(onStreamFactor.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.onStreamFactor.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ onStreamFactor.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.onStreamFactor.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="onStreamFactor.lastModifiedDate">{{ formatDateLong(onStreamFactor.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.onStreamFactor.uom') }}</span>
          </dt>
          <dd>
            <div v-if="onStreamFactor.uom">
              <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: onStreamFactor.uom.id } }">{{
                onStreamFactor.uom.measurement
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.onStreamFactor.dashboardSubTopic') }}</span>
          </dt>
          <dd>
            <div v-if="onStreamFactor.dashboardSubTopic">
              <router-link :to="{ name: 'DashboardSubTopicView', params: { dashboardSubTopicId: onStreamFactor.dashboardSubTopic.id } }">{{
                onStreamFactor.dashboardSubTopic.subTopic
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="onStreamFactor.id"
          :to="{ name: 'OnStreamFactorEdit', params: { onStreamFactorId: onStreamFactor.id } }"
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

<script lang="ts" src="./on-stream-factor-details.component.ts"></script>
