<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.materialInstock.home.createOrEditLabel" data-cy="MaterialInstockCreateUpdateHeading">
          {{ t$('ocmmsApp.materialInstock.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="materialInstock.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="materialInstock.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-instock-expirationDate">{{
              t$('ocmmsApp.materialInstock.expirationDate')
            }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="material-instock-expirationDate"
                  v-model="v$.expirationDate.$model"
                  name="expirationDate"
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
                id="material-instock-expirationDate"
                data-cy="expirationDate"
                type="text"
                class="form-control"
                name="expirationDate"
                :class="{ valid: !v$.expirationDate.$invalid, invalid: v$.expirationDate.$invalid }"
                v-model="v$.expirationDate.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-instock-instockDate">{{ t$('ocmmsApp.materialInstock.instockDate') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="material-instock-instockDate"
                  v-model="v$.instockDate.$model"
                  name="instockDate"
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
                id="material-instock-instockDate"
                data-cy="instockDate"
                type="text"
                class="form-control"
                name="instockDate"
                :class="{ valid: !v$.instockDate.$invalid, invalid: v$.instockDate.$invalid }"
                v-model="v$.instockDate.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-instock-quantity">{{ t$('ocmmsApp.materialInstock.quantity') }}</label>
            <input
              type="number"
              class="form-control"
              name="quantity"
              id="material-instock-quantity"
              data-cy="quantity"
              :class="{ valid: !v$.quantity.$invalid, invalid: v$.quantity.$invalid }"
              v-model.number="v$.quantity.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-instock-unitPrice">{{ t$('ocmmsApp.materialInstock.unitPrice') }}</label>
            <input
              type="number"
              class="form-control"
              name="unitPrice"
              id="material-instock-unitPrice"
              data-cy="unitPrice"
              :class="{ valid: !v$.unitPrice.$invalid, invalid: v$.unitPrice.$invalid }"
              v-model.number="v$.unitPrice.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-instock-createdBy">{{ t$('ocmmsApp.materialInstock.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="material-instock-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-instock-createdDate">{{ t$('ocmmsApp.materialInstock.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="material-instock-createdDate"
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
            <label class="form-control-label" for="material-instock-lastModifiedBy">{{
              t$('ocmmsApp.materialInstock.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="material-instock-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-instock-lastModifiedDate">{{
              t$('ocmmsApp.materialInstock.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="material-instock-lastModifiedDate"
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
            <label class="form-control-label" for="material-instock">{{ t$('ocmmsApp.materialInstock.receiver') }}</label>
            <select
              class="form-select"
              id="material-instock-receiver"
              data-cy="receiver"
              name="receiver"
              v-model="materialInstock.receiver"
            >
              <option :value="null"></option>
              <option
                :value="
                  materialInstock.receiver && organizationMemberOption.id === materialInstock.receiver.id
                    ? materialInstock.receiver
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
            <label class="form-control-label" for="material-instock">{{ t$('ocmmsApp.materialInstock.procurementInformation') }}</label>
            <select
              class="form-select"
              id="material-instock-procurementInformation"
              data-cy="procurementInformation"
              name="procurementInformation"
              v-model="materialInstock.procurementInformation"
            >
              <option :value="null"></option>
              <option
                :value="
                  materialInstock.procurementInformation && procurementInformationOption.id === materialInstock.procurementInformation.id
                    ? materialInstock.procurementInformation
                    : procurementInformationOption
                "
                v-for="procurementInformationOption in procurementInformations"
                :key="procurementInformationOption.id"
              >
                {{ procurementInformationOption.id }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-instock">{{ t$('ocmmsApp.materialInstock.materialInventory') }}</label>
            <select
              class="form-select"
              id="material-instock-materialInventory"
              data-cy="materialInventory"
              name="materialInventory"
              v-model="materialInstock.materialInventory"
            >
              <option :value="null"></option>
              <option
                :value="
                  materialInstock.materialInventory && materialInventoryOption.id === materialInstock.materialInventory.id
                    ? materialInstock.materialInventory
                    : materialInventoryOption
                "
                v-for="materialInventoryOption in materialInventories"
                :key="materialInventoryOption.id"
              >
                {{ materialInventoryOption.id }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-instock">{{ t$('ocmmsApp.materialInstock.stockLocation') }}</label>
            <select
              class="form-select"
              id="material-instock-stockLocation"
              data-cy="stockLocation"
              name="stockLocation"
              v-model="materialInstock.stockLocation"
            >
              <option :value="null"></option>
              <option
                :value="
                  materialInstock.stockLocation && stockLocationOption.id === materialInstock.stockLocation.id
                    ? materialInstock.stockLocation
                    : stockLocationOption
                "
                v-for="stockLocationOption in stockLocations"
                :key="stockLocationOption.id"
              >
                {{ stockLocationOption.code }}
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
<script lang="ts" src="./material-instock-update.component.ts"></script>
