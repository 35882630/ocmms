<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="specialEquipment">
        <h2 class="jh-entity-heading" data-cy="specialEquipmentDetailsHeading">
          <span>{{ t$('ocmmsApp.specialEquipment.detail.title') }}</span> {{ specialEquipment.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.specialEquipment.buildDate') }}</span>
          </dt>
          <dd>
            <span>{{ specialEquipment.buildDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.specialEquipment.buildUnitName') }}</span>
          </dt>
          <dd>
            <span>{{ specialEquipment.buildUnitName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.specialEquipment.buildUnitUnitCode') }}</span>
          </dt>
          <dd>
            <span>{{ specialEquipment.buildUnitUnitCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.specialEquipment.unitName') }}</span>
          </dt>
          <dd>
            <span>{{ specialEquipment.unitName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.specialEquipment.desUseDate') }}</span>
          </dt>
          <dd>
            <span>{{ specialEquipment.desUseDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.specialEquipment.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ specialEquipment.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.specialEquipment.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="specialEquipment.createdDate">{{ formatDateLong(specialEquipment.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.specialEquipment.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ specialEquipment.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.specialEquipment.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="specialEquipment.lastModifiedDate">{{ formatDateLong(specialEquipment.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="specialEquipment.id"
          :to="{ name: 'SpecialEquipmentEdit', params: { specialEquipmentId: specialEquipment.id } }"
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

<script lang="ts" src="./special-equipment-details.component.ts"></script>
