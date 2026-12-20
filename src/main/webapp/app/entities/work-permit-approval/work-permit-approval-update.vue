<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.workPermitApproval.home.createOrEditLabel" data-cy="WorkPermitApprovalCreateUpdateHeading">
          {{ t$('ocmmsApp.workPermitApproval.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="workPermitApproval.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="workPermitApproval.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-approval-stepNumber">{{
              t$('ocmmsApp.workPermitApproval.stepNumber')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="stepNumber"
              id="work-permit-approval-stepNumber"
              data-cy="stepNumber"
              :class="{ valid: !v$.stepNumber.$invalid, invalid: v$.stepNumber.$invalid }"
              v-model.number="v$.stepNumber.$model"
              required
            />
            <div v-if="v$.stepNumber.$anyDirty && v$.stepNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.stepNumber.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-approval-stage">{{ t$('ocmmsApp.workPermitApproval.stage') }}</label>
            <select
              class="form-select"
              name="stage"
              :class="{ valid: !v$.stage.$invalid, invalid: v$.stage.$invalid }"
              v-model="v$.stage.$model"
              id="work-permit-approval-stage"
              data-cy="stage"
              required
            >
              <option
                v-for="permitApprovalStage in permitApprovalStageValues"
                :key="permitApprovalStage"
                :value="permitApprovalStage"
                :label="t$('ocmmsApp.PermitApprovalStage.' + permitApprovalStage)"
              >
                {{ permitApprovalStage }}
              </option>
            </select>
            <div v-if="v$.stage.$anyDirty && v$.stage.$invalid">
              <small class="form-text text-danger" v-for="error of v$.stage.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-approval-status">{{ t$('ocmmsApp.workPermitApproval.status') }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="work-permit-approval-status"
              data-cy="status"
              required
            >
              <option
                v-for="permitApprovalStatus in permitApprovalStatusValues"
                :key="permitApprovalStatus"
                :value="permitApprovalStatus"
                :label="t$('ocmmsApp.PermitApprovalStatus.' + permitApprovalStatus)"
              >
                {{ permitApprovalStatus }}
              </option>
            </select>
            <div v-if="v$.status.$anyDirty && v$.status.$invalid">
              <small class="form-text text-danger" v-for="error of v$.status.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-approval-comment">{{ t$('ocmmsApp.workPermitApproval.comment') }}</label>
            <input
              type="text"
              class="form-control"
              name="comment"
              id="work-permit-approval-comment"
              data-cy="comment"
              :class="{ valid: !v$.comment.$invalid, invalid: v$.comment.$invalid }"
              v-model="v$.comment.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-approval-assignedAt">{{
              t$('ocmmsApp.workPermitApproval.assignedAt')
            }}</label>
            <div class="d-flex">
              <input
                id="work-permit-approval-assignedAt"
                data-cy="assignedAt"
                type="datetime-local"
                class="form-control"
                name="assignedAt"
                :class="{ valid: !v$.assignedAt.$invalid, invalid: v$.assignedAt.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.assignedAt.$model)"
                @change="updateZonedDateTimeField('assignedAt', $event)"
              />
            </div>
            <div v-if="v$.assignedAt.$anyDirty && v$.assignedAt.$invalid">
              <small class="form-text text-danger" v-for="error of v$.assignedAt.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-approval-decidedAt">{{ t$('ocmmsApp.workPermitApproval.decidedAt') }}</label>
            <div class="d-flex">
              <input
                id="work-permit-approval-decidedAt"
                data-cy="decidedAt"
                type="datetime-local"
                class="form-control"
                name="decidedAt"
                :class="{ valid: !v$.decidedAt.$invalid, invalid: v$.decidedAt.$invalid }"
                :value="convertDateTimeFromServer(v$.decidedAt.$model)"
                @change="updateZonedDateTimeField('decidedAt', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-approval-createdBy">{{ t$('ocmmsApp.workPermitApproval.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="work-permit-approval-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-approval-createdDate">{{
              t$('ocmmsApp.workPermitApproval.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="work-permit-approval-createdDate"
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
            <label class="form-control-label" for="work-permit-approval-lastModifiedBy">{{
              t$('ocmmsApp.workPermitApproval.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="work-permit-approval-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-approval-lastModifiedDate">{{
              t$('ocmmsApp.workPermitApproval.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="work-permit-approval-lastModifiedDate"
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
            <label class="form-control-label" for="work-permit-approval">{{ t$('ocmmsApp.workPermitApproval.workPermit') }}</label>
            <select
              class="form-select"
              id="work-permit-approval-workPermit"
              data-cy="workPermit"
              name="workPermit"
              v-model="workPermitApproval.workPermit"
              required
            >
              <option v-if="!workPermitApproval.workPermit" :value="null" selected></option>
              <option
                :value="
                  workPermitApproval.workPermit && workPermitOption.id === workPermitApproval.workPermit.id
                    ? workPermitApproval.workPermit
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
            <label class="form-control-label" for="work-permit-approval">{{ t$('ocmmsApp.workPermitApproval.reviewer') }}</label>
            <select
              class="form-select"
              id="work-permit-approval-reviewer"
              data-cy="reviewer"
              name="reviewer"
              v-model="workPermitApproval.reviewer"
              required
            >
              <option v-if="!workPermitApproval.reviewer" :value="null" selected></option>
              <option
                :value="
                  workPermitApproval.reviewer && organizationMemberOption.id === workPermitApproval.reviewer.id
                    ? workPermitApproval.reviewer
                    : organizationMemberOption
                "
                v-for="organizationMemberOption in organizationMembers"
                :key="organizationMemberOption.id"
              >
                {{ organizationMemberOption.fullName }}
              </option>
            </select>
          </div>
          <div v-if="v$.reviewer.$anyDirty && v$.reviewer.$invalid">
            <small class="form-text text-danger" v-for="error of v$.reviewer.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-approval">{{ t$('ocmmsApp.workPermitApproval.actionBy') }}</label>
            <select
              class="form-select"
              id="work-permit-approval-actionBy"
              data-cy="actionBy"
              name="actionBy"
              v-model="workPermitApproval.actionBy"
            >
              <option :value="null"></option>
              <option
                :value="
                  workPermitApproval.actionBy && organizationMemberOption.id === workPermitApproval.actionBy.id
                    ? workPermitApproval.actionBy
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
<script lang="ts" src="./work-permit-approval-update.component.ts"></script>
