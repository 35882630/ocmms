<template>
  <div>
    <h2 id="page-heading" data-cy="ProcurementInformationHeading">
      <span id="procurement-information">{{ t$('ocmmsApp.procurementInformation.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.procurementInformation.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ProcurementInformationCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-procurement-information"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.procurementInformation.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && procurementInformations?.length === 0">
      <span>{{ t$('ocmmsApp.procurementInformation.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="procurementInformations?.length > 0">
      <table class="table table-striped" aria-describedby="procurementInformations">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('requisitionDate')">
              <span>{{ t$('ocmmsApp.procurementInformation.requisitionDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="requisitionDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('requisition')">
              <span>{{ t$('ocmmsApp.procurementInformation.requisition') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="requisition"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('purchaseOrderDate')">
              <span>{{ t$('ocmmsApp.procurementInformation.purchaseOrderDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="purchaseOrderDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('purchaseOrder')">
              <span>{{ t$('ocmmsApp.procurementInformation.purchaseOrder') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="purchaseOrder"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('quantity')">
              <span>{{ t$('ocmmsApp.procurementInformation.quantity') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="quantity"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('instocked')">
              <span>{{ t$('ocmmsApp.procurementInformation.instocked') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="instocked"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('unitPrice')">
              <span>{{ t$('ocmmsApp.procurementInformation.unitPrice') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="unitPrice"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.procurementInformation.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.procurementInformation.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.procurementInformation.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.procurementInformation.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.procurementInformation.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('requester.fullName')">
              <span>{{ t$('ocmmsApp.procurementInformation.requester') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="requester.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('materialInventory.code')">
              <span>{{ t$('ocmmsApp.procurementInformation.materialInventory') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="materialInventory.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('currency.code')">
              <span>{{ t$('ocmmsApp.procurementInformation.currency') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="currency.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('purchaseRequestPriority.code')">
              <span>{{ t$('ocmmsApp.procurementInformation.purchaseRequestPriority') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="purchaseRequestPriority.code"
              ></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('purchaseRequestCategory.code')">
              <span>{{ t$('ocmmsApp.procurementInformation.purchaseRequestCategory') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="purchaseRequestCategory.code"
              ></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('supplier.orgName')">
              <span>{{ t$('ocmmsApp.procurementInformation.supplier') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="supplier.orgName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="procurementInformation in procurementInformations" :key="procurementInformation.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ProcurementInformationView', params: { procurementInformationId: procurementInformation.id } }">{{
                procurementInformation.id
              }}</router-link>
            </td>
            <td>{{ procurementInformation.requisitionDate }}</td>
            <td>{{ procurementInformation.requisition }}</td>
            <td>{{ procurementInformation.purchaseOrderDate }}</td>
            <td>{{ procurementInformation.purchaseOrder }}</td>
            <td>{{ procurementInformation.quantity }}</td>
            <td>{{ procurementInformation.instocked }}</td>
            <td>{{ procurementInformation.unitPrice }}</td>
            <td>{{ procurementInformation.memo }}</td>
            <td>{{ procurementInformation.createdBy }}</td>
            <td>{{ formatDateShort(procurementInformation.createdDate) || '' }}</td>
            <td>{{ procurementInformation.lastModifiedBy }}</td>
            <td>{{ formatDateShort(procurementInformation.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="procurementInformation.requester">
                <router-link
                  :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: procurementInformation.requester.id } }"
                  >{{ procurementInformation.requester.fullName }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="procurementInformation.materialInventory">
                <router-link
                  :to="{ name: 'MaterialInventoryView', params: { materialInventoryId: procurementInformation.materialInventory.id } }"
                  >{{ procurementInformation.materialInventory.code }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="procurementInformation.currency">
                <router-link :to="{ name: 'CurrencyView', params: { currencyId: procurementInformation.currency.id } }">{{
                  procurementInformation.currency.code
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="procurementInformation.purchaseRequestPriority">
                <router-link
                  :to="{
                    name: 'PurchaseRequestPriorityView',
                    params: { purchaseRequestPriorityId: procurementInformation.purchaseRequestPriority.id },
                  }"
                  >{{ procurementInformation.purchaseRequestPriority.code }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="procurementInformation.purchaseRequestCategory">
                <router-link
                  :to="{
                    name: 'PurchaseRequestCategoryView',
                    params: { purchaseRequestCategoryId: procurementInformation.purchaseRequestCategory.id },
                  }"
                  >{{ procurementInformation.purchaseRequestCategory.code }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="procurementInformation.supplier">
                <router-link :to="{ name: 'OrganizationView', params: { organizationId: procurementInformation.supplier.id } }">{{
                  procurementInformation.supplier.orgName
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'ProcurementInformationView', params: { procurementInformationId: procurementInformation.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'ProcurementInformationEdit', params: { procurementInformationId: procurementInformation.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(procurementInformation)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
                  <font-awesome-icon icon="times"></font-awesome-icon>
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
        <span id="ocmmsApp.procurementInformation.delete.question" data-cy="procurementInformationDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-procurementInformation-heading">{{ t$('ocmmsApp.procurementInformation.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-procurementInformation"
            data-cy="entityConfirmDeleteButton"
            @click="removeProcurementInformation"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="procurementInformations?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./procurement-information.component.ts"></script>
