<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="customerVoice">
        <h2 class="jh-entity-heading" data-cy="customerVoiceDetailsHeading">
          <span>{{ t$('ocmmsApp.customerVoice.detail.title') }}</span> {{ customerVoice.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.customerVoice.dataRecordTime') }}</span>
          </dt>
          <dd>
            <span v-if="customerVoice.dataRecordTime">{{ formatDateLong(customerVoice.dataRecordTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.customerVoice.resultValue') }}</span>
          </dt>
          <dd>
            <span>{{ customerVoice.resultValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.customerVoice.memo') }}</span>
          </dt>
          <dd>
            <span>{{ customerVoice.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.customerVoice.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ customerVoice.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.customerVoice.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="customerVoice.createdDate">{{ formatDateLong(customerVoice.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.customerVoice.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ customerVoice.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.customerVoice.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="customerVoice.lastModifiedDate">{{ formatDateLong(customerVoice.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.customerVoice.uom') }}</span>
          </dt>
          <dd>
            <div v-if="customerVoice.uom">
              <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: customerVoice.uom.id } }">{{
                customerVoice.uom.measurement
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.customerVoice.dashboardSubTopic') }}</span>
          </dt>
          <dd>
            <div v-if="customerVoice.dashboardSubTopic">
              <router-link :to="{ name: 'DashboardSubTopicView', params: { dashboardSubTopicId: customerVoice.dashboardSubTopic.id } }">{{
                customerVoice.dashboardSubTopic.subTopic
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="customerVoice.id"
          :to="{ name: 'CustomerVoiceEdit', params: { customerVoiceId: customerVoice.id } }"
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

<script lang="ts" src="./customer-voice-details.component.ts"></script>
