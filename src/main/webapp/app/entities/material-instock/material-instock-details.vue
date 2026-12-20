<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="materialInstock">
        <h2 class="jh-entity-heading" data-cy="materialInstockDetailsHeading">
          <span>{{ t$('ocmmsApp.materialInstock.detail.title') }}</span> {{ materialInstock.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.materialInstock.expirationDate') }}</span>
          </dt>
          <dd>
            <span>{{ materialInstock.expirationDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInstock.instockDate') }}</span>
          </dt>
          <dd>
            <span>{{ materialInstock.instockDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInstock.quantity') }}</span>
          </dt>
          <dd>
            <span>{{ materialInstock.quantity }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInstock.unitPrice') }}</span>
          </dt>
          <dd>
            <span>{{ materialInstock.unitPrice }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInstock.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ materialInstock.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInstock.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="materialInstock.createdDate">{{ formatDateLong(materialInstock.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInstock.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ materialInstock.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInstock.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="materialInstock.lastModifiedDate">{{ formatDateLong(materialInstock.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInstock.receiver') }}</span>
          </dt>
          <dd>
            <div v-if="materialInstock.receiver">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: materialInstock.receiver.id } }">{{
                materialInstock.receiver.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInstock.procurementInformation') }}</span>
          </dt>
          <dd>
            <div v-if="materialInstock.procurementInformation">
              <router-link
                :to="{
                  name: 'ProcurementInformationView',
                  params: { procurementInformationId: materialInstock.procurementInformation.id },
                }"
                >{{ materialInstock.procurementInformation.id }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInstock.materialInventory') }}</span>
          </dt>
          <dd>
            <div v-if="materialInstock.materialInventory">
              <router-link :to="{ name: 'MaterialInventoryView', params: { materialInventoryId: materialInstock.materialInventory.id } }">{{
                materialInstock.materialInventory.id
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialInstock.stockLocation') }}</span>
          </dt>
          <dd>
            <div v-if="materialInstock.stockLocation">
              <router-link :to="{ name: 'StockLocationView', params: { stockLocationId: materialInstock.stockLocation.id } }">{{
                materialInstock.stockLocation.code
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="materialInstock.id"
          :to="{ name: 'MaterialInstockEdit', params: { materialInstockId: materialInstock.id } }"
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

<script lang="ts" src="./material-instock-details.component.ts"></script>
