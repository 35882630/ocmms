<template>
  <div>
    <h2 id="page-heading" data-cy="OnSiteHeadCountHeading">
      <span id="on-site-head-count">{{ t$('ocmmsApp.onSiteHeadCount.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.onSiteHeadCount.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'OnSiteHeadCountCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-on-site-head-count"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.onSiteHeadCount.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && onSiteHeadCounts?.length === 0">
      <span>{{ t$('ocmmsApp.onSiteHeadCount.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="onSiteHeadCounts?.length > 0">
      <table class="table table-striped" aria-describedby="onSiteHeadCounts">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('orgIndexCode')">
              <span>{{ t$('ocmmsApp.onSiteHeadCount.orgIndexCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="orgIndexCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('orgGroupName')">
              <span>{{ t$('ocmmsApp.onSiteHeadCount.orgGroupName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="orgGroupName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('orgName')">
              <span>{{ t$('ocmmsApp.onSiteHeadCount.orgName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="orgName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('personType')">
              <span>{{ t$('ocmmsApp.onSiteHeadCount.personType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="personType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('orgCount')">
              <span>{{ t$('ocmmsApp.onSiteHeadCount.orgCount') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="orgCount"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.onSiteHeadCount.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.onSiteHeadCount.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.onSiteHeadCount.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.onSiteHeadCount.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.onSiteHeadCount.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="onSiteHeadCount in onSiteHeadCounts" :key="onSiteHeadCount.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'OnSiteHeadCountView', params: { onSiteHeadCountId: onSiteHeadCount.id } }">{{
                onSiteHeadCount.id
              }}</router-link>
            </td>
            <td>{{ onSiteHeadCount.orgIndexCode }}</td>
            <td>{{ onSiteHeadCount.orgGroupName }}</td>
            <td>{{ onSiteHeadCount.orgName }}</td>
            <td>{{ t$('ocmmsApp.PersonType.' + onSiteHeadCount.personType) }}</td>
            <td>{{ onSiteHeadCount.orgCount }}</td>
            <td>{{ onSiteHeadCount.memo }}</td>
            <td>{{ onSiteHeadCount.createdBy }}</td>
            <td>{{ formatDateShort(onSiteHeadCount.createdDate) || '' }}</td>
            <td>{{ onSiteHeadCount.lastModifiedBy }}</td>
            <td>{{ formatDateShort(onSiteHeadCount.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'OnSiteHeadCountView', params: { onSiteHeadCountId: onSiteHeadCount.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'OnSiteHeadCountEdit', params: { onSiteHeadCountId: onSiteHeadCount.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(onSiteHeadCount)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.onSiteHeadCount.delete.question" data-cy="onSiteHeadCountDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-onSiteHeadCount-heading">{{ t$('ocmmsApp.onSiteHeadCount.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-onSiteHeadCount"
            data-cy="entityConfirmDeleteButton"
            @click="removeOnSiteHeadCount"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="onSiteHeadCounts?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./on-site-head-count.component.ts"></script>
