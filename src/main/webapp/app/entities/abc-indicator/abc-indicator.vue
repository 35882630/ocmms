<template>
  <div>
    <h2 id="page-heading" data-cy="AbcIndicatorHeading">
      <span id="abc-indicator">{{ t$('ocmmsApp.abcIndicator.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.abcIndicator.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'AbcIndicatorCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-abc-indicator"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.abcIndicator.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && abcIndicators?.length === 0">
      <span>{{ t$('ocmmsApp.abcIndicator.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="abcIndicators?.length > 0">
      <table class="table table-striped" aria-describedby="abcIndicators">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('riskLevel')">
              <span>{{ t$('ocmmsApp.abcIndicator.riskLevel') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="riskLevel"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.abcIndicator.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('status')">
              <span>{{ t$('ocmmsApp.abcIndicator.status') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="status"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('indicator')">
              <span>{{ t$('ocmmsApp.abcIndicator.indicator') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="indicator"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.abcIndicator.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.abcIndicator.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.abcIndicator.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.abcIndicator.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="abcIndicator in abcIndicators" :key="abcIndicator.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'AbcIndicatorView', params: { abcIndicatorId: abcIndicator.id } }">{{
                abcIndicator.id
              }}</router-link>
            </td>
            <td>{{ abcIndicator.riskLevel }}</td>
            <td>{{ abcIndicator.description }}</td>
            <td>{{ abcIndicator.status }}</td>
            <td>{{ abcIndicator.indicator }}</td>
            <td>{{ abcIndicator.createdBy }}</td>
            <td>{{ formatDateShort(abcIndicator.createdDate) || '' }}</td>
            <td>{{ abcIndicator.lastModifiedBy }}</td>
            <td>{{ formatDateShort(abcIndicator.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'AbcIndicatorView', params: { abcIndicatorId: abcIndicator.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'AbcIndicatorEdit', params: { abcIndicatorId: abcIndicator.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(abcIndicator)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.abcIndicator.delete.question" data-cy="abcIndicatorDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-abcIndicator-heading">{{ t$('ocmmsApp.abcIndicator.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-abcIndicator"
            data-cy="entityConfirmDeleteButton"
            @click="removeAbcIndicator"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="abcIndicators?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./abc-indicator.component.ts"></script>
