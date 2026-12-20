<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.equipmentMaintenancePlan.home.createOrEditLabel" data-cy="EquipmentMaintenancePlanCreateUpdateHeading">
          {{ t$('ocmmsApp.equipmentMaintenancePlan.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="equipmentMaintenancePlan.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="equipmentMaintenancePlan.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-maintenance-plan-planCode">{{
              t$('ocmmsApp.equipmentMaintenancePlan.planCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="planCode"
              id="equipment-maintenance-plan-planCode"
              data-cy="planCode"
              :class="{ valid: !v$.planCode.$invalid, invalid: v$.planCode.$invalid }"
              v-model="v$.planCode.$model"
              required
            />
            <div v-if="v$.planCode.$anyDirty && v$.planCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.planCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-maintenance-plan-title">{{
              t$('ocmmsApp.equipmentMaintenancePlan.title')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="title"
              id="equipment-maintenance-plan-title"
              data-cy="title"
              :class="{ valid: !v$.title.$invalid, invalid: v$.title.$invalid }"
              v-model="v$.title.$model"
              required
            />
            <div v-if="v$.title.$anyDirty && v$.title.$invalid">
              <small class="form-text text-danger" v-for="error of v$.title.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-maintenance-plan-planType">{{
              t$('ocmmsApp.equipmentMaintenancePlan.planType')
            }}</label>
            <select
              class="form-select"
              name="planType"
              :class="{ valid: !v$.planType.$invalid, invalid: v$.planType.$invalid }"
              v-model="v$.planType.$model"
              id="equipment-maintenance-plan-planType"
              data-cy="planType"
              required
            >
              <option
                v-for="equipmentMaintenanceType in equipmentMaintenanceTypeValues"
                :key="equipmentMaintenanceType"
                :value="equipmentMaintenanceType"
                :label="t$('ocmmsApp.EquipmentMaintenanceType.' + equipmentMaintenanceType)"
              >
                {{ equipmentMaintenanceType }}
              </option>
            </select>
            <div v-if="v$.planType.$anyDirty && v$.planType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.planType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-maintenance-plan-status">{{
              t$('ocmmsApp.equipmentMaintenancePlan.status')
            }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="equipment-maintenance-plan-status"
              data-cy="status"
              required
            >
              <option
                v-for="maintenancePlanStatus in maintenancePlanStatusValues"
                :key="maintenancePlanStatus"
                :value="maintenancePlanStatus"
                :label="t$('ocmmsApp.MaintenancePlanStatus.' + maintenancePlanStatus)"
              >
                {{ maintenancePlanStatus }}
              </option>
            </select>
            <div v-if="v$.status.$anyDirty && v$.status.$invalid">
              <small class="form-text text-danger" v-for="error of v$.status.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-maintenance-plan-triggerSource">{{
              t$('ocmmsApp.equipmentMaintenancePlan.triggerSource')
            }}</label>
            <select
              class="form-select"
              name="triggerSource"
              :class="{ valid: !v$.triggerSource.$invalid, invalid: v$.triggerSource.$invalid }"
              v-model="v$.triggerSource.$model"
              id="equipment-maintenance-plan-triggerSource"
              data-cy="triggerSource"
              required
            >
              <option
                v-for="maintenanceTriggerSource in maintenanceTriggerSourceValues"
                :key="maintenanceTriggerSource"
                :value="maintenanceTriggerSource"
                :label="t$('ocmmsApp.MaintenanceTriggerSource.' + maintenanceTriggerSource)"
              >
                {{ maintenanceTriggerSource }}
              </option>
            </select>
            <div v-if="v$.triggerSource.$anyDirty && v$.triggerSource.$invalid">
              <small class="form-text text-danger" v-for="error of v$.triggerSource.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-maintenance-plan-priority">{{
              t$('ocmmsApp.equipmentMaintenancePlan.priority')
            }}</label>
            <select
              class="form-select"
              name="priority"
              :class="{ valid: !v$.priority.$invalid, invalid: v$.priority.$invalid }"
              v-model="v$.priority.$model"
              id="equipment-maintenance-plan-priority"
              data-cy="priority"
              required
            >
              <option
                v-for="projectPriority in projectPriorityValues"
                :key="projectPriority"
                :value="projectPriority"
                :label="t$('ocmmsApp.ProjectPriority.' + projectPriority)"
              >
                {{ projectPriority }}
              </option>
            </select>
            <div v-if="v$.priority.$anyDirty && v$.priority.$invalid">
              <small class="form-text text-danger" v-for="error of v$.priority.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-maintenance-plan-plannedStart">{{
              t$('ocmmsApp.equipmentMaintenancePlan.plannedStart')
            }}</label>
            <div class="d-flex">
              <input
                id="equipment-maintenance-plan-plannedStart"
                data-cy="plannedStart"
                type="datetime-local"
                class="form-control"
                name="plannedStart"
                :class="{ valid: !v$.plannedStart.$invalid, invalid: v$.plannedStart.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.plannedStart.$model)"
                @change="updateZonedDateTimeField('plannedStart', $event)"
              />
            </div>
            <div v-if="v$.plannedStart.$anyDirty && v$.plannedStart.$invalid">
              <small class="form-text text-danger" v-for="error of v$.plannedStart.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-maintenance-plan-plannedFinish">{{
              t$('ocmmsApp.equipmentMaintenancePlan.plannedFinish')
            }}</label>
            <div class="d-flex">
              <input
                id="equipment-maintenance-plan-plannedFinish"
                data-cy="plannedFinish"
                type="datetime-local"
                class="form-control"
                name="plannedFinish"
                :class="{ valid: !v$.plannedFinish.$invalid, invalid: v$.plannedFinish.$invalid }"
                :value="convertDateTimeFromServer(v$.plannedFinish.$model)"
                @change="updateZonedDateTimeField('plannedFinish', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-maintenance-plan-triggeredAt">{{
              t$('ocmmsApp.equipmentMaintenancePlan.triggeredAt')
            }}</label>
            <div class="d-flex">
              <input
                id="equipment-maintenance-plan-triggeredAt"
                data-cy="triggeredAt"
                type="datetime-local"
                class="form-control"
                name="triggeredAt"
                :class="{ valid: !v$.triggeredAt.$invalid, invalid: v$.triggeredAt.$invalid }"
                :value="convertDateTimeFromServer(v$.triggeredAt.$model)"
                @change="updateZonedDateTimeField('triggeredAt', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-maintenance-plan-triggerDescription">{{
              t$('ocmmsApp.equipmentMaintenancePlan.triggerDescription')
            }}</label>
            <textarea
              class="form-control"
              name="triggerDescription"
              id="equipment-maintenance-plan-triggerDescription"
              data-cy="triggerDescription"
              :class="{ valid: !v$.triggerDescription.$invalid, invalid: v$.triggerDescription.$invalid }"
              v-model="v$.triggerDescription.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-maintenance-plan-triggerValue">{{
              t$('ocmmsApp.equipmentMaintenancePlan.triggerValue')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="triggerValue"
              id="equipment-maintenance-plan-triggerValue"
              data-cy="triggerValue"
              :class="{ valid: !v$.triggerValue.$invalid, invalid: v$.triggerValue.$invalid }"
              v-model.number="v$.triggerValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-maintenance-plan-estimatedDurationHours">{{
              t$('ocmmsApp.equipmentMaintenancePlan.estimatedDurationHours')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="estimatedDurationHours"
              id="equipment-maintenance-plan-estimatedDurationHours"
              data-cy="estimatedDurationHours"
              :class="{ valid: !v$.estimatedDurationHours.$invalid, invalid: v$.estimatedDurationHours.$invalid }"
              v-model.number="v$.estimatedDurationHours.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-maintenance-plan-recurrenceValue">{{
              t$('ocmmsApp.equipmentMaintenancePlan.recurrenceValue')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="recurrenceValue"
              id="equipment-maintenance-plan-recurrenceValue"
              data-cy="recurrenceValue"
              :class="{ valid: !v$.recurrenceValue.$invalid, invalid: v$.recurrenceValue.$invalid }"
              v-model.number="v$.recurrenceValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-maintenance-plan-recurrenceUnit">{{
              t$('ocmmsApp.equipmentMaintenancePlan.recurrenceUnit')
            }}</label>
            <select
              class="form-select"
              name="recurrenceUnit"
              :class="{ valid: !v$.recurrenceUnit.$invalid, invalid: v$.recurrenceUnit.$invalid }"
              v-model="v$.recurrenceUnit.$model"
              id="equipment-maintenance-plan-recurrenceUnit"
              data-cy="recurrenceUnit"
            >
              <option
                v-for="maintenanceIntervalUnit in maintenanceIntervalUnitValues"
                :key="maintenanceIntervalUnit"
                :value="maintenanceIntervalUnit"
                :label="t$('ocmmsApp.MaintenanceIntervalUnit.' + maintenanceIntervalUnit)"
              >
                {{ maintenanceIntervalUnit }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-maintenance-plan-memo">{{
              t$('ocmmsApp.equipmentMaintenancePlan.memo')
            }}</label>
            <textarea
              class="form-control"
              name="memo"
              id="equipment-maintenance-plan-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-maintenance-plan-createdBy">{{
              t$('ocmmsApp.equipmentMaintenancePlan.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="equipment-maintenance-plan-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-maintenance-plan-createdDate">{{
              t$('ocmmsApp.equipmentMaintenancePlan.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="equipment-maintenance-plan-createdDate"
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
            <label class="form-control-label" for="equipment-maintenance-plan-lastModifiedBy">{{
              t$('ocmmsApp.equipmentMaintenancePlan.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="equipment-maintenance-plan-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-maintenance-plan-lastModifiedDate">{{
              t$('ocmmsApp.equipmentMaintenancePlan.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="equipment-maintenance-plan-lastModifiedDate"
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
            <label class="form-control-label" for="equipment-maintenance-plan">{{
              t$('ocmmsApp.equipmentMaintenancePlan.equipment')
            }}</label>
            <select
              class="form-select"
              id="equipment-maintenance-plan-equipment"
              data-cy="equipment"
              name="equipment"
              v-model="equipmentMaintenancePlan.equipment"
              required
            >
              <option v-if="!equipmentMaintenancePlan.equipment" :value="null" selected></option>
              <option
                :value="
                  equipmentMaintenancePlan.equipment && equipmentOption.id === equipmentMaintenancePlan.equipment.id
                    ? equipmentMaintenancePlan.equipment
                    : equipmentOption
                "
                v-for="equipmentOption in equipments"
                :key="equipmentOption.id"
              >
                {{ equipmentOption.tag }}
              </option>
            </select>
          </div>
          <div v-if="v$.equipment.$anyDirty && v$.equipment.$invalid">
            <small class="form-text text-danger" v-for="error of v$.equipment.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-maintenance-plan">{{
              t$('ocmmsApp.equipmentMaintenancePlan.inspectionStandard')
            }}</label>
            <select
              class="form-select"
              id="equipment-maintenance-plan-inspectionStandard"
              data-cy="inspectionStandard"
              name="inspectionStandard"
              v-model="equipmentMaintenancePlan.inspectionStandard"
            >
              <option :value="null"></option>
              <option
                :value="
                  equipmentMaintenancePlan.inspectionStandard &&
                  inspectionStandardOption.id === equipmentMaintenancePlan.inspectionStandard.id
                    ? equipmentMaintenancePlan.inspectionStandard
                    : inspectionStandardOption
                "
                v-for="inspectionStandardOption in inspectionStandards"
                :key="inspectionStandardOption.id"
              >
                {{ inspectionStandardOption.standardCode }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-maintenance-plan">{{
              t$('ocmmsApp.equipmentMaintenancePlan.maintenanceStandard')
            }}</label>
            <select
              class="form-select"
              id="equipment-maintenance-plan-maintenanceStandard"
              data-cy="maintenanceStandard"
              name="maintenanceStandard"
              v-model="equipmentMaintenancePlan.maintenanceStandard"
            >
              <option :value="null"></option>
              <option
                :value="
                  equipmentMaintenancePlan.maintenanceStandard &&
                  maintenanceStandardOption.id === equipmentMaintenancePlan.maintenanceStandard.id
                    ? equipmentMaintenancePlan.maintenanceStandard
                    : maintenanceStandardOption
                "
                v-for="maintenanceStandardOption in maintenanceStandards"
                :key="maintenanceStandardOption.id"
              >
                {{ maintenanceStandardOption.standardCode }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-maintenance-plan">{{
              t$('ocmmsApp.equipmentMaintenancePlan.conditionRule')
            }}</label>
            <select
              class="form-select"
              id="equipment-maintenance-plan-conditionRule"
              data-cy="conditionRule"
              name="conditionRule"
              v-model="equipmentMaintenancePlan.conditionRule"
            >
              <option :value="null"></option>
              <option
                :value="
                  equipmentMaintenancePlan.conditionRule && maintenanceConditionRuleOption.id === equipmentMaintenancePlan.conditionRule.id
                    ? equipmentMaintenancePlan.conditionRule
                    : maintenanceConditionRuleOption
                "
                v-for="maintenanceConditionRuleOption in maintenanceConditionRules"
                :key="maintenanceConditionRuleOption.id"
              >
                {{ maintenanceConditionRuleOption.ruleCode }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-maintenance-plan">{{
              t$('ocmmsApp.equipmentMaintenancePlan.overhaulStandard')
            }}</label>
            <select
              class="form-select"
              id="equipment-maintenance-plan-overhaulStandard"
              data-cy="overhaulStandard"
              name="overhaulStandard"
              v-model="equipmentMaintenancePlan.overhaulStandard"
            >
              <option :value="null"></option>
              <option
                :value="
                  equipmentMaintenancePlan.overhaulStandard && overhaulStandardOption.id === equipmentMaintenancePlan.overhaulStandard.id
                    ? equipmentMaintenancePlan.overhaulStandard
                    : overhaulStandardOption
                "
                v-for="overhaulStandardOption in overhaulStandards"
                :key="overhaulStandardOption.id"
              >
                {{ overhaulStandardOption.standardCode }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment-maintenance-plan">{{
              t$('ocmmsApp.equipmentMaintenancePlan.assignedTo')
            }}</label>
            <select
              class="form-select"
              id="equipment-maintenance-plan-assignedTo"
              data-cy="assignedTo"
              name="assignedTo"
              v-model="equipmentMaintenancePlan.assignedTo"
            >
              <option :value="null"></option>
              <option
                :value="
                  equipmentMaintenancePlan.assignedTo && organizationMemberOption.id === equipmentMaintenancePlan.assignedTo.id
                    ? equipmentMaintenancePlan.assignedTo
                    : organizationMemberOption
                "
                v-for="organizationMemberOption in organizationMembers"
                :key="organizationMemberOption.id"
              >
                {{ organizationMemberOption.fullName }}
              </option>
            </select>
          </div>
        </div>
        <div>
          <button type="button" id="cancel-save" data-cy="entityCreateCancelButton" class="btn btn-info" @click="previousState()">
            <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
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
<script lang="ts" src="./equipment-maintenance-plan-update.component.ts"></script>
