<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="utilityCostRecord">
        <h2 class="jh-entity-heading" data-cy="utilityCostRecordDetailsHeading">
          <span>{{ t$('ocmmsApp.utilityCostRecord.detail.title') }}</span> {{ utilityCostRecord.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.utilityCostRecord.costRecordCode') }}</span>
          </dt>
          <dd>
            <span>{{ utilityCostRecord.costRecordCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityCostRecord.utilityType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.UtilityType.' + utilityCostRecord.utilityType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityCostRecord.costType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.UtilityCostType.' + utilityCostRecord.costType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityCostRecord.periodStart') }}</span>
          </dt>
          <dd>
            <span v-if="utilityCostRecord.periodStart">{{ formatDateLong(utilityCostRecord.periodStart) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityCostRecord.periodEnd') }}</span>
          </dt>
          <dd>
            <span v-if="utilityCostRecord.periodEnd">{{ formatDateLong(utilityCostRecord.periodEnd) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityCostRecord.usageQuantity') }}</span>
          </dt>
          <dd>
            <span>{{ utilityCostRecord.usageQuantity }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityCostRecord.unitPrice') }}</span>
          </dt>
          <dd>
            <span>{{ utilityCostRecord.unitPrice }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityCostRecord.fixedCharge') }}</span>
          </dt>
          <dd>
            <span>{{ utilityCostRecord.fixedCharge }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityCostRecord.taxAmount') }}</span>
          </dt>
          <dd>
            <span>{{ utilityCostRecord.taxAmount }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityCostRecord.totalAmount') }}</span>
          </dt>
          <dd>
            <span>{{ utilityCostRecord.totalAmount }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityCostRecord.invoiceNumber') }}</span>
          </dt>
          <dd>
            <span>{{ utilityCostRecord.invoiceNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityCostRecord.recordedAt') }}</span>
          </dt>
          <dd>
            <span v-if="utilityCostRecord.recordedAt">{{ formatDateLong(utilityCostRecord.recordedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityCostRecord.memo') }}</span>
          </dt>
          <dd>
            <span>{{ utilityCostRecord.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityCostRecord.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ utilityCostRecord.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityCostRecord.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="utilityCostRecord.createdDate">{{ formatDateLong(utilityCostRecord.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityCostRecord.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ utilityCostRecord.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityCostRecord.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="utilityCostRecord.lastModifiedDate">{{ formatDateLong(utilityCostRecord.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityCostRecord.meter') }}</span>
          </dt>
          <dd>
            <div v-if="utilityCostRecord.meter">
              <router-link :to="{ name: 'UtilityMeterView', params: { utilityMeterId: utilityCostRecord.meter.id } }">{{
                utilityCostRecord.meter.meterCode
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.utilityCostRecord.currency') }}</span>
          </dt>
          <dd>
            <div v-if="utilityCostRecord.currency">
              <router-link :to="{ name: 'CurrencyView', params: { currencyId: utilityCostRecord.currency.id } }">{{
                utilityCostRecord.currency.code
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="utilityCostRecord.id"
          :to="{ name: 'UtilityCostRecordEdit', params: { utilityCostRecordId: utilityCostRecord.id } }"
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

<script lang="ts" src="./utility-cost-record-details.component.ts"></script>
