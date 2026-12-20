<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.procurementInformation.home.createOrEditLabel" data-cy="ProcurementInformationCreateUpdateHeading">
          {{ t$('ocmmsApp.procurementInformation.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="procurementInformation.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="procurementInformation.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="procurement-information-requisitionDate">{{
              t$('ocmmsApp.procurementInformation.requisitionDate')
            }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="procurement-information-requisitionDate"
                  v-model="v$.requisitionDate.$model"
                  name="requisitionDate"
                  class="form-control"
                  :locale="currentLanguage"
                  button-only
                  today-button
                  reset-button
                  close-button
                >
                </b-form-datepicker>
              </b-input-group-prepend>
              <b-form-input
                id="procurement-information-requisitionDate"
                data-cy="requisitionDate"
                type="text"
                class="form-control"
                name="requisitionDate"
                :class="{ valid: !v$.requisitionDate.$invalid, invalid: v$.requisitionDate.$invalid }"
                v-model="v$.requisitionDate.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="procurement-information-requisition">{{
              t$('ocmmsApp.procurementInformation.requisition')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="requisition"
              id="procurement-information-requisition"
              data-cy="requisition"
              :class="{ valid: !v$.requisition.$invalid, invalid: v$.requisition.$invalid }"
              v-model="v$.requisition.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="procurement-information-purchaseOrderDate">{{
              t$('ocmmsApp.procurementInformation.purchaseOrderDate')
            }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="procurement-information-purchaseOrderDate"
                  v-model="v$.purchaseOrderDate.$model"
                  name="purchaseOrderDate"
                  class="form-control"
                  :locale="currentLanguage"
                  button-only
                  today-button
                  reset-button
                  close-button
                >
                </b-form-datepicker>
              </b-input-group-prepend>
              <b-form-input
                id="procurement-information-purchaseOrderDate"
                data-cy="purchaseOrderDate"
                type="text"
                class="form-control"
                name="purchaseOrderDate"
                :class="{ valid: !v$.purchaseOrderDate.$invalid, invalid: v$.purchaseOrderDate.$invalid }"
                v-model="v$.purchaseOrderDate.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="procurement-information-purchaseOrder">{{
              t$('ocmmsApp.procurementInformation.purchaseOrder')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="purchaseOrder"
              id="procurement-information-purchaseOrder"
              data-cy="purchaseOrder"
              :class="{ valid: !v$.purchaseOrder.$invalid, invalid: v$.purchaseOrder.$invalid }"
              v-model="v$.purchaseOrder.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="procurement-information-quantity">{{
              t$('ocmmsApp.procurementInformation.quantity')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="quantity"
              id="procurement-information-quantity"
              data-cy="quantity"
              :class="{ valid: !v$.quantity.$invalid, invalid: v$.quantity.$invalid }"
              v-model.number="v$.quantity.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="procurement-information-instocked">{{
              t$('ocmmsApp.procurementInformation.instocked')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="instocked"
              id="procurement-information-instocked"
              data-cy="instocked"
              :class="{ valid: !v$.instocked.$invalid, invalid: v$.instocked.$invalid }"
              v-model.number="v$.instocked.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="procurement-information-unitPrice">{{
              t$('ocmmsApp.procurementInformation.unitPrice')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="unitPrice"
              id="procurement-information-unitPrice"
              data-cy="unitPrice"
              :class="{ valid: !v$.unitPrice.$invalid, invalid: v$.unitPrice.$invalid }"
              v-model.number="v$.unitPrice.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="procurement-information-memo">{{ t$('ocmmsApp.procurementInformation.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="procurement-information-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="procurement-information-createdBy">{{
              t$('ocmmsApp.procurementInformation.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="procurement-information-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="procurement-information-createdDate">{{
              t$('ocmmsApp.procurementInformation.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="procurement-information-createdDate"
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
            <label class="form-control-label" for="procurement-information-lastModifiedBy">{{
              t$('ocmmsApp.procurementInformation.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="procurement-information-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="procurement-information-lastModifiedDate">{{
              t$('ocmmsApp.procurementInformation.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="procurement-information-lastModifiedDate"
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
            <label class="form-control-label" for="procurement-information">{{ t$('ocmmsApp.procurementInformation.requester') }}</label>
            <select
              class="form-select"
              id="procurement-information-requester"
              data-cy="requester"
              name="requester"
              v-model="procurementInformation.requester"
            >
              <option :value="null"></option>
              <option
                :value="
                  procurementInformation.requester && organizationMemberOption.id === procurementInformation.requester.id
                    ? procurementInformation.requester
                    : organizationMemberOption
                "
                v-for="organizationMemberOption in organizationMembers"
                :key="organizationMemberOption.id"
              >
                {{ organizationMemberOption.fullName }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="procurement-information">{{
              t$('ocmmsApp.procurementInformation.materialInventory')
            }}</label>
            <select
              class="form-select"
              id="procurement-information-materialInventory"
              data-cy="materialInventory"
              name="materialInventory"
              v-model="procurementInformation.materialInventory"
            >
              <option :value="null"></option>
              <option
                :value="
                  procurementInformation.materialInventory && materialInventoryOption.id === procurementInformation.materialInventory.id
                    ? procurementInformation.materialInventory
                    : materialInventoryOption
                "
                v-for="materialInventoryOption in materialInventories"
                :key="materialInventoryOption.id"
              >
                {{ materialInventoryOption.code }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="procurement-information">{{ t$('ocmmsApp.procurementInformation.currency') }}</label>
            <select
              class="form-select"
              id="procurement-information-currency"
              data-cy="currency"
              name="currency"
              v-model="procurementInformation.currency"
            >
              <option :value="null"></option>
              <option
                :value="
                  procurementInformation.currency && currencyOption.id === procurementInformation.currency.id
                    ? procurementInformation.currency
                    : currencyOption
                "
                v-for="currencyOption in currencies"
                :key="currencyOption.id"
              >
                {{ currencyOption.code }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="procurement-information">{{
              t$('ocmmsApp.procurementInformation.purchaseRequestPriority')
            }}</label>
            <select
              class="form-select"
              id="procurement-information-purchaseRequestPriority"
              data-cy="purchaseRequestPriority"
              name="purchaseRequestPriority"
              v-model="procurementInformation.purchaseRequestPriority"
            >
              <option :value="null"></option>
              <option
                :value="
                  procurementInformation.purchaseRequestPriority &&
                  purchaseRequestPriorityOption.id === procurementInformation.purchaseRequestPriority.id
                    ? procurementInformation.purchaseRequestPriority
                    : purchaseRequestPriorityOption
                "
                v-for="purchaseRequestPriorityOption in purchaseRequestPriorities"
                :key="purchaseRequestPriorityOption.id"
              >
                {{ purchaseRequestPriorityOption.code }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="procurement-information">{{
              t$('ocmmsApp.procurementInformation.purchaseRequestCategory')
            }}</label>
            <select
              class="form-select"
              id="procurement-information-purchaseRequestCategory"
              data-cy="purchaseRequestCategory"
              name="purchaseRequestCategory"
              v-model="procurementInformation.purchaseRequestCategory"
            >
              <option :value="null"></option>
              <option
                :value="
                  procurementInformation.purchaseRequestCategory &&
                  purchaseRequestCategoryOption.id === procurementInformation.purchaseRequestCategory.id
                    ? procurementInformation.purchaseRequestCategory
                    : purchaseRequestCategoryOption
                "
                v-for="purchaseRequestCategoryOption in purchaseRequestCategories"
                :key="purchaseRequestCategoryOption.id"
              >
                {{ purchaseRequestCategoryOption.code }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="procurement-information">{{ t$('ocmmsApp.procurementInformation.supplier') }}</label>
            <select
              class="form-select"
              id="procurement-information-supplier"
              data-cy="supplier"
              name="supplier"
              v-model="procurementInformation.supplier"
            >
              <option :value="null"></option>
              <option
                :value="
                  procurementInformation.supplier && organizationOption.id === procurementInformation.supplier.id
                    ? procurementInformation.supplier
                    : organizationOption
                "
                v-for="organizationOption in organizations"
                :key="organizationOption.id"
              >
                {{ organizationOption.orgName }}
              </option>
            </select>
          </div>
        </div>
        <div>
          <button type="button" id="cancel-save" data-cy="entityCreateCancelButton" class="btn btn-info" @click="previousState()">
            <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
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
<script lang="ts" src="./procurement-information-update.component.ts"></script>
