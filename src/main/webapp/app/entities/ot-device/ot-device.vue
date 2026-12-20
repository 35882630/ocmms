<template>
  <div>
    <h2 id="page-heading" data-cy="OtDeviceHeading">
      <span id="ot-device">{{ t$('ocmmsApp.otDevice.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.otDevice.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'OtDeviceCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-ot-device"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.otDevice.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && otDevices?.length === 0">
      <span>{{ t$('ocmmsApp.otDevice.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="otDevices?.length > 0">
      <table class="table table-striped" aria-describedby="otDevices">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.otDevice.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('name')">
              <span>{{ t$('ocmmsApp.otDevice.name') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="name"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ipAddress')">
              <span>{{ t$('ocmmsApp.otDevice.ipAddress') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="ipAddress"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.otDevice.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('model')">
              <span>{{ t$('ocmmsApp.otDevice.model') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="model"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('location')">
              <span>{{ t$('ocmmsApp.otDevice.location') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="location"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('subnetMask')">
              <span>{{ t$('ocmmsApp.otDevice.subnetMask') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="subnetMask"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('userName')">
              <span>{{ t$('ocmmsApp.otDevice.userName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="userName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('password')">
              <span>{{ t$('ocmmsApp.otDevice.password') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="password"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.otDevice.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.otDevice.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.otDevice.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.otDevice.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="otDevice in otDevices" :key="otDevice.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'OtDeviceView', params: { otDeviceId: otDevice.id } }">{{ otDevice.id }}</router-link>
            </td>
            <td>{{ otDevice.description }}</td>
            <td>{{ otDevice.name }}</td>
            <td>{{ otDevice.ipAddress }}</td>
            <td>{{ otDevice.memo }}</td>
            <td>{{ otDevice.model }}</td>
            <td>{{ otDevice.location }}</td>
            <td>{{ otDevice.subnetMask }}</td>
            <td>{{ otDevice.userName }}</td>
            <td>{{ otDevice.password }}</td>
            <td>{{ otDevice.createdBy }}</td>
            <td>{{ formatDateShort(otDevice.createdDate) || '' }}</td>
            <td>{{ otDevice.lastModifiedBy }}</td>
            <td>{{ formatDateShort(otDevice.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'OtDeviceView', params: { otDeviceId: otDevice.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'OtDeviceEdit', params: { otDeviceId: otDevice.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(otDevice)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.otDevice.delete.question" data-cy="otDeviceDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-otDevice-heading">{{ t$('ocmmsApp.otDevice.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-otDevice"
            data-cy="entityConfirmDeleteButton"
            @click="removeOtDevice"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="otDevices?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./ot-device.component.ts"></script>
