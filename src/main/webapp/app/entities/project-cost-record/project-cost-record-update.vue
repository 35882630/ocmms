<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.projectCostRecord.home.createOrEditLabel" data-cy="ProjectCostRecordCreateUpdateHeading">
          {{ t$('ocmmsApp.projectCostRecord.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="projectCostRecord.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="projectCostRecord.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-cost-record-costCode">{{ t$('ocmmsApp.projectCostRecord.costCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="costCode"
              id="project-cost-record-costCode"
              data-cy="costCode"
              :class="{ valid: !v$.costCode.$invalid, invalid: v$.costCode.$invalid }"
              v-model="v$.costCode.$model"
              required
            />
            <div v-if="v$.costCode.$anyDirty && v$.costCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.costCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-cost-record-costType">{{ t$('ocmmsApp.projectCostRecord.costType') }}</label>
            <select
              class="form-select"
              name="costType"
              :class="{ valid: !v$.costType.$invalid, invalid: v$.costType.$invalid }"
              v-model="v$.costType.$model"
              id="project-cost-record-costType"
              data-cy="costType"
              required
            >
              <option
                v-for="projectCostType in projectCostTypeValues"
                :key="projectCostType"
                :value="projectCostType"
                :label="t$('ocmmsApp.ProjectCostType.' + projectCostType)"
              >
                {{ projectCostType }}
              </option>
            </select>
            <div v-if="v$.costType.$anyDirty && v$.costType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.costType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-cost-record-incurredAt">{{ t$('ocmmsApp.projectCostRecord.incurredAt') }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="project-cost-record-incurredAt"
                  v-model="v$.incurredAt.$model"
                  name="incurredAt"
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
                id="project-cost-record-incurredAt"
                data-cy="incurredAt"
                type="text"
                class="form-control"
                name="incurredAt"
                :class="{ valid: !v$.incurredAt.$invalid, invalid: v$.incurredAt.$invalid }"
                v-model="v$.incurredAt.$model"
                required
              />
            </b-input-group>
            <div v-if="v$.incurredAt.$anyDirty && v$.incurredAt.$invalid">
              <small class="form-text text-danger" v-for="error of v$.incurredAt.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-cost-record-amount">{{ t$('ocmmsApp.projectCostRecord.amount') }}</label>
            <input
              type="number"
              class="form-control"
              name="amount"
              id="project-cost-record-amount"
              data-cy="amount"
              :class="{ valid: !v$.amount.$invalid, invalid: v$.amount.$invalid }"
              v-model.number="v$.amount.$model"
              required
            />
            <div v-if="v$.amount.$anyDirty && v$.amount.$invalid">
              <small class="form-text text-danger" v-for="error of v$.amount.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-cost-record-taxAmount">{{ t$('ocmmsApp.projectCostRecord.taxAmount') }}</label>
            <input
              type="number"
              class="form-control"
              name="taxAmount"
              id="project-cost-record-taxAmount"
              data-cy="taxAmount"
              :class="{ valid: !v$.taxAmount.$invalid, invalid: v$.taxAmount.$invalid }"
              v-model.number="v$.taxAmount.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-cost-record-invoiceNumber">{{
              t$('ocmmsApp.projectCostRecord.invoiceNumber')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="invoiceNumber"
              id="project-cost-record-invoiceNumber"
              data-cy="invoiceNumber"
              :class="{ valid: !v$.invoiceNumber.$invalid, invalid: v$.invoiceNumber.$invalid }"
              v-model="v$.invoiceNumber.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-cost-record-vendorName">{{ t$('ocmmsApp.projectCostRecord.vendorName') }}</label>
            <input
              type="text"
              class="form-control"
              name="vendorName"
              id="project-cost-record-vendorName"
              data-cy="vendorName"
              :class="{ valid: !v$.vendorName.$invalid, invalid: v$.vendorName.$invalid }"
              v-model="v$.vendorName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-cost-record-description">{{
              t$('ocmmsApp.projectCostRecord.description')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="project-cost-record-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-cost-record-status">{{ t$('ocmmsApp.projectCostRecord.status') }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="project-cost-record-status"
              data-cy="status"
              required
            >
              <option
                v-for="projectCostStatus in projectCostStatusValues"
                :key="projectCostStatus"
                :value="projectCostStatus"
                :label="t$('ocmmsApp.ProjectCostStatus.' + projectCostStatus)"
              >
                {{ projectCostStatus }}
              </option>
            </select>
            <div v-if="v$.status.$anyDirty && v$.status.$invalid">
              <small class="form-text text-danger" v-for="error of v$.status.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-cost-record-recordedAt">{{ t$('ocmmsApp.projectCostRecord.recordedAt') }}</label>
            <div class="d-flex">
              <input
                id="project-cost-record-recordedAt"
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
            <label class="form-control-label" for="project-cost-record-createdBy">{{ t$('ocmmsApp.projectCostRecord.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="project-cost-record-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-cost-record-createdDate">{{
              t$('ocmmsApp.projectCostRecord.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="project-cost-record-createdDate"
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
            <label class="form-control-label" for="project-cost-record-lastModifiedBy">{{
              t$('ocmmsApp.projectCostRecord.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="project-cost-record-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-cost-record-lastModifiedDate">{{
              t$('ocmmsApp.projectCostRecord.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="project-cost-record-lastModifiedDate"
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
            <label class="form-control-label" for="project-cost-record">{{ t$('ocmmsApp.projectCostRecord.project') }}</label>
            <select
              class="form-select"
              id="project-cost-record-project"
              data-cy="project"
              name="project"
              v-model="projectCostRecord.project"
              required
            >
              <option v-if="!projectCostRecord.project" :value="null" selected></option>
              <option
                :value="
                  projectCostRecord.project && projectOption.id === projectCostRecord.project.id ? projectCostRecord.project : projectOption
                "
                v-for="projectOption in projects"
                :key="projectOption.id"
              >
                {{ projectOption.projectCode }}
              </option>
            </select>
          </div>
          <div v-if="v$.project.$anyDirty && v$.project.$invalid">
            <small class="form-text text-danger" v-for="error of v$.project.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-cost-record">{{ t$('ocmmsApp.projectCostRecord.projectTask') }}</label>
            <select
              class="form-select"
              id="project-cost-record-projectTask"
              data-cy="projectTask"
              name="projectTask"
              v-model="projectCostRecord.projectTask"
            >
              <option :value="null"></option>
              <option
                :value="
                  projectCostRecord.projectTask && projectTaskOption.id === projectCostRecord.projectTask.id
                    ? projectCostRecord.projectTask
                    : projectTaskOption
                "
                v-for="projectTaskOption in projectTasks"
                :key="projectTaskOption.id"
              >
                {{ projectTaskOption.taskCode }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-cost-record">{{ t$('ocmmsApp.projectCostRecord.resourceAllocation') }}</label>
            <select
              class="form-select"
              id="project-cost-record-resourceAllocation"
              data-cy="resourceAllocation"
              name="resourceAllocation"
              v-model="projectCostRecord.resourceAllocation"
            >
              <option :value="null"></option>
              <option
                :value="
                  projectCostRecord.resourceAllocation && projectResourceAllocationOption.id === projectCostRecord.resourceAllocation.id
                    ? projectCostRecord.resourceAllocation
                    : projectResourceAllocationOption
                "
                v-for="projectResourceAllocationOption in projectResourceAllocations"
                :key="projectResourceAllocationOption.id"
              >
                {{ projectResourceAllocationOption.allocationCode }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="project-cost-record">{{ t$('ocmmsApp.projectCostRecord.currency') }}</label>
            <select
              class="form-select"
              id="project-cost-record-currency"
              data-cy="currency"
              name="currency"
              v-model="projectCostRecord.currency"
              required
            >
              <option v-if="!projectCostRecord.currency" :value="null" selected></option>
              <option
                :value="
                  projectCostRecord.currency && currencyOption.id === projectCostRecord.currency.id
                    ? projectCostRecord.currency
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
          <div class="mb-3">
            <label class="form-control-label" for="project-cost-record">{{ t$('ocmmsApp.projectCostRecord.approvedBy') }}</label>
            <select
              class="form-select"
              id="project-cost-record-approvedBy"
              data-cy="approvedBy"
              name="approvedBy"
              v-model="projectCostRecord.approvedBy"
            >
              <option :value="null"></option>
              <option
                :value="
                  projectCostRecord.approvedBy && organizationMemberOption.id === projectCostRecord.approvedBy.id
                    ? projectCostRecord.approvedBy
                    : organizationMemberOption
                "
                v-for="organizationMemberOption in organizationMembers"
                :key="organizationMemberOption.id"
              >
                {{ organizationMemberOption.fullName }}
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
<script lang="ts" src="./project-cost-record-update.component.ts"></script>
