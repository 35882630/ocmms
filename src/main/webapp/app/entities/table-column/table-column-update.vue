<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.tableColumn.home.createOrEditLabel" data-cy="TableColumnCreateUpdateHeading">
          {{ t$('ocmmsApp.tableColumn.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="tableColumn.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="tableColumn.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="table-column-entityRoute">{{ t$('ocmmsApp.tableColumn.entityRoute') }}</label>
            <input
              type="text"
              class="form-control"
              name="entityRoute"
              id="table-column-entityRoute"
              data-cy="entityRoute"
              :class="{ valid: !v$.entityRoute.$invalid, invalid: v$.entityRoute.$invalid }"
              v-model="v$.entityRoute.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="table-column-tableName">{{ t$('ocmmsApp.tableColumn.tableName') }}</label>
            <input
              type="text"
              class="form-control"
              name="tableName"
              id="table-column-tableName"
              data-cy="tableName"
              :class="{ valid: !v$.tableName.$invalid, invalid: v$.tableName.$invalid }"
              v-model="v$.tableName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="table-column-fieldName">{{ t$('ocmmsApp.tableColumn.fieldName') }}</label>
            <input
              type="text"
              class="form-control"
              name="fieldName"
              id="table-column-fieldName"
              data-cy="fieldName"
              :class="{ valid: !v$.fieldName.$invalid, invalid: v$.fieldName.$invalid }"
              v-model="v$.fieldName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="table-column-displayField">{{ t$('ocmmsApp.tableColumn.displayField') }}</label>
            <input
              type="text"
              class="form-control"
              name="displayField"
              id="table-column-displayField"
              data-cy="displayField"
              :class="{ valid: !v$.displayField.$invalid, invalid: v$.displayField.$invalid }"
              v-model="v$.displayField.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="table-column-sortField">{{ t$('ocmmsApp.tableColumn.sortField') }}</label>
            <input
              type="text"
              class="form-control"
              name="sortField"
              id="table-column-sortField"
              data-cy="sortField"
              :class="{ valid: !v$.sortField.$invalid, invalid: v$.sortField.$invalid }"
              v-model="v$.sortField.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="table-column-labelKey">{{ t$('ocmmsApp.tableColumn.labelKey') }}</label>
            <input
              type="text"
              class="form-control"
              name="labelKey"
              id="table-column-labelKey"
              data-cy="labelKey"
              :class="{ valid: !v$.labelKey.$invalid, invalid: v$.labelKey.$invalid }"
              v-model="v$.labelKey.$model"
            />
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="sortable"
              id="table-column-sortable"
              data-cy="sortable"
              :class="{ valid: !v$.sortable.$invalid, invalid: v$.sortable.$invalid }"
              v-model="v$.sortable.$model"
            />
            <label class="form-check-label" for="table-column-sortable">{{ t$('ocmmsApp.tableColumn.sortable') }}</label>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="defaultVisible"
              id="table-column-defaultVisible"
              data-cy="defaultVisible"
              :class="{ valid: !v$.defaultVisible.$invalid, invalid: v$.defaultVisible.$invalid }"
              v-model="v$.defaultVisible.$model"
            />
            <label class="form-check-label" for="table-column-defaultVisible">{{ t$('ocmmsApp.tableColumn.defaultVisible') }}</label>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="table-column-width">{{ t$('ocmmsApp.tableColumn.width') }}</label>
            <input
              type="number"
              class="form-control"
              name="width"
              id="table-column-width"
              data-cy="width"
              :class="{ valid: !v$.width.$invalid, invalid: v$.width.$invalid }"
              v-model.number="v$.width.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="table-column-displayOrder">{{ t$('ocmmsApp.tableColumn.displayOrder') }}</label>
            <input
              type="number"
              class="form-control"
              name="displayOrder"
              id="table-column-displayOrder"
              data-cy="displayOrder"
              :class="{ valid: !v$.displayOrder.$invalid, invalid: v$.displayOrder.$invalid }"
              v-model.number="v$.displayOrder.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="table-column-createdBy">{{ t$('ocmmsApp.tableColumn.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="table-column-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="table-column-createdDate">{{ t$('ocmmsApp.tableColumn.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="table-column-createdDate"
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
            <label class="form-control-label" for="table-column-lastModifiedBy">{{ t$('ocmmsApp.tableColumn.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="table-column-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="table-column-lastModifiedDate">{{ t$('ocmmsApp.tableColumn.lastModifiedDate') }}</label>
            <div class="d-flex">
              <input
                id="table-column-lastModifiedDate"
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
<script lang="ts" src="./table-column-update.component.ts"></script>
