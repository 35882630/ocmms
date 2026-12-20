<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="equipmentType">
        <h2 class="jh-entity-heading" data-cy="equipmentTypeDetailsHeading">
          <span>{{ t$('ocmmsApp.equipmentType.detail.title') }}</span> {{ equipmentType.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.equipmentType.code') }}</span>
          </dt>
          <dd>
            <span>{{ equipmentType.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentType.description') }}</span>
          </dt>
          <dd>
            <span>{{ equipmentType.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentType.root') }}</span>
          </dt>
          <dd>
            <span>{{ equipmentType.root }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentType.memo') }}</span>
          </dt>
          <dd>
            <span>{{ equipmentType.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentType.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ equipmentType.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentType.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="equipmentType.createdDate">{{ formatDateLong(equipmentType.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentType.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ equipmentType.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentType.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="equipmentType.lastModifiedDate">{{ formatDateLong(equipmentType.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.equipmentType.parentEquipmentType') }}</span>
          </dt>
          <dd>
            <div v-if="equipmentType.parentEquipmentType">
              <router-link :to="{ name: 'EquipmentTypeView', params: { equipmentTypeId: equipmentType.parentEquipmentType.id } }">{{
                equipmentType.parentEquipmentType.description
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="equipmentType.id"
          :to="{ name: 'EquipmentTypeEdit', params: { equipmentTypeId: equipmentType.id } }"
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

<script lang="ts" src="./equipment-type-details.component.ts"></script>
