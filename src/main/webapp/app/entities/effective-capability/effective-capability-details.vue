<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="effectiveCapability">
        <h2 class="jh-entity-heading" data-cy="effectiveCapabilityDetailsHeading">
          <span>{{ t$('ocmmsApp.effectiveCapability.detail.title') }}</span> {{ effectiveCapability.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.effectiveCapability.dataRecordTime') }}</span>
          </dt>
          <dd>
            <span v-if="effectiveCapability.dataRecordTime">{{ formatDateLong(effectiveCapability.dataRecordTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.effectiveCapability.resultValue') }}</span>
          </dt>
          <dd>
            <span>{{ effectiveCapability.resultValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.effectiveCapability.memo') }}</span>
          </dt>
          <dd>
            <span>{{ effectiveCapability.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.effectiveCapability.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ effectiveCapability.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.effectiveCapability.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="effectiveCapability.createdDate">{{ formatDateLong(effectiveCapability.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.effectiveCapability.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ effectiveCapability.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.effectiveCapability.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="effectiveCapability.lastModifiedDate">{{ formatDateLong(effectiveCapability.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.effectiveCapability.uom') }}</span>
          </dt>
          <dd>
            <div v-if="effectiveCapability.uom">
              <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: effectiveCapability.uom.id } }">{{
                effectiveCapability.uom.measurement
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.effectiveCapability.dashboardSubTopic') }}</span>
          </dt>
          <dd>
            <div v-if="effectiveCapability.dashboardSubTopic">
              <router-link
                :to="{ name: 'DashboardSubTopicView', params: { dashboardSubTopicId: effectiveCapability.dashboardSubTopic.id } }"
                >{{ effectiveCapability.dashboardSubTopic.subTopic }}</router-link
              >
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="effectiveCapability.id"
          :to="{ name: 'EffectiveCapabilityEdit', params: { effectiveCapabilityId: effectiveCapability.id } }"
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

<script lang="ts" src="./effective-capability-details.component.ts"></script>
