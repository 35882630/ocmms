<template>
  <div>
    <h2 id="page-heading" data-cy="AccessControlDoorHeading">
      <span id="access-control-door">{{ t$('ocmmsApp.accessControlDoor.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.accessControlDoor.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'AccessControlDoorCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-access-control-door"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.accessControlDoor.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && accessControlDoors?.length === 0">
      <span>{{ t$('ocmmsApp.accessControlDoor.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="accessControlDoors?.length > 0">
      <table class="table table-striped" aria-describedby="accessControlDoors">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('doorIndexCode')">
              <span>{{ t$('ocmmsApp.accessControlDoor.doorIndexCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="doorIndexCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('doorName')">
              <span>{{ t$('ocmmsApp.accessControlDoor.doorName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="doorName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.accessControlDoor.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.accessControlDoor.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('functionType')">
              <span>{{ t$('ocmmsApp.accessControlDoor.functionType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="functionType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('inAndOutType')">
              <span>{{ t$('ocmmsApp.accessControlDoor.inAndOutType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="inAndOutType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.accessControlDoor.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.accessControlDoor.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.accessControlDoor.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.accessControlDoor.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="accessControlDoor in accessControlDoors" :key="accessControlDoor.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'AccessControlDoorView', params: { accessControlDoorId: accessControlDoor.id } }">{{
                accessControlDoor.id
              }}</router-link>
            </td>
            <td>{{ accessControlDoor.doorIndexCode }}</td>
            <td>{{ accessControlDoor.doorName }}</td>
            <td>{{ accessControlDoor.memo }}</td>
            <td>{{ accessControlDoor.description }}</td>
            <td>{{ t$('ocmmsApp.DoorFunctionType.' + accessControlDoor.functionType) }}</td>
            <td>{{ accessControlDoor.inAndOutType }}</td>
            <td>{{ accessControlDoor.createdBy }}</td>
            <td>{{ formatDateShort(accessControlDoor.createdDate) || '' }}</td>
            <td>{{ accessControlDoor.lastModifiedBy }}</td>
            <td>{{ formatDateShort(accessControlDoor.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'AccessControlDoorView', params: { accessControlDoorId: accessControlDoor.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'AccessControlDoorEdit', params: { accessControlDoorId: accessControlDoor.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(accessControlDoor)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.accessControlDoor.delete.question" data-cy="accessControlDoorDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-accessControlDoor-heading">{{ t$('ocmmsApp.accessControlDoor.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-accessControlDoor"
            data-cy="entityConfirmDeleteButton"
            @click="removeAccessControlDoor"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="accessControlDoors?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./access-control-door.component.ts"></script>
