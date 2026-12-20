<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.menuItem.home.createOrEditLabel" data-cy="MenuItemCreateUpdateHeading">
          {{ t$('ocmmsApp.menuItem.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="menuItem.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="menuItem.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="menu-item-path">{{ t$('ocmmsApp.menuItem.path') }}</label>
            <input
              type="text"
              class="form-control"
              name="path"
              id="menu-item-path"
              data-cy="path"
              :class="{ valid: !v$.path.$invalid, invalid: v$.path.$invalid }"
              v-model="v$.path.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="menu-item-labelKey">{{ t$('ocmmsApp.menuItem.labelKey') }}</label>
            <input
              type="text"
              class="form-control"
              name="labelKey"
              id="menu-item-labelKey"
              data-cy="labelKey"
              :class="{ valid: !v$.labelKey.$invalid, invalid: v$.labelKey.$invalid }"
              v-model="v$.labelKey.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="menu-item-authorities">{{ t$('ocmmsApp.menuItem.authorities') }}</label>
            <input
              type="text"
              class="form-control"
              name="authorities"
              id="menu-item-authorities"
              data-cy="authorities"
              :class="{ valid: !v$.authorities.$invalid, invalid: v$.authorities.$invalid }"
              v-model="v$.authorities.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="menu-item-displayOrder">{{ t$('ocmmsApp.menuItem.displayOrder') }}</label>
            <input
              type="number"
              class="form-control"
              name="displayOrder"
              id="menu-item-displayOrder"
              data-cy="displayOrder"
              :class="{ valid: !v$.displayOrder.$invalid, invalid: v$.displayOrder.$invalid }"
              v-model.number="v$.displayOrder.$model"
            />
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="newWindow"
              id="menu-item-newWindow"
              data-cy="newWindow"
              :class="{ valid: !v$.newWindow.$invalid, invalid: v$.newWindow.$invalid }"
              v-model="v$.newWindow.$model"
            />
            <label class="form-check-label" for="menu-item-newWindow">{{ t$('ocmmsApp.menuItem.newWindow') }}</label>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="active"
              id="menu-item-active"
              data-cy="active"
              :class="{ valid: !v$.active.$invalid, invalid: v$.active.$invalid }"
              v-model="v$.active.$model"
            />
            <label class="form-check-label" for="menu-item-active">{{ t$('ocmmsApp.menuItem.active') }}</label>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="menu-item-code">{{ t$('ocmmsApp.menuItem.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="menu-item-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="menu-item-createdBy">{{ t$('ocmmsApp.menuItem.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="menu-item-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="menu-item-createdDate">{{ t$('ocmmsApp.menuItem.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="menu-item-createdDate"
                data-cy="createdDate"
                type="datetime-local"
                class="form-control"
                name="createdDate"
                :class="{ valid: !v$.createdDate.$invalid, invalid: v$.createdDate.$invalid }"
                :value="convertDateTimeFromServer(v$.createdDate.$model)"
                @change="updateInstantField('createdDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="menu-item-lastModifiedBy">{{ t$('ocmmsApp.menuItem.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="menu-item-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="menu-item-lastModifiedDate">{{ t$('ocmmsApp.menuItem.lastModifiedDate') }}</label>
            <div class="d-flex">
              <input
                id="menu-item-lastModifiedDate"
                data-cy="lastModifiedDate"
                type="datetime-local"
                class="form-control"
                name="lastModifiedDate"
                :class="{ valid: !v$.lastModifiedDate.$invalid, invalid: v$.lastModifiedDate.$invalid }"
                :value="convertDateTimeFromServer(v$.lastModifiedDate.$model)"
                @change="updateInstantField('lastModifiedDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="menu-item">{{ t$('ocmmsApp.menuItem.menuItem') }}</label>
            <select class="form-select" id="menu-item-menuItem" data-cy="menuItem" name="menuItem" v-model="menuItem.menuItem">
              <option :value="null"></option>
              <option
                :value="menuItem.menuItem && menuItemOption.id === menuItem.menuItem.id ? menuItem.menuItem : menuItemOption"
                v-for="menuItemOption in menuItems"
                :key="menuItemOption.id"
              >
                {{ menuItemOption.code }}
              </option>
            </select>
          </div>
        </div>
        <div>
          <button type="button" id="cancel-save" data-cy="entityCreateCancelButton" class="btn btn-secondary" @click="previousState()">
            <font-awesome-icon icon="ban"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.cancel') }}</span>
          </button>
          <button
            type="submit"
            id="save-entity"
            data-cy="entityCreateSaveButton"
            :disabled="v$.$invalid || isSaving"
            class="btn btn-primary"
          >
            <font-awesome-icon icon="save"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.save') }}</span>
          </button>
        </div>
      </form>
    </div>
  </div>
</template>
<script lang="ts" src="./menu-item-update.component.ts"></script>
