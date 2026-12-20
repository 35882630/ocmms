<template>
  <div>
    <h2 id="page-heading" data-cy="TotalFinishedGoodsHeading">
      <span id="total-finished-goods">{{ t$('ocmmsApp.totalFinishedGoods.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.totalFinishedGoods.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'TotalFinishedGoodsCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-total-finished-goods"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.totalFinishedGoods.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && totalFinishedGoodses?.length === 0">
      <span>{{ t$('ocmmsApp.totalFinishedGoods.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="totalFinishedGoodses?.length > 0">
      <table class="table table-striped" aria-describedby="totalFinishedGoodses">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dataRecordTime')">
              <span>{{ t$('ocmmsApp.totalFinishedGoods.dataRecordTime') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="dataRecordTime"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('resultValue')">
              <span>{{ t$('ocmmsApp.totalFinishedGoods.resultValue') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="resultValue"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.totalFinishedGoods.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.totalFinishedGoods.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.totalFinishedGoods.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.totalFinishedGoods.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.totalFinishedGoods.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('uom.measurement')">
              <span>{{ t$('ocmmsApp.totalFinishedGoods.uom') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="uom.measurement"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dashboardSubTopic.subTopic')">
              <span>{{ t$('ocmmsApp.totalFinishedGoods.dashboardSubTopic') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="dashboardSubTopic.subTopic"
              ></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="totalFinishedGoods in totalFinishedGoodses" :key="totalFinishedGoods.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'TotalFinishedGoodsView', params: { totalFinishedGoodsId: totalFinishedGoods.id } }">{{
                totalFinishedGoods.id
              }}</router-link>
            </td>
            <td>{{ formatDateShort(totalFinishedGoods.dataRecordTime) || '' }}</td>
            <td>{{ totalFinishedGoods.resultValue }}</td>
            <td>{{ totalFinishedGoods.memo }}</td>
            <td>{{ totalFinishedGoods.createdBy }}</td>
            <td>{{ formatDateShort(totalFinishedGoods.createdDate) || '' }}</td>
            <td>{{ totalFinishedGoods.lastModifiedBy }}</td>
            <td>{{ formatDateShort(totalFinishedGoods.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="totalFinishedGoods.uom">
                <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: totalFinishedGoods.uom.id } }">{{
                  totalFinishedGoods.uom.measurement
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="totalFinishedGoods.dashboardSubTopic">
                <router-link
                  :to="{ name: 'DashboardSubTopicView', params: { dashboardSubTopicId: totalFinishedGoods.dashboardSubTopic.id } }"
                  >{{ totalFinishedGoods.dashboardSubTopic.subTopic }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'TotalFinishedGoodsView', params: { totalFinishedGoodsId: totalFinishedGoods.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'TotalFinishedGoodsEdit', params: { totalFinishedGoodsId: totalFinishedGoods.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(totalFinishedGoods)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.totalFinishedGoods.delete.question" data-cy="totalFinishedGoodsDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-totalFinishedGoods-heading">{{ t$('ocmmsApp.totalFinishedGoods.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-totalFinishedGoods"
            data-cy="entityConfirmDeleteButton"
            @click="removeTotalFinishedGoods"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="totalFinishedGoodses?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./total-finished-goods.component.ts"></script>
