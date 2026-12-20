<template>
  <div>
    <h2 id="page-heading" data-cy="UtilityCostRecordHeading">
      <span id="utility-cost-record">{{ t$('ocmmsApp.utilityCostRecord.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.utilityCostRecord.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'UtilityCostRecordCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-utility-cost-record"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.utilityCostRecord.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && utilityCostRecords?.length === 0">
      <span>{{ t$('ocmmsApp.utilityCostRecord.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="utilityCostRecords?.length > 0">
      <table class="table table-striped" aria-describedby="utilityCostRecords">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('costRecordCode')">
              <span>{{ t$('ocmmsApp.utilityCostRecord.costRecordCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="costRecordCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('utilityType')">
              <span>{{ t$('ocmmsApp.utilityCostRecord.utilityType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="utilityType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('costType')">
              <span>{{ t$('ocmmsApp.utilityCostRecord.costType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="costType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('periodStart')">
              <span>{{ t$('ocmmsApp.utilityCostRecord.periodStart') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="periodStart"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('periodEnd')">
              <span>{{ t$('ocmmsApp.utilityCostRecord.periodEnd') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="periodEnd"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('usageQuantity')">
              <span>{{ t$('ocmmsApp.utilityCostRecord.usageQuantity') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="usageQuantity"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('unitPrice')">
              <span>{{ t$('ocmmsApp.utilityCostRecord.unitPrice') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="unitPrice"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('fixedCharge')">
              <span>{{ t$('ocmmsApp.utilityCostRecord.fixedCharge') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="fixedCharge"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('taxAmount')">
              <span>{{ t$('ocmmsApp.utilityCostRecord.taxAmount') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="taxAmount"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('totalAmount')">
              <span>{{ t$('ocmmsApp.utilityCostRecord.totalAmount') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="totalAmount"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('invoiceNumber')">
              <span>{{ t$('ocmmsApp.utilityCostRecord.invoiceNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="invoiceNumber"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('recordedAt')">
              <span>{{ t$('ocmmsApp.utilityCostRecord.recordedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="recordedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.utilityCostRecord.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.utilityCostRecord.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.utilityCostRecord.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.utilityCostRecord.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.utilityCostRecord.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('meter.meterCode')">
              <span>{{ t$('ocmmsApp.utilityCostRecord.meter') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="meter.meterCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('currency.code')">
              <span>{{ t$('ocmmsApp.utilityCostRecord.currency') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="currency.code"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="utilityCostRecord in utilityCostRecords" :key="utilityCostRecord.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'UtilityCostRecordView', params: { utilityCostRecordId: utilityCostRecord.id } }">{{
                utilityCostRecord.id
              }}</router-link>
            </td>
            <td>{{ utilityCostRecord.costRecordCode }}</td>
            <td>{{ t$('ocmmsApp.UtilityType.' + utilityCostRecord.utilityType) }}</td>
            <td>{{ t$('ocmmsApp.UtilityCostType.' + utilityCostRecord.costType) }}</td>
            <td>{{ formatDateShort(utilityCostRecord.periodStart) || '' }}</td>
            <td>{{ formatDateShort(utilityCostRecord.periodEnd) || '' }}</td>
            <td>{{ utilityCostRecord.usageQuantity }}</td>
            <td>{{ utilityCostRecord.unitPrice }}</td>
            <td>{{ utilityCostRecord.fixedCharge }}</td>
            <td>{{ utilityCostRecord.taxAmount }}</td>
            <td>{{ utilityCostRecord.totalAmount }}</td>
            <td>{{ utilityCostRecord.invoiceNumber }}</td>
            <td>{{ formatDateShort(utilityCostRecord.recordedAt) || '' }}</td>
            <td>{{ utilityCostRecord.memo }}</td>
            <td>{{ utilityCostRecord.createdBy }}</td>
            <td>{{ formatDateShort(utilityCostRecord.createdDate) || '' }}</td>
            <td>{{ utilityCostRecord.lastModifiedBy }}</td>
            <td>{{ formatDateShort(utilityCostRecord.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="utilityCostRecord.meter">
                <router-link :to="{ name: 'UtilityMeterView', params: { utilityMeterId: utilityCostRecord.meter.id } }">{{
                  utilityCostRecord.meter.meterCode
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="utilityCostRecord.currency">
                <router-link :to="{ name: 'CurrencyView', params: { currencyId: utilityCostRecord.currency.id } }">{{
                  utilityCostRecord.currency.code
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'UtilityCostRecordView', params: { utilityCostRecordId: utilityCostRecord.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'UtilityCostRecordEdit', params: { utilityCostRecordId: utilityCostRecord.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(utilityCostRecord)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
                  <font-awesome-icon icon="trash"></font-awesome-icon>
                  <span class="d-none d-md-inline">{{ t$('entity.action.delete') }}</span>
                </b-button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
    <b-modal ref="removeEntity" id="removeEntity">
      <template #title>
        <span id="ocmmsApp.utilityCostRecord.delete.question" data-cy="utilityCostRecordDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-utilityCostRecord-heading">{{ t$('ocmmsApp.utilityCostRecord.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-utilityCostRecord"
            data-cy="entityConfirmDeleteButton"
            @click="removeUtilityCostRecord"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="utilityCostRecords?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./utility-cost-record.component.ts"></script>
