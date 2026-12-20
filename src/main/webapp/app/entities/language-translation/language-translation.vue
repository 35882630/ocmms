<template>
  <div>
    <h2 id="page-heading" data-cy="LanguageTranslationHeading">
      <span id="language-translation">{{ t$('ocmmsApp.languageTranslation.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.languageTranslation.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'LanguageTranslationCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-language-translation"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.languageTranslation.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && languageTranslations?.length === 0">
      <span>{{ t$('ocmmsApp.languageTranslation.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="languageTranslations?.length > 0">
      <table class="table table-striped" aria-describedby="languageTranslations">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ket')">
              <span>{{ t$('ocmmsApp.languageTranslation.ket') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="ket"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('key')">
              <span>{{ t$('ocmmsApp.languageTranslation.key') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="key"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('zh')">
              <span>{{ t$('ocmmsApp.languageTranslation.zh') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="zh"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('en')">
              <span>{{ t$('ocmmsApp.languageTranslation.en') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="en"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.languageTranslation.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.languageTranslation.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.languageTranslation.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.languageTranslation.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="languageTranslation in languageTranslations" :key="languageTranslation.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'LanguageTranslationView', params: { languageTranslationId: languageTranslation.id } }">{{
                languageTranslation.id
              }}</router-link>
            </td>
            <td>{{ languageTranslation.ket }}</td>
            <td>{{ languageTranslation.key }}</td>
            <td>{{ languageTranslation.zh }}</td>
            <td>{{ languageTranslation.en }}</td>
            <td>{{ languageTranslation.createdBy }}</td>
            <td>{{ formatDateShort(languageTranslation.createdDate) || '' }}</td>
            <td>{{ languageTranslation.lastModifiedBy }}</td>
            <td>{{ formatDateShort(languageTranslation.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'LanguageTranslationView', params: { languageTranslationId: languageTranslation.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'LanguageTranslationEdit', params: { languageTranslationId: languageTranslation.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(languageTranslation)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.languageTranslation.delete.question" data-cy="languageTranslationDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-languageTranslation-heading">{{ t$('ocmmsApp.languageTranslation.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-languageTranslation"
            data-cy="entityConfirmDeleteButton"
            @click="removeLanguageTranslation"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="languageTranslations?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./language-translation.component.ts"></script>
