<template>
  <div>
    <h2 id="page-heading" data-cy="SpecialEquipmentHeading">
      <span id="special-equipment">{{ t$('ocmmsApp.specialEquipment.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.specialEquipment.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'SpecialEquipmentCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-special-equipment"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.specialEquipment.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && specialEquipments?.length === 0">
      <span>{{ t$('ocmmsApp.specialEquipment.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="specialEquipments?.length > 0">
      <table class="table table-striped" aria-describedby="specialEquipments">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('buildDate')">
              <span>{{ t$('ocmmsApp.specialEquipment.buildDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="buildDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('buildUnitName')">
              <span>{{ t$('ocmmsApp.specialEquipment.buildUnitName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="buildUnitName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('buildUnitUnitCode')">
              <span>{{ t$('ocmmsApp.specialEquipment.buildUnitUnitCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="buildUnitUnitCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('unitName')">
              <span>{{ t$('ocmmsApp.specialEquipment.unitName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="unitName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('desUseDate')">
              <span>{{ t$('ocmmsApp.specialEquipment.desUseDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="desUseDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.specialEquipment.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.specialEquipment.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.specialEquipment.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.specialEquipment.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="specialEquipment in specialEquipments" :key="specialEquipment.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'SpecialEquipmentView', params: { specialEquipmentId: specialEquipment.id } }">{{
                specialEquipment.id
              }}</router-link>
            </td>
            <td>{{ specialEquipment.buildDate }}</td>
            <td>{{ specialEquipment.buildUnitName }}</td>
            <td>{{ specialEquipment.buildUnitUnitCode }}</td>
            <td>{{ specialEquipment.unitName }}</td>
            <td>{{ specialEquipment.desUseDate }}</td>
            <td>{{ specialEquipment.createdBy }}</td>
            <td>{{ formatDateShort(specialEquipment.createdDate) || '' }}</td>
            <td>{{ specialEquipment.lastModifiedBy }}</td>
            <td>{{ formatDateShort(specialEquipment.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'SpecialEquipmentView', params: { specialEquipmentId: specialEquipment.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'SpecialEquipmentEdit', params: { specialEquipmentId: specialEquipment.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(specialEquipment)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.specialEquipment.delete.question" data-cy="specialEquipmentDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-specialEquipment-heading">{{ t$('ocmmsApp.specialEquipment.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-specialEquipment"
            data-cy="entityConfirmDeleteButton"
            @click="removeSpecialEquipment"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="specialEquipments?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./special-equipment.component.ts"></script>
