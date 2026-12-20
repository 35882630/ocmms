<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="menuItem">
        <h2 class="jh-entity-heading" data-cy="menuItemDetailsHeading">
          <span>{{ t$('ocmmsApp.menuItem.detail.title') }}</span> {{ menuItem.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.menuItem.path') }}</span>
          </dt>
          <dd>
            <span>{{ menuItem.path }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.menuItem.labelKey') }}</span>
          </dt>
          <dd>
            <span>{{ menuItem.labelKey }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.menuItem.authorities') }}</span>
          </dt>
          <dd>
            <span>{{ menuItem.authorities }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.menuItem.displayOrder') }}</span>
          </dt>
          <dd>
            <span>{{ menuItem.displayOrder }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.menuItem.newWindow') }}</span>
          </dt>
          <dd>
            <span>{{ menuItem.newWindow }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.menuItem.active') }}</span>
          </dt>
          <dd>
            <span>{{ menuItem.active }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.menuItem.code') }}</span>
          </dt>
          <dd>
            <span>{{ menuItem.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.menuItem.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ menuItem.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.menuItem.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="menuItem.createdDate">{{ formatDateLong(menuItem.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.menuItem.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ menuItem.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.menuItem.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="menuItem.lastModifiedDate">{{ formatDateLong(menuItem.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.menuItem.menuItem') }}</span>
          </dt>
          <dd>
            <div v-if="menuItem.menuItem">
              <router-link :to="{ name: 'MenuItemView', params: { menuItemId: menuItem.menuItem.id } }">{{
                menuItem.menuItem.code
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link v-if="menuItem.id" :to="{ name: 'MenuItemEdit', params: { menuItemId: menuItem.id } }" custom v-slot="{ navigate }">
          <button @click="navigate" class="btn btn-primary">
            <font-awesome-icon icon="pencil-alt"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.edit') }}</span>
          </button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./menu-item-details.component.ts"></script>
