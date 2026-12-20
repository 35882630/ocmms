<template>
  <div>
    <h2 id="page-heading" data-cy="SolarFaultDiagnosisHeading">
      <span id="solar-fault-diagnosis">{{ t$('ocmmsApp.solarFaultDiagnosis.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.solarFaultDiagnosis.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'SolarFaultDiagnosisCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-solar-fault-diagnosis"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.solarFaultDiagnosis.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && solarFaultDiagnoses?.length === 0">
      <span>{{ t$('ocmmsApp.solarFaultDiagnosis.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="solarFaultDiagnoses?.length > 0">
      <table class="table table-striped" aria-describedby="solarFaultDiagnoses">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('diagnosisType')">
              <span>{{ t$('ocmmsApp.solarFaultDiagnosis.diagnosisType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="diagnosisType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('severity')">
              <span>{{ t$('ocmmsApp.solarFaultDiagnosis.severity') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="severity"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('status')">
              <span>{{ t$('ocmmsApp.solarFaultDiagnosis.status') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="status"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('detectedAt')">
              <span>{{ t$('ocmmsApp.solarFaultDiagnosis.detectedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="detectedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastDetectedAt')">
              <span>{{ t$('ocmmsApp.solarFaultDiagnosis.lastDetectedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastDetectedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('resolvedAt')">
              <span>{{ t$('ocmmsApp.solarFaultDiagnosis.resolvedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="resolvedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('expectedPowerKw')">
              <span>{{ t$('ocmmsApp.solarFaultDiagnosis.expectedPowerKw') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="expectedPowerKw"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('measuredPowerKw')">
              <span>{{ t$('ocmmsApp.solarFaultDiagnosis.measuredPowerKw') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="measuredPowerKw"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('deviationPct')">
              <span>{{ t$('ocmmsApp.solarFaultDiagnosis.deviationPct') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="deviationPct"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('baselinePerformanceRatioPct')">
              <span>{{ t$('ocmmsApp.solarFaultDiagnosis.baselinePerformanceRatioPct') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="baselinePerformanceRatioPct"
              ></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('observedPerformanceRatioPct')">
              <span>{{ t$('ocmmsApp.solarFaultDiagnosis.observedPerformanceRatioPct') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="observedPerformanceRatioPct"
              ></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('confidencePct')">
              <span>{{ t$('ocmmsApp.solarFaultDiagnosis.confidencePct') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="confidencePct"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('summary')">
              <span>{{ t$('ocmmsApp.solarFaultDiagnosis.summary') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="summary"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('recommendation')">
              <span>{{ t$('ocmmsApp.solarFaultDiagnosis.recommendation') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="recommendation"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('evidence')">
              <span>{{ t$('ocmmsApp.solarFaultDiagnosis.evidence') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="evidence"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.solarFaultDiagnosis.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.solarFaultDiagnosis.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.solarFaultDiagnosis.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.solarFaultDiagnosis.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('inverter.inverterCode')">
              <span>{{ t$('ocmmsApp.solarFaultDiagnosis.inverter') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="inverter.inverterCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dcArray.arrayCode')">
              <span>{{ t$('ocmmsApp.solarFaultDiagnosis.dcArray') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="dcArray.arrayCode"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="solarFaultDiagnosis in solarFaultDiagnoses" :key="solarFaultDiagnosis.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'SolarFaultDiagnosisView', params: { solarFaultDiagnosisId: solarFaultDiagnosis.id } }">{{
                solarFaultDiagnosis.id
              }}</router-link>
            </td>
            <td>{{ t$('ocmmsApp.SolarDiagnosisType.' + solarFaultDiagnosis.diagnosisType) }}</td>
            <td>{{ t$('ocmmsApp.SolarAlarmSeverity.' + solarFaultDiagnosis.severity) }}</td>
            <td>{{ t$('ocmmsApp.SolarDiagnosisStatus.' + solarFaultDiagnosis.status) }}</td>
            <td>{{ formatDateShort(solarFaultDiagnosis.detectedAt) || '' }}</td>
            <td>{{ formatDateShort(solarFaultDiagnosis.lastDetectedAt) || '' }}</td>
            <td>{{ formatDateShort(solarFaultDiagnosis.resolvedAt) || '' }}</td>
            <td>{{ solarFaultDiagnosis.expectedPowerKw }}</td>
            <td>{{ solarFaultDiagnosis.measuredPowerKw }}</td>
            <td>{{ solarFaultDiagnosis.deviationPct }}</td>
            <td>{{ solarFaultDiagnosis.baselinePerformanceRatioPct }}</td>
            <td>{{ solarFaultDiagnosis.observedPerformanceRatioPct }}</td>
            <td>{{ solarFaultDiagnosis.confidencePct }}</td>
            <td>{{ solarFaultDiagnosis.summary }}</td>
            <td>{{ solarFaultDiagnosis.recommendation }}</td>
            <td>{{ solarFaultDiagnosis.evidence }}</td>
            <td>{{ solarFaultDiagnosis.createdBy }}</td>
            <td>{{ formatDateShort(solarFaultDiagnosis.createdDate) || '' }}</td>
            <td>{{ solarFaultDiagnosis.lastModifiedBy }}</td>
            <td>{{ formatDateShort(solarFaultDiagnosis.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="solarFaultDiagnosis.inverter">
                <router-link :to="{ name: 'SolarInverterView', params: { solarInverterId: solarFaultDiagnosis.inverter.id } }">{{
                  solarFaultDiagnosis.inverter.inverterCode
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="solarFaultDiagnosis.dcArray">
                <router-link :to="{ name: 'SolarDcArrayView', params: { solarDcArrayId: solarFaultDiagnosis.dcArray.id } }">{{
                  solarFaultDiagnosis.dcArray.arrayCode
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'SolarFaultDiagnosisView', params: { solarFaultDiagnosisId: solarFaultDiagnosis.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'SolarFaultDiagnosisEdit', params: { solarFaultDiagnosisId: solarFaultDiagnosis.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(solarFaultDiagnosis)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.solarFaultDiagnosis.delete.question" data-cy="solarFaultDiagnosisDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-solarFaultDiagnosis-heading">{{ t$('ocmmsApp.solarFaultDiagnosis.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-solarFaultDiagnosis"
            data-cy="entityConfirmDeleteButton"
            @click="removeSolarFaultDiagnosis"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="solarFaultDiagnoses?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./solar-fault-diagnosis.component.ts"></script>
