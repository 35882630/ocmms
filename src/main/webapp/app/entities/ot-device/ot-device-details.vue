<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="otDevice">
        <h2 class="jh-entity-heading" data-cy="otDeviceDetailsHeading">
          <span>{{ t$('ocmmsApp.otDevice.detail.title') }}</span> {{ otDevice.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.otDevice.description') }}</span>
          </dt>
          <dd>
            <span>{{ otDevice.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otDevice.name') }}</span>
          </dt>
          <dd>
            <span>{{ otDevice.name }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otDevice.ipAddress') }}</span>
          </dt>
          <dd>
            <span>{{ otDevice.ipAddress }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otDevice.memo') }}</span>
          </dt>
          <dd>
            <span>{{ otDevice.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otDevice.model') }}</span>
          </dt>
          <dd>
            <span>{{ otDevice.model }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otDevice.location') }}</span>
          </dt>
          <dd>
            <span>{{ otDevice.location }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otDevice.subnetMask') }}</span>
          </dt>
          <dd>
            <span>{{ otDevice.subnetMask }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otDevice.userName') }}</span>
          </dt>
          <dd>
            <span>{{ otDevice.userName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otDevice.password') }}</span>
          </dt>
          <dd>
            <span>{{ otDevice.password }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otDevice.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ otDevice.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otDevice.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="otDevice.createdDate">{{ formatDateLong(otDevice.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otDevice.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ otDevice.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.otDevice.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="otDevice.lastModifiedDate">{{ formatDateLong(otDevice.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link v-if="otDevice.id" :to="{ name: 'OtDeviceEdit', params: { otDeviceId: otDevice.id } }" custom v-slot="{ navigate }">
          <button @click="navigate" class="btn btn-primary">
            <font-awesome-icon icon="pencil-alt"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.edit') }}</span>
          </button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./ot-device-details.component.ts"></script>
