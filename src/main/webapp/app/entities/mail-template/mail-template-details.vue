<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="mailTemplate">
        <h2 class="jh-entity-heading" data-cy="mailTemplateDetailsHeading">
          <span>{{ t$('ocmmsApp.mailTemplate.detail.title') }}</span> {{ mailTemplate.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.mailTemplate.content') }}</span>
          </dt>
          <dd>
            <span>{{ mailTemplate.content }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.mailTemplate.title') }}</span>
          </dt>
          <dd>
            <span>{{ mailTemplate.title }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.mailTemplate.template') }}</span>
          </dt>
          <dd>
            <span>{{ mailTemplate.template }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.mailTemplate.name') }}</span>
          </dt>
          <dd>
            <span>{{ mailTemplate.name }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.mailTemplate.recepientAddress') }}</span>
          </dt>
          <dd>
            <span>{{ mailTemplate.recepientAddress }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.mailTemplate.copyAddress') }}</span>
          </dt>
          <dd>
            <span>{{ mailTemplate.copyAddress }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.mailTemplate.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ mailTemplate.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.mailTemplate.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="mailTemplate.createdDate">{{ formatDateLong(mailTemplate.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.mailTemplate.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ mailTemplate.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.mailTemplate.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="mailTemplate.lastModifiedDate">{{ formatDateLong(mailTemplate.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.mailTemplate.reportTemplate') }}</span>
          </dt>
          <dd>
            <span v-for="(reportTemplate, i) in mailTemplate.reportTemplates" :key="reportTemplate.id"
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
          v-if="mailTemplate.id"
          :to="{ name: 'MailTemplateEdit', params: { mailTemplateId: mailTemplate.id } }"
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

<script lang="ts" src="./mail-template-details.component.ts"></script>
