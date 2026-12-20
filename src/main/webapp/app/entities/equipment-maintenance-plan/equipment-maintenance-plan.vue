<template>
  <div>
    <h2 id="page-heading" data-cy="EquipmentMaintenancePlanHeading">
      <span id="equipment-maintenance-plan">{{ t$('ocmmsApp.equipmentMaintenancePlan.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'EquipmentMaintenancePlanCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-equipment-maintenance-plan"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && equipmentMaintenancePlans?.length === 0">
      <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="equipmentMaintenancePlans?.length > 0">
      <table class="table table-striped" aria-describedby="equipmentMaintenancePlans">
        <thead>
          <tr>
            <th scope="col">
              <span>{{ t$('global.field.id') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.planCode') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.title') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.planType') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.status') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.triggerSource') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.priority') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.plannedStart') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.plannedFinish') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.triggeredAt') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.triggerDescription') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.triggerValue') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.estimatedDurationHours') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.recurrenceValue') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.recurrenceUnit') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.memo') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.createdBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.createdDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.lastModifiedBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.lastModifiedDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.equipment') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.inspectionStandard') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.maintenanceStandard') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.conditionRule') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.overhaulStandard') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.equipmentMaintenancePlan.assignedTo') }}</span>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="equipmentMaintenancePlan in equipmentMaintenancePlans" :key="equipmentMaintenancePlan.id" data-cy="entityTable">
            <td>
              <router-link
                :to="{ name: 'EquipmentMaintenancePlanView', params: { equipmentMaintenancePlanId: equipmentMaintenancePlan.id } }"
                >{{ equipmentMaintenancePlan.id }}</router-link
              >
            </td>
            <td>{{ equipmentMaintenancePlan.planCode }}</td>
            <td>{{ equipmentMaintenancePlan.title }}</td>
            <td>{{ t$('ocmmsApp.EquipmentMaintenanceType.' + equipmentMaintenancePlan.planType) }}</td>
            <td>{{ t$('ocmmsApp.MaintenancePlanStatus.' + equipmentMaintenancePlan.status) }}</td>
            <td>{{ t$('ocmmsApp.MaintenanceTriggerSource.' + equipmentMaintenancePlan.triggerSource) }}</td>
            <td>{{ t$('ocmmsApp.ProjectPriority.' + equipmentMaintenancePlan.priority) }}</td>
            <td>{{ formatDateShort(equipmentMaintenancePlan.plannedStart) || '' }}</td>
            <td>{{ formatDateShort(equipmentMaintenancePlan.plannedFinish) || '' }}</td>
            <td>{{ formatDateShort(equipmentMaintenancePlan.triggeredAt) || '' }}</td>
            <td>{{ equipmentMaintenancePlan.triggerDescription }}</td>
            <td>{{ equipmentMaintenancePlan.triggerValue }}</td>
            <td>{{ equipmentMaintenancePlan.estimatedDurationHours }}</td>
            <td>{{ equipmentMaintenancePlan.recurrenceValue }}</td>
            <td>{{ t$('ocmmsApp.MaintenanceIntervalUnit.' + equipmentMaintenancePlan.recurrenceUnit) }}</td>
            <td>{{ equipmentMaintenancePlan.memo }}</td>
            <td>{{ equipmentMaintenancePlan.createdBy }}</td>
            <td>{{ formatDateShort(equipmentMaintenancePlan.createdDate) || '' }}</td>
            <td>{{ equipmentMaintenancePlan.lastModifiedBy }}</td>
            <td>{{ formatDateShort(equipmentMaintenancePlan.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="equipmentMaintenancePlan.equipment">
                <router-link :to="{ name: 'EquipmentView', params: { equipmentId: equipmentMaintenancePlan.equipment.id } }">{{
                  equipmentMaintenancePlan.equipment.tag
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="equipmentMaintenancePlan.inspectionStandard">
                <router-link
                  :to="{ name: 'InspectionStandardView', params: { inspectionStandardId: equipmentMaintenancePlan.inspectionStandard.id } }"
                  >{{ equipmentMaintenancePlan.inspectionStandard.standardCode }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="equipmentMaintenancePlan.maintenanceStandard">
                <router-link
                  :to="{
                    name: 'MaintenanceStandardView',
                    params: { maintenanceStandardId: equipmentMaintenancePlan.maintenanceStandard.id },
                  }"
                  >{{ equipmentMaintenancePlan.maintenanceStandard.standardCode }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="equipmentMaintenancePlan.conditionRule">
                <router-link
                  :to="{
                    name: 'MaintenanceConditionRuleView',
                    params: { maintenanceConditionRuleId: equipmentMaintenancePlan.conditionRule.id },
                  }"
                  >{{ equipmentMaintenancePlan.conditionRule.ruleCode }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="equipmentMaintenancePlan.overhaulStandard">
                <router-link
                  :to="{ name: 'OverhaulStandardView', params: { overhaulStandardId: equipmentMaintenancePlan.overhaulStandard.id } }"
                  >{{ equipmentMaintenancePlan.overhaulStandard.standardCode }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="equipmentMaintenancePlan.assignedTo">
                <router-link
                  :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: equipmentMaintenancePlan.assignedTo.id } }"
                  >{{ equipmentMaintenancePlan.assignedTo.fullName }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'EquipmentMaintenancePlanView', params: { equipmentMaintenancePlanId: equipmentMaintenancePlan.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'EquipmentMaintenancePlanEdit', params: { equipmentMaintenancePlanId: equipmentMaintenancePlan.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(equipmentMaintenancePlan)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
                  <font-awesome-icon icon="trash"></font-awesome-icon>
                  <span class="d-none d-md-inline">{{ t$('entity.action.delete') }}</span>
                </b-button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
    <b-modal ref="removeEntity" id="removeEntity">
      <template #title>
        <span id="ocmmsApp.equipmentMaintenancePlan.delete.question" data-cy="equipmentMaintenancePlanDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-equipmentMaintenancePlan-heading">
          {{ t$('ocmmsApp.equipmentMaintenancePlan.delete.question', { id: removeId }) }}
        </p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-equipmentMaintenancePlan"
            data-cy="entityConfirmDeleteButton"
            @click="removeEquipmentMaintenancePlan"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
  </div>
</template>

<script lang="ts" src="./equipment-maintenance-plan.component.ts"></script>
