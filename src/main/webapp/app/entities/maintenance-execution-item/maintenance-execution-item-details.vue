<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="maintenanceExecutionItem">
        <h2 class="jh-entity-heading" data-cy="maintenanceExecutionItemDetailsHeading">
          <span>{{ t$('ocmmsApp.maintenanceExecutionItem.detail.title') }}</span> {{ maintenanceExecutionItem.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecutionItem.sequenceNumber') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceExecutionItem.sequenceNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecutionItem.itemName') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceExecutionItem.itemName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecutionItem.expectedCriteria') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceExecutionItem.expectedCriteria }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecutionItem.measuredValue') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceExecutionItem.measuredValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecutionItem.measuredText') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceExecutionItem.measuredText }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecutionItem.actualResult') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceExecutionItem.actualResult }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecutionItem.resultStatus') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.MaintenanceResultStatus.' + maintenanceExecutionItem.resultStatus) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecutionItem.notes') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceExecutionItem.notes }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecutionItem.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceExecutionItem.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecutionItem.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="maintenanceExecutionItem.createdDate">{{ formatDateLong(maintenanceExecutionItem.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecutionItem.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceExecutionItem.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecutionItem.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="maintenanceExecutionItem.lastModifiedDate">{{ formatDateLong(maintenanceExecutionItem.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecutionItem.execution') }}</span>
          </dt>
          <dd>
            <div v-if="maintenanceExecutionItem.execution">
              <router-link
                :to="{ name: 'MaintenanceExecutionView', params: { maintenanceExecutionId: maintenanceExecutionItem.execution.id } }"
                >{{ maintenanceExecutionItem.execution.executionCode }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecutionItem.inspectionStandardItem') }}</span>
          </dt>
          <dd>
            <div v-if="maintenanceExecutionItem.inspectionStandardItem">
              <router-link
                :to="{
                  name: 'InspectionStandardItemView',
                  params: { inspectionStandardItemId: maintenanceExecutionItem.inspectionStandardItem.id },
                }"
                >{{ maintenanceExecutionItem.inspectionStandardItem.itemCode }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecutionItem.maintenanceStandardItem') }}</span>
          </dt>
          <dd>
            <div v-if="maintenanceExecutionItem.maintenanceStandardItem">
              <router-link
                :to="{
                  name: 'MaintenanceStandardItemView',
                  params: { maintenanceStandardItemId: maintenanceExecutionItem.maintenanceStandardItem.id },
                }"
                >{{ maintenanceExecutionItem.maintenanceStandardItem.itemCode }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceExecutionItem.overhaulStandardStep') }}</span>
          </dt>
          <dd>
            <div v-if="maintenanceExecutionItem.overhaulStandardStep">
              <router-link
                :to="{
                  name: 'OverhaulStandardStepView',
                  params: { overhaulStandardStepId: maintenanceExecutionItem.overhaulStandardStep.id },
                }"
                >{{ maintenanceExecutionItem.overhaulStandardStep.stepCode }}</router-link
              >
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="maintenanceExecutionItem.id"
          :to="{ name: 'MaintenanceExecutionItemEdit', params: { maintenanceExecutionItemId: maintenanceExecutionItem.id } }"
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

<script lang="ts" src="./maintenance-execution-item-details.component.ts"></script>
