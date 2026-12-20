<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="lotoHazardousPoint">
        <h2 class="jh-entity-heading" data-cy="lotoHazardousPointDetailsHeading">
          <span>{{ t$('ocmmsApp.lotoHazardousPoint.detail.title') }}</span> {{ lotoHazardousPoint.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.lotoHazardousPoint.location') }}</span>
          </dt>
          <dd>
            <span>{{ lotoHazardousPoint.location }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoHazardousPoint.method') }}</span>
          </dt>
          <dd>
            <span>{{ lotoHazardousPoint.method }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoHazardousPoint.note') }}</span>
          </dt>
          <dd>
            <span>{{ lotoHazardousPoint.note }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoHazardousPoint.pointTag') }}</span>
          </dt>
          <dd>
            <span>{{ lotoHazardousPoint.pointTag }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoHazardousPoint.verification') }}</span>
          </dt>
          <dd>
            <span>{{ lotoHazardousPoint.verification }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoHazardousPoint.energyDimension') }}</span>
          </dt>
          <dd>
            <span>{{ lotoHazardousPoint.energyDimension }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoHazardousPoint.energyRelease') }}</span>
          </dt>
          <dd>
            <span>{{ lotoHazardousPoint.energyRelease }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoHazardousPoint.status') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.LotoStatus.' + lotoHazardousPoint.status) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoHazardousPoint.version') }}</span>
          </dt>
          <dd>
            <span>{{ lotoHazardousPoint.version }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoHazardousPoint.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ lotoHazardousPoint.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoHazardousPoint.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="lotoHazardousPoint.createdDate">{{ formatDateLong(lotoHazardousPoint.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoHazardousPoint.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ lotoHazardousPoint.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoHazardousPoint.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="lotoHazardousPoint.lastModifiedDate">{{ formatDateLong(lotoHazardousPoint.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoHazardousPoint.lotoPotentialHazardous') }}</span>
          </dt>
          <dd>
            <div v-if="lotoHazardousPoint.lotoPotentialHazardous">
              <router-link
                :to="{
                  name: 'LotoPotentialHazardousView',
                  params: { lotoPotentialHazardousId: lotoHazardousPoint.lotoPotentialHazardous.id },
                }"
                >{{ lotoHazardousPoint.lotoPotentialHazardous.code }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoHazardousPoint.developedBy') }}</span>
          </dt>
          <dd>
            <div v-if="lotoHazardousPoint.developedBy">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: lotoHazardousPoint.developedBy.id } }">{{
                lotoHazardousPoint.developedBy.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoHazardousPoint.reviewedBy') }}</span>
          </dt>
          <dd>
            <div v-if="lotoHazardousPoint.reviewedBy">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: lotoHazardousPoint.reviewedBy.id } }">{{
                lotoHazardousPoint.reviewedBy.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoHazardousPoint.releasedBy') }}</span>
          </dt>
          <dd>
            <div v-if="lotoHazardousPoint.releasedBy">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: lotoHazardousPoint.releasedBy.id } }">{{
                lotoHazardousPoint.releasedBy.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.lotoHazardousPoint.lotoLabelInformation') }}</span>
          </dt>
          <dd>
            <span v-for="(lotoLabelInformation, i) in lotoHazardousPoint.lotoLabelInformations" :key="lotoLabelInformation.id"
              >{{ i > 0 ? ', ' : '' }}
              <router-link :to="{ name: 'LotoLabelInformationView', params: { lotoLabelInformationId: lotoLabelInformation.id } }">{{
                lotoLabelInformation.lotoTag
              }}</router-link>
            </span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="lotoHazardousPoint.id"
          :to="{ name: 'LotoHazardousPointEdit', params: { lotoHazardousPointId: lotoHazardousPoint.id } }"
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

<script lang="ts" src="./loto-hazardous-point-details.component.ts"></script>
