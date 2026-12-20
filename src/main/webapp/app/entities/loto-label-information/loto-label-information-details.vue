<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="lotoLabelInformation">
        <h2 class="jh-entity-heading" data-cy="lotoLabelInformationDetailsHeading">
          <span>{{ t$('ocmmsApp.lotoLabelInformation.detail.title') }}</span> {{ lotoLabelInformation.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.lotoLabelInformation.barContent') }}</span>
          </dt>
          <dd>
            <span>{{ lotoLabelInformation.barContent }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoLabelInformation.lotoTag') }}</span>
          </dt>
          <dd>
            <span>{{ lotoLabelInformation.lotoTag }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoLabelInformation.nextReviewDate') }}</span>
          </dt>
          <dd>
            <span>{{ lotoLabelInformation.nextReviewDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoLabelInformation.note') }}</span>
          </dt>
          <dd>
            <span>{{ lotoLabelInformation.note }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoLabelInformation.deviceDescription') }}</span>
          </dt>
          <dd>
            <span>{{ lotoLabelInformation.deviceDescription }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoLabelInformation.location') }}</span>
          </dt>
          <dd>
            <span>{{ lotoLabelInformation.location }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoLabelInformation.memo') }}</span>
          </dt>
          <dd>
            <span>{{ lotoLabelInformation.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoLabelInformation.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.LotoStatus.' + lotoLabelInformation.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoLabelInformation.developedDate') }}</span>
          </dt>
          <dd>
            <span v-if="lotoLabelInformation.developedDate">{{ formatDateLong(lotoLabelInformation.developedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoLabelInformation.reviewedDate') }}</span>
          </dt>
          <dd>
            <span v-if="lotoLabelInformation.reviewedDate">{{ formatDateLong(lotoLabelInformation.reviewedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoLabelInformation.processComment') }}</span>
          </dt>
          <dd>
            <span>{{ lotoLabelInformation.processComment }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoLabelInformation.releasedDate') }}</span>
          </dt>
          <dd>
            <span v-if="lotoLabelInformation.releasedDate">{{ formatDateLong(lotoLabelInformation.releasedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoLabelInformation.version') }}</span>
          </dt>
          <dd>
            <span>{{ lotoLabelInformation.version }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoLabelInformation.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ lotoLabelInformation.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoLabelInformation.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="lotoLabelInformation.createdDate">{{ formatDateLong(lotoLabelInformation.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoLabelInformation.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ lotoLabelInformation.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoLabelInformation.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="lotoLabelInformation.lastModifiedDate">{{ formatDateLong(lotoLabelInformation.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoLabelInformation.developedBy') }}</span>
          </dt>
          <dd>
            <div v-if="lotoLabelInformation.developedBy">
              <router-link
                :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: lotoLabelInformation.developedBy.id } }"
                >{{ lotoLabelInformation.developedBy.fullName }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoLabelInformation.reviewedBy') }}</span>
          </dt>
          <dd>
            <div v-if="lotoLabelInformation.reviewedBy">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: lotoLabelInformation.reviewedBy.id } }">{{
                lotoLabelInformation.reviewedBy.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoLabelInformation.releasedBy') }}</span>
          </dt>
          <dd>
            <div v-if="lotoLabelInformation.releasedBy">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: lotoLabelInformation.releasedBy.id } }">{{
                lotoLabelInformation.releasedBy.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoLabelInformation.lotoGeneralInformation') }}</span>
          </dt>
          <dd>
            <div v-if="lotoLabelInformation.lotoGeneralInformation">
              <router-link
                :to="{
                  name: 'LotoGeneralInformationView',
                  params: { lotoGeneralInformationId: lotoLabelInformation.lotoGeneralInformation.id },
                }"
                >{{ lotoLabelInformation.lotoGeneralInformation.title }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoLabelInformation.lotoHazardousPoint') }}</span>
          </dt>
          <dd>
            <span v-for="(lotoHazardousPoint, i) in lotoLabelInformation.lotoHazardousPoints" :key="lotoHazardousPoint.id"
              >{{ i > 0 ? ', ' : '' }}
              <router-link :to="{ name: 'LotoHazardousPointView', params: { lotoHazardousPointId: lotoHazardousPoint.id } }">{{
                lotoHazardousPoint.id
              }}</router-link>
            </span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="lotoLabelInformation.id"
          :to="{ name: 'LotoLabelInformationEdit', params: { lotoLabelInformationId: lotoLabelInformation.id } }"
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

<script lang="ts" src="./loto-label-information-details.component.ts"></script>
