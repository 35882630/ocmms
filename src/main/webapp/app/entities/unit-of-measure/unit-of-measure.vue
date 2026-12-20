<template>
  <div>
    <h2 id="page-heading" data-cy="UnitOfMeasureHeading">
      <span id="unit-of-measure">{{ t$('ocmmsApp.unitOfMeasure.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.unitOfMeasure.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'UnitOfMeasureCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-unit-of-measure"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.unitOfMeasure.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && unitOfMeasures?.length === 0">
      <span>{{ t$('ocmmsApp.unitOfMeasure.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="unitOfMeasures?.length > 0">
      <table class="table table-striped" aria-describedby="unitOfMeasures">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('symbol')">
              <span>{{ t$('ocmmsApp.unitOfMeasure.symbol') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="symbol"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('unit')">
              <span>{{ t$('ocmmsApp.unitOfMeasure.unit') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="unit"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('system')">
              <span>{{ t$('ocmmsApp.unitOfMeasure.system') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="system"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('type')">
              <span>{{ t$('ocmmsApp.unitOfMeasure.type') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="type"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.unitOfMeasure.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('measurement')">
              <span>{{ t$('ocmmsApp.unitOfMeasure.measurement') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="measurement"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.unitOfMeasure.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.unitOfMeasure.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.unitOfMeasure.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.unitOfMeasure.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="unitOfMeasure in unitOfMeasures" :key="unitOfMeasure.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: unitOfMeasure.id } }">{{
                unitOfMeasure.id
              }}</router-link>
            </td>
            <td>{{ unitOfMeasure.symbol }}</td>
            <td>{{ unitOfMeasure.unit }}</td>
            <td>{{ unitOfMeasure.system }}</td>
            <td>{{ unitOfMeasure.type }}</td>
            <td>{{ unitOfMeasure.description }}</td>
            <td>{{ unitOfMeasure.measurement }}</td>
            <td>{{ unitOfMeasure.createdBy }}</td>
            <td>{{ formatDateShort(unitOfMeasure.createdDate) || '' }}</td>
            <td>{{ unitOfMeasure.lastModifiedBy }}</td>
            <td>{{ formatDateShort(unitOfMeasure.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: unitOfMeasure.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'UnitOfMeasureEdit', params: { unitOfMeasureId: unitOfMeasure.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(unitOfMeasure)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.unitOfMeasure.delete.question" data-cy="unitOfMeasureDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-unitOfMeasure-heading">{{ t$('ocmmsApp.unitOfMeasure.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-unitOfMeasure"
            data-cy="entityConfirmDeleteButton"
            @click="removeUnitOfMeasure"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="unitOfMeasures?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./unit-of-measure.component.ts"></script>
