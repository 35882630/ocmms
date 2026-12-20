<template>
  <div>
    <h2 id="page-heading" data-cy="InspectionStandardHeading">
      <span id="inspection-standard">{{ t$('ocmmsApp.inspectionStandard.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.inspectionStandard.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'InspectionStandardCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-inspection-standard"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.inspectionStandard.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && inspectionStandards?.length === 0">
      <span>{{ t$('ocmmsApp.inspectionStandard.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="inspectionStandards?.length > 0">
      <table class="table table-striped" aria-describedby="inspectionStandards">
        <thead>
          <tr>
            <th scope="col">
              <span>{{ t$('global.field.id') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandard.standardCode') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandard.name') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandard.version') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandard.status') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandard.description') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandard.frequencyValue') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandard.frequencyUnit') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandard.validFrom') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandard.validTo') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandard.approvedAt') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandard.notes') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandard.createdBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandard.createdDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandard.lastModifiedBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.inspectionStandard.lastModifiedDate') }}</span>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="inspectionStandard in inspectionStandards" :key="inspectionStandard.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'InspectionStandardView', params: { inspectionStandardId: inspectionStandard.id } }">{{
                inspectionStandard.id
              }}</router-link>
            </td>
            <td>{{ inspectionStandard.standardCode }}</td>
            <td>{{ inspectionStandard.name }}</td>
            <td>{{ inspectionStandard.version }}</td>
            <td>{{ t$('ocmmsApp.MaintenanceStandardStatus.' + inspectionStandard.status) }}</td>
            <td>{{ inspectionStandard.description }}</td>
            <td>{{ inspectionStandard.frequencyValue }}</td>
            <td>{{ t$('ocmmsApp.MaintenanceIntervalUnit.' + inspectionStandard.frequencyUnit) }}</td>
            <td>{{ inspectionStandard.validFrom }}</td>
            <td>{{ inspectionStandard.validTo }}</td>
            <td>{{ formatDateShort(inspectionStandard.approvedAt) || '' }}</td>
            <td>{{ inspectionStandard.notes }}</td>
            <td>{{ inspectionStandard.createdBy }}</td>
            <td>{{ formatDateShort(inspectionStandard.createdDate) || '' }}</td>
            <td>{{ inspectionStandard.lastModifiedBy }}</td>
            <td>{{ formatDateShort(inspectionStandard.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'InspectionStandardView', params: { inspectionStandardId: inspectionStandard.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'InspectionStandardEdit', params: { inspectionStandardId: inspectionStandard.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(inspectionStandard)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.inspectionStandard.delete.question" data-cy="inspectionStandardDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-inspectionStandard-heading">{{ t$('ocmmsApp.inspectionStandard.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-inspectionStandard"
            data-cy="entityConfirmDeleteButton"
            @click="removeInspectionStandard"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
  </div>
</template>

<script lang="ts" src="./inspection-standard.component.ts"></script>
