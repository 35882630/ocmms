<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="maintenanceConditionRule">
        <h2 class="jh-entity-heading" data-cy="maintenanceConditionRuleDetailsHeading">
          <span>{{ t$('ocmmsApp.maintenanceConditionRule.detail.title') }}</span> {{ maintenanceConditionRule.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceConditionRule.ruleCode') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceConditionRule.ruleCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceConditionRule.name') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceConditionRule.name }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceConditionRule.monitoredParameter') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceConditionRule.monitoredParameter }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceConditionRule.comparisonOperator') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.ConditionComparisonOperator.' + maintenanceConditionRule.comparisonOperator) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceConditionRule.thresholdValue') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceConditionRule.thresholdValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceConditionRule.upperThresholdValue') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceConditionRule.upperThresholdValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceConditionRule.persistenceMinutes') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceConditionRule.persistenceMinutes }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceConditionRule.enabled') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceConditionRule.enabled }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceConditionRule.memo') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceConditionRule.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceConditionRule.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceConditionRule.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceConditionRule.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="maintenanceConditionRule.createdDate">{{ formatDateLong(maintenanceConditionRule.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceConditionRule.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceConditionRule.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceConditionRule.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="maintenanceConditionRule.lastModifiedDate">{{ formatDateLong(maintenanceConditionRule.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceConditionRule.standard') }}</span>
          </dt>
          <dd>
            <div v-if="maintenanceConditionRule.standard">
              <router-link
                :to="{ name: 'MaintenanceStandardView', params: { maintenanceStandardId: maintenanceConditionRule.standard.id } }"
                >{{ maintenanceConditionRule.standard.standardCode }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceConditionRule.otTagConfiguration') }}</span>
          </dt>
          <dd>
            <div v-if="maintenanceConditionRule.otTagConfiguration">
              <router-link
                :to="{ name: 'OtTagConfigurationView', params: { otTagConfigurationId: maintenanceConditionRule.otTagConfiguration.id } }"
                >{{ maintenanceConditionRule.otTagConfiguration.tagName }}</router-link
              >
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="maintenanceConditionRule.id"
          :to="{ name: 'MaintenanceConditionRuleEdit', params: { maintenanceConditionRuleId: maintenanceConditionRule.id } }"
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

<script lang="ts" src="./maintenance-condition-rule-details.component.ts"></script>
