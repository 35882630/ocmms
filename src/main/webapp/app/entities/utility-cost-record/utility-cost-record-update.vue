<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.utilityCostRecord.home.createOrEditLabel" data-cy="UtilityCostRecordCreateUpdateHeading">
          {{ t$('ocmmsApp.utilityCostRecord.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="utilityCostRecord.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="utilityCostRecord.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-cost-record-costRecordCode">{{
              t$('ocmmsApp.utilityCostRecord.costRecordCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="costRecordCode"
              id="utility-cost-record-costRecordCode"
              data-cy="costRecordCode"
              :class="{ valid: !v$.costRecordCode.$invalid, invalid: v$.costRecordCode.$invalid }"
              v-model="v$.costRecordCode.$model"
              required
            />
            <div v-if="v$.costRecordCode.$anyDirty && v$.costRecordCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.costRecordCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-cost-record-utilityType">{{
              t$('ocmmsApp.utilityCostRecord.utilityType')
            }}</label>
            <select
              class="form-select"
              name="utilityType"
              :class="{ valid: !v$.utilityType.$invalid, invalid: v$.utilityType.$invalid }"
              v-model="v$.utilityType.$model"
              id="utility-cost-record-utilityType"
              data-cy="utilityType"
              required
            >
              <option
                v-for="utilityType in utilityTypeValues"
                :key="utilityType"
                :value="utilityType"
                :label="t$('ocmmsApp.UtilityType.' + utilityType)"
              >
                {{ utilityType }}
              </option>
            </select>
            <div v-if="v$.utilityType.$anyDirty && v$.utilityType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.utilityType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-cost-record-costType">{{ t$('ocmmsApp.utilityCostRecord.costType') }}</label>
            <select
              class="form-select"
              name="costType"
              :class="{ valid: !v$.costType.$invalid, invalid: v$.costType.$invalid }"
              v-model="v$.costType.$model"
              id="utility-cost-record-costType"
              data-cy="costType"
              required
            >
              <option
                v-for="utilityCostType in utilityCostTypeValues"
                :key="utilityCostType"
                :value="utilityCostType"
                :label="t$('ocmmsApp.UtilityCostType.' + utilityCostType)"
              >
                {{ utilityCostType }}
              </option>
            </select>
            <div v-if="v$.costType.$anyDirty && v$.costType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.costType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-cost-record-periodStart">{{
              t$('ocmmsApp.utilityCostRecord.periodStart')
            }}</label>
            <div class="d-flex">
              <input
                id="utility-cost-record-periodStart"
                data-cy="periodStart"
                type="datetime-local"
                class="form-control"
                name="periodStart"
                :class="{ valid: !v$.periodStart.$invalid, invalid: v$.periodStart.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.periodStart.$model)"
                @change="updateZonedDateTimeField('periodStart', $event)"
              />
            </div>
            <div v-if="v$.periodStart.$anyDirty && v$.periodStart.$invalid">
              <small class="form-text text-danger" v-for="error of v$.periodStart.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-cost-record-periodEnd">{{ t$('ocmmsApp.utilityCostRecord.periodEnd') }}</label>
            <div class="d-flex">
              <input
                id="utility-cost-record-periodEnd"
                data-cy="periodEnd"
                type="datetime-local"
                class="form-control"
                name="periodEnd"
                :class="{ valid: !v$.periodEnd.$invalid, invalid: v$.periodEnd.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.periodEnd.$model)"
                @change="updateZonedDateTimeField('periodEnd', $event)"
              />
            </div>
            <div v-if="v$.periodEnd.$anyDirty && v$.periodEnd.$invalid">
              <small class="form-text text-danger" v-for="error of v$.periodEnd.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-cost-record-usageQuantity">{{
              t$('ocmmsApp.utilityCostRecord.usageQuantity')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="usageQuantity"
              id="utility-cost-record-usageQuantity"
              data-cy="usageQuantity"
              :class="{ valid: !v$.usageQuantity.$invalid, invalid: v$.usageQuantity.$invalid }"
              v-model.number="v$.usageQuantity.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-cost-record-unitPrice">{{ t$('ocmmsApp.utilityCostRecord.unitPrice') }}</label>
            <input
              type="number"
              class="form-control"
              name="unitPrice"
              id="utility-cost-record-unitPrice"
              data-cy="unitPrice"
              :class="{ valid: !v$.unitPrice.$invalid, invalid: v$.unitPrice.$invalid }"
              v-model.number="v$.unitPrice.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-cost-record-fixedCharge">{{
              t$('ocmmsApp.utilityCostRecord.fixedCharge')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="fixedCharge"
              id="utility-cost-record-fixedCharge"
              data-cy="fixedCharge"
              :class="{ valid: !v$.fixedCharge.$invalid, invalid: v$.fixedCharge.$invalid }"
              v-model.number="v$.fixedCharge.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-cost-record-taxAmount">{{ t$('ocmmsApp.utilityCostRecord.taxAmount') }}</label>
            <input
              type="number"
              class="form-control"
              name="taxAmount"
              id="utility-cost-record-taxAmount"
              data-cy="taxAmount"
              :class="{ valid: !v$.taxAmount.$invalid, invalid: v$.taxAmount.$invalid }"
              v-model.number="v$.taxAmount.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-cost-record-totalAmount">{{
              t$('ocmmsApp.utilityCostRecord.totalAmount')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="totalAmount"
              id="utility-cost-record-totalAmount"
              data-cy="totalAmount"
              :class="{ valid: !v$.totalAmount.$invalid, invalid: v$.totalAmount.$invalid }"
              v-model.number="v$.totalAmount.$model"
              required
            />
            <div v-if="v$.totalAmount.$anyDirty && v$.totalAmount.$invalid">
              <small class="form-text text-danger" v-for="error of v$.totalAmount.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-cost-record-invoiceNumber">{{
              t$('ocmmsApp.utilityCostRecord.invoiceNumber')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="invoiceNumber"
              id="utility-cost-record-invoiceNumber"
              data-cy="invoiceNumber"
              :class="{ valid: !v$.invoiceNumber.$invalid, invalid: v$.invoiceNumber.$invalid }"
              v-model="v$.invoiceNumber.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-cost-record-recordedAt">{{ t$('ocmmsApp.utilityCostRecord.recordedAt') }}</label>
            <div class="d-flex">
              <input
                id="utility-cost-record-recordedAt"
                data-cy="recordedAt"
                type="datetime-local"
                class="form-control"
                name="recordedAt"
                :class="{ valid: !v$.recordedAt.$invalid, invalid: v$.recordedAt.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.recordedAt.$model)"
                @change="updateZonedDateTimeField('recordedAt', $event)"
              />
            </div>
            <div v-if="v$.recordedAt.$anyDirty && v$.recordedAt.$invalid">
              <small class="form-text text-danger" v-for="error of v$.recordedAt.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-cost-record-memo">{{ t$('ocmmsApp.utilityCostRecord.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="utility-cost-record-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-cost-record-createdBy">{{ t$('ocmmsApp.utilityCostRecord.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="utility-cost-record-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-cost-record-createdDate">{{
              t$('ocmmsApp.utilityCostRecord.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="utility-cost-record-createdDate"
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
            <label class="form-control-label" for="utility-cost-record-lastModifiedBy">{{
              t$('ocmmsApp.utilityCostRecord.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="utility-cost-record-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-cost-record-lastModifiedDate">{{
              t$('ocmmsApp.utilityCostRecord.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="utility-cost-record-lastModifiedDate"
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
            <label class="form-control-label" for="utility-cost-record">{{ t$('ocmmsApp.utilityCostRecord.meter') }}</label>
            <select
              class="form-select"
              id="utility-cost-record-meter"
              data-cy="meter"
              name="meter"
              v-model="utilityCostRecord.meter"
              required
            >
              <option v-if="!utilityCostRecord.meter" :value="null" selected></option>
              <option
                :value="
                  utilityCostRecord.meter && utilityMeterOption.id === utilityCostRecord.meter.id
                    ? utilityCostRecord.meter
                    : utilityMeterOption
                "
                v-for="utilityMeterOption in utilityMeters"
                :key="utilityMeterOption.id"
              >
                {{ utilityMeterOption.meterCode }}
              </option>
            </select>
          </div>
          <div v-if="v$.meter.$anyDirty && v$.meter.$invalid">
            <small class="form-text text-danger" v-for="error of v$.meter.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-cost-record">{{ t$('ocmmsApp.utilityCostRecord.currency') }}</label>
            <select
              class="form-select"
              id="utility-cost-record-currency"
              data-cy="currency"
              name="currency"
              v-model="utilityCostRecord.currency"
              required
            >
              <option v-if="!utilityCostRecord.currency" :value="null" selected></option>
              <option
                :value="
                  utilityCostRecord.currency && currencyOption.id === utilityCostRecord.currency.id
                    ? utilityCostRecord.currency
                    : currencyOption
                "
                v-for="currencyOption in currencies"
                :key="currencyOption.id"
              >
                {{ currencyOption.code }}
              </option>
            </select>
          </div>
          <div v-if="v$.currency.$anyDirty && v$.currency.$invalid">
            <small class="form-text text-danger" v-for="error of v$.currency.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./utility-cost-record-update.component.ts"></script>
