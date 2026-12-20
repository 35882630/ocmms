<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="workPermit">
        <h2 class="jh-entity-heading" data-cy="workPermitDetailsHeading">
          <span>{{ t$('ocmmsApp.workPermit.detail.title') }}</span> {{ workPermit.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.workPermit.permitNumber') }}</span>
          </dt>
          <dd>
            <span>{{ workPermit.permitNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermit.title') }}</span>
          </dt>
          <dd>
            <span>{{ workPermit.title }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermit.workDescription') }}</span>
          </dt>
          <dd>
            <span>{{ workPermit.workDescription }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermit.worksite') }}</span>
          </dt>
          <dd>
            <span>{{ workPermit.worksite }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermit.permitType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.WorkPermitType.' + workPermit.permitType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermit.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.WorkPermitStatus.' + workPermit.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermit.plannedStart') }}</span>
          </dt>
          <dd>
            <span v-if="workPermit.plannedStart">{{ formatDateLong(workPermit.plannedStart) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermit.plannedEnd') }}</span>
          </dt>
          <dd>
            <span v-if="workPermit.plannedEnd">{{ formatDateLong(workPermit.plannedEnd) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermit.submittedAt') }}</span>
          </dt>
          <dd>
            <span v-if="workPermit.submittedAt">{{ formatDateLong(workPermit.submittedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermit.approvedAt') }}</span>
          </dt>
          <dd>
            <span v-if="workPermit.approvedAt">{{ formatDateLong(workPermit.approvedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermit.closedAt') }}</span>
          </dt>
          <dd>
            <span v-if="workPermit.closedAt">{{ formatDateLong(workPermit.closedAt) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermit.emergency') }}</span>
          </dt>
          <dd>
            <span>{{ workPermit.emergency }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermit.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ workPermit.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermit.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="workPermit.createdDate">{{ formatDateLong(workPermit.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermit.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ workPermit.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermit.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="workPermit.lastModifiedDate">{{ formatDateLong(workPermit.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermit.requester') }}</span>
          </dt>
          <dd>
            <div v-if="workPermit.requester">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: workPermit.requester.id } }">{{
                workPermit.requester.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermit.functionalLocation') }}</span>
          </dt>
          <dd>
            <div v-if="workPermit.functionalLocation">
              <router-link :to="{ name: 'FunctionalLocationView', params: { functionalLocationId: workPermit.functionalLocation.id } }">{{
                workPermit.functionalLocation.tag
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermit.equipment') }}</span>
          </dt>
          <dd>
            <div v-if="workPermit.equipment">
              <router-link :to="{ name: 'EquipmentView', params: { equipmentId: workPermit.equipment.id } }">{{
                workPermit.equipment.tag
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.workPermit.supportingDocuments') }}</span>
          </dt>
          <dd>
            <span v-for="(supportingDocuments, i) in workPermit.supportingDocumentses" :key="supportingDocuments.id"
              >{{ i > 0 ? ', ' : '' }}
              <router-link :to="{ name: 'DocumentView', params: { documentId: supportingDocuments.id } }">{{
                supportingDocuments.title
              }}</router-link>
            </span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="workPermit.id"
          :to="{ name: 'WorkPermitEdit', params: { workPermitId: workPermit.id } }"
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

<script lang="ts" src="./work-permit-details.component.ts"></script>
