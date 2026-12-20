<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="productionRecord">
        <h2 class="jh-entity-heading" data-cy="productionRecordDetailsHeading">
          <span>{{ t$('ocmmsApp.productionRecord.detail.title') }}</span> {{ productionRecord.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.productionRecord.recordCode') }}</span>
          </dt>
          <dd>
            <span>{{ productionRecord.recordCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionRecord.periodStart') }}</span>
          </dt>
          <dd>
            <span v-if="productionRecord.periodStart">{{ formatDateLong(productionRecord.periodStart) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionRecord.periodEnd') }}</span>
          </dt>
          <dd>
            <span v-if="productionRecord.periodEnd">{{ formatDateLong(productionRecord.periodEnd) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionRecord.productionType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.ProductionRecordType.' + productionRecord.productionType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionRecord.productCode') }}</span>
          </dt>
          <dd>
            <span>{{ productionRecord.productCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionRecord.productName') }}</span>
          </dt>
          <dd>
            <span>{{ productionRecord.productName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionRecord.producedQuantity') }}</span>
          </dt>
          <dd>
            <span>{{ productionRecord.producedQuantity }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionRecord.goodQuantity') }}</span>
          </dt>
          <dd>
            <span>{{ productionRecord.goodQuantity }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionRecord.scrapQuantity') }}</span>
          </dt>
          <dd>
            <span>{{ productionRecord.scrapQuantity }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionRecord.recordedAt') }}</span>
          </dt>
          <dd>
            <span v-if="productionRecord.recordedAt">{{ formatDateLong(productionRecord.recordedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionRecord.memo') }}</span>
          </dt>
          <dd>
            <span>{{ productionRecord.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionRecord.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ productionRecord.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionRecord.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="productionRecord.createdDate">{{ formatDateLong(productionRecord.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionRecord.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ productionRecord.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionRecord.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="productionRecord.lastModifiedDate">{{ formatDateLong(productionRecord.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionRecord.productionShiftSchedule') }}</span>
          </dt>
          <dd>
            <div v-if="productionRecord.productionShiftSchedule">
              <router-link
                :to="{
                  name: 'ProductionShiftScheduleView',
                  params: { productionShiftScheduleId: productionRecord.productionShiftSchedule.id },
                }"
                >{{ productionRecord.productionShiftSchedule.scheduleCode }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionRecord.plantSection') }}</span>
          </dt>
          <dd>
            <div v-if="productionRecord.plantSection">
              <router-link :to="{ name: 'PlantSectionView', params: { plantSectionId: productionRecord.plantSection.id } }">{{
                productionRecord.plantSection.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionRecord.unit') }}</span>
          </dt>
          <dd>
            <div v-if="productionRecord.unit">
              <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: productionRecord.unit.id } }">{{
                productionRecord.unit.measurement
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productionRecord.processOrder') }}</span>
          </dt>
          <dd>
            <div v-if="productionRecord.processOrder">
              <router-link :to="{ name: 'ProcessOrderView', params: { processOrderId: productionRecord.processOrder.id } }">{{
                productionRecord.processOrder.processOrder
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="productionRecord.id"
          :to="{ name: 'ProductionRecordEdit', params: { productionRecordId: productionRecord.id } }"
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

<script lang="ts" src="./production-record-details.component.ts"></script>
