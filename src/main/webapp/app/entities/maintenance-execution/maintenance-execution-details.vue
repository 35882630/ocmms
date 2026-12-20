<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="maintenanceExecution">
        <h2 class="jh-entity-heading" data-cy="maintenanceExecutionDetailsHeading">
          <span>{{ t$('ocmmsApp.maintenanceExecution.detail.title') }}</span> {{ maintenanceExecution.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecution.executionCode') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceExecution.executionCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecution.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.MaintenanceExecutionStatus.' + maintenanceExecution.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecution.result') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.MaintenanceResultStatus.' + maintenanceExecution.result) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecution.actualStart') }}</span>
          </dt>
          <dd>
            <span v-if="maintenanceExecution.actualStart">{{ formatDateLong(maintenanceExecution.actualStart) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecution.actualFinish') }}</span>
          </dt>
          <dd>
            <span v-if="maintenanceExecution.actualFinish">{{ formatDateLong(maintenanceExecution.actualFinish) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecution.findings') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceExecution.findings }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecution.workPerformed') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceExecution.workPerformed }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecution.downtimeMinutes') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceExecution.downtimeMinutes }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecution.laborHours') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceExecution.laborHours }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecution.totalCost') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceExecution.totalCost }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecution.followUpRequired') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceExecution.followUpRequired }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecution.followUpDescription') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceExecution.followUpDescription }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecution.signoffNotes') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceExecution.signoffNotes }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecution.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceExecution.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecution.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="maintenanceExecution.createdDate">{{ formatDateLong(maintenanceExecution.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecution.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceExecution.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecution.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="maintenanceExecution.lastModifiedDate">{{ formatDateLong(maintenanceExecution.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecution.plan') }}</span>
          </dt>
          <dd>
            <div v-if="maintenanceExecution.plan">
              <router-link
                :to="{ name: 'EquipmentMaintenancePlanView', params: { equipmentMaintenancePlanId: maintenanceExecution.plan.id } }"
                >{{ maintenanceExecution.plan.planCode }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecution.executedBy') }}</span>
          </dt>
          <dd>
            <div v-if="maintenanceExecution.executedBy">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: maintenanceExecution.executedBy.id } }">{{
                maintenanceExecution.executedBy.fullName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="maintenanceExecution.id"
          :to="{ name: 'MaintenanceExecutionEdit', params: { maintenanceExecutionId: maintenanceExecution.id } }"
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

<script lang="ts" src="./maintenance-execution-details.component.ts"></script>
