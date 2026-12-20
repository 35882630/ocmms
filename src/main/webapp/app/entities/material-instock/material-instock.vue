<template>
  <div>
    <h2 id="page-heading" data-cy="MaterialInstockHeading">
      <span id="material-instock">{{ t$('ocmmsApp.materialInstock.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.materialInstock.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'MaterialInstockCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-material-instock"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.materialInstock.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && materialInstocks?.length === 0">
      <span>{{ t$('ocmmsApp.materialInstock.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="materialInstocks?.length > 0">
      <table class="table table-striped" aria-describedby="materialInstocks">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('expirationDate')">
              <span>{{ t$('ocmmsApp.materialInstock.expirationDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="expirationDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('instockDate')">
              <span>{{ t$('ocmmsApp.materialInstock.instockDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="instockDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('quantity')">
              <span>{{ t$('ocmmsApp.materialInstock.quantity') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="quantity"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('unitPrice')">
              <span>{{ t$('ocmmsApp.materialInstock.unitPrice') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="unitPrice"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.materialInstock.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.materialInstock.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.materialInstock.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.materialInstock.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('receiver.fullName')">
              <span>{{ t$('ocmmsApp.materialInstock.receiver') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="receiver.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('procurementInformation.id')">
              <span>{{ t$('ocmmsApp.materialInstock.procurementInformation') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="procurementInformation.id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('materialInventory.id')">
              <span>{{ t$('ocmmsApp.materialInstock.materialInventory') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="materialInventory.id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('stockLocation.code')">
              <span>{{ t$('ocmmsApp.materialInstock.stockLocation') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="stockLocation.code"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="materialInstock in materialInstocks" :key="materialInstock.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'MaterialInstockView', params: { materialInstockId: materialInstock.id } }">{{
                materialInstock.id
              }}</router-link>
            </td>
            <td>{{ materialInstock.expirationDate }}</td>
            <td>{{ materialInstock.instockDate }}</td>
            <td>{{ materialInstock.quantity }}</td>
            <td>{{ materialInstock.unitPrice }}</td>
            <td>{{ materialInstock.createdBy }}</td>
            <td>{{ formatDateShort(materialInstock.createdDate) || '' }}</td>
            <td>{{ materialInstock.lastModifiedBy }}</td>
            <td>{{ formatDateShort(materialInstock.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="materialInstock.receiver">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: materialInstock.receiver.id } }">{{
                  materialInstock.receiver.fullName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="materialInstock.procurementInformation">
                <router-link
                  :to="{
                    name: 'ProcurementInformationView',
                    params: { procurementInformationId: materialInstock.procurementInformation.id },
                  }"
                  >{{ materialInstock.procurementInformation.id }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="materialInstock.materialInventory">
                <router-link
                  :to="{ name: 'MaterialInventoryView', params: { materialInventoryId: materialInstock.materialInventory.id } }"
                  >{{ materialInstock.materialInventory.id }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="materialInstock.stockLocation">
                <router-link :to="{ name: 'StockLocationView', params: { stockLocationId: materialInstock.stockLocation.id } }">{{
                  materialInstock.stockLocation.code
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'MaterialInstockView', params: { materialInstockId: materialInstock.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'MaterialInstockEdit', params: { materialInstockId: materialInstock.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(materialInstock)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.materialInstock.delete.question" data-cy="materialInstockDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-materialInstock-heading">{{ t$('ocmmsApp.materialInstock.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-materialInstock"
            data-cy="entityConfirmDeleteButton"
            @click="removeMaterialInstock"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="materialInstocks?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./material-instock.component.ts"></script>
