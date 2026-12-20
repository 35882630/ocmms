<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="workPermitRiskAnalysis">
        <h2 class="jh-entity-heading" data-cy="workPermitRiskAnalysisDetailsHeading">
          <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.detail.title') }}</span> {{ workPermitRiskAnalysis.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.riskNumber') }}</span>
          </dt>
          <dd>
            <span>{{ workPermitRiskAnalysis.riskNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.hazard') }}</span>
          </dt>
          <dd>
            <span>{{ workPermitRiskAnalysis.hazard }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.potentialConsequence') }}</span>
          </dt>
          <dd>
            <span>{{ workPermitRiskAnalysis.potentialConsequence }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.likelihood') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.RiskLikelihood.' + workPermitRiskAnalysis.likelihood) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.severity') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.RiskSeverity.' + workPermitRiskAnalysis.severity) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.initialRiskLevel') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.RiskLevel.' + workPermitRiskAnalysis.initialRiskLevel) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.controlMeasures') }}</span>
          </dt>
          <dd>
            <span>{{ workPermitRiskAnalysis.controlMeasures }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.residualRiskLevel') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.RiskLevel.' + workPermitRiskAnalysis.residualRiskLevel) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.responsiblePerson') }}</span>
          </dt>
          <dd>
            <span>{{ workPermitRiskAnalysis.responsiblePerson }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.controlVerified') }}</span>
          </dt>
          <dd>
            <span>{{ workPermitRiskAnalysis.controlVerified }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.reviewedAt') }}</span>
          </dt>
          <dd>
            <span v-if="workPermitRiskAnalysis.reviewedAt">{{ formatDateLong(workPermitRiskAnalysis.reviewedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ workPermitRiskAnalysis.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="workPermitRiskAnalysis.createdDate">{{ formatDateLong(workPermitRiskAnalysis.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ workPermitRiskAnalysis.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="workPermitRiskAnalysis.lastModifiedDate">{{ formatDateLong(workPermitRiskAnalysis.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.workPermit') }}</span>
          </dt>
          <dd>
            <div v-if="workPermitRiskAnalysis.workPermit">
              <router-link :to="{ name: 'WorkPermitView', params: { workPermitId: workPermitRiskAnalysis.workPermit.id } }">{{
                workPermitRiskAnalysis.workPermit.permitNumber
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitRiskAnalysis.assessedBy') }}</span>
          </dt>
          <dd>
            <div v-if="workPermitRiskAnalysis.assessedBy">
              <router-link
                :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: workPermitRiskAnalysis.assessedBy.id } }"
                >{{ workPermitRiskAnalysis.assessedBy.fullName }}</router-link
              >
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="workPermitRiskAnalysis.id"
          :to="{ name: 'WorkPermitRiskAnalysisEdit', params: { workPermitRiskAnalysisId: workPermitRiskAnalysis.id } }"
          custom
          v-slot="{ navigate }"
        >
          <button @click="navigate" class="btn btn-primary">
            <font-awesome-icon icon="pencil-alt"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.edit') }}</span>
          </button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./work-permit-risk-analysis-details.component.ts"></script>
