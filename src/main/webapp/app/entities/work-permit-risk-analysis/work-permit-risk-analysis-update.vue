<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.workPermitRiskAnalysis.home.createOrEditLabel" data-cy="WorkPermitRiskAnalysisCreateUpdateHeading">
          {{ t$('ocmmsApp.workPermitRiskAnalysis.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="workPermitRiskAnalysis.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="workPermitRiskAnalysis.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-risk-analysis-riskNumber">{{
              t$('ocmmsApp.workPermitRiskAnalysis.riskNumber')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="riskNumber"
              id="work-permit-risk-analysis-riskNumber"
              data-cy="riskNumber"
              :class="{ valid: !v$.riskNumber.$invalid, invalid: v$.riskNumber.$invalid }"
              v-model.number="v$.riskNumber.$model"
              required
            />
            <div v-if="v$.riskNumber.$anyDirty && v$.riskNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.riskNumber.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-risk-analysis-hazard">{{
              t$('ocmmsApp.workPermitRiskAnalysis.hazard')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="hazard"
              id="work-permit-risk-analysis-hazard"
              data-cy="hazard"
              :class="{ valid: !v$.hazard.$invalid, invalid: v$.hazard.$invalid }"
              v-model="v$.hazard.$model"
              required
            />
            <div v-if="v$.hazard.$anyDirty && v$.hazard.$invalid">
              <small class="form-text text-danger" v-for="error of v$.hazard.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-risk-analysis-potentialConsequence">{{
              t$('ocmmsApp.workPermitRiskAnalysis.potentialConsequence')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="potentialConsequence"
              id="work-permit-risk-analysis-potentialConsequence"
              data-cy="potentialConsequence"
              :class="{ valid: !v$.potentialConsequence.$invalid, invalid: v$.potentialConsequence.$invalid }"
              v-model="v$.potentialConsequence.$model"
              required
            />
            <div v-if="v$.potentialConsequence.$anyDirty && v$.potentialConsequence.$invalid">
              <small class="form-text text-danger" v-for="error of v$.potentialConsequence.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-risk-analysis-likelihood">{{
              t$('ocmmsApp.workPermitRiskAnalysis.likelihood')
            }}</label>
            <select
              class="form-select"
              name="likelihood"
              :class="{ valid: !v$.likelihood.$invalid, invalid: v$.likelihood.$invalid }"
              v-model="v$.likelihood.$model"
              id="work-permit-risk-analysis-likelihood"
              data-cy="likelihood"
              required
            >
              <option
                v-for="riskLikelihood in riskLikelihoodValues"
                :key="riskLikelihood"
                :value="riskLikelihood"
                :label="t$('ocmmsApp.RiskLikelihood.' + riskLikelihood)"
              >
                {{ riskLikelihood }}
              </option>
            </select>
            <div v-if="v$.likelihood.$anyDirty && v$.likelihood.$invalid">
              <small class="form-text text-danger" v-for="error of v$.likelihood.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-risk-analysis-severity">{{
              t$('ocmmsApp.workPermitRiskAnalysis.severity')
            }}</label>
            <select
              class="form-select"
              name="severity"
              :class="{ valid: !v$.severity.$invalid, invalid: v$.severity.$invalid }"
              v-model="v$.severity.$model"
              id="work-permit-risk-analysis-severity"
              data-cy="severity"
              required
            >
              <option
                v-for="riskSeverity in riskSeverityValues"
                :key="riskSeverity"
                :value="riskSeverity"
                :label="t$('ocmmsApp.RiskSeverity.' + riskSeverity)"
              >
                {{ riskSeverity }}
              </option>
            </select>
            <div v-if="v$.severity.$anyDirty && v$.severity.$invalid">
              <small class="form-text text-danger" v-for="error of v$.severity.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-risk-analysis-initialRiskLevel">{{
              t$('ocmmsApp.workPermitRiskAnalysis.initialRiskLevel')
            }}</label>
            <select
              class="form-select"
              name="initialRiskLevel"
              :class="{ valid: !v$.initialRiskLevel.$invalid, invalid: v$.initialRiskLevel.$invalid }"
              v-model="v$.initialRiskLevel.$model"
              id="work-permit-risk-analysis-initialRiskLevel"
              data-cy="initialRiskLevel"
              required
            >
              <option
                v-for="riskLevel in riskLevelValues"
                :key="riskLevel"
                :value="riskLevel"
                :label="t$('ocmmsApp.RiskLevel.' + riskLevel)"
              >
                {{ riskLevel }}
              </option>
            </select>
            <div v-if="v$.initialRiskLevel.$anyDirty && v$.initialRiskLevel.$invalid">
              <small class="form-text text-danger" v-for="error of v$.initialRiskLevel.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-risk-analysis-controlMeasures">{{
              t$('ocmmsApp.workPermitRiskAnalysis.controlMeasures')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="controlMeasures"
              id="work-permit-risk-analysis-controlMeasures"
              data-cy="controlMeasures"
              :class="{ valid: !v$.controlMeasures.$invalid, invalid: v$.controlMeasures.$invalid }"
              v-model="v$.controlMeasures.$model"
              required
            />
            <div v-if="v$.controlMeasures.$anyDirty && v$.controlMeasures.$invalid">
              <small class="form-text text-danger" v-for="error of v$.controlMeasures.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-risk-analysis-residualRiskLevel">{{
              t$('ocmmsApp.workPermitRiskAnalysis.residualRiskLevel')
            }}</label>
            <select
              class="form-select"
              name="residualRiskLevel"
              :class="{ valid: !v$.residualRiskLevel.$invalid, invalid: v$.residualRiskLevel.$invalid }"
              v-model="v$.residualRiskLevel.$model"
              id="work-permit-risk-analysis-residualRiskLevel"
              data-cy="residualRiskLevel"
              required
            >
              <option
                v-for="riskLevel in riskLevelValues"
                :key="riskLevel"
                :value="riskLevel"
                :label="t$('ocmmsApp.RiskLevel.' + riskLevel)"
              >
                {{ riskLevel }}
              </option>
            </select>
            <div v-if="v$.residualRiskLevel.$anyDirty && v$.residualRiskLevel.$invalid">
              <small class="form-text text-danger" v-for="error of v$.residualRiskLevel.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-risk-analysis-responsiblePerson">{{
              t$('ocmmsApp.workPermitRiskAnalysis.responsiblePerson')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="responsiblePerson"
              id="work-permit-risk-analysis-responsiblePerson"
              data-cy="responsiblePerson"
              :class="{ valid: !v$.responsiblePerson.$invalid, invalid: v$.responsiblePerson.$invalid }"
              v-model="v$.responsiblePerson.$model"
            />
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="controlVerified"
              id="work-permit-risk-analysis-controlVerified"
              data-cy="controlVerified"
              :class="{ valid: !v$.controlVerified.$invalid, invalid: v$.controlVerified.$invalid }"
              v-model="v$.controlVerified.$model"
              required
            />
            <label class="form-check-label" for="work-permit-risk-analysis-controlVerified">{{
              t$('ocmmsApp.workPermitRiskAnalysis.controlVerified')
            }}</label>
            <div v-if="v$.controlVerified.$anyDirty && v$.controlVerified.$invalid">
              <small class="form-text text-danger" v-for="error of v$.controlVerified.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-risk-analysis-reviewedAt">{{
              t$('ocmmsApp.workPermitRiskAnalysis.reviewedAt')
            }}</label>
            <div class="d-flex">
              <input
                id="work-permit-risk-analysis-reviewedAt"
                data-cy="reviewedAt"
                type="datetime-local"
                class="form-control"
                name="reviewedAt"
                :class="{ valid: !v$.reviewedAt.$invalid, invalid: v$.reviewedAt.$invalid }"
                :value="convertDateTimeFromServer(v$.reviewedAt.$model)"
                @change="updateZonedDateTimeField('reviewedAt', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-risk-analysis-createdBy">{{
              t$('ocmmsApp.workPermitRiskAnalysis.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="work-permit-risk-analysis-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-risk-analysis-createdDate">{{
              t$('ocmmsApp.workPermitRiskAnalysis.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="work-permit-risk-analysis-createdDate"
                data-cy="createdDate"
                type="datetime-local"
                class="form-control"
                name="createdDate"
                :class="{ valid: !v$.createdDate.$invalid, invalid: v$.createdDate.$invalid }"
                :value="convertDateTimeFromServer(v$.createdDate.$model)"
                @change="updateInstantField('createdDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-risk-analysis-lastModifiedBy">{{
              t$('ocmmsApp.workPermitRiskAnalysis.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="work-permit-risk-analysis-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-risk-analysis-lastModifiedDate">{{
              t$('ocmmsApp.workPermitRiskAnalysis.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="work-permit-risk-analysis-lastModifiedDate"
                data-cy="lastModifiedDate"
                type="datetime-local"
                class="form-control"
                name="lastModifiedDate"
                :class="{ valid: !v$.lastModifiedDate.$invalid, invalid: v$.lastModifiedDate.$invalid }"
                :value="convertDateTimeFromServer(v$.lastModifiedDate.$model)"
                @change="updateInstantField('lastModifiedDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-risk-analysis">{{ t$('ocmmsApp.workPermitRiskAnalysis.workPermit') }}</label>
            <select
              class="form-select"
              id="work-permit-risk-analysis-workPermit"
              data-cy="workPermit"
              name="workPermit"
              v-model="workPermitRiskAnalysis.workPermit"
              required
            >
              <option v-if="!workPermitRiskAnalysis.workPermit" :value="null" selected></option>
              <option
                :value="
                  workPermitRiskAnalysis.workPermit && workPermitOption.id === workPermitRiskAnalysis.workPermit.id
                    ? workPermitRiskAnalysis.workPermit
                    : workPermitOption
                "
                v-for="workPermitOption in workPermits"
                :key="workPermitOption.id"
              >
                {{ workPermitOption.permitNumber }}
              </option>
            </select>
          </div>
          <div v-if="v$.workPermit.$anyDirty && v$.workPermit.$invalid">
            <small class="form-text text-danger" v-for="error of v$.workPermit.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-risk-analysis">{{ t$('ocmmsApp.workPermitRiskAnalysis.assessedBy') }}</label>
            <select
              class="form-select"
              id="work-permit-risk-analysis-assessedBy"
              data-cy="assessedBy"
              name="assessedBy"
              v-model="workPermitRiskAnalysis.assessedBy"
            >
              <option :value="null"></option>
              <option
                :value="
                  workPermitRiskAnalysis.assessedBy && organizationMemberOption.id === workPermitRiskAnalysis.assessedBy.id
                    ? workPermitRiskAnalysis.assessedBy
                    : organizationMemberOption
                "
                v-for="organizationMemberOption in organizationMembers"
                :key="organizationMemberOption.id"
              >
                {{ organizationMemberOption.fullName }}
              </option>
            </select>
          </div>
        </div>
        <div>
          <button type="button" id="cancel-save" data-cy="entityCreateCancelButton" class="btn btn-secondary" @click="previousState()">
            <font-awesome-icon icon="ban"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.cancel') }}</span>
          </button>
          <button
            type="submit"
            id="save-entity"
            data-cy="entityCreateSaveButton"
            :disabled="v$.$invalid || isSaving"
            class="btn btn-primary"
          >
            <font-awesome-icon icon="save"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.save') }}</span>
          </button>
        </div>
      </form>
    </div>
  </div>
</template>
<script lang="ts" src="./work-permit-risk-analysis-update.component.ts"></script>
