<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="workPermitPpe">
        <h2 class="jh-entity-heading" data-cy="workPermitPpeDetailsHeading">
          <span>{{ t$('ocmmsApp.workPermitPpe.detail.title') }}</span> {{ workPermitPpe.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.workPermitPpe.quantityRequired') }}</span>
          </dt>
          <dd>
            <span>{{ workPermitPpe.quantityRequired }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitPpe.verified') }}</span>
          </dt>
          <dd>
            <span>{{ workPermitPpe.verified }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitPpe.verificationNote') }}</span>
          </dt>
          <dd>
            <span>{{ workPermitPpe.verificationNote }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitPpe.verifiedAt') }}</span>
          </dt>
          <dd>
            <span v-if="workPermitPpe.verifiedAt">{{ formatDateLong(workPermitPpe.verifiedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitPpe.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ workPermitPpe.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitPpe.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="workPermitPpe.createdDate">{{ formatDateLong(workPermitPpe.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitPpe.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ workPermitPpe.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitPpe.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="workPermitPpe.lastModifiedDate">{{ formatDateLong(workPermitPpe.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitPpe.workPermit') }}</span>
          </dt>
          <dd>
            <div v-if="workPermitPpe.workPermit">
              <router-link :to="{ name: 'WorkPermitView', params: { workPermitId: workPermitPpe.workPermit.id } }">{{
                workPermitPpe.workPermit.permitNumber
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitPpe.ppeType') }}</span>
          </dt>
          <dd>
            <div v-if="workPermitPpe.ppeType">
              <router-link :to="{ name: 'PpeTypeView', params: { ppeTypeId: workPermitPpe.ppeType.id } }">{{
                workPermitPpe.ppeType.ppeCode
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermitPpe.verifiedBy') }}</span>
          </dt>
          <dd>
            <div v-if="workPermitPpe.verifiedBy">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: workPermitPpe.verifiedBy.id } }">{{
                workPermitPpe.verifiedBy.fullName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="workPermitPpe.id"
          :to="{ name: 'WorkPermitPpeEdit', params: { workPermitPpeId: workPermitPpe.id } }"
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

<script lang="ts" src="./work-permit-ppe-details.component.ts"></script>
