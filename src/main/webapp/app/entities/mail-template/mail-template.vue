<template>
  <div>
    <h2 id="page-heading" data-cy="MailTemplateHeading">
      <span id="mail-template">{{ t$('ocmmsApp.mailTemplate.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.mailTemplate.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'MailTemplateCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-mail-template"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.mailTemplate.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && mailTemplates?.length === 0">
      <span>{{ t$('ocmmsApp.mailTemplate.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="mailTemplates?.length > 0">
      <table class="table table-striped" aria-describedby="mailTemplates">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('content')">
              <span>{{ t$('ocmmsApp.mailTemplate.content') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="content"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('title')">
              <span>{{ t$('ocmmsApp.mailTemplate.title') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="title"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('template')">
              <span>{{ t$('ocmmsApp.mailTemplate.template') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="template"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('name')">
              <span>{{ t$('ocmmsApp.mailTemplate.name') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="name"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('recepientAddress')">
              <span>{{ t$('ocmmsApp.mailTemplate.recepientAddress') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="recepientAddress"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('copyAddress')">
              <span>{{ t$('ocmmsApp.mailTemplate.copyAddress') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="copyAddress"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.mailTemplate.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.mailTemplate.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.mailTemplate.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.mailTemplate.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="mailTemplate in mailTemplates" :key="mailTemplate.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'MailTemplateView', params: { mailTemplateId: mailTemplate.id } }">{{
                mailTemplate.id
              }}</router-link>
            </td>
            <td>{{ mailTemplate.content }}</td>
            <td>{{ mailTemplate.title }}</td>
            <td>{{ mailTemplate.template }}</td>
            <td>{{ mailTemplate.name }}</td>
            <td>{{ mailTemplate.recepientAddress }}</td>
            <td>{{ mailTemplate.copyAddress }}</td>
            <td>{{ mailTemplate.createdBy }}</td>
            <td>{{ formatDateShort(mailTemplate.createdDate) || '' }}</td>
            <td>{{ mailTemplate.lastModifiedBy }}</td>
            <td>{{ formatDateShort(mailTemplate.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'MailTemplateView', params: { mailTemplateId: mailTemplate.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'MailTemplateEdit', params: { mailTemplateId: mailTemplate.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(mailTemplate)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
                  <font-awesome-icon icon="trash"></font-awesome-icon>
                  <span class="d-none d-md-inline">{{ t$('entity.action.delete') }}</span>
                </b-button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
    <b-modal ref="removeEntity" id="removeEntity">
      <template #title>
        <span id="ocmmsApp.mailTemplate.delete.question" data-cy="mailTemplateDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-mailTemplate-heading">{{ t$('ocmmsApp.mailTemplate.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-mailTemplate"
            data-cy="entityConfirmDeleteButton"
            @click="removeMailTemplate"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="mailTemplates?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./mail-template.component.ts"></script>
