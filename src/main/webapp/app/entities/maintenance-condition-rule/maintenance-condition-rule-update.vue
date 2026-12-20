<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.maintenanceConditionRule.home.createOrEditLabel" data-cy="MaintenanceConditionRuleCreateUpdateHeading">
          {{ t$('ocmmsApp.maintenanceConditionRule.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="maintenanceConditionRule.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="maintenanceConditionRule.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-condition-rule-ruleCode">{{
              t$('ocmmsApp.maintenanceConditionRule.ruleCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="ruleCode"
              id="maintenance-condition-rule-ruleCode"
              data-cy="ruleCode"
              :class="{ valid: !v$.ruleCode.$invalid, invalid: v$.ruleCode.$invalid }"
              v-model="v$.ruleCode.$model"
              required
            />
            <div v-if="v$.ruleCode.$anyDirty && v$.ruleCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.ruleCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-condition-rule-name">{{
              t$('ocmmsApp.maintenanceConditionRule.name')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="name"
              id="maintenance-condition-rule-name"
              data-cy="name"
              :class="{ valid: !v$.name.$invalid, invalid: v$.name.$invalid }"
              v-model="v$.name.$model"
              required
            />
            <div v-if="v$.name.$anyDirty && v$.name.$invalid">
              <small class="form-text text-danger" v-for="error of v$.name.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-condition-rule-monitoredParameter">{{
              t$('ocmmsApp.maintenanceConditionRule.monitoredParameter')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="monitoredParameter"
              id="maintenance-condition-rule-monitoredParameter"
              data-cy="monitoredParameter"
              :class="{ valid: !v$.monitoredParameter.$invalid, invalid: v$.monitoredParameter.$invalid }"
              v-model="v$.monitoredParameter.$model"
              required
            />
            <div v-if="v$.monitoredParameter.$anyDirty && v$.monitoredParameter.$invalid">
              <small class="form-text text-danger" v-for="error of v$.monitoredParameter.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-condition-rule-comparisonOperator">{{
              t$('ocmmsApp.maintenanceConditionRule.comparisonOperator')
            }}</label>
            <select
              class="form-select"
              name="comparisonOperator"
              :class="{ valid: !v$.comparisonOperator.$invalid, invalid: v$.comparisonOperator.$invalid }"
              v-model="v$.comparisonOperator.$model"
              id="maintenance-condition-rule-comparisonOperator"
              data-cy="comparisonOperator"
              required
            >
              <option
                v-for="conditionComparisonOperator in conditionComparisonOperatorValues"
                :key="conditionComparisonOperator"
                :value="conditionComparisonOperator"
                :label="t$('ocmmsApp.ConditionComparisonOperator.' + conditionComparisonOperator)"
              >
                {{ conditionComparisonOperator }}
              </option>
            </select>
            <div v-if="v$.comparisonOperator.$anyDirty && v$.comparisonOperator.$invalid">
              <small class="form-text text-danger" v-for="error of v$.comparisonOperator.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-condition-rule-thresholdValue">{{
              t$('ocmmsApp.maintenanceConditionRule.thresholdValue')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="thresholdValue"
              id="maintenance-condition-rule-thresholdValue"
              data-cy="thresholdValue"
              :class="{ valid: !v$.thresholdValue.$invalid, invalid: v$.thresholdValue.$invalid }"
              v-model.number="v$.thresholdValue.$model"
              required
            />
            <div v-if="v$.thresholdValue.$anyDirty && v$.thresholdValue.$invalid">
              <small class="form-text text-danger" v-for="error of v$.thresholdValue.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-condition-rule-upperThresholdValue">{{
              t$('ocmmsApp.maintenanceConditionRule.upperThresholdValue')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="upperThresholdValue"
              id="maintenance-condition-rule-upperThresholdValue"
              data-cy="upperThresholdValue"
              :class="{ valid: !v$.upperThresholdValue.$invalid, invalid: v$.upperThresholdValue.$invalid }"
              v-model.number="v$.upperThresholdValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-condition-rule-persistenceMinutes">{{
              t$('ocmmsApp.maintenanceConditionRule.persistenceMinutes')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="persistenceMinutes"
              id="maintenance-condition-rule-persistenceMinutes"
              data-cy="persistenceMinutes"
              :class="{ valid: !v$.persistenceMinutes.$invalid, invalid: v$.persistenceMinutes.$invalid }"
              v-model.number="v$.persistenceMinutes.$model"
            />
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="enabled"
              id="maintenance-condition-rule-enabled"
              data-cy="enabled"
              :class="{ valid: !v$.enabled.$invalid, invalid: v$.enabled.$invalid }"
              v-model="v$.enabled.$model"
              required
            />
            <label class="form-check-label" for="maintenance-condition-rule-enabled">{{
              t$('ocmmsApp.maintenanceConditionRule.enabled')
            }}</label>
            <div v-if="v$.enabled.$anyDirty && v$.enabled.$invalid">
              <small class="form-text text-danger" v-for="error of v$.enabled.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-condition-rule-memo">{{
              t$('ocmmsApp.maintenanceConditionRule.memo')
            }}</label>
            <textarea
              class="form-control"
              name="memo"
              id="maintenance-condition-rule-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-condition-rule-createdBy">{{
              t$('ocmmsApp.maintenanceConditionRule.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="maintenance-condition-rule-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-condition-rule-createdDate">{{
              t$('ocmmsApp.maintenanceConditionRule.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="maintenance-condition-rule-createdDate"
                data-cy="createdDate"
                type="datetime-local"
                class="form-control"
                name="createdDate"
                :class="{ valid: !v$.createdDate.$invalid, invalid: v$.createdDate.$invalid }"
                :value="convertDateTimeFromServer(v$.createdDate.$model)"
                @change="updateInstantField('createdDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-condition-rule-lastModifiedBy">{{
              t$('ocmmsApp.maintenanceConditionRule.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="maintenance-condition-rule-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-condition-rule-lastModifiedDate">{{
              t$('ocmmsApp.maintenanceConditionRule.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="maintenance-condition-rule-lastModifiedDate"
                data-cy="lastModifiedDate"
                type="datetime-local"
                class="form-control"
                name="lastModifiedDate"
                :class="{ valid: !v$.lastModifiedDate.$invalid, invalid: v$.lastModifiedDate.$invalid }"
                :value="convertDateTimeFromServer(v$.lastModifiedDate.$model)"
                @change="updateInstantField('lastModifiedDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-condition-rule">{{
              t$('ocmmsApp.maintenanceConditionRule.standard')
            }}</label>
            <select
              class="form-select"
              id="maintenance-condition-rule-standard"
              data-cy="standard"
              name="standard"
              v-model="maintenanceConditionRule.standard"
              required
            >
              <option v-if="!maintenanceConditionRule.standard" :value="null" selected></option>
              <option
                :value="
                  maintenanceConditionRule.standard && maintenanceStandardOption.id === maintenanceConditionRule.standard.id
                    ? maintenanceConditionRule.standard
                    : maintenanceStandardOption
                "
                v-for="maintenanceStandardOption in maintenanceStandards"
                :key="maintenanceStandardOption.id"
              >
                {{ maintenanceStandardOption.standardCode }}
              </option>
            </select>
          </div>
          <div v-if="v$.standard.$anyDirty && v$.standard.$invalid">
            <small class="form-text text-danger" v-for="error of v$.standard.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-condition-rule">{{
              t$('ocmmsApp.maintenanceConditionRule.otTagConfiguration')
            }}</label>
            <select
              class="form-select"
              id="maintenance-condition-rule-otTagConfiguration"
              data-cy="otTagConfiguration"
              name="otTagConfiguration"
              v-model="maintenanceConditionRule.otTagConfiguration"
            >
              <option :value="null"></option>
              <option
                :value="
                  maintenanceConditionRule.otTagConfiguration &&
                  otTagConfigurationOption.id === maintenanceConditionRule.otTagConfiguration.id
                    ? maintenanceConditionRule.otTagConfiguration
                    : otTagConfigurationOption
                "
                v-for="otTagConfigurationOption in otTagConfigurations"
                :key="otTagConfigurationOption.id"
              >
                {{ otTagConfigurationOption.tagName }}
              </option>
            </select>
          </div>
        </div>
        <div>
          <button type="button" id="cancel-save" data-cy="entityCreateCancelButton" class="btn btn-secondary" @click="previousState()">
            <font-awesome-icon icon="ban"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.cancel') }}</span>
          </button>
          <button
            type="submit"
            id="save-entity"
            data-cy="entityCreateSaveButton"
            :disabled="v$.$invalid || isSaving"
            class="btn btn-primary"
          >
            <font-awesome-icon icon="save"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.save') }}</span>
          </button>
        </div>
      </form>
    </div>
  </div>
</template>
<script lang="ts" src="./maintenance-condition-rule-update.component.ts"></script>
