<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="ppeType">
        <h2 class="jh-entity-heading" data-cy="ppeTypeDetailsHeading">
          <span>{{ t$('ocmmsApp.ppeType.detail.title') }}</span> {{ ppeType.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.ppeType.ppeCode') }}</span>
          </dt>
          <dd>
            <span>{{ ppeType.ppeCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ppeType.name') }}</span>
          </dt>
          <dd>
            <span>{{ ppeType.name }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ppeType.category') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.PpeCategory.' + ppeType.category) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ppeType.description') }}</span>
          </dt>
          <dd>
            <span>{{ ppeType.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ppeType.standard') }}</span>
          </dt>
          <dd>
            <span>{{ ppeType.standard }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ppeType.active') }}</span>
          </dt>
          <dd>
            <span>{{ ppeType.active }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ppeType.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ ppeType.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ppeType.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="ppeType.createdDate">{{ formatDateLong(ppeType.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ppeType.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ ppeType.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.ppeType.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="ppeType.lastModifiedDate">{{ formatDateLong(ppeType.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link v-if="ppeType.id" :to="{ name: 'PpeTypeEdit', params: { ppeTypeId: ppeType.id } }" custom v-slot="{ navigate }">
          <button @click="navigate" class="btn btn-primary">
            <font-awesome-icon icon="pencil-alt"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.edit') }}</span>
          </button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./ppe-type-details.component.ts"></script>
