<template>
  <div>
    <h2 id="page-heading" data-cy="LotoGeneralInformationHeading">
      <span id="loto-general-information">{{ t$('ocmmsApp.lotoGeneralInformation.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.lotoGeneralInformation.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'LotoGeneralInformationCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-loto-general-information"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.lotoGeneralInformation.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && lotoGeneralInformations?.length === 0">
      <span>{{ t$('ocmmsApp.lotoGeneralInformation.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="lotoGeneralInformations?.length > 0">
      <table class="table table-striped" aria-describedby="lotoGeneralInformations">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('logoUrl')">
              <span>{{ t$('ocmmsApp.lotoGeneralInformation.logoUrl') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="logoUrl"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('preparation')">
              <span>{{ t$('ocmmsApp.lotoGeneralInformation.preparation') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="preparation"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('restorationEnergySource')">
              <span>{{ t$('ocmmsApp.lotoGeneralInformation.restorationEnergySource') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="restorationEnergySource"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('safetyReminder')">
              <span>{{ t$('ocmmsApp.lotoGeneralInformation.safetyReminder') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="safetyReminder"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('shutdown')">
              <span>{{ t$('ocmmsApp.lotoGeneralInformation.shutdown') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="shutdown"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('title')">
              <span>{{ t$('ocmmsApp.lotoGeneralInformation.title') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="title"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('execution')">
              <span>{{ t$('ocmmsApp.lotoGeneralInformation.execution') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="execution"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('pointReminder')">
              <span>{{ t$('ocmmsApp.lotoGeneralInformation.pointReminder') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="pointReminder"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.lotoGeneralInformation.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.lotoGeneralInformation.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.lotoGeneralInformation.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.lotoGeneralInformation.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="lotoGeneralInformation in lotoGeneralInformations" :key="lotoGeneralInformation.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'LotoGeneralInformationView', params: { lotoGeneralInformationId: lotoGeneralInformation.id } }">{{
                lotoGeneralInformation.id
              }}</router-link>
            </td>
            <td>{{ lotoGeneralInformation.logoUrl }}</td>
            <td>{{ lotoGeneralInformation.preparation }}</td>
            <td>{{ lotoGeneralInformation.restorationEnergySource }}</td>
            <td>{{ lotoGeneralInformation.safetyReminder }}</td>
            <td>{{ lotoGeneralInformation.shutdown }}</td>
            <td>{{ lotoGeneralInformation.title }}</td>
            <td>{{ lotoGeneralInformation.execution }}</td>
            <td>{{ lotoGeneralInformation.pointReminder }}</td>
            <td>{{ lotoGeneralInformation.createdBy }}</td>
            <td>{{ formatDateShort(lotoGeneralInformation.createdDate) || '' }}</td>
            <td>{{ lotoGeneralInformation.lastModifiedBy }}</td>
            <td>{{ formatDateShort(lotoGeneralInformation.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'LotoGeneralInformationView', params: { lotoGeneralInformationId: lotoGeneralInformation.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'LotoGeneralInformationEdit', params: { lotoGeneralInformationId: lotoGeneralInformation.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(lotoGeneralInformation)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.lotoGeneralInformation.delete.question" data-cy="lotoGeneralInformationDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-lotoGeneralInformation-heading">{{ t$('ocmmsApp.lotoGeneralInformation.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-lotoGeneralInformation"
            data-cy="entityConfirmDeleteButton"
            @click="removeLotoGeneralInformation"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="lotoGeneralInformations?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./loto-general-information.component.ts"></script>
