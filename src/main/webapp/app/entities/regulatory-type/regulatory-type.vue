<template>
  <div>
    <h2 id="page-heading" data-cy="RegulatoryTypeHeading">
      <span id="regulatory-type">{{ t$('ocmmsApp.regulatoryType.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.regulatoryType.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'RegulatoryTypeCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-regulatory-type"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.regulatoryType.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && regulatoryTypes?.length === 0">
      <span>{{ t$('ocmmsApp.regulatoryType.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="regulatoryTypes?.length > 0">
      <table class="table table-striped" aria-describedby="regulatoryTypes">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('code')">
              <span>{{ t$('ocmmsApp.regulatoryType.code') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.regulatoryType.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('root')">
              <span>{{ t$('ocmmsApp.regulatoryType.root') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="root"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.regulatoryType.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.regulatoryType.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.regulatoryType.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.regulatoryType.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.regulatoryType.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('parentType.description')">
              <span>{{ t$('ocmmsApp.regulatoryType.parentType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="parentType.description"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="regulatoryType in regulatoryTypes" :key="regulatoryType.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'RegulatoryTypeView', params: { regulatoryTypeId: regulatoryType.id } }">{{
                regulatoryType.id
              }}</router-link>
            </td>
            <td>{{ regulatoryType.code }}</td>
            <td>{{ regulatoryType.description }}</td>
            <td>{{ regulatoryType.root }}</td>
            <td>{{ regulatoryType.memo }}</td>
            <td>{{ regulatoryType.createdBy }}</td>
            <td>{{ formatDateShort(regulatoryType.createdDate) || '' }}</td>
            <td>{{ regulatoryType.lastModifiedBy }}</td>
            <td>{{ formatDateShort(regulatoryType.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="regulatoryType.parentType">
                <router-link :to="{ name: 'RegulatoryTypeView', params: { regulatoryTypeId: regulatoryType.parentType.id } }">{{
                  regulatoryType.parentType.description
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'RegulatoryTypeView', params: { regulatoryTypeId: regulatoryType.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'RegulatoryTypeEdit', params: { regulatoryTypeId: regulatoryType.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(regulatoryType)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.regulatoryType.delete.question" data-cy="regulatoryTypeDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-regulatoryType-heading">{{ t$('ocmmsApp.regulatoryType.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-regulatoryType"
            data-cy="entityConfirmDeleteButton"
            @click="removeRegulatoryType"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="regulatoryTypes?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./regulatory-type.component.ts"></script>
