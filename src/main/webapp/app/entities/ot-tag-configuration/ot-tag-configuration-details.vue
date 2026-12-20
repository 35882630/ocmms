<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="otTagConfiguration">
        <h2 class="jh-entity-heading" data-cy="otTagConfigurationDetailsHeading">
          <span>{{ t$('ocmmsApp.otTagConfiguration.detail.title') }}</span> {{ otTagConfiguration.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.otTagConfiguration.tagName') }}</span>
          </dt>
          <dd>
            <span>{{ otTagConfiguration.tagName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otTagConfiguration.tagAddress') }}</span>
          </dt>
          <dd>
            <span>{{ otTagConfiguration.tagAddress }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otTagConfiguration.tagType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.OtTagType.' + otTagConfiguration.tagType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otTagConfiguration.unit') }}</span>
          </dt>
          <dd>
            <span>{{ otTagConfiguration.unit }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otTagConfiguration.gain') }}</span>
          </dt>
          <dd>
            <span>{{ otTagConfiguration.gain }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otTagConfiguration.quantity') }}</span>
          </dt>
          <dd>
            <span>{{ otTagConfiguration.quantity }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otTagConfiguration.valueRange') }}</span>
          </dt>
          <dd>
            <span>{{ otTagConfiguration.valueRange }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otTagConfiguration.description') }}</span>
          </dt>
          <dd>
            <span>{{ otTagConfiguration.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otTagConfiguration.singleValue') }}</span>
          </dt>
          <dd>
            <span>{{ otTagConfiguration.singleValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otTagConfiguration.capacity') }}</span>
          </dt>
          <dd>
            <span>{{ otTagConfiguration.capacity }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otTagConfiguration.dataType') }}</span>
          </dt>
          <dd>
            <span>{{ otTagConfiguration.dataType }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otTagConfiguration.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ otTagConfiguration.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otTagConfiguration.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="otTagConfiguration.createdDate">{{ formatDateLong(otTagConfiguration.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otTagConfiguration.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ otTagConfiguration.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otTagConfiguration.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="otTagConfiguration.lastModifiedDate">{{ formatDateLong(otTagConfiguration.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otTagConfiguration.dataSource') }}</span>
          </dt>
          <dd>
            <div v-if="otTagConfiguration.dataSource">
              <router-link :to="{ name: 'OtDataSourceView', params: { otDataSourceId: otTagConfiguration.dataSource.id } }">{{
                otTagConfiguration.dataSource.name
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="otTagConfiguration.id"
          :to="{ name: 'OtTagConfigurationEdit', params: { otTagConfigurationId: otTagConfiguration.id } }"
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

<script lang="ts" src="./ot-tag-configuration-details.component.ts"></script>
