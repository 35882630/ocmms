<template>
  <div>
    <h2 id="page-heading" data-cy="UtilityMeterHeading">
      <span id="utility-meter">{{ t$('ocmmsApp.utilityMeter.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.utilityMeter.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'UtilityMeterCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-utility-meter"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.utilityMeter.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && utilityMeters?.length === 0">
      <span>{{ t$('ocmmsApp.utilityMeter.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="utilityMeters?.length > 0">
      <table class="table table-striped" aria-describedby="utilityMeters">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('meterCode')">
              <span>{{ t$('ocmmsApp.utilityMeter.meterCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="meterCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('name')">
              <span>{{ t$('ocmmsApp.utilityMeter.name') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="name"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('utilityType')">
              <span>{{ t$('ocmmsApp.utilityMeter.utilityType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="utilityType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('serialNumber')">
              <span>{{ t$('ocmmsApp.utilityMeter.serialNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="serialNumber"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('readingMode')">
              <span>{{ t$('ocmmsApp.utilityMeter.readingMode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="readingMode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('multiplier')">
              <span>{{ t$('ocmmsApp.utilityMeter.multiplier') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="multiplier"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('installationDate')">
              <span>{{ t$('ocmmsApp.utilityMeter.installationDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="installationDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('active')">
              <span>{{ t$('ocmmsApp.utilityMeter.active') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="active"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastReadingAt')">
              <span>{{ t$('ocmmsApp.utilityMeter.lastReadingAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastReadingAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.utilityMeter.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.utilityMeter.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.utilityMeter.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.utilityMeter.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('unit.measurement')">
              <span>{{ t$('ocmmsApp.utilityMeter.unit') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="unit.measurement"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plantSection.code')">
              <span>{{ t$('ocmmsApp.utilityMeter.plantSection') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plantSection.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('functionalLocation.tag')">
              <span>{{ t$('ocmmsApp.utilityMeter.functionalLocation') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="functionalLocation.tag"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="utilityMeter in utilityMeters" :key="utilityMeter.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'UtilityMeterView', params: { utilityMeterId: utilityMeter.id } }">{{
                utilityMeter.id
              }}</router-link>
            </td>
            <td>{{ utilityMeter.meterCode }}</td>
            <td>{{ utilityMeter.name }}</td>
            <td>{{ t$('ocmmsApp.UtilityType.' + utilityMeter.utilityType) }}</td>
            <td>{{ utilityMeter.serialNumber }}</td>
            <td>{{ t$('ocmmsApp.MeterReadingMode.' + utilityMeter.readingMode) }}</td>
            <td>{{ utilityMeter.multiplier }}</td>
            <td>{{ utilityMeter.installationDate }}</td>
            <td>{{ utilityMeter.active }}</td>
            <td>{{ formatDateShort(utilityMeter.lastReadingAt) || '' }}</td>
            <td>{{ utilityMeter.createdBy }}</td>
            <td>{{ formatDateShort(utilityMeter.createdDate) || '' }}</td>
            <td>{{ utilityMeter.lastModifiedBy }}</td>
            <td>{{ formatDateShort(utilityMeter.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="utilityMeter.unit">
                <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: utilityMeter.unit.id } }">{{
                  utilityMeter.unit.measurement
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="utilityMeter.plantSection">
                <router-link :to="{ name: 'PlantSectionView', params: { plantSectionId: utilityMeter.plantSection.id } }">{{
                  utilityMeter.plantSection.code
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="utilityMeter.functionalLocation">
                <router-link
                  :to="{ name: 'FunctionalLocationView', params: { functionalLocationId: utilityMeter.functionalLocation.id } }"
                  >{{ utilityMeter.functionalLocation.tag }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'UtilityMeterView', params: { utilityMeterId: utilityMeter.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'UtilityMeterEdit', params: { utilityMeterId: utilityMeter.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(utilityMeter)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.utilityMeter.delete.question" data-cy="utilityMeterDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-utilityMeter-heading">{{ t$('ocmmsApp.utilityMeter.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-utilityMeter"
            data-cy="entityConfirmDeleteButton"
            @click="removeUtilityMeter"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="utilityMeters?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./utility-meter.component.ts"></script>
