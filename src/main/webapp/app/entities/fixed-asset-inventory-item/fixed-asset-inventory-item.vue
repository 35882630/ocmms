<template>
  <div>
    <h2 id="page-heading" data-cy="FixedAssetInventoryItemHeading">
      <span id="fixed-asset-inventory-item">{{ t$('ocmmsApp.fixedAssetInventoryItem.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'FixedAssetInventoryItemCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-fixed-asset-inventory-item"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && fixedAssetInventoryItems?.length === 0">
      <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="fixedAssetInventoryItems?.length > 0">
      <table class="table table-striped" aria-describedby="fixedAssetInventoryItems">
        <thead>
          <tr>
            <th scope="col">
              <span>{{ t$('global.field.id') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.lineNumber') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.resultStatus') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.inventoryMethod') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.expectedDepartment') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.actualDepartment') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.expectedLocation') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.actualLocation') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.expectedRoom') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.actualRoom') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.expectedCustodian') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.actualCustodian') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.expectedAssetStatus') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.observedAssetCode') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.observedDescription') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.observedSerialNumber') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.observedCondition') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.locationMatches') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.custodianMatches') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.conditionMatches') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.tagVerified') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.countedAt') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.notes') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.inventory') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.fixedAsset') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.countedBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.fixedAssetInventoryItem.rfidTag') }}</span>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="fixedAssetInventoryItem in fixedAssetInventoryItems" :key="fixedAssetInventoryItem.id" data-cy="entityTable">
            <td>
              <router-link
                :to="{ name: 'FixedAssetInventoryItemView', params: { fixedAssetInventoryItemId: fixedAssetInventoryItem.id } }"
                >{{ fixedAssetInventoryItem.id }}</router-link
              >
            </td>
            <td>{{ fixedAssetInventoryItem.lineNumber }}</td>
            <td>{{ t$('ocmmsApp.FixedAssetInventoryResult.' + fixedAssetInventoryItem.resultStatus) }}</td>
            <td>{{ t$('ocmmsApp.FixedAssetInventoryMethod.' + fixedAssetInventoryItem.inventoryMethod) }}</td>
            <td>{{ fixedAssetInventoryItem.expectedDepartment }}</td>
            <td>{{ fixedAssetInventoryItem.actualDepartment }}</td>
            <td>{{ fixedAssetInventoryItem.expectedLocation }}</td>
            <td>{{ fixedAssetInventoryItem.actualLocation }}</td>
            <td>{{ fixedAssetInventoryItem.expectedRoom }}</td>
            <td>{{ fixedAssetInventoryItem.actualRoom }}</td>
            <td>{{ fixedAssetInventoryItem.expectedCustodian }}</td>
            <td>{{ fixedAssetInventoryItem.actualCustodian }}</td>
            <td>{{ fixedAssetInventoryItem.expectedAssetStatus }}</td>
            <td>{{ fixedAssetInventoryItem.observedAssetCode }}</td>
            <td>{{ fixedAssetInventoryItem.observedDescription }}</td>
            <td>{{ fixedAssetInventoryItem.observedSerialNumber }}</td>
            <td>{{ t$('ocmmsApp.FixedAssetObservedCondition.' + fixedAssetInventoryItem.observedCondition) }}</td>
            <td>{{ fixedAssetInventoryItem.locationMatches }}</td>
            <td>{{ fixedAssetInventoryItem.custodianMatches }}</td>
            <td>{{ fixedAssetInventoryItem.conditionMatches }}</td>
            <td>{{ fixedAssetInventoryItem.tagVerified }}</td>
            <td>{{ formatDateShort(fixedAssetInventoryItem.countedAt) || '' }}</td>
            <td>{{ fixedAssetInventoryItem.notes }}</td>
            <td>
              <div v-if="fixedAssetInventoryItem.inventory">
                <router-link
                  :to="{ name: 'FixedAssetInventoryView', params: { fixedAssetInventoryId: fixedAssetInventoryItem.inventory.id } }"
                  >{{ fixedAssetInventoryItem.inventory.inventoryCode }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="fixedAssetInventoryItem.fixedAsset">
                <router-link :to="{ name: 'FixedAssetView', params: { fixedAssetId: fixedAssetInventoryItem.fixedAsset.id } }">{{
                  fixedAssetInventoryItem.fixedAsset.assetCode
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="fixedAssetInventoryItem.countedBy">
                <router-link
                  :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: fixedAssetInventoryItem.countedBy.id } }"
                  >{{ fixedAssetInventoryItem.countedBy.fullName }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="fixedAssetInventoryItem.rfidTag">
                <router-link :to="{ name: 'RfidTagView', params: { rfidTagId: fixedAssetInventoryItem.rfidTag.id } }">{{
                  fixedAssetInventoryItem.rfidTag.tagUid
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'FixedAssetInventoryItemView', params: { fixedAssetInventoryItemId: fixedAssetInventoryItem.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'FixedAssetInventoryItemEdit', params: { fixedAssetInventoryItemId: fixedAssetInventoryItem.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(fixedAssetInventoryItem)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.fixedAssetInventoryItem.delete.question" data-cy="fixedAssetInventoryItemDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-fixedAssetInventoryItem-heading">
          {{ t$('ocmmsApp.fixedAssetInventoryItem.delete.question', { id: removeId }) }}
        </p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-fixedAssetInventoryItem"
            data-cy="entityConfirmDeleteButton"
            @click="removeFixedAssetInventoryItem"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
  </div>
</template>

<script lang="ts" src="./fixed-asset-inventory-item.component.ts"></script>
