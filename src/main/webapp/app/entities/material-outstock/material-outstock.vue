<template>
  <div>
    <h2 id="page-heading" data-cy="MaterialOutstockHeading">
      <span id="material-outstock">{{ t$('ocmmsApp.materialOutstock.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.materialOutstock.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'MaterialOutstockCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-material-outstock"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.materialOutstock.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && materialOutstocks?.length === 0">
      <span>{{ t$('ocmmsApp.materialOutstock.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="materialOutstocks?.length > 0">
      <table class="table table-striped" aria-describedby="materialOutstocks">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('outstockDate')">
              <span>{{ t$('ocmmsApp.materialOutstock.outstockDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="outstockDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('quantity')">
              <span>{{ t$('ocmmsApp.materialOutstock.quantity') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="quantity"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.materialOutstock.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.materialOutstock.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.materialOutstock.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.materialOutstock.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.materialOutstock.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('receiver.fullName')">
              <span>{{ t$('ocmmsApp.materialOutstock.receiver') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="receiver.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('keeper.fullName')">
              <span>{{ t$('ocmmsApp.materialOutstock.keeper') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="keeper.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('workTask.description')">
              <span>{{ t$('ocmmsApp.materialOutstock.workTask') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="workTask.description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('materialInstock.id')">
              <span>{{ t$('ocmmsApp.materialOutstock.materialInstock') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="materialInstock.id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('materialInventory.id')">
              <span>{{ t$('ocmmsApp.materialOutstock.materialInventory') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="materialInventory.id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('procurementInformation.id')">
              <span>{{ t$('ocmmsApp.materialOutstock.procurementInformation') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="procurementInformation.id"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="materialOutstock in materialOutstocks" :key="materialOutstock.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'MaterialOutstockView', params: { materialOutstockId: materialOutstock.id } }">{{
                materialOutstock.id
              }}</router-link>
            </td>
            <td>{{ materialOutstock.outstockDate }}</td>
            <td>{{ materialOutstock.quantity }}</td>
            <td>{{ materialOutstock.memo }}</td>
            <td>{{ materialOutstock.createdBy }}</td>
            <td>{{ formatDateShort(materialOutstock.createdDate) || '' }}</td>
            <td>{{ materialOutstock.lastModifiedBy }}</td>
            <td>{{ formatDateShort(materialOutstock.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="materialOutstock.receiver">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: materialOutstock.receiver.id } }">{{
                  materialOutstock.receiver.fullName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="materialOutstock.keeper">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: materialOutstock.keeper.id } }">{{
                  materialOutstock.keeper.fullName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="materialOutstock.workTask">
                <router-link :to="{ name: 'WorkTaskView', params: { workTaskId: materialOutstock.workTask.id } }">{{
                  materialOutstock.workTask.description
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="materialOutstock.materialInstock">
                <router-link :to="{ name: 'MaterialInstockView', params: { materialInstockId: materialOutstock.materialInstock.id } }">{{
                  materialOutstock.materialInstock.id
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="materialOutstock.materialInventory">
                <router-link
                  :to="{ name: 'MaterialInventoryView', params: { materialInventoryId: materialOutstock.materialInventory.id } }"
                  >{{ materialOutstock.materialInventory.id }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="materialOutstock.procurementInformation">
                <router-link
                  :to="{
                    name: 'ProcurementInformationView',
                    params: { procurementInformationId: materialOutstock.procurementInformation.id },
                  }"
                  >{{ materialOutstock.procurementInformation.id }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'MaterialOutstockView', params: { materialOutstockId: materialOutstock.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'MaterialOutstockEdit', params: { materialOutstockId: materialOutstock.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(materialOutstock)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.materialOutstock.delete.question" data-cy="materialOutstockDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-materialOutstock-heading">{{ t$('ocmmsApp.materialOutstock.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-materialOutstock"
            data-cy="entityConfirmDeleteButton"
            @click="removeMaterialOutstock"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="materialOutstocks?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./material-outstock.component.ts"></script>
