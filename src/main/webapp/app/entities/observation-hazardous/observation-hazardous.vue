<template>
  <div>
    <h2 id="page-heading" data-cy="ObservationHazardousHeading">
      <span id="observation-hazardous">{{ t$('ocmmsApp.observationHazardous.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.observationHazardous.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ObservationHazardousCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-observation-hazardous"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.observationHazardous.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && observationHazardouses?.length === 0">
      <span>{{ t$('ocmmsApp.observationHazardous.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="observationHazardouses?.length > 0">
      <table class="table table-striped" aria-describedby="observationHazardouses">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.observationHazardous.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('submitDate')">
              <span>{{ t$('ocmmsApp.observationHazardous.submitDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="submitDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('observationDateTime')">
              <span>{{ t$('ocmmsApp.observationHazardous.observationDateTime') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="observationDateTime"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('highPotential')">
              <span>{{ t$('ocmmsApp.observationHazardous.highPotential') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="highPotential"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.observationHazardous.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('rewardPoint')">
              <span>{{ t$('ocmmsApp.observationHazardous.rewardPoint') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="rewardPoint"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plannedCompletionTime')">
              <span>{{ t$('ocmmsApp.observationHazardous.plannedCompletionTime') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plannedCompletionTime"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('overDue')">
              <span>{{ t$('ocmmsApp.observationHazardous.overDue') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="overDue"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('actualCompletionTime')">
              <span>{{ t$('ocmmsApp.observationHazardous.actualCompletionTime') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="actualCompletionTime"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('code')">
              <span>{{ t$('ocmmsApp.observationHazardous.code') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('severity')">
              <span>{{ t$('ocmmsApp.observationHazardous.severity') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="severity"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('category')">
              <span>{{ t$('ocmmsApp.observationHazardous.category') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="category"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('type')">
              <span>{{ t$('ocmmsApp.observationHazardous.type') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="type"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('status')">
              <span>{{ t$('ocmmsApp.observationHazardous.status') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="status"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.observationHazardous.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.observationHazardous.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.observationHazardous.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.observationHazardous.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('submitter.fullName')">
              <span>{{ t$('ocmmsApp.observationHazardous.submitter') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="submitter.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('owner.fullName')">
              <span>{{ t$('ocmmsApp.observationHazardous.owner') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="owner.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('functionalLocation.tag')">
              <span>{{ t$('ocmmsApp.observationHazardous.functionalLocation') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="functionalLocation.tag"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('equipment.tag')">
              <span>{{ t$('ocmmsApp.observationHazardous.equipment') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="equipment.tag"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('abcIndicator.riskLevel')">
              <span>{{ t$('ocmmsApp.observationHazardous.abcIndicator') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="abcIndicator.riskLevel"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="observationHazardous in observationHazardouses" :key="observationHazardous.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ObservationHazardousView', params: { observationHazardousId: observationHazardous.id } }">{{
                observationHazardous.id
              }}</router-link>
            </td>
            <td>{{ observationHazardous.description }}</td>
            <td>{{ observationHazardous.submitDate }}</td>
            <td>{{ formatDateShort(observationHazardous.observationDateTime) || '' }}</td>
            <td>{{ observationHazardous.highPotential }}</td>
            <td>{{ observationHazardous.memo }}</td>
            <td>{{ observationHazardous.rewardPoint }}</td>
            <td>{{ formatDateShort(observationHazardous.plannedCompletionTime) || '' }}</td>
            <td>{{ observationHazardous.overDue }}</td>
            <td>{{ formatDateShort(observationHazardous.actualCompletionTime) || '' }}</td>
            <td>{{ observationHazardous.code }}</td>
            <td>{{ t$('ocmmsApp.IncidentSeverity.' + observationHazardous.severity) }}</td>
            <td>{{ t$('ocmmsApp.IncidentCategory.' + observationHazardous.category) }}</td>
            <td>{{ t$('ocmmsApp.IncidentType.' + observationHazardous.type) }}</td>
            <td>{{ t$('ocmmsApp.ObservationStatus.' + observationHazardous.status) }}</td>
            <td>{{ observationHazardous.createdBy }}</td>
            <td>{{ formatDateShort(observationHazardous.createdDate) || '' }}</td>
            <td>{{ observationHazardous.lastModifiedBy }}</td>
            <td>{{ formatDateShort(observationHazardous.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="observationHazardous.submitter">
                <router-link
                  :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: observationHazardous.submitter.id } }"
                  >{{ observationHazardous.submitter.fullName }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="observationHazardous.owner">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: observationHazardous.owner.id } }">{{
                  observationHazardous.owner.fullName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="observationHazardous.functionalLocation">
                <router-link
                  :to="{ name: 'FunctionalLocationView', params: { functionalLocationId: observationHazardous.functionalLocation.id } }"
                  >{{ observationHazardous.functionalLocation.tag }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="observationHazardous.equipment">
                <router-link :to="{ name: 'EquipmentView', params: { equipmentId: observationHazardous.equipment.id } }">{{
                  observationHazardous.equipment.tag
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="observationHazardous.abcIndicator">
                <router-link :to="{ name: 'AbcIndicatorView', params: { abcIndicatorId: observationHazardous.abcIndicator.id } }">{{
                  observationHazardous.abcIndicator.riskLevel
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'ObservationHazardousView', params: { observationHazardousId: observationHazardous.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'ObservationHazardousEdit', params: { observationHazardousId: observationHazardous.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(observationHazardous)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.observationHazardous.delete.question" data-cy="observationHazardousDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-observationHazardous-heading">{{ t$('ocmmsApp.observationHazardous.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-observationHazardous"
            data-cy="entityConfirmDeleteButton"
            @click="removeObservationHazardous"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="observationHazardouses?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./observation-hazardous.component.ts"></script>
