<template>
  <div>
    <h2 id="page-heading" data-cy="OverhaulStandardHeading">
      <span id="overhaul-standard">{{ t$('ocmmsApp.overhaulStandard.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.overhaulStandard.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'OverhaulStandardCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-overhaul-standard"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.overhaulStandard.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && overhaulStandards?.length === 0">
      <span>{{ t$('ocmmsApp.overhaulStandard.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="overhaulStandards?.length > 0">
      <table class="table table-striped" aria-describedby="overhaulStandards">
        <thead>
          <tr>
            <th scope="col">
              <span>{{ t$('global.field.id') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandard.standardCode') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandard.name') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandard.version') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandard.status') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandard.scope') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandard.acceptanceCriteria') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandard.safetyRequirements') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandard.estimatedDurationHours') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandard.validFrom') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandard.validTo') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandard.approvedAt') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandard.notes') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandard.createdBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandard.createdDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandard.lastModifiedBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandard.lastModifiedDate') }}</span>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="overhaulStandard in overhaulStandards" :key="overhaulStandard.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'OverhaulStandardView', params: { overhaulStandardId: overhaulStandard.id } }">{{
                overhaulStandard.id
              }}</router-link>
            </td>
            <td>{{ overhaulStandard.standardCode }}</td>
            <td>{{ overhaulStandard.name }}</td>
            <td>{{ overhaulStandard.version }}</td>
            <td>{{ t$('ocmmsApp.MaintenanceStandardStatus.' + overhaulStandard.status) }}</td>
            <td>{{ overhaulStandard.scope }}</td>
            <td>{{ overhaulStandard.acceptanceCriteria }}</td>
            <td>{{ overhaulStandard.safetyRequirements }}</td>
            <td>{{ overhaulStandard.estimatedDurationHours }}</td>
            <td>{{ overhaulStandard.validFrom }}</td>
            <td>{{ overhaulStandard.validTo }}</td>
            <td>{{ formatDateShort(overhaulStandard.approvedAt) || '' }}</td>
            <td>{{ overhaulStandard.notes }}</td>
            <td>{{ overhaulStandard.createdBy }}</td>
            <td>{{ formatDateShort(overhaulStandard.createdDate) || '' }}</td>
            <td>{{ overhaulStandard.lastModifiedBy }}</td>
            <td>{{ formatDateShort(overhaulStandard.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'OverhaulStandardView', params: { overhaulStandardId: overhaulStandard.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'OverhaulStandardEdit', params: { overhaulStandardId: overhaulStandard.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(overhaulStandard)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.overhaulStandard.delete.question" data-cy="overhaulStandardDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-overhaulStandard-heading">{{ t$('ocmmsApp.overhaulStandard.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-overhaulStandard"
            data-cy="entityConfirmDeleteButton"
            @click="removeOverhaulStandard"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
  </div>
</template>

<script lang="ts" src="./overhaul-standard.component.ts"></script>
