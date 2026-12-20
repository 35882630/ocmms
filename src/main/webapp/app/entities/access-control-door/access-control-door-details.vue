<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="accessControlDoor">
        <h2 class="jh-entity-heading" data-cy="accessControlDoorDetailsHeading">
          <span>{{ t$('ocmmsApp.accessControlDoor.detail.title') }}</span> {{ accessControlDoor.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.accessControlDoor.doorIndexCode') }}</span>
          </dt>
          <dd>
            <span>{{ accessControlDoor.doorIndexCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.accessControlDoor.doorName') }}</span>
          </dt>
          <dd>
            <span>{{ accessControlDoor.doorName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.accessControlDoor.memo') }}</span>
          </dt>
          <dd>
            <span>{{ accessControlDoor.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.accessControlDoor.description') }}</span>
          </dt>
          <dd>
            <span>{{ accessControlDoor.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.accessControlDoor.functionType') }}</span>
          </dt>
          <dd>
            <span>{{ t$('ocmmsApp.DoorFunctionType.' + accessControlDoor.functionType) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.accessControlDoor.inAndOutType') }}</span>
          </dt>
          <dd>
            <span>{{ accessControlDoor.inAndOutType }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.accessControlDoor.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ accessControlDoor.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.accessControlDoor.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="accessControlDoor.createdDate">{{ formatDateLong(accessControlDoor.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.accessControlDoor.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ accessControlDoor.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.accessControlDoor.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="accessControlDoor.lastModifiedDate">{{ formatDateLong(accessControlDoor.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="accessControlDoor.id"
          :to="{ name: 'AccessControlDoorEdit', params: { accessControlDoorId: accessControlDoor.id } }"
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

<script lang="ts" src="./access-control-door-details.component.ts"></script>
