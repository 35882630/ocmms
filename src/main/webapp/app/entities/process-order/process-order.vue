<template>
  <div>
    <h2 id="page-heading" data-cy="ProcessOrderHeading">
      <span id="process-order">{{ t$('ocmmsApp.processOrder.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.processOrder.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ProcessOrderCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-process-order"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.processOrder.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && processOrders?.length === 0">
      <span>{{ t$('ocmmsApp.processOrder.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="processOrders?.length > 0">
      <table class="table table-striped" aria-describedby="processOrders">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('processOrder')">
              <span>{{ t$('ocmmsApp.processOrder.processOrder') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="processOrder"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('recipeGroup')">
              <span>{{ t$('ocmmsApp.processOrder.recipeGroup') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="recipeGroup"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('recipeGroupDesc')">
              <span>{{ t$('ocmmsApp.processOrder.recipeGroupDesc') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="recipeGroupDesc"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('productMaterial')">
              <span>{{ t$('ocmmsApp.processOrder.productMaterial') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="productMaterial"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('productMaterialDesc')">
              <span>{{ t$('ocmmsApp.processOrder.productMaterialDesc') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="productMaterialDesc"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('productBatch')">
              <span>{{ t$('ocmmsApp.processOrder.productBatch') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="productBatch"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('grade')">
              <span>{{ t$('ocmmsApp.processOrder.grade') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="grade"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('color')">
              <span>{{ t$('ocmmsApp.processOrder.color') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="color"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('mrpController')">
              <span>{{ t$('ocmmsApp.processOrder.mrpController') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="mrpController"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('quantity')">
              <span>{{ t$('ocmmsApp.processOrder.quantity') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="quantity"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('trademark')">
              <span>{{ t$('ocmmsApp.processOrder.trademark') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="trademark"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.processOrder.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.processOrder.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.processOrder.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.processOrder.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.processOrder.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('unitOfMeasure.measurement')">
              <span>{{ t$('ocmmsApp.processOrder.unitOfMeasure') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="unitOfMeasure.measurement"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('customer.orgName')">
              <span>{{ t$('ocmmsApp.processOrder.customer') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="customer.orgName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('productLabelTemplate.code')">
              <span>{{ t$('ocmmsApp.processOrder.productLabelTemplate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="productLabelTemplate.code"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="processOrder in processOrders" :key="processOrder.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ProcessOrderView', params: { processOrderId: processOrder.id } }">{{
                processOrder.id
              }}</router-link>
            </td>
            <td>{{ processOrder.processOrder }}</td>
            <td>{{ processOrder.recipeGroup }}</td>
            <td>{{ processOrder.recipeGroupDesc }}</td>
            <td>{{ processOrder.productMaterial }}</td>
            <td>{{ processOrder.productMaterialDesc }}</td>
            <td>{{ processOrder.productBatch }}</td>
            <td>{{ processOrder.grade }}</td>
            <td>{{ processOrder.color }}</td>
            <td>{{ processOrder.mrpController }}</td>
            <td>{{ processOrder.quantity }}</td>
            <td>{{ processOrder.trademark }}</td>
            <td>{{ processOrder.memo }}</td>
            <td>{{ processOrder.createdBy }}</td>
            <td>{{ formatDateShort(processOrder.createdDate) || '' }}</td>
            <td>{{ processOrder.lastModifiedBy }}</td>
            <td>{{ formatDateShort(processOrder.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="processOrder.unitOfMeasure">
                <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: processOrder.unitOfMeasure.id } }">{{
                  processOrder.unitOfMeasure.measurement
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="processOrder.customer">
                <router-link :to="{ name: 'OrganizationView', params: { organizationId: processOrder.customer.id } }">{{
                  processOrder.customer.orgName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="processOrder.productLabelTemplate">
                <router-link
                  :to="{ name: 'ProductLabelTemplateView', params: { productLabelTemplateId: processOrder.productLabelTemplate.id } }"
                  >{{ processOrder.productLabelTemplate.code }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'ProcessOrderView', params: { processOrderId: processOrder.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'ProcessOrderEdit', params: { processOrderId: processOrder.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(processOrder)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.processOrder.delete.question" data-cy="processOrderDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-processOrder-heading">{{ t$('ocmmsApp.processOrder.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-processOrder"
            data-cy="entityConfirmDeleteButton"
            @click="removeProcessOrder"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="processOrders?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./process-order.component.ts"></script>
