<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="languageTranslation">
        <h2 class="jh-entity-heading" data-cy="languageTranslationDetailsHeading">
          <span>{{ t$('ocmmsApp.languageTranslation.detail.title') }}</span> {{ languageTranslation.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.languageTranslation.ket') }}</span>
          </dt>
          <dd>
            <span>{{ languageTranslation.ket }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.languageTranslation.key') }}</span>
          </dt>
          <dd>
            <span>{{ languageTranslation.key }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.languageTranslation.zh') }}</span>
          </dt>
          <dd>
            <span>{{ languageTranslation.zh }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.languageTranslation.en') }}</span>
          </dt>
          <dd>
            <span>{{ languageTranslation.en }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.languageTranslation.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ languageTranslation.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.languageTranslation.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="languageTranslation.createdDate">{{ formatDateLong(languageTranslation.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.languageTranslation.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ languageTranslation.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.languageTranslation.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="languageTranslation.lastModifiedDate">{{ formatDateLong(languageTranslation.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="languageTranslation.id"
          :to="{ name: 'LanguageTranslationEdit', params: { languageTranslationId: languageTranslation.id } }"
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

<script lang="ts" src="./language-translation-details.component.ts"></script>
