<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="hotWorkPermit">
        <h2 class="jh-entity-heading" data-cy="hotWorkPermitDetailsHeading">
          <span>{{ t$('ocmmsApp.hotWorkPermit.detail.title') }}</span> {{ hotWorkPermit.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.hotWorkPermit.activityType') }}</span>
          </dt>
          <dd>
            <span>{{ hotWorkPermit.activityType }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.hotWorkPermit.fireWatchRequired') }}</span>
          </dt>
          <dd>
            <span>{{ hotWorkPermit.fireWatchRequired }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.hotWorkPermit.fireWatchName') }}</span>
          </dt>
          <dd>
            <span>{{ hotWorkPermit.fireWatchName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.hotWorkPermit.fireExtinguisherAvailable') }}</span>
          </dt>
          <dd>
            <span>{{ hotWorkPermit.fireExtinguisherAvailable }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.hotWorkPermit.combustibleMaterialsCleared') }}</span>
          </dt>
          <dd>
            <span>{{ hotWorkPermit.combustibleMaterialsCleared }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.hotWorkPermit.gasTestRequired') }}</span>
          </dt>
          <dd>
            <span>{{ hotWorkPermit.gasTestRequired }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.hotWorkPermit.gasTestResult') }}</span>
          </dt>
          <dd>
            <span>{{ hotWorkPermit.gasTestResult }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.hotWorkPermit.fireBlanketUsed') }}</span>
          </dt>
          <dd>
            <span>{{ hotWorkPermit.fireBlanketUsed }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.hotWorkPermit.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ hotWorkPermit.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.hotWorkPermit.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="hotWorkPermit.createdDate">{{ formatDateLong(hotWorkPermit.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.hotWorkPermit.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ hotWorkPermit.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.hotWorkPermit.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="hotWorkPermit.lastModifiedDate">{{ formatDateLong(hotWorkPermit.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.hotWorkPermit.workPermit') }}</span>
          </dt>
          <dd>
            <div v-if="hotWorkPermit.workPermit">
              <router-link :to="{ name: 'WorkPermitView', params: { workPermitId: hotWorkPermit.workPermit.id } }">{{
                hotWorkPermit.workPermit.permitNumber
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="hotWorkPermit.id"
          :to="{ name: 'HotWorkPermitEdit', params: { hotWorkPermitId: hotWorkPermit.id } }"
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

<script lang="ts" src="./hot-work-permit-details.component.ts"></script>
