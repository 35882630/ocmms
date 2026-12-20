<template>
  <div>
    <h2 id="page-heading" data-cy="WorkPermitRiskAnalysisHeading">
      <span id="work-permit-risk-analysis">{{ t$('ocmmsApp.workPermitRiskAnalysis.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'WorkPermitRiskAnalysisCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-work-permit-risk-analysis"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && workPermitRiskAnalyses?.length === 0">
      <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="workPermitRiskAnalyses?.length > 0">
      <table class="table table-striped" aria-describedby="workPermitRiskAnalyses">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('riskNumber')">
              <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.riskNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="riskNumber"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('hazard')">
              <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.hazard') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="hazard"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('potentialConsequence')">
              <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.potentialConsequence') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="potentialConsequence"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('likelihood')">
              <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.likelihood') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="likelihood"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('severity')">
              <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.severity') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="severity"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('initialRiskLevel')">
              <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.initialRiskLevel') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="initialRiskLevel"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('controlMeasures')">
              <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.controlMeasures') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="controlMeasures"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('residualRiskLevel')">
              <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.residualRiskLevel') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="residualRiskLevel"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('responsiblePerson')">
              <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.responsiblePerson') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="responsiblePerson"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('controlVerified')">
              <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.controlVerified') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="controlVerified"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('reviewedAt')">
              <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.reviewedAt') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="reviewedAt"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('workPermit.permitNumber')">
              <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.workPermit') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="workPermit.permitNumber"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('assessedBy.fullName')">
              <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.assessedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="assessedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="workPermitRiskAnalysis in workPermitRiskAnalyses" :key="workPermitRiskAnalysis.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'WorkPermitRiskAnalysisView', params: { workPermitRiskAnalysisId: workPermitRiskAnalysis.id } }">{{
                workPermitRiskAnalysis.id
              }}</router-link>
            </td>
            <td>{{ workPermitRiskAnalysis.riskNumber }}</td>
            <td>{{ workPermitRiskAnalysis.hazard }}</td>
            <td>{{ workPermitRiskAnalysis.potentialConsequence }}</td>
            <td>{{ t$('ocmmsApp.RiskLikelihood.' + workPermitRiskAnalysis.likelihood) }}</td>
            <td>{{ t$('ocmmsApp.RiskSeverity.' + workPermitRiskAnalysis.severity) }}</td>
            <td>{{ t$('ocmmsApp.RiskLevel.' + workPermitRiskAnalysis.initialRiskLevel) }}</td>
            <td>{{ workPermitRiskAnalysis.controlMeasures }}</td>
            <td>{{ t$('ocmmsApp.RiskLevel.' + workPermitRiskAnalysis.residualRiskLevel) }}</td>
            <td>{{ workPermitRiskAnalysis.responsiblePerson }}</td>
            <td>{{ workPermitRiskAnalysis.controlVerified }}</td>
            <td>{{ formatDateShort(workPermitRiskAnalysis.reviewedAt) || '' }}</td>
            <td>{{ workPermitRiskAnalysis.createdBy }}</td>
            <td>{{ formatDateShort(workPermitRiskAnalysis.createdDate) || '' }}</td>
            <td>{{ workPermitRiskAnalysis.lastModifiedBy }}</td>
            <td>{{ formatDateShort(workPermitRiskAnalysis.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="workPermitRiskAnalysis.workPermit">
                <router-link :to="{ name: 'WorkPermitView', params: { workPermitId: workPermitRiskAnalysis.workPermit.id } }">{{
                  workPermitRiskAnalysis.workPermit.permitNumber
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="workPermitRiskAnalysis.assessedBy">
                <router-link
                  :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: workPermitRiskAnalysis.assessedBy.id } }"
                  >{{ workPermitRiskAnalysis.assessedBy.fullName }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'WorkPermitRiskAnalysisView', params: { workPermitRiskAnalysisId: workPermitRiskAnalysis.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'WorkPermitRiskAnalysisEdit', params: { workPermitRiskAnalysisId: workPermitRiskAnalysis.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(workPermitRiskAnalysis)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.workPermitRiskAnalysis.delete.question" data-cy="workPermitRiskAnalysisDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-workPermitRiskAnalysis-heading">{{ t$('ocmmsApp.workPermitRiskAnalysis.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-workPermitRiskAnalysis"
            data-cy="entityConfirmDeleteButton"
            @click="removeWorkPermitRiskAnalysis"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="workPermitRiskAnalyses?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./work-permit-risk-analysis.component.ts"></script>
