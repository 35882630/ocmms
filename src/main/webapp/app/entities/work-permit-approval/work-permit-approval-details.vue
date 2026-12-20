<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="workPermitApproval">
        <h2 class="jh-entity-heading" data-cy="workPermitApprovalDetailsHeading">
          <span>{{ t$('ocmmsApp.workPermitApproval.detail.title') }}</span> {{ workPermitApproval.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.workPermitApproval.stepNumber') }}</span>
          </dt>
          <dd>
            <span>{{ workPermitApproval.stepNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitApproval.stage') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.PermitApprovalStage.' + workPermitApproval.stage) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitApproval.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.PermitApprovalStatus.' + workPermitApproval.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitApproval.comment') }}</span>
          </dt>
          <dd>
            <span>{{ workPermitApproval.comment }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitApproval.assignedAt') }}</span>
          </dt>
          <dd>
            <span v-if="workPermitApproval.assignedAt">{{ formatDateLong(workPermitApproval.assignedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitApproval.decidedAt') }}</span>
          </dt>
          <dd>
            <span v-if="workPermitApproval.decidedAt">{{ formatDateLong(workPermitApproval.decidedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitApproval.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ workPermitApproval.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitApproval.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="workPermitApproval.createdDate">{{ formatDateLong(workPermitApproval.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitApproval.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ workPermitApproval.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitApproval.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="workPermitApproval.lastModifiedDate">{{ formatDateLong(workPermitApproval.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitApproval.workPermit') }}</span>
          </dt>
          <dd>
            <div v-if="workPermitApproval.workPermit">
              <router-link :to="{ name: 'WorkPermitView', params: { workPermitId: workPermitApproval.workPermit.id } }">{{
                workPermitApproval.workPermit.permitNumber
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitApproval.reviewer') }}</span>
          </dt>
          <dd>
            <div v-if="workPermitApproval.reviewer">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: workPermitApproval.reviewer.id } }">{{
                workPermitApproval.reviewer.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitApproval.actionBy') }}</span>
          </dt>
          <dd>
            <div v-if="workPermitApproval.actionBy">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: workPermitApproval.actionBy.id } }">{{
                workPermitApproval.actionBy.fullName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="workPermitApproval.id"
          :to="{ name: 'WorkPermitApprovalEdit', params: { workPermitApprovalId: workPermitApproval.id } }"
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

<script lang="ts" src="./work-permit-approval-details.component.ts"></script>
