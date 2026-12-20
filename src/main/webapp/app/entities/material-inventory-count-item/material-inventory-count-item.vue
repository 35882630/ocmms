<template>
  <div>
    <h2 id="page-heading" data-cy="MaterialInventoryCountItemHeading">
      <span id="material-inventory-count-item">{{ t$('ocmmsApp.materialInventoryCountItem.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.materialInventoryCountItem.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'MaterialInventoryCountItemCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-material-inventory-count-item"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.materialInventoryCountItem.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && materialInventoryCountItems?.length === 0">
      <span>{{ t$('ocmmsApp.materialInventoryCountItem.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="materialInventoryCountItems?.length > 0">
      <table class="table table-striped" aria-describedby="materialInventoryCountItems">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lineNumber')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.lineNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lineNumber"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('resultStatus')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.resultStatus') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="resultStatus"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('inventoryMethod')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.inventoryMethod') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="inventoryMethod"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('expectedDepartment')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.expectedDepartment') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="expectedDepartment"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('actualDepartment')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.actualDepartment') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="actualDepartment"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('expectedLocation')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.expectedLocation') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="expectedLocation"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('actualLocation')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.actualLocation') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="actualLocation"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('expectedRoom')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.expectedRoom') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="expectedRoom"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('actualRoom')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.actualRoom') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="actualRoom"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('expectedCustodian')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.expectedCustodian') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="expectedCustodian"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('actualCustodian')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.actualCustodian') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="actualCustodian"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('expectedMaterialStatus')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.expectedMaterialStatus') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="expectedMaterialStatus"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('observedMaterialCode')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.observedMaterialCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="observedMaterialCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('observedDescription')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.observedDescription') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="observedDescription"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('observedSerialNumber')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.observedSerialNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="observedSerialNumber"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('observedCondition')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.observedCondition') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="observedCondition"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('locationMatches')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.locationMatches') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="locationMatches"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('custodianMatches')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.custodianMatches') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="custodianMatches"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('conditionMatches')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.conditionMatches') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="conditionMatches"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('tagVerified')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.tagVerified') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="tagVerified"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('countedAt')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.countedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="countedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('notes')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.notes') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="notes"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('materialInventoryCount.inventoryCode')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.materialInventoryCount') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="materialInventoryCount.inventoryCode"
              ></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('materialInventory.code')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.materialInventory') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="materialInventory.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('countedBy.fullName')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.countedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="countedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('confirmedBy.fullName')">
              <span>{{ t$('ocmmsApp.materialInventoryCountItem.confirmedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="confirmedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="materialInventoryCountItem in materialInventoryCountItems" :key="materialInventoryCountItem.id" data-cy="entityTable">
            <td>
              <router-link
                :to="{ name: 'MaterialInventoryCountItemView', params: { materialInventoryCountItemId: materialInventoryCountItem.id } }"
                >{{ materialInventoryCountItem.id }}</router-link
              >
            </td>
            <td>{{ materialInventoryCountItem.lineNumber }}</td>
            <td>{{ t$('ocmmsApp.FixedAssetInventoryResult.' + materialInventoryCountItem.resultStatus) }}</td>
            <td>{{ t$('ocmmsApp.FixedAssetInventoryMethod.' + materialInventoryCountItem.inventoryMethod) }}</td>
            <td>{{ materialInventoryCountItem.expectedDepartment }}</td>
            <td>{{ materialInventoryCountItem.actualDepartment }}</td>
            <td>{{ materialInventoryCountItem.expectedLocation }}</td>
            <td>{{ materialInventoryCountItem.actualLocation }}</td>
            <td>{{ materialInventoryCountItem.expectedRoom }}</td>
            <td>{{ materialInventoryCountItem.actualRoom }}</td>
            <td>{{ materialInventoryCountItem.expectedCustodian }}</td>
            <td>{{ materialInventoryCountItem.actualCustodian }}</td>
            <td>{{ materialInventoryCountItem.expectedMaterialStatus }}</td>
            <td>{{ materialInventoryCountItem.observedMaterialCode }}</td>
            <td>{{ materialInventoryCountItem.observedDescription }}</td>
            <td>{{ materialInventoryCountItem.observedSerialNumber }}</td>
            <td>{{ t$('ocmmsApp.FixedAssetObservedCondition.' + materialInventoryCountItem.observedCondition) }}</td>
            <td>{{ materialInventoryCountItem.locationMatches }}</td>
            <td>{{ materialInventoryCountItem.custodianMatches }}</td>
            <td>{{ materialInventoryCountItem.conditionMatches }}</td>
            <td>{{ materialInventoryCountItem.tagVerified }}</td>
            <td>{{ formatDateShort(materialInventoryCountItem.countedAt) || '' }}</td>
            <td>{{ materialInventoryCountItem.notes }}</td>
            <td>{{ materialInventoryCountItem.createdBy }}</td>
            <td>{{ formatDateShort(materialInventoryCountItem.createdDate) || '' }}</td>
            <td>{{ materialInventoryCountItem.lastModifiedBy }}</td>
            <td>{{ formatDateShort(materialInventoryCountItem.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="materialInventoryCountItem.materialInventoryCount">
                <router-link
                  :to="{
                    name: 'MaterialInventoryCountView',
                    params: { materialInventoryCountId: materialInventoryCountItem.materialInventoryCount.id },
                  }"
                  >{{ materialInventoryCountItem.materialInventoryCount.inventoryCode }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="materialInventoryCountItem.materialInventory">
                <router-link
                  :to="{ name: 'MaterialInventoryView', params: { materialInventoryId: materialInventoryCountItem.materialInventory.id } }"
                  >{{ materialInventoryCountItem.materialInventory.code }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="materialInventoryCountItem.countedBy">
                <router-link
                  :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: materialInventoryCountItem.countedBy.id } }"
                  >{{ materialInventoryCountItem.countedBy.fullName }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="materialInventoryCountItem.confirmedBy">
                <router-link
                  :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: materialInventoryCountItem.confirmedBy.id } }"
                  >{{ materialInventoryCountItem.confirmedBy.fullName }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'MaterialInventoryCountItemView', params: { materialInventoryCountItemId: materialInventoryCountItem.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'MaterialInventoryCountItemEdit', params: { materialInventoryCountItemId: materialInventoryCountItem.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(materialInventoryCountItem)"
                  variant="danger"
                  class="btn btn-sm"
                  data-cy="entityDeleteButton"
                >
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
        <span id="ocmmsApp.materialInventoryCountItem.delete.question" data-cy="materialInventoryCountItemDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-materialInventoryCountItem-heading">
          {{ t$('ocmmsApp.materialInventoryCountItem.delete.question', { id: removeId }) }}
        </p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-materialInventoryCountItem"
            data-cy="entityConfirmDeleteButton"
            @click="removeMaterialInventoryCountItem"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="materialInventoryCountItems?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./material-inventory-count-item.component.ts"></script>
