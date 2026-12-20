<template>
  <div>
    <h2 id="page-heading" data-cy="ProductLabelTemplateHeading">
      <span id="product-label-template">{{ t$('ocmmsApp.productLabelTemplate.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.productLabelTemplate.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ProductLabelTemplateCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-product-label-template"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.productLabelTemplate.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && productLabelTemplates?.length === 0">
      <span>{{ t$('ocmmsApp.productLabelTemplate.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="productLabelTemplates?.length > 0">
      <table class="table table-striped" aria-describedby="productLabelTemplates">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('labelTextFirstLine')">
              <span>{{ t$('ocmmsApp.productLabelTemplate.labelTextFirstLine') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="labelTextFirstLine"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('labelTextSecondLine')">
              <span>{{ t$('ocmmsApp.productLabelTemplate.labelTextSecondLine') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="labelTextSecondLine"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('labelBarcodeText')">
              <span>{{ t$('ocmmsApp.productLabelTemplate.labelBarcodeText') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="labelBarcodeText"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('labelDesc')">
              <span>{{ t$('ocmmsApp.productLabelTemplate.labelDesc') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="labelDesc"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('code')">
              <span>{{ t$('ocmmsApp.productLabelTemplate.code') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.productLabelTemplate.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.productLabelTemplate.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.productLabelTemplate.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.productLabelTemplate.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.productLabelTemplate.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('developedBy.fullName')">
              <span>{{ t$('ocmmsApp.productLabelTemplate.developedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="developedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('approvedBy.fullName')">
              <span>{{ t$('ocmmsApp.productLabelTemplate.approvedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="approvedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('organization.orgName')">
              <span>{{ t$('ocmmsApp.productLabelTemplate.organization') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="organization.orgName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="productLabelTemplate in productLabelTemplates" :key="productLabelTemplate.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ProductLabelTemplateView', params: { productLabelTemplateId: productLabelTemplate.id } }">{{
                productLabelTemplate.id
              }}</router-link>
            </td>
            <td>{{ productLabelTemplate.labelTextFirstLine }}</td>
            <td>{{ productLabelTemplate.labelTextSecondLine }}</td>
            <td>{{ productLabelTemplate.labelBarcodeText }}</td>
            <td>{{ productLabelTemplate.labelDesc }}</td>
            <td>{{ productLabelTemplate.code }}</td>
            <td>{{ productLabelTemplate.memo }}</td>
            <td>{{ productLabelTemplate.createdBy }}</td>
            <td>{{ formatDateShort(productLabelTemplate.createdDate) || '' }}</td>
            <td>{{ productLabelTemplate.lastModifiedBy }}</td>
            <td>{{ formatDateShort(productLabelTemplate.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="productLabelTemplate.developedBy">
                <router-link
                  :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: productLabelTemplate.developedBy.id } }"
                  >{{ productLabelTemplate.developedBy.fullName }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="productLabelTemplate.approvedBy">
                <router-link
                  :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: productLabelTemplate.approvedBy.id } }"
                  >{{ productLabelTemplate.approvedBy.fullName }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="productLabelTemplate.organization">
                <router-link :to="{ name: 'OrganizationView', params: { organizationId: productLabelTemplate.organization.id } }">{{
                  productLabelTemplate.organization.orgName
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'ProductLabelTemplateView', params: { productLabelTemplateId: productLabelTemplate.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'ProductLabelTemplateEdit', params: { productLabelTemplateId: productLabelTemplate.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(productLabelTemplate)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.productLabelTemplate.delete.question" data-cy="productLabelTemplateDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-productLabelTemplate-heading">{{ t$('ocmmsApp.productLabelTemplate.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-productLabelTemplate"
            data-cy="entityConfirmDeleteButton"
            @click="removeProductLabelTemplate"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="productLabelTemplates?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./product-label-template.component.ts"></script>
