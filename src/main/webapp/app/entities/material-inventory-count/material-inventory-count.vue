<template>
  <div>
    <h2 id="page-heading" data-cy="MaterialInventoryCountHeading">
      <span id="material-inventory-count">{{ t$('ocmmsApp.materialInventoryCount.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.materialInventoryCount.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'MaterialInventoryCountCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-material-inventory-count"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.materialInventoryCount.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && materialInventoryCounts?.length === 0">
      <span>{{ t$('ocmmsApp.materialInventoryCount.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="materialInventoryCounts?.length > 0">
      <table class="table table-striped" aria-describedby="materialInventoryCounts">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('inventoryCode')">
              <span>{{ t$('ocmmsApp.materialInventoryCount.inventoryCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="inventoryCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('name')">
              <span>{{ t$('ocmmsApp.materialInventoryCount.name') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="name"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('inventoryType')">
              <span>{{ t$('ocmmsApp.materialInventoryCount.inventoryType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="inventoryType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('status')">
              <span>{{ t$('ocmmsApp.materialInventoryCount.status') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="status"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('scopeDescription')">
              <span>{{ t$('ocmmsApp.materialInventoryCount.scopeDescription') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="scopeDescription"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('inventoryDate')">
              <span>{{ t$('ocmmsApp.materialInventoryCount.inventoryDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="inventoryDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plannedStart')">
              <span>{{ t$('ocmmsApp.materialInventoryCount.plannedStart') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plannedStart"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plannedFinish')">
              <span>{{ t$('ocmmsApp.materialInventoryCount.plannedFinish') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plannedFinish"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('startedAt')">
              <span>{{ t$('ocmmsApp.materialInventoryCount.startedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="startedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('submittedAt')">
              <span>{{ t$('ocmmsApp.materialInventoryCount.submittedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="submittedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('approvedAt')">
              <span>{{ t$('ocmmsApp.materialInventoryCount.approvedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="approvedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('closedAt')">
              <span>{{ t$('ocmmsApp.materialInventoryCount.closedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="closedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.materialInventoryCount.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.materialInventoryCount.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.materialInventoryCount.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.materialInventoryCount.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.materialInventoryCount.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('coordinator.fullName')">
              <span>{{ t$('ocmmsApp.materialInventoryCount.coordinator') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="coordinator.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('approvedBy.fullName')">
              <span>{{ t$('ocmmsApp.materialInventoryCount.approvedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="approvedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="materialInventoryCount in materialInventoryCounts" :key="materialInventoryCount.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'MaterialInventoryCountView', params: { materialInventoryCountId: materialInventoryCount.id } }">{{
                materialInventoryCount.id
              }}</router-link>
            </td>
            <td>{{ materialInventoryCount.inventoryCode }}</td>
            <td>{{ materialInventoryCount.name }}</td>
            <td>{{ t$('ocmmsApp.FixedAssetInventoryType.' + materialInventoryCount.inventoryType) }}</td>
            <td>{{ t$('ocmmsApp.FixedAssetInventoryStatus.' + materialInventoryCount.status) }}</td>
            <td>{{ materialInventoryCount.scopeDescription }}</td>
            <td>{{ materialInventoryCount.inventoryDate }}</td>
            <td>{{ formatDateShort(materialInventoryCount.plannedStart) || '' }}</td>
            <td>{{ formatDateShort(materialInventoryCount.plannedFinish) || '' }}</td>
            <td>{{ formatDateShort(materialInventoryCount.startedAt) || '' }}</td>
            <td>{{ formatDateShort(materialInventoryCount.submittedAt) || '' }}</td>
            <td>{{ formatDateShort(materialInventoryCount.approvedAt) || '' }}</td>
            <td>{{ formatDateShort(materialInventoryCount.closedAt) || '' }}</td>
            <td>{{ materialInventoryCount.memo }}</td>
            <td>{{ materialInventoryCount.createdBy }}</td>
            <td>{{ formatDateShort(materialInventoryCount.createdDate) || '' }}</td>
            <td>{{ materialInventoryCount.lastModifiedBy }}</td>
            <td>{{ formatDateShort(materialInventoryCount.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="materialInventoryCount.coordinator">
                <router-link
                  :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: materialInventoryCount.coordinator.id } }"
                  >{{ materialInventoryCount.coordinator.fullName }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="materialInventoryCount.approvedBy">
                <router-link
                  :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: materialInventoryCount.approvedBy.id } }"
                  >{{ materialInventoryCount.approvedBy.fullName }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'MaterialInventoryCountView', params: { materialInventoryCountId: materialInventoryCount.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'MaterialInventoryCountEdit', params: { materialInventoryCountId: materialInventoryCount.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(materialInventoryCount)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.materialInventoryCount.delete.question" data-cy="materialInventoryCountDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-materialInventoryCount-heading">{{ t$('ocmmsApp.materialInventoryCount.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-materialInventoryCount"
            data-cy="entityConfirmDeleteButton"
            @click="removeMaterialInventoryCount"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="materialInventoryCounts?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./material-inventory-count.component.ts"></script>
