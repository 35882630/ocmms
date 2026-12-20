<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="reportDefine">
        <h2 class="jh-entity-heading" data-cy="reportDefineDetailsHeading">
          <span>{{ t$('ocmmsApp.reportDefine.detail.title') }}</span> {{ reportDefine.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.reportDefine.name') }}</span>
          </dt>
          <dd>
            <span>{{ reportDefine.name }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.reportDefine.parameters') }}</span>
          </dt>
          <dd>
            <span>{{ reportDefine.parameters }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.reportDefine.title') }}</span>
          </dt>
          <dd>
            <span>{{ reportDefine.title }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.reportDefine.entityName') }}</span>
          </dt>
          <dd>
            <span>{{ reportDefine.entityName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.reportDefine.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ reportDefine.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.reportDefine.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="reportDefine.createdDate">{{ formatDateLong(reportDefine.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.reportDefine.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ reportDefine.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.reportDefine.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="reportDefine.lastModifiedDate">{{ formatDateLong(reportDefine.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.reportDefine.reportTemplate') }}</span>
          </dt>
          <dd>
            <span v-for="(reportTemplate, i) in reportDefine.reportTemplates" :key="reportTemplate.id"
              >{{ i > 0 ? ', ' : '' }}
              <router-link :to="{ name: 'ReportTemplateView', params: { reportTemplateId: reportTemplate.id } }">{{
                reportTemplate.id
              }}</router-link>
            </span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="reportDefine.id"
          :to="{ name: 'ReportDefineEdit', params: { reportDefineId: reportDefine.id } }"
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

<script lang="ts" src="./report-define-details.component.ts"></script>
