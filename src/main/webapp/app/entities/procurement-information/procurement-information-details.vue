<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="procurementInformation">
        <h2 class="jh-entity-heading" data-cy="procurementInformationDetailsHeading">
          <span>{{ t$('ocmmsApp.procurementInformation.detail.title') }}</span> {{ procurementInformation.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.procurementInformation.requisitionDate') }}</span>
          </dt>
          <dd>
            <span>{{ procurementInformation.requisitionDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.procurementInformation.requisition') }}</span>
          </dt>
          <dd>
            <span>{{ procurementInformation.requisition }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.procurementInformation.purchaseOrderDate') }}</span>
          </dt>
          <dd>
            <span>{{ procurementInformation.purchaseOrderDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.procurementInformation.purchaseOrder') }}</span>
          </dt>
          <dd>
            <span>{{ procurementInformation.purchaseOrder }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.procurementInformation.quantity') }}</span>
          </dt>
          <dd>
            <span>{{ procurementInformation.quantity }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.procurementInformation.instocked') }}</span>
          </dt>
          <dd>
            <span>{{ procurementInformation.instocked }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.procurementInformation.unitPrice') }}</span>
          </dt>
          <dd>
            <span>{{ procurementInformation.unitPrice }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.procurementInformation.memo') }}</span>
          </dt>
          <dd>
            <span>{{ procurementInformation.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.procurementInformation.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ procurementInformation.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.procurementInformation.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="procurementInformation.createdDate">{{ formatDateLong(procurementInformation.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.procurementInformation.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ procurementInformation.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.procurementInformation.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="procurementInformation.lastModifiedDate">{{ formatDateLong(procurementInformation.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.procurementInformation.requester') }}</span>
          </dt>
          <dd>
            <div v-if="procurementInformation.requester">
              <router-link
                :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: procurementInformation.requester.id } }"
                >{{ procurementInformation.requester.fullName }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.procurementInformation.materialInventory') }}</span>
          </dt>
          <dd>
            <div v-if="procurementInformation.materialInventory">
              <router-link
                :to="{ name: 'MaterialInventoryView', params: { materialInventoryId: procurementInformation.materialInventory.id } }"
                >{{ procurementInformation.materialInventory.code }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.procurementInformation.currency') }}</span>
          </dt>
          <dd>
            <div v-if="procurementInformation.currency">
              <router-link :to="{ name: 'CurrencyView', params: { currencyId: procurementInformation.currency.id } }">{{
                procurementInformation.currency.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.procurementInformation.purchaseRequestPriority') }}</span>
          </dt>
          <dd>
            <div v-if="procurementInformation.purchaseRequestPriority">
              <router-link
                :to="{
                  name: 'PurchaseRequestPriorityView',
                  params: { purchaseRequestPriorityId: procurementInformation.purchaseRequestPriority.id },
                }"
                >{{ procurementInformation.purchaseRequestPriority.code }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.procurementInformation.purchaseRequestCategory') }}</span>
          </dt>
          <dd>
            <div v-if="procurementInformation.purchaseRequestCategory">
              <router-link
                :to="{
                  name: 'PurchaseRequestCategoryView',
                  params: { purchaseRequestCategoryId: procurementInformation.purchaseRequestCategory.id },
                }"
                >{{ procurementInformation.purchaseRequestCategory.code }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.procurementInformation.supplier') }}</span>
          </dt>
          <dd>
            <div v-if="procurementInformation.supplier">
              <router-link :to="{ name: 'OrganizationView', params: { organizationId: procurementInformation.supplier.id } }">{{
                procurementInformation.supplier.orgName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="procurementInformation.id"
          :to="{ name: 'ProcurementInformationEdit', params: { procurementInformationId: procurementInformation.id } }"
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

<script lang="ts" src="./procurement-information-details.component.ts"></script>
