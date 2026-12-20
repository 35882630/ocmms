<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="workTask">
        <h2 class="jh-entity-heading" data-cy="workTaskDetailsHeading">
          <span>{{ t$('ocmmsApp.workTask.detail.title') }}</span> {{ workTask.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.workTask.taskNumber') }}</span>
          </dt>
          <dd>
            <span>{{ workTask.taskNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTask.description') }}</span>
          </dt>
          <dd>
            <span>{{ workTask.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTask.memo') }}</span>
          </dt>
          <dd>
            <span>{{ workTask.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTask.plannedCompletionDate') }}</span>
          </dt>
          <dd>
            <span v-if="workTask.plannedCompletionDate">{{ formatDateLong(workTask.plannedCompletionDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTask.actualCompletionDate') }}</span>
          </dt>
          <dd>
            <span v-if="workTask.actualCompletionDate">{{ formatDateLong(workTask.actualCompletionDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTask.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ workTask.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTask.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="workTask.createdDate">{{ formatDateLong(workTask.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTask.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ workTask.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTask.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="workTask.lastModifiedDate">{{ formatDateLong(workTask.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTask.observationHazardous') }}</span>
          </dt>
          <dd>
            <div v-if="workTask.observationHazardous">
              <router-link
                :to="{ name: 'ObservationHazardousView', params: { observationHazardousId: workTask.observationHazardous.id } }"
                >{{ workTask.observationHazardous.description }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTask.workTaskPriority') }}</span>
          </dt>
          <dd>
            <div v-if="workTask.workTaskPriority">
              <router-link :to="{ name: 'WorkTaskPriorityView', params: { workTaskPriorityId: workTask.workTaskPriority.id } }">{{
                workTask.workTaskPriority.priority
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTask.owner') }}</span>
          </dt>
          <dd>
            <div v-if="workTask.owner">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: workTask.owner.id } }">{{
                workTask.owner.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTask.observationStatus') }}</span>
          </dt>
          <dd>
            <div v-if="workTask.observationStatus">
              <router-link :to="{ name: 'ObservationStatusView', params: { observationStatusId: workTask.observationStatus.id } }">{{
                workTask.observationStatus.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTask.approver') }}</span>
          </dt>
          <dd>
            <div v-if="workTask.approver">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: workTask.approver.id } }">{{
                workTask.approver.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTask.functionalLocation') }}</span>
          </dt>
          <dd>
            <span v-for="(functionalLocation, i) in workTask.functionalLocations" :key="functionalLocation.id"
              >{{ i > 0 ? ', ' : '' }}
              <router-link :to="{ name: 'FunctionalLocationView', params: { functionalLocationId: functionalLocation.id } }">{{
                functionalLocation.tag
              }}</router-link>
            </span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTask.equipment') }}</span>
          </dt>
          <dd>
            <span v-for="(equipment, i) in workTask.equipments" :key="equipment.id"
              >{{ i > 0 ? ', ' : '' }}
              <router-link :to="{ name: 'EquipmentView', params: { equipmentId: equipment.id } }">{{ equipment.tag }}</router-link>
            </span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workTask.workTaskCategories') }}</span>
          </dt>
          <dd>
            <span v-for="(workTaskCategories, i) in workTask.workTaskCategorieses" :key="workTaskCategories.id"
              >{{ i > 0 ? ', ' : '' }}
              <router-link :to="{ name: 'WorkTaskCategoryView', params: { workTaskCategoryId: workTaskCategories.id } }">{{
                workTaskCategories.description
              }}</router-link>
            </span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link v-if="workTask.id" :to="{ name: 'WorkTaskEdit', params: { workTaskId: workTask.id } }" custom v-slot="{ navigate }">
          <button @click="navigate" class="btn btn-primary">
            <font-awesome-icon icon="pencil-alt"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.edit') }}</span>
          </button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./work-task-details.component.ts"></script>
