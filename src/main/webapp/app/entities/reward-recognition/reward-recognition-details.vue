<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="rewardRecognition">
        <h2 class="jh-entity-heading" data-cy="rewardRecognitionDetailsHeading">
          <span>{{ t$('ocmmsApp.rewardRecognition.detail.title') }}</span> {{ rewardRecognition.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.rewardRecognition.description') }}</span>
          </dt>
          <dd>
            <span>{{ rewardRecognition.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rewardRecognition.department') }}</span>
          </dt>
          <dd>
            <span>{{ rewardRecognition.department }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rewardRecognition.avatar') }}</span>
          </dt>
          <dd>
            <span>{{ rewardRecognition.avatar }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rewardRecognition.enabled') }}</span>
          </dt>
          <dd>
            <span>{{ rewardRecognition.enabled }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rewardRecognition.memo') }}</span>
          </dt>
          <dd>
            <span>{{ rewardRecognition.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rewardRecognition.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ rewardRecognition.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rewardRecognition.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="rewardRecognition.createdDate">{{ formatDateLong(rewardRecognition.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rewardRecognition.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ rewardRecognition.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rewardRecognition.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="rewardRecognition.lastModifiedDate">{{ formatDateLong(rewardRecognition.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rewardRecognition.member') }}</span>
          </dt>
          <dd>
            <div v-if="rewardRecognition.member">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: rewardRecognition.member.id } }">{{
                rewardRecognition.member.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.rewardRecognition.release') }}</span>
          </dt>
          <dd>
            <div v-if="rewardRecognition.release">
              <router-link :to="{ name: 'OrganizationView', params: { organizationId: rewardRecognition.release.id } }">{{
                rewardRecognition.release.orgName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="rewardRecognition.id"
          :to="{ name: 'RewardRecognitionEdit', params: { rewardRecognitionId: rewardRecognition.id } }"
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

<script lang="ts" src="./reward-recognition-details.component.ts"></script>
