<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="inspectionStandardItem">
        <h2 class="jh-entity-heading" data-cy="inspectionStandardItemDetailsHeading">
          <span>{{ t$('ocmmsApp.inspectionStandardItem.detail.title') }}</span> {{ inspectionStandardItem.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandardItem.itemCode') }}</span>
          </dt>
          <dd>
            <span>{{ inspectionStandardItem.itemCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandardItem.itemName') }}</span>
          </dt>
          <dd>
            <span>{{ inspectionStandardItem.itemName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandardItem.inspectionPoint') }}</span>
          </dt>
          <dd>
            <span>{{ inspectionStandardItem.inspectionPoint }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandardItem.inspectionMethod') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.InspectionMethod.' + inspectionStandardItem.inspectionMethod) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandardItem.acceptanceCriteria') }}</span>
          </dt>
          <dd>
            <span>{{ inspectionStandardItem.acceptanceCriteria }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandardItem.unit') }}</span>
          </dt>
          <dd>
            <span>{{ inspectionStandardItem.unit }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandardItem.lowerLimit') }}</span>
          </dt>
          <dd>
            <span>{{ inspectionStandardItem.lowerLimit }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandardItem.upperLimit') }}</span>
          </dt>
          <dd>
            <span>{{ inspectionStandardItem.upperLimit }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandardItem.sequenceNumber') }}</span>
          </dt>
          <dd>
            <span>{{ inspectionStandardItem.sequenceNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandardItem.mandatory') }}</span>
          </dt>
          <dd>
            <span>{{ inspectionStandardItem.mandatory }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandardItem.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ inspectionStandardItem.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandardItem.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="inspectionStandardItem.createdDate">{{ formatDateLong(inspectionStandardItem.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandardItem.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ inspectionStandardItem.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandardItem.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="inspectionStandardItem.lastModifiedDate">{{ formatDateLong(inspectionStandardItem.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.inspectionStandardItem.standard') }}</span>
          </dt>
          <dd>
            <div v-if="inspectionStandardItem.standard">
              <router-link :to="{ name: 'InspectionStandardView', params: { inspectionStandardId: inspectionStandardItem.standard.id } }">{{
                inspectionStandardItem.standard.standardCode
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="inspectionStandardItem.id"
          :to="{ name: 'InspectionStandardItemEdit', params: { inspectionStandardItemId: inspectionStandardItem.id } }"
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

<script lang="ts" src="./inspection-standard-item-details.component.ts"></script>
