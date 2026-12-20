<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="overtimeRegister">
        <h2 class="jh-entity-heading" data-cy="overtimeRegisterDetailsHeading">
          <span>{{ t$('ocmmsApp.overtimeRegister.detail.title') }}</span> {{ overtimeRegister.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.overtimeRegister.requestCode') }}</span>
          </dt>
          <dd>
            <span>{{ overtimeRegister.requestCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overtimeRegister.startDateTime') }}</span>
          </dt>
          <dd>
            <span v-if="overtimeRegister.startDateTime">{{ formatDateLong(overtimeRegister.startDateTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overtimeRegister.endDateTime') }}</span>
          </dt>
          <dd>
            <span v-if="overtimeRegister.endDateTime">{{ formatDateLong(overtimeRegister.endDateTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overtimeRegister.description') }}</span>
          </dt>
          <dd>
            <span>{{ overtimeRegister.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overtimeRegister.overtimeHours') }}</span>
          </dt>
          <dd>
            <span>{{ overtimeRegister.overtimeHours }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overtimeRegister.approvedHours') }}</span>
          </dt>
          <dd>
            <span>{{ overtimeRegister.approvedHours }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overtimeRegister.confirmedHours') }}</span>
          </dt>
          <dd>
            <span>{{ overtimeRegister.confirmedHours }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overtimeRegister.payroll') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.OvertimeRate.' + overtimeRegister.payroll) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overtimeRegister.overtimeType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.OvertimeType.' + overtimeRegister.overtimeType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overtimeRegister.compensationType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.CompensationType.' + overtimeRegister.compensationType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overtimeRegister.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.OvertimeRequestStatus.' + overtimeRegister.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overtimeRegister.submittedAt') }}</span>
          </dt>
          <dd>
            <span v-if="overtimeRegister.submittedAt">{{ formatDateLong(overtimeRegister.submittedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overtimeRegister.requestDate') }}</span>
          </dt>
          <dd>
            <span>{{ overtimeRegister.requestDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overtimeRegister.requestApproveDate') }}</span>
          </dt>
          <dd>
            <span>{{ overtimeRegister.requestApproveDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overtimeRegister.confirmApproveDate') }}</span>
          </dt>
          <dd>
            <span>{{ overtimeRegister.confirmApproveDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overtimeRegister.memo') }}</span>
          </dt>
          <dd>
            <span>{{ overtimeRegister.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overtimeRegister.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ overtimeRegister.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overtimeRegister.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="overtimeRegister.createdDate">{{ formatDateLong(overtimeRegister.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overtimeRegister.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ overtimeRegister.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overtimeRegister.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="overtimeRegister.lastModifiedDate">{{ formatDateLong(overtimeRegister.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overtimeRegister.requester') }}</span>
          </dt>
          <dd>
            <div v-if="overtimeRegister.requester">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: overtimeRegister.requester.id } }">{{
                overtimeRegister.requester.id
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overtimeRegister.approvedBy') }}</span>
          </dt>
          <dd>
            <div v-if="overtimeRegister.approvedBy">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: overtimeRegister.approvedBy.id } }">{{
                overtimeRegister.approvedBy.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.overtimeRegister.confirmedBy') }}</span>
          </dt>
          <dd>
            <div v-if="overtimeRegister.confirmedBy">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: overtimeRegister.confirmedBy.id } }">{{
                overtimeRegister.confirmedBy.fullName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="overtimeRegister.id"
          :to="{ name: 'OvertimeRegisterEdit', params: { overtimeRegisterId: overtimeRegister.id } }"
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

<script lang="ts" src="./overtime-register-details.component.ts"></script>
