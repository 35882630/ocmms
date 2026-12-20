<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="functionalLocation">
        <h2 class="jh-entity-heading" data-cy="functionalLocationDetailsHeading">
          <span>{{ t$('ocmmsApp.functionalLocation.detail.title') }}</span> {{ functionalLocation.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.functionalLocation.root') }}</span>
          </dt>
          <dd>
            <span>{{ functionalLocation.root }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.functionalLocation.tag') }}</span>
          </dt>
          <dd>
            <span>{{ functionalLocation.tag }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.functionalLocation.description') }}</span>
          </dt>
          <dd>
            <span>{{ functionalLocation.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.functionalLocation.memo') }}</span>
          </dt>
          <dd>
            <span>{{ functionalLocation.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.functionalLocation.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ functionalLocation.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.functionalLocation.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="functionalLocation.createdDate">{{ formatDateLong(functionalLocation.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.functionalLocation.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ functionalLocation.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.functionalLocation.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="functionalLocation.lastModifiedDate">{{ formatDateLong(functionalLocation.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.functionalLocation.abcIndicator') }}</span>
          </dt>
          <dd>
            <div v-if="functionalLocation.abcIndicator">
              <router-link :to="{ name: 'AbcIndicatorView', params: { abcIndicatorId: functionalLocation.abcIndicator.id } }">{{
                functionalLocation.abcIndicator.indicator
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.functionalLocation.organization') }}</span>
          </dt>
          <dd>
            <div v-if="functionalLocation.organization">
              <router-link :to="{ name: 'OrganizationView', params: { organizationId: functionalLocation.organization.id } }">{{
                functionalLocation.organization.orgName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.functionalLocation.plantSection') }}</span>
          </dt>
          <dd>
            <div v-if="functionalLocation.plantSection">
              <router-link :to="{ name: 'PlantSectionView', params: { plantSectionId: functionalLocation.plantSection.id } }">{{
                functionalLocation.plantSection.description
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.functionalLocation.plantLocation') }}</span>
          </dt>
          <dd>
            <div v-if="functionalLocation.plantLocation">
              <router-link :to="{ name: 'PlantLocationView', params: { plantLocationId: functionalLocation.plantLocation.id } }">{{
                functionalLocation.plantLocation.description
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.functionalLocation.owner') }}</span>
          </dt>
          <dd>
            <div v-if="functionalLocation.owner">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: functionalLocation.owner.id } }">{{
                functionalLocation.owner.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.functionalLocation.parentLocation') }}</span>
          </dt>
          <dd>
            <div v-if="functionalLocation.parentLocation">
              <router-link
                :to="{ name: 'FunctionalLocationView', params: { functionalLocationId: functionalLocation.parentLocation.id } }"
                >{{ functionalLocation.parentLocation.tag }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.functionalLocation.workTask') }}</span>
          </dt>
          <dd>
            <span v-for="(workTask, i) in functionalLocation.workTasks" :key="workTask.id"
              >{{ i > 0 ? ', ' : '' }}
              <router-link :to="{ name: 'WorkTaskView', params: { workTaskId: workTask.id } }">{{ workTask.id }}</router-link>
            </span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="functionalLocation.id"
          :to="{ name: 'FunctionalLocationEdit', params: { functionalLocationId: functionalLocation.id } }"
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

<script lang="ts" src="./functional-location-details.component.ts"></script>
