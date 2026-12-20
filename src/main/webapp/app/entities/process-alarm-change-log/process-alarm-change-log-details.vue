<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="processAlarmChangeLog">
        <h2 class="jh-entity-heading" data-cy="processAlarmChangeLogDetailsHeading">
          <span>{{ t$('ocmmsApp.processAlarmChangeLog.detail.title') }}</span> {{ processAlarmChangeLog.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmChangeLog.changedAttribute') }}</span>
          </dt>
          <dd>
            <span>{{ processAlarmChangeLog.changedAttribute }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmChangeLog.beforeValue') }}</span>
          </dt>
          <dd>
            <span>{{ processAlarmChangeLog.beforeValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmChangeLog.newValue') }}</span>
          </dt>
          <dd>
            <span>{{ processAlarmChangeLog.newValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmChangeLog.changeReason') }}</span>
          </dt>
          <dd>
            <span>{{ processAlarmChangeLog.changeReason }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmChangeLog.changeDate') }}</span>
          </dt>
          <dd>
            <span>{{ processAlarmChangeLog.changeDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmChangeLog.memo') }}</span>
          </dt>
          <dd>
            <span>{{ processAlarmChangeLog.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmChangeLog.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ processAlarmChangeLog.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmChangeLog.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="processAlarmChangeLog.createdDate">{{ formatDateLong(processAlarmChangeLog.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmChangeLog.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ processAlarmChangeLog.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmChangeLog.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="processAlarmChangeLog.lastModifiedDate">{{ formatDateLong(processAlarmChangeLog.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmChangeLog.releasedBy') }}</span>
          </dt>
          <dd>
            <div v-if="processAlarmChangeLog.releasedBy">
              <router-link
                :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: processAlarmChangeLog.releasedBy.id } }"
                >{{ processAlarmChangeLog.releasedBy.fullName }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmChangeLog.reviewedBy') }}</span>
          </dt>
          <dd>
            <div v-if="processAlarmChangeLog.reviewedBy">
              <router-link
                :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: processAlarmChangeLog.reviewedBy.id } }"
                >{{ processAlarmChangeLog.reviewedBy.fullName }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmChangeLog.developedBy') }}</span>
          </dt>
          <dd>
            <div v-if="processAlarmChangeLog.developedBy">
              <router-link
                :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: processAlarmChangeLog.developedBy.id } }"
                >{{ processAlarmChangeLog.developedBy.fullName }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processAlarmChangeLog.processAlarmDefinition') }}</span>
          </dt>
          <dd>
            <div v-if="processAlarmChangeLog.processAlarmDefinition">
              <router-link
                :to="{
                  name: 'ProcessAlarmDefinitionView',
                  params: { processAlarmDefinitionId: processAlarmChangeLog.processAlarmDefinition.id },
                }"
                >{{ processAlarmChangeLog.processAlarmDefinition.description }}</router-link
              >
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="processAlarmChangeLog.id"
          :to="{ name: 'ProcessAlarmChangeLogEdit', params: { processAlarmChangeLogId: processAlarmChangeLog.id } }"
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

<script lang="ts" src="./process-alarm-change-log-details.component.ts"></script>
