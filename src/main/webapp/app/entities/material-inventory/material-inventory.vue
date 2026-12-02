<template>
  <div>
    <h2 id="page-heading" data-cy="MaterialInventoryHeading">
      <span id="material-inventory">{{ t$('ocmmsApp.materialInventory.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.materialInventory.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'MaterialInventoryCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-material-inventory"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.materialInventory.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && materialInventories?.length === 0">
      <span>{{ t$('ocmmsApp.materialInventory.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="materialInventories?.length > 0">
      <table class="table table-striped" aria-describedby="materialInventories">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('totalInstocked')">
              <span>{{ t$('ocmmsApp.materialInventory.totalInstocked') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="totalInstocked"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('currentStock')">
              <span>{{ t$('ocmmsApp.materialInventory.currentStock') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="currentStock"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('availableStock')">
              <span>{{ t$('ocmmsApp.materialInventory.availableStock') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="availableStock"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('minStock')">
              <span>{{ t$('ocmmsApp.materialInventory.minStock') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="minStock"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('maxStock')">
              <span>{{ t$('ocmmsApp.materialInventory.maxStock') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="maxStock"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('reorderStock')">
              <span>{{ t$('ocmmsApp.materialInventory.reorderStock') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="reorderStock"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('shelfLifeDay')">
              <span>{{ t$('ocmmsApp.materialInventory.shelfLifeDay') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="shelfLifeDay"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('useLife')">
              <span>{{ t$('ocmmsApp.materialInventory.useLife') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="useLife"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('code')">
              <span>{{ t$('ocmmsApp.materialInventory.code') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('name')">
              <span>{{ t$('ocmmsApp.materialInventory.name') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="name"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('criticalPart')">
              <span>{{ t$('ocmmsApp.materialInventory.criticalPart') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="criticalPart"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('shortDescription')">
              <span>{{ t$('ocmmsApp.materialInventory.shortDescription') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="shortDescription"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('longDescription')">
              <span>{{ t$('ocmmsApp.materialInventory.longDescription') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="longDescription"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('hazardousMaterial')">
              <span>{{ t$('ocmmsApp.materialInventory.hazardousMaterial') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="hazardousMaterial"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('instockRequirement')">
              <span>{{ t$('ocmmsApp.materialInventory.instockRequirement') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="instockRequirement"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('totalOutstocked')">
              <span>{{ t$('ocmmsApp.materialInventory.totalOutstocked') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="totalOutstocked"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('avgUnitPrice')">
              <span>{{ t$('ocmmsApp.materialInventory.avgUnitPrice') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="avgUnitPrice"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('safetyStock')">
              <span>{{ t$('ocmmsApp.materialInventory.safetyStock') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="safetyStock"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('onOrderQuantity')">
              <span>{{ t$('ocmmsApp.materialInventory.onOrderQuantity') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="onOrderQuantity"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('toOrderQuantity')">
              <span>{{ t$('ocmmsApp.materialInventory.toOrderQuantity') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="toOrderQuantity"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('owner.fullName')">
              <span>{{ t$('ocmmsApp.materialInventory.owner') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="owner.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('abcIndicator.indicator')">
              <span>{{ t$('ocmmsApp.materialInventory.abcIndicator') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="abcIndicator.indicator"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('unitOfMeasure.measurement')">
              <span>{{ t$('ocmmsApp.materialInventory.unitOfMeasure') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="unitOfMeasure.measurement"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('materialType.code')">
              <span>{{ t$('ocmmsApp.materialInventory.materialType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="materialType.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('materialDiscipline.code')">
              <span>{{ t$('ocmmsApp.materialInventory.materialDiscipline') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="materialDiscipline.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('materialCategory.code')">
              <span>{{ t$('ocmmsApp.materialInventory.materialCategory') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="materialCategory.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('instockType.code')">
              <span>{{ t$('ocmmsApp.materialInventory.instockType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="instockType.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('unspscCode.code')">
              <span>{{ t$('ocmmsApp.materialInventory.unspscCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="unspscCode.code"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="materialInventory in materialInventories" :key="materialInventory.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'MaterialInventoryView', params: { materialInventoryId: materialInventory.id } }">{{
                materialInventory.id
              }}</router-link>
            </td>
            <td>{{ materialInventory.totalInstocked }}</td>
            <td>{{ materialInventory.currentStock }}</td>
            <td>{{ materialInventory.availableStock }}</td>
            <td>{{ materialInventory.minStock }}</td>
            <td>{{ materialInventory.maxStock }}</td>
            <td>{{ materialInventory.reorderStock }}</td>
            <td>{{ materialInventory.shelfLifeDay }}</td>
            <td>{{ materialInventory.useLife }}</td>
            <td>{{ materialInventory.code }}</td>
            <td>{{ materialInventory.name }}</td>
            <td>{{ materialInventory.criticalPart }}</td>
            <td>{{ materialInventory.shortDescription }}</td>
            <td>{{ materialInventory.longDescription }}</td>
            <td>{{ materialInventory.hazardousMaterial }}</td>
            <td>{{ materialInventory.instockRequirement }}</td>
            <td>{{ materialInventory.totalOutstocked }}</td>
            <td>{{ materialInventory.avgUnitPrice }}</td>
            <td>{{ materialInventory.safetyStock }}</td>
            <td>{{ materialInventory.onOrderQuantity }}</td>
            <td>{{ materialInventory.toOrderQuantity }}</td>
            <td>
              <div v-if="materialInventory.owner">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: materialInventory.owner.id } }">{{
                  materialInventory.owner.fullName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="materialInventory.abcIndicator">
                <router-link :to="{ name: 'AbcIndicatorView', params: { abcIndicatorId: materialInventory.abcIndicator.id } }">{{
                  materialInventory.abcIndicator.indicator
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="materialInventory.unitOfMeasure">
                <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: materialInventory.unitOfMeasure.id } }">{{
                  materialInventory.unitOfMeasure.measurement
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="materialInventory.materialType">
                <router-link :to="{ name: 'MaterialTypeView', params: { materialTypeId: materialInventory.materialType.id } }">{{
                  materialInventory.materialType.code
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="materialInventory.materialDiscipline">
                <router-link
                  :to="{ name: 'MaterialDisciplineView', params: { materialDisciplineId: materialInventory.materialDiscipline.id } }"
                  >{{ materialInventory.materialDiscipline.code }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="materialInventory.materialCategory">
                <router-link
                  :to="{ name: 'MaterialCategoryView', params: { materialCategoryId: materialInventory.materialCategory.id } }"
                  >{{ materialInventory.materialCategory.code }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="materialInventory.instockType">
                <router-link :to="{ name: 'InstockTypeView', params: { instockTypeId: materialInventory.instockType.id } }">{{
                  materialInventory.instockType.code
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="materialInventory.unspscCode">
                <router-link :to="{ name: 'UnspscCodeView', params: { unspscCodeId: materialInventory.unspscCode.id } }">{{
                  materialInventory.unspscCode.code
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'MaterialInventoryView', params: { materialInventoryId: materialInventory.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'MaterialInventoryEdit', params: { materialInventoryId: materialInventory.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(materialInventory)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.materialInventory.delete.question" data-cy="materialInventoryDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-materialInventory-heading">{{ t$('ocmmsApp.materialInventory.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-materialInventory"
            data-cy="entityConfirmDeleteButton"
            @click="removeMaterialInventory"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="materialInventories?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./material-inventory.component.ts"></script>
