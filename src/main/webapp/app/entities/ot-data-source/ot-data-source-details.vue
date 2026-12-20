<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="otDataSource">
        <h2 class="jh-entity-heading" data-cy="otDataSourceDetailsHeading">
          <span>{{ t$('ocmmsApp.otDataSource.detail.title') }}</span> {{ otDataSource.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.otDataSource.name') }}</span>
          </dt>
          <dd>
            <span>{{ otDataSource.name }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otDataSource.connectionString') }}</span>
          </dt>
          <dd>
            <span>{{ otDataSource.connectionString }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otDataSource.description') }}</span>
          </dt>
          <dd>
            <span>{{ otDataSource.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otDataSource.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ otDataSource.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otDataSource.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="otDataSource.createdDate">{{ formatDateLong(otDataSource.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otDataSource.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ otDataSource.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otDataSource.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="otDataSource.lastModifiedDate">{{ formatDateLong(otDataSource.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otDataSource.otDevice') }}</span>
          </dt>
          <dd>
            <div v-if="otDataSource.otDevice">
              <router-link :to="{ name: 'OtDeviceView', params: { otDeviceId: otDataSource.otDevice.id } }">{{
                otDataSource.otDevice.name
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="otDataSource.id"
          :to="{ name: 'OtDataSourceEdit', params: { otDataSourceId: otDataSource.id } }"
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

<script lang="ts" src="./ot-data-source-details.component.ts"></script>
