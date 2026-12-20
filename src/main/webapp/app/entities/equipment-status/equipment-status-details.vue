<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="equipmentStatus">
        <h2 class="jh-entity-heading" data-cy="equipmentStatusDetailsHeading">
          <span>{{ t$('ocmmsApp.equipmentStatus.detail.title') }}</span> {{ equipmentStatus.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.equipmentStatus.code') }}</span>
          </dt>
          <dd>
            <span>{{ equipmentStatus.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentStatus.description') }}</span>
          </dt>
          <dd>
            <span>{{ equipmentStatus.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentStatus.memo') }}</span>
          </dt>
          <dd>
            <span>{{ equipmentStatus.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentStatus.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ equipmentStatus.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentStatus.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="equipmentStatus.createdDate">{{ formatDateLong(equipmentStatus.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentStatus.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ equipmentStatus.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentStatus.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="equipmentStatus.lastModifiedDate">{{ formatDateLong(equipmentStatus.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="equipmentStatus.id"
          :to="{ name: 'EquipmentStatusEdit', params: { equipmentStatusId: equipmentStatus.id } }"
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

<script lang="ts" src="./equipment-status-details.component.ts"></script>
