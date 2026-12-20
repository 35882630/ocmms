<template>
  <div>
    <h2 id="page-heading" data-cy="HotWorkPermitHeading">
      <span id="hot-work-permit">{{ t$('ocmmsApp.hotWorkPermit.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.hotWorkPermit.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'HotWorkPermitCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-hot-work-permit"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.hotWorkPermit.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && hotWorkPermits?.length === 0">
      <span>{{ t$('ocmmsApp.hotWorkPermit.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="hotWorkPermits?.length > 0">
      <table class="table table-striped" aria-describedby="hotWorkPermits">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('activityType')">
              <span>{{ t$('ocmmsApp.hotWorkPermit.activityType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="activityType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('fireWatchRequired')">
              <span>{{ t$('ocmmsApp.hotWorkPermit.fireWatchRequired') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="fireWatchRequired"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('fireWatchName')">
              <span>{{ t$('ocmmsApp.hotWorkPermit.fireWatchName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="fireWatchName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('fireExtinguisherAvailable')">
              <span>{{ t$('ocmmsApp.hotWorkPermit.fireExtinguisherAvailable') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="fireExtinguisherAvailable"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('combustibleMaterialsCleared')">
              <span>{{ t$('ocmmsApp.hotWorkPermit.combustibleMaterialsCleared') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="combustibleMaterialsCleared"
              ></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('gasTestRequired')">
              <span>{{ t$('ocmmsApp.hotWorkPermit.gasTestRequired') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="gasTestRequired"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('gasTestResult')">
              <span>{{ t$('ocmmsApp.hotWorkPermit.gasTestResult') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="gasTestResult"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('fireBlanketUsed')">
              <span>{{ t$('ocmmsApp.hotWorkPermit.fireBlanketUsed') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="fireBlanketUsed"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.hotWorkPermit.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.hotWorkPermit.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.hotWorkPermit.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.hotWorkPermit.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('workPermit.permitNumber')">
              <span>{{ t$('ocmmsApp.hotWorkPermit.workPermit') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="workPermit.permitNumber"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="hotWorkPermit in hotWorkPermits" :key="hotWorkPermit.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'HotWorkPermitView', params: { hotWorkPermitId: hotWorkPermit.id } }">{{
                hotWorkPermit.id
              }}</router-link>
            </td>
            <td>{{ hotWorkPermit.activityType }}</td>
            <td>{{ hotWorkPermit.fireWatchRequired }}</td>
            <td>{{ hotWorkPermit.fireWatchName }}</td>
            <td>{{ hotWorkPermit.fireExtinguisherAvailable }}</td>
            <td>{{ hotWorkPermit.combustibleMaterialsCleared }}</td>
            <td>{{ hotWorkPermit.gasTestRequired }}</td>
            <td>{{ hotWorkPermit.gasTestResult }}</td>
            <td>{{ hotWorkPermit.fireBlanketUsed }}</td>
            <td>{{ hotWorkPermit.createdBy }}</td>
            <td>{{ formatDateShort(hotWorkPermit.createdDate) || '' }}</td>
            <td>{{ hotWorkPermit.lastModifiedBy }}</td>
            <td>{{ formatDateShort(hotWorkPermit.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="hotWorkPermit.workPermit">
                <router-link :to="{ name: 'WorkPermitView', params: { workPermitId: hotWorkPermit.workPermit.id } }">{{
                  hotWorkPermit.workPermit.permitNumber
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'HotWorkPermitView', params: { hotWorkPermitId: hotWorkPermit.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'HotWorkPermitEdit', params: { hotWorkPermitId: hotWorkPermit.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(hotWorkPermit)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.hotWorkPermit.delete.question" data-cy="hotWorkPermitDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-hotWorkPermit-heading">{{ t$('ocmmsApp.hotWorkPermit.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-hotWorkPermit"
            data-cy="entityConfirmDeleteButton"
            @click="removeHotWorkPermit"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="hotWorkPermits?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./hot-work-permit.component.ts"></script>
