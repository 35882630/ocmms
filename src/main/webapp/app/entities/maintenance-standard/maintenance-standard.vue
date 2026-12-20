<template>
  <div>
    <h2 id="page-heading" data-cy="MaintenanceStandardHeading">
      <span id="maintenance-standard">{{ t$('ocmmsApp.maintenanceStandard.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.maintenanceStandard.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'MaintenanceStandardCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-maintenance-standard"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.maintenanceStandard.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && maintenanceStandards?.length === 0">
      <span>{{ t$('ocmmsApp.maintenanceStandard.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="maintenanceStandards?.length > 0">
      <table class="table table-striped" aria-describedby="maintenanceStandards">
        <thead>
          <tr>
            <th scope="col">
              <span>{{ t$('global.field.id') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandard.standardCode') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandard.name') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandard.version') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandard.strategy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandard.status') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandard.description') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandard.intervalValue') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandard.intervalUnit') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandard.recommendedAction') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandard.validFrom') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandard.validTo') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandard.approvedAt') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandard.notes') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandard.createdBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandard.createdDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandard.lastModifiedBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceStandard.lastModifiedDate') }}</span>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="maintenanceStandard in maintenanceStandards" :key="maintenanceStandard.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'MaintenanceStandardView', params: { maintenanceStandardId: maintenanceStandard.id } }">{{
                maintenanceStandard.id
              }}</router-link>
            </td>
            <td>{{ maintenanceStandard.standardCode }}</td>
            <td>{{ maintenanceStandard.name }}</td>
            <td>{{ maintenanceStandard.version }}</td>
            <td>{{ t$('ocmmsApp.MaintenanceStrategy.' + maintenanceStandard.strategy) }}</td>
            <td>{{ t$('ocmmsApp.MaintenanceStandardStatus.' + maintenanceStandard.status) }}</td>
            <td>{{ maintenanceStandard.description }}</td>
            <td>{{ maintenanceStandard.intervalValue }}</td>
            <td>{{ t$('ocmmsApp.MaintenanceIntervalUnit.' + maintenanceStandard.intervalUnit) }}</td>
            <td>{{ maintenanceStandard.recommendedAction }}</td>
            <td>{{ maintenanceStandard.validFrom }}</td>
            <td>{{ maintenanceStandard.validTo }}</td>
            <td>{{ formatDateShort(maintenanceStandard.approvedAt) || '' }}</td>
            <td>{{ maintenanceStandard.notes }}</td>
            <td>{{ maintenanceStandard.createdBy }}</td>
            <td>{{ formatDateShort(maintenanceStandard.createdDate) || '' }}</td>
            <td>{{ maintenanceStandard.lastModifiedBy }}</td>
            <td>{{ formatDateShort(maintenanceStandard.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'MaintenanceStandardView', params: { maintenanceStandardId: maintenanceStandard.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'MaintenanceStandardEdit', params: { maintenanceStandardId: maintenanceStandard.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(maintenanceStandard)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.maintenanceStandard.delete.question" data-cy="maintenanceStandardDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-maintenanceStandard-heading">{{ t$('ocmmsApp.maintenanceStandard.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-maintenanceStandard"
            data-cy="entityConfirmDeleteButton"
            @click="removeMaintenanceStandard"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
  </div>
</template>

<script lang="ts" src="./maintenance-standard.component.ts"></script>
