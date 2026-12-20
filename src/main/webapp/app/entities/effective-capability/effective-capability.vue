<template>
  <div>
    <h2 id="page-heading" data-cy="EffectiveCapabilityHeading">
      <span id="effective-capability">{{ t$('ocmmsApp.effectiveCapability.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.effectiveCapability.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'EffectiveCapabilityCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-effective-capability"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.effectiveCapability.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && effectiveCapabilities?.length === 0">
      <span>{{ t$('ocmmsApp.effectiveCapability.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="effectiveCapabilities?.length > 0">
      <table class="table table-striped" aria-describedby="effectiveCapabilities">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dataRecordTime')">
              <span>{{ t$('ocmmsApp.effectiveCapability.dataRecordTime') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="dataRecordTime"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('resultValue')">
              <span>{{ t$('ocmmsApp.effectiveCapability.resultValue') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="resultValue"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.effectiveCapability.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.effectiveCapability.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.effectiveCapability.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.effectiveCapability.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.effectiveCapability.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('uom.measurement')">
              <span>{{ t$('ocmmsApp.effectiveCapability.uom') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="uom.measurement"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dashboardSubTopic.subTopic')">
              <span>{{ t$('ocmmsApp.effectiveCapability.dashboardSubTopic') }}</span>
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
          <tr v-for="effectiveCapability in effectiveCapabilities" :key="effectiveCapability.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'EffectiveCapabilityView', params: { effectiveCapabilityId: effectiveCapability.id } }">{{
                effectiveCapability.id
              }}</router-link>
            </td>
            <td>{{ formatDateShort(effectiveCapability.dataRecordTime) || '' }}</td>
            <td>{{ effectiveCapability.resultValue }}</td>
            <td>{{ effectiveCapability.memo }}</td>
            <td>{{ effectiveCapability.createdBy }}</td>
            <td>{{ formatDateShort(effectiveCapability.createdDate) || '' }}</td>
            <td>{{ effectiveCapability.lastModifiedBy }}</td>
            <td>{{ formatDateShort(effectiveCapability.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="effectiveCapability.uom">
                <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: effectiveCapability.uom.id } }">{{
                  effectiveCapability.uom.measurement
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="effectiveCapability.dashboardSubTopic">
                <router-link
                  :to="{ name: 'DashboardSubTopicView', params: { dashboardSubTopicId: effectiveCapability.dashboardSubTopic.id } }"
                  >{{ effectiveCapability.dashboardSubTopic.subTopic }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'EffectiveCapabilityView', params: { effectiveCapabilityId: effectiveCapability.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'EffectiveCapabilityEdit', params: { effectiveCapabilityId: effectiveCapability.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(effectiveCapability)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.effectiveCapability.delete.question" data-cy="effectiveCapabilityDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-effectiveCapability-heading">{{ t$('ocmmsApp.effectiveCapability.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-effectiveCapability"
            data-cy="entityConfirmDeleteButton"
            @click="removeEffectiveCapability"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="effectiveCapabilities?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./effective-capability.component.ts"></script>
