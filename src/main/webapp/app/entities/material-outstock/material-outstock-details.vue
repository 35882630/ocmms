<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="materialOutstock">
        <h2 class="jh-entity-heading" data-cy="materialOutstockDetailsHeading">
          <span>{{ t$('ocmmsApp.materialOutstock.detail.title') }}</span> {{ materialOutstock.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.materialOutstock.outstockDate') }}</span>
          </dt>
          <dd>
            <span>{{ materialOutstock.outstockDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialOutstock.quantity') }}</span>
          </dt>
          <dd>
            <span>{{ materialOutstock.quantity }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialOutstock.memo') }}</span>
          </dt>
          <dd>
            <span>{{ materialOutstock.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialOutstock.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ materialOutstock.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialOutstock.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="materialOutstock.createdDate">{{ formatDateLong(materialOutstock.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialOutstock.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ materialOutstock.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialOutstock.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="materialOutstock.lastModifiedDate">{{ formatDateLong(materialOutstock.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialOutstock.receiver') }}</span>
          </dt>
          <dd>
            <div v-if="materialOutstock.receiver">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: materialOutstock.receiver.id } }">{{
                materialOutstock.receiver.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialOutstock.keeper') }}</span>
          </dt>
          <dd>
            <div v-if="materialOutstock.keeper">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: materialOutstock.keeper.id } }">{{
                materialOutstock.keeper.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialOutstock.workTask') }}</span>
          </dt>
          <dd>
            <div v-if="materialOutstock.workTask">
              <router-link :to="{ name: 'WorkTaskView', params: { workTaskId: materialOutstock.workTask.id } }">{{
                materialOutstock.workTask.description
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialOutstock.materialInstock') }}</span>
          </dt>
          <dd>
            <div v-if="materialOutstock.materialInstock">
              <router-link :to="{ name: 'MaterialInstockView', params: { materialInstockId: materialOutstock.materialInstock.id } }">{{
                materialOutstock.materialInstock.id
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialOutstock.materialInventory') }}</span>
          </dt>
          <dd>
            <div v-if="materialOutstock.materialInventory">
              <router-link
                :to="{ name: 'MaterialInventoryView', params: { materialInventoryId: materialOutstock.materialInventory.id } }"
                >{{ materialOutstock.materialInventory.id }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.materialOutstock.procurementInformation') }}</span>
          </dt>
          <dd>
            <div v-if="materialOutstock.procurementInformation">
              <router-link
                :to="{
                  name: 'ProcurementInformationView',
                  params: { procurementInformationId: materialOutstock.procurementInformation.id },
                }"
                >{{ materialOutstock.procurementInformation.id }}</router-link
              >
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="materialOutstock.id"
          :to="{ name: 'MaterialOutstockEdit', params: { materialOutstockId: materialOutstock.id } }"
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

<script lang="ts" src="./material-outstock-details.component.ts"></script>
