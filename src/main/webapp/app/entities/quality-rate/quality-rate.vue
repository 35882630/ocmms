<template>
  <div>
    <h2 id="page-heading" data-cy="QualityRateHeading">
      <span id="quality-rate">{{ t$('ocmmsApp.qualityRate.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.qualityRate.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'QualityRateCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-quality-rate"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.qualityRate.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && qualityRates?.length === 0">
      <span>{{ t$('ocmmsApp.qualityRate.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="qualityRates?.length > 0">
      <table class="table table-striped" aria-describedby="qualityRates">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dataRecordTime')">
              <span>{{ t$('ocmmsApp.qualityRate.dataRecordTime') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="dataRecordTime"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('resultValue')">
              <span>{{ t$('ocmmsApp.qualityRate.resultValue') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="resultValue"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.qualityRate.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.qualityRate.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.qualityRate.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.qualityRate.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.qualityRate.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('uom.measurement')">
              <span>{{ t$('ocmmsApp.qualityRate.uom') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="uom.measurement"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dashboardSubTopic.subTopic')">
              <span>{{ t$('ocmmsApp.qualityRate.dashboardSubTopic') }}</span>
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
          <tr v-for="qualityRate in qualityRates" :key="qualityRate.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'QualityRateView', params: { qualityRateId: qualityRate.id } }">{{ qualityRate.id }}</router-link>
            </td>
            <td>{{ formatDateShort(qualityRate.dataRecordTime) || '' }}</td>
            <td>{{ qualityRate.resultValue }}</td>
            <td>{{ qualityRate.memo }}</td>
            <td>{{ qualityRate.createdBy }}</td>
            <td>{{ formatDateShort(qualityRate.createdDate) || '' }}</td>
            <td>{{ qualityRate.lastModifiedBy }}</td>
            <td>{{ formatDateShort(qualityRate.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="qualityRate.uom">
                <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: qualityRate.uom.id } }">{{
                  qualityRate.uom.measurement
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="qualityRate.dashboardSubTopic">
                <router-link :to="{ name: 'DashboardSubTopicView', params: { dashboardSubTopicId: qualityRate.dashboardSubTopic.id } }">{{
                  qualityRate.dashboardSubTopic.subTopic
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'QualityRateView', params: { qualityRateId: qualityRate.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'QualityRateEdit', params: { qualityRateId: qualityRate.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(qualityRate)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.qualityRate.delete.question" data-cy="qualityRateDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-qualityRate-heading">{{ t$('ocmmsApp.qualityRate.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-qualityRate"
            data-cy="entityConfirmDeleteButton"
            @click="removeQualityRate"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="qualityRates?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./quality-rate.component.ts"></script>
