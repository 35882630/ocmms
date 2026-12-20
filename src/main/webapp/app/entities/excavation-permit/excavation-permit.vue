<template>
  <div>
    <h2 id="page-heading" data-cy="ExcavationPermitHeading">
      <span id="excavation-permit">{{ t$('ocmmsApp.excavationPermit.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.excavationPermit.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ExcavationPermitCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-excavation-permit"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.excavationPermit.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && excavationPermits?.length === 0">
      <span>{{ t$('ocmmsApp.excavationPermit.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="excavationPermits?.length > 0">
      <table class="table table-striped" aria-describedby="excavationPermits">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('depthMeters')">
              <span>{{ t$('ocmmsApp.excavationPermit.depthMeters') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="depthMeters"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('soilType')">
              <span>{{ t$('ocmmsApp.excavationPermit.soilType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="soilType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('undergroundUtilitiesLocated')">
              <span>{{ t$('ocmmsApp.excavationPermit.undergroundUtilitiesLocated') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="undergroundUtilitiesLocated"
              ></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('shoringRequired')">
              <span>{{ t$('ocmmsApp.excavationPermit.shoringRequired') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="shoringRequired"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('shoringInstalled')">
              <span>{{ t$('ocmmsApp.excavationPermit.shoringInstalled') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="shoringInstalled"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('barricadesInstalled')">
              <span>{{ t$('ocmmsApp.excavationPermit.barricadesInstalled') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="barricadesInstalled"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('permitToDigObtained')">
              <span>{{ t$('ocmmsApp.excavationPermit.permitToDigObtained') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="permitToDigObtained"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.excavationPermit.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.excavationPermit.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.excavationPermit.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.excavationPermit.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('workPermit.permitNumber')">
              <span>{{ t$('ocmmsApp.excavationPermit.workPermit') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="workPermit.permitNumber"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="excavationPermit in excavationPermits" :key="excavationPermit.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ExcavationPermitView', params: { excavationPermitId: excavationPermit.id } }">{{
                excavationPermit.id
              }}</router-link>
            </td>
            <td>{{ excavationPermit.depthMeters }}</td>
            <td>{{ excavationPermit.soilType }}</td>
            <td>{{ excavationPermit.undergroundUtilitiesLocated }}</td>
            <td>{{ excavationPermit.shoringRequired }}</td>
            <td>{{ excavationPermit.shoringInstalled }}</td>
            <td>{{ excavationPermit.barricadesInstalled }}</td>
            <td>{{ excavationPermit.permitToDigObtained }}</td>
            <td>{{ excavationPermit.createdBy }}</td>
            <td>{{ formatDateShort(excavationPermit.createdDate) || '' }}</td>
            <td>{{ excavationPermit.lastModifiedBy }}</td>
            <td>{{ formatDateShort(excavationPermit.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="excavationPermit.workPermit">
                <router-link :to="{ name: 'WorkPermitView', params: { workPermitId: excavationPermit.workPermit.id } }">{{
                  excavationPermit.workPermit.permitNumber
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'ExcavationPermitView', params: { excavationPermitId: excavationPermit.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'ExcavationPermitEdit', params: { excavationPermitId: excavationPermit.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(excavationPermit)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.excavationPermit.delete.question" data-cy="excavationPermitDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-excavationPermit-heading">{{ t$('ocmmsApp.excavationPermit.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-excavationPermit"
            data-cy="entityConfirmDeleteButton"
            @click="removeExcavationPermit"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="excavationPermits?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./excavation-permit.component.ts"></script>
