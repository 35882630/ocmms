<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="equipmentMaintenancePlan">
        <h2 class="jh-entity-heading" data-cy="equipmentMaintenancePlanDetailsHeading">
          <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.detail.title') }}</span> {{ equipmentMaintenancePlan.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.planCode') }}</span>
          </dt>
          <dd>
            <span>{{ equipmentMaintenancePlan.planCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.title') }}</span>
          </dt>
          <dd>
            <span>{{ equipmentMaintenancePlan.title }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.planType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.EquipmentMaintenanceType.' + equipmentMaintenancePlan.planType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.MaintenancePlanStatus.' + equipmentMaintenancePlan.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.triggerSource') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.MaintenanceTriggerSource.' + equipmentMaintenancePlan.triggerSource) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.priority') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.ProjectPriority.' + equipmentMaintenancePlan.priority) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.plannedStart') }}</span>
          </dt>
          <dd>
            <span v-if="equipmentMaintenancePlan.plannedStart">{{ formatDateLong(equipmentMaintenancePlan.plannedStart) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.plannedFinish') }}</span>
          </dt>
          <dd>
            <span v-if="equipmentMaintenancePlan.plannedFinish">{{ formatDateLong(equipmentMaintenancePlan.plannedFinish) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.triggeredAt') }}</span>
          </dt>
          <dd>
            <span v-if="equipmentMaintenancePlan.triggeredAt">{{ formatDateLong(equipmentMaintenancePlan.triggeredAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.triggerDescription') }}</span>
          </dt>
          <dd>
            <span>{{ equipmentMaintenancePlan.triggerDescription }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.triggerValue') }}</span>
          </dt>
          <dd>
            <span>{{ equipmentMaintenancePlan.triggerValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.estimatedDurationHours') }}</span>
          </dt>
          <dd>
            <span>{{ equipmentMaintenancePlan.estimatedDurationHours }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.recurrenceValue') }}</span>
          </dt>
          <dd>
            <span>{{ equipmentMaintenancePlan.recurrenceValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.recurrenceUnit') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.MaintenanceIntervalUnit.' + equipmentMaintenancePlan.recurrenceUnit) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.memo') }}</span>
          </dt>
          <dd>
            <span>{{ equipmentMaintenancePlan.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ equipmentMaintenancePlan.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="equipmentMaintenancePlan.createdDate">{{ formatDateLong(equipmentMaintenancePlan.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ equipmentMaintenancePlan.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="equipmentMaintenancePlan.lastModifiedDate">{{ formatDateLong(equipmentMaintenancePlan.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.equipment') }}</span>
          </dt>
          <dd>
            <div v-if="equipmentMaintenancePlan.equipment">
              <router-link :to="{ name: 'EquipmentView', params: { equipmentId: equipmentMaintenancePlan.equipment.id } }">{{
                equipmentMaintenancePlan.equipment.tag
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.inspectionStandard') }}</span>
          </dt>
          <dd>
            <div v-if="equipmentMaintenancePlan.inspectionStandard">
              <router-link
                :to="{ name: 'InspectionStandardView', params: { inspectionStandardId: equipmentMaintenancePlan.inspectionStandard.id } }"
                >{{ equipmentMaintenancePlan.inspectionStandard.standardCode }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.maintenanceStandard') }}</span>
          </dt>
          <dd>
            <div v-if="equipmentMaintenancePlan.maintenanceStandard">
              <router-link
                :to="{
                  name: 'MaintenanceStandardView',
                  params: { maintenanceStandardId: equipmentMaintenancePlan.maintenanceStandard.id },
                }"
                >{{ equipmentMaintenancePlan.maintenanceStandard.standardCode }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.conditionRule') }}</span>
          </dt>
          <dd>
            <div v-if="equipmentMaintenancePlan.conditionRule">
              <router-link
                :to="{
                  name: 'MaintenanceConditionRuleView',
                  params: { maintenanceConditionRuleId: equipmentMaintenancePlan.conditionRule.id },
                }"
                >{{ equipmentMaintenancePlan.conditionRule.ruleCode }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.overhaulStandard') }}</span>
          </dt>
          <dd>
            <div v-if="equipmentMaintenancePlan.overhaulStandard">
              <router-link
                :to="{ name: 'OverhaulStandardView', params: { overhaulStandardId: equipmentMaintenancePlan.overhaulStandard.id } }"
                >{{ equipmentMaintenancePlan.overhaulStandard.standardCode }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.assignedTo') }}</span>
          </dt>
          <dd>
            <div v-if="equipmentMaintenancePlan.assignedTo">
              <router-link
                :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: equipmentMaintenancePlan.assignedTo.id } }"
                >{{ equipmentMaintenancePlan.assignedTo.fullName }}</router-link
              >
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="equipmentMaintenancePlan.id"
          :to="{ name: 'EquipmentMaintenancePlanEdit', params: { equipmentMaintenancePlanId: equipmentMaintenancePlan.id } }"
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

<script lang="ts" src="./equipment-maintenance-plan-details.component.ts"></script>
