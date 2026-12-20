<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="maintenanceStandardItem">
        <h2 class="jh-entity-heading" data-cy="maintenanceStandardItemDetailsHeading">
          <span>{{ t$('ocmmsApp.maintenanceStandardItem.detail.title') }}</span> {{ maintenanceStandardItem.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandardItem.itemCode') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceStandardItem.itemCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandardItem.sequenceNumber') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceStandardItem.sequenceNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandardItem.action') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceStandardItem.action }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandardItem.acceptanceCriteria') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceStandardItem.acceptanceCriteria }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandardItem.mandatory') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceStandardItem.mandatory }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandardItem.estimatedDurationHours') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceStandardItem.estimatedDurationHours }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandardItem.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceStandardItem.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandardItem.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="maintenanceStandardItem.createdDate">{{ formatDateLong(maintenanceStandardItem.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandardItem.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ maintenanceStandardItem.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandardItem.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="maintenanceStandardItem.lastModifiedDate">{{ formatDateLong(maintenanceStandardItem.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.maintenanceStandardItem.standard') }}</span>
          </dt>
          <dd>
            <div v-if="maintenanceStandardItem.standard">
              <router-link
                :to="{ name: 'MaintenanceStandardView', params: { maintenanceStandardId: maintenanceStandardItem.standard.id } }"
                >{{ maintenanceStandardItem.standard.standardCode }}</router-link
              >
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="maintenanceStandardItem.id"
          :to="{ name: 'MaintenanceStandardItemEdit', params: { maintenanceStandardItemId: maintenanceStandardItem.id } }"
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

<script lang="ts" src="./maintenance-standard-item-details.component.ts"></script>
