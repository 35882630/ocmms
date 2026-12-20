<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="reportTemplate">
        <h2 class="jh-entity-heading" data-cy="reportTemplateDetailsHeading">
          <span>{{ t$('ocmmsApp.reportTemplate.detail.title') }}</span> {{ reportTemplate.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.reportTemplate.entityName') }}</span>
          </dt>
          <dd>
            <span>{{ reportTemplate.entityName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.reportTemplate.description') }}</span>
          </dt>
          <dd>
            <span>{{ reportTemplate.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.reportTemplate.parameters') }}</span>
          </dt>
          <dd>
            <span>{{ reportTemplate.parameters }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.reportTemplate.sqlQuery') }}</span>
          </dt>
          <dd>
            <span>{{ reportTemplate.sqlQuery }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.reportTemplate.reportTemplate') }}</span>
          </dt>
          <dd>
            <span>{{ reportTemplate.reportTemplate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.reportTemplate.title') }}</span>
          </dt>
          <dd>
            <span>{{ reportTemplate.title }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.reportTemplate.subReport') }}</span>
          </dt>
          <dd>
            <span>{{ reportTemplate.subReport }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.reportTemplate.subReportEntityName') }}</span>
          </dt>
          <dd>
            <span>{{ reportTemplate.subReportEntityName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.reportTemplate.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ reportTemplate.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.reportTemplate.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="reportTemplate.createdDate">{{ formatDateLong(reportTemplate.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.reportTemplate.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ reportTemplate.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.reportTemplate.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="reportTemplate.lastModifiedDate">{{ formatDateLong(reportTemplate.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.reportTemplate.mailTemplate') }}</span>
          </dt>
          <dd>
            <span v-for="(mailTemplate, i) in reportTemplate.mailTemplates" :key="mailTemplate.id"
              >{{ i > 0 ? ', ' : '' }}
              <router-link :to="{ name: 'MailTemplateView', params: { mailTemplateId: mailTemplate.id } }">{{
                mailTemplate.title
              }}</router-link>
            </span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.reportTemplate.reportDefine') }}</span>
          </dt>
          <dd>
            <span v-for="(reportDefine, i) in reportTemplate.reportDefines" :key="reportDefine.id"
              >{{ i > 0 ? ', ' : '' }}
              <router-link :to="{ name: 'ReportDefineView', params: { reportDefineId: reportDefine.id } }">{{
                reportDefine.title
              }}</router-link>
            </span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="reportTemplate.id"
          :to="{ name: 'ReportTemplateEdit', params: { reportTemplateId: reportTemplate.id } }"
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

<script lang="ts" src="./report-template-details.component.ts"></script>
