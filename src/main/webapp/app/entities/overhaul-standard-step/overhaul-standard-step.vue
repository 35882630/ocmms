<template>
  <div>
    <h2 id="page-heading" data-cy="OverhaulStandardStepHeading">
      <span id="overhaul-standard-step">{{ t$('ocmmsApp.overhaulStandardStep.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.overhaulStandardStep.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'OverhaulStandardStepCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-overhaul-standard-step"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.overhaulStandardStep.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && overhaulStandardSteps?.length === 0">
      <span>{{ t$('ocmmsApp.overhaulStandardStep.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="overhaulStandardSteps?.length > 0">
      <table class="table table-striped" aria-describedby="overhaulStandardSteps">
        <thead>
          <tr>
            <th scope="col">
              <span>{{ t$('global.field.id') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandardStep.stepCode') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandardStep.sequenceNumber') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandardStep.name') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandardStep.description') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandardStep.acceptanceCriteria') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandardStep.mandatory') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandardStep.estimatedDurationHours') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandardStep.createdBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandardStep.createdDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandardStep.lastModifiedBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandardStep.lastModifiedDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.overhaulStandardStep.standard') }}</span>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="overhaulStandardStep in overhaulStandardSteps" :key="overhaulStandardStep.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'OverhaulStandardStepView', params: { overhaulStandardStepId: overhaulStandardStep.id } }">{{
                overhaulStandardStep.id
              }}</router-link>
            </td>
            <td>{{ overhaulStandardStep.stepCode }}</td>
            <td>{{ overhaulStandardStep.sequenceNumber }}</td>
            <td>{{ overhaulStandardStep.name }}</td>
            <td>{{ overhaulStandardStep.description }}</td>
            <td>{{ overhaulStandardStep.acceptanceCriteria }}</td>
            <td>{{ overhaulStandardStep.mandatory }}</td>
            <td>{{ overhaulStandardStep.estimatedDurationHours }}</td>
            <td>{{ overhaulStandardStep.createdBy }}</td>
            <td>{{ formatDateShort(overhaulStandardStep.createdDate) || '' }}</td>
            <td>{{ overhaulStandardStep.lastModifiedBy }}</td>
            <td>{{ formatDateShort(overhaulStandardStep.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="overhaulStandardStep.standard">
                <router-link :to="{ name: 'OverhaulStandardView', params: { overhaulStandardId: overhaulStandardStep.standard.id } }">{{
                  overhaulStandardStep.standard.standardCode
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'OverhaulStandardStepView', params: { overhaulStandardStepId: overhaulStandardStep.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'OverhaulStandardStepEdit', params: { overhaulStandardStepId: overhaulStandardStep.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(overhaulStandardStep)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.overhaulStandardStep.delete.question" data-cy="overhaulStandardStepDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-overhaulStandardStep-heading">{{ t$('ocmmsApp.overhaulStandardStep.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-overhaulStandardStep"
            data-cy="entityConfirmDeleteButton"
            @click="removeOverhaulStandardStep"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
  </div>
</template>

<script lang="ts" src="./overhaul-standard-step.component.ts"></script>
