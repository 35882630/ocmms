<template>
  <div>
    <h2 id="page-heading" data-cy="MenuItemHeading">
      <span id="menu-item">{{ t$('ocmmsApp.menuItem.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.menuItem.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'MenuItemCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-menu-item"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.menuItem.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && menuItems?.length === 0">
      <span>{{ t$('ocmmsApp.menuItem.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="menuItems?.length > 0">
      <table class="table table-striped" aria-describedby="menuItems">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('path')">
              <span>{{ t$('ocmmsApp.menuItem.path') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="path"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('labelKey')">
              <span>{{ t$('ocmmsApp.menuItem.labelKey') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="labelKey"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('authorities')">
              <span>{{ t$('ocmmsApp.menuItem.authorities') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="authorities"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('displayOrder')">
              <span>{{ t$('ocmmsApp.menuItem.displayOrder') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="displayOrder"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('newWindow')">
              <span>{{ t$('ocmmsApp.menuItem.newWindow') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="newWindow"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('active')">
              <span>{{ t$('ocmmsApp.menuItem.active') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="active"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('code')">
              <span>{{ t$('ocmmsApp.menuItem.code') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.menuItem.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.menuItem.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.menuItem.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.menuItem.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('menuItem.code')">
              <span>{{ t$('ocmmsApp.menuItem.menuItem') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="menuItem.code"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="menuItem in menuItems" :key="menuItem.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'MenuItemView', params: { menuItemId: menuItem.id } }">{{ menuItem.id }}</router-link>
            </td>
            <td>{{ menuItem.path }}</td>
            <td>{{ menuItem.labelKey }}</td>
            <td>{{ menuItem.authorities }}</td>
            <td>{{ menuItem.displayOrder }}</td>
            <td>{{ menuItem.newWindow }}</td>
            <td>{{ menuItem.active }}</td>
            <td>{{ menuItem.code }}</td>
            <td>{{ menuItem.createdBy }}</td>
            <td>{{ formatDateShort(menuItem.createdDate) || '' }}</td>
            <td>{{ menuItem.lastModifiedBy }}</td>
            <td>{{ formatDateShort(menuItem.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="menuItem.menuItem">
                <router-link :to="{ name: 'MenuItemView', params: { menuItemId: menuItem.menuItem.id } }">{{
                  menuItem.menuItem.code
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'MenuItemView', params: { menuItemId: menuItem.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'MenuItemEdit', params: { menuItemId: menuItem.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(menuItem)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.menuItem.delete.question" data-cy="menuItemDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-menuItem-heading">{{ t$('ocmmsApp.menuItem.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-menuItem"
            data-cy="entityConfirmDeleteButton"
            @click="removeMenuItem"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="menuItems?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./menu-item.component.ts"></script>
