<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="qualityIssue">
        <h2 class="jh-entity-heading" data-cy="qualityIssueDetailsHeading">
          <span>{{ t$('ocmmsApp.qualityIssue.detail.title') }}</span> {{ qualityIssue.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.qualityIssue.dataRecordTime') }}</span>
          </dt>
          <dd>
            <span v-if="qualityIssue.dataRecordTime">{{ formatDateLong(qualityIssue.dataRecordTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.qualityIssue.resultValue') }}</span>
          </dt>
          <dd>
            <span>{{ qualityIssue.resultValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.qualityIssue.memo') }}</span>
          </dt>
          <dd>
            <span>{{ qualityIssue.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.qualityIssue.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ qualityIssue.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.qualityIssue.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="qualityIssue.createdDate">{{ formatDateLong(qualityIssue.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.qualityIssue.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ qualityIssue.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.qualityIssue.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="qualityIssue.lastModifiedDate">{{ formatDateLong(qualityIssue.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.qualityIssue.uom') }}</span>
          </dt>
          <dd>
            <div v-if="qualityIssue.uom">
              <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: qualityIssue.uom.id } }">{{
                qualityIssue.uom.measurement
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.qualityIssue.dashboardSubTopic') }}</span>
          </dt>
          <dd>
            <div v-if="qualityIssue.dashboardSubTopic">
              <router-link :to="{ name: 'DashboardSubTopicView', params: { dashboardSubTopicId: qualityIssue.dashboardSubTopic.id } }">{{
                qualityIssue.dashboardSubTopic.subTopic
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="qualityIssue.id"
          :to="{ name: 'QualityIssueEdit', params: { qualityIssueId: qualityIssue.id } }"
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

<script lang="ts" src="./quality-issue-details.component.ts"></script>
