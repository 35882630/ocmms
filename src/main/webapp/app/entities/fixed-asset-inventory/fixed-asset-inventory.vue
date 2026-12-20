<template>
  <div>
    <h2 id="page-heading" data-cy="FixedAssetInventoryHeading">
      <span id="fixed-asset-inventory">{{ t$('ocmmsApp.fixedAssetInventory.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.fixedAssetInventory.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'FixedAssetInventoryCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-fixed-asset-inventory"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.fixedAssetInventory.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && fixedAssetInventories?.length === 0">
      <span>{{ t$('ocmmsApp.fixedAssetInventory.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="fixedAssetInventories?.length > 0">
      <table class="table table-striped" aria-describedby="fixedAssetInventories">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('inventoryCode')">
              <span>{{ t$('ocmmsApp.fixedAssetInventory.inventoryCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="inventoryCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('name')">
              <span>{{ t$('ocmmsApp.fixedAssetInventory.name') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="name"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('inventoryType')">
              <span>{{ t$('ocmmsApp.fixedAssetInventory.inventoryType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="inventoryType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('status')">
              <span>{{ t$('ocmmsApp.fixedAssetInventory.status') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="status"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('scopeDescription')">
              <span>{{ t$('ocmmsApp.fixedAssetInventory.scopeDescription') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="scopeDescription"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('inventoryDate')">
              <span>{{ t$('ocmmsApp.fixedAssetInventory.inventoryDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="inventoryDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plannedStart')">
              <span>{{ t$('ocmmsApp.fixedAssetInventory.plannedStart') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plannedStart"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plannedFinish')">
              <span>{{ t$('ocmmsApp.fixedAssetInventory.plannedFinish') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plannedFinish"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('startedAt')">
              <span>{{ t$('ocmmsApp.fixedAssetInventory.startedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="startedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('submittedAt')">
              <span>{{ t$('ocmmsApp.fixedAssetInventory.submittedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="submittedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('approvedAt')">
              <span>{{ t$('ocmmsApp.fixedAssetInventory.approvedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="approvedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('closedAt')">
              <span>{{ t$('ocmmsApp.fixedAssetInventory.closedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="closedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('includeDisposedAssets')">
              <span>{{ t$('ocmmsApp.fixedAssetInventory.includeDisposedAssets') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="includeDisposedAssets"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.fixedAssetInventory.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.fixedAssetInventory.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.fixedAssetInventory.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.fixedAssetInventory.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.fixedAssetInventory.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('coordinator.fullName')">
              <span>{{ t$('ocmmsApp.fixedAssetInventory.coordinator') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="coordinator.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('approvedBy.fullName')">
              <span>{{ t$('ocmmsApp.fixedAssetInventory.approvedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="approvedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="fixedAssetInventory in fixedAssetInventories" :key="fixedAssetInventory.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'FixedAssetInventoryView', params: { fixedAssetInventoryId: fixedAssetInventory.id } }">{{
                fixedAssetInventory.id
              }}</router-link>
            </td>
            <td>{{ fixedAssetInventory.inventoryCode }}</td>
            <td>{{ fixedAssetInventory.name }}</td>
            <td>{{ t$('ocmmsApp.FixedAssetInventoryType.' + fixedAssetInventory.inventoryType) }}</td>
            <td>{{ t$('ocmmsApp.FixedAssetInventoryStatus.' + fixedAssetInventory.status) }}</td>
            <td>{{ fixedAssetInventory.scopeDescription }}</td>
            <td>{{ fixedAssetInventory.inventoryDate }}</td>
            <td>{{ formatDateShort(fixedAssetInventory.plannedStart) || '' }}</td>
            <td>{{ formatDateShort(fixedAssetInventory.plannedFinish) || '' }}</td>
            <td>{{ formatDateShort(fixedAssetInventory.startedAt) || '' }}</td>
            <td>{{ formatDateShort(fixedAssetInventory.submittedAt) || '' }}</td>
            <td>{{ formatDateShort(fixedAssetInventory.approvedAt) || '' }}</td>
            <td>{{ formatDateShort(fixedAssetInventory.closedAt) || '' }}</td>
            <td>{{ fixedAssetInventory.includeDisposedAssets }}</td>
            <td>{{ fixedAssetInventory.memo }}</td>
            <td>{{ fixedAssetInventory.createdBy }}</td>
            <td>{{ formatDateShort(fixedAssetInventory.createdDate) || '' }}</td>
            <td>{{ fixedAssetInventory.lastModifiedBy }}</td>
            <td>{{ formatDateShort(fixedAssetInventory.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="fixedAssetInventory.coordinator">
                <router-link
                  :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: fixedAssetInventory.coordinator.id } }"
                  >{{ fixedAssetInventory.coordinator.fullName }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="fixedAssetInventory.approvedBy">
                <router-link
                  :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: fixedAssetInventory.approvedBy.id } }"
                  >{{ fixedAssetInventory.approvedBy.fullName }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'FixedAssetInventoryView', params: { fixedAssetInventoryId: fixedAssetInventory.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'FixedAssetInventoryEdit', params: { fixedAssetInventoryId: fixedAssetInventory.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(fixedAssetInventory)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.fixedAssetInventory.delete.question" data-cy="fixedAssetInventoryDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-fixedAssetInventory-heading">{{ t$('ocmmsApp.fixedAssetInventory.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-fixedAssetInventory"
            data-cy="entityConfirmDeleteButton"
            @click="removeFixedAssetInventory"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="fixedAssetInventories?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./fixed-asset-inventory.component.ts"></script>
