<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.maintenanceExecutionItem.home.createOrEditLabel" data-cy="MaintenanceExecutionItemCreateUpdateHeading">
          {{ t$('ocmmsApp.maintenanceExecutionItem.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="maintenanceExecutionItem.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="maintenanceExecutionItem.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-item-sequenceNumber">{{
              t$('ocmmsApp.maintenanceExecutionItem.sequenceNumber')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="sequenceNumber"
              id="maintenance-execution-item-sequenceNumber"
              data-cy="sequenceNumber"
              :class="{ valid: !v$.sequenceNumber.$invalid, invalid: v$.sequenceNumber.$invalid }"
              v-model.number="v$.sequenceNumber.$model"
              required
            />
            <div v-if="v$.sequenceNumber.$anyDirty && v$.sequenceNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.sequenceNumber.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-item-itemName">{{
              t$('ocmmsApp.maintenanceExecutionItem.itemName')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="itemName"
              id="maintenance-execution-item-itemName"
              data-cy="itemName"
              :class="{ valid: !v$.itemName.$invalid, invalid: v$.itemName.$invalid }"
              v-model="v$.itemName.$model"
              required
            />
            <div v-if="v$.itemName.$anyDirty && v$.itemName.$invalid">
              <small class="form-text text-danger" v-for="error of v$.itemName.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-item-expectedCriteria">{{
              t$('ocmmsApp.maintenanceExecutionItem.expectedCriteria')
            }}</label>
            <textarea
              class="form-control"
              name="expectedCriteria"
              id="maintenance-execution-item-expectedCriteria"
              data-cy="expectedCriteria"
              :class="{ valid: !v$.expectedCriteria.$invalid, invalid: v$.expectedCriteria.$invalid }"
              v-model="v$.expectedCriteria.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-item-measuredValue">{{
              t$('ocmmsApp.maintenanceExecutionItem.measuredValue')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="measuredValue"
              id="maintenance-execution-item-measuredValue"
              data-cy="measuredValue"
              :class="{ valid: !v$.measuredValue.$invalid, invalid: v$.measuredValue.$invalid }"
              v-model.number="v$.measuredValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-item-measuredText">{{
              t$('ocmmsApp.maintenanceExecutionItem.measuredText')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="measuredText"
              id="maintenance-execution-item-measuredText"
              data-cy="measuredText"
              :class="{ valid: !v$.measuredText.$invalid, invalid: v$.measuredText.$invalid }"
              v-model="v$.measuredText.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-item-actualResult">{{
              t$('ocmmsApp.maintenanceExecutionItem.actualResult')
            }}</label>
            <textarea
              class="form-control"
              name="actualResult"
              id="maintenance-execution-item-actualResult"
              data-cy="actualResult"
              :class="{ valid: !v$.actualResult.$invalid, invalid: v$.actualResult.$invalid }"
              v-model="v$.actualResult.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-item-resultStatus">{{
              t$('ocmmsApp.maintenanceExecutionItem.resultStatus')
            }}</label>
            <select
              class="form-select"
              name="resultStatus"
              :class="{ valid: !v$.resultStatus.$invalid, invalid: v$.resultStatus.$invalid }"
              v-model="v$.resultStatus.$model"
              id="maintenance-execution-item-resultStatus"
              data-cy="resultStatus"
              required
            >
              <option
                v-for="maintenanceResultStatus in maintenanceResultStatusValues"
                :key="maintenanceResultStatus"
                :value="maintenanceResultStatus"
                :label="t$('ocmmsApp.MaintenanceResultStatus.' + maintenanceResultStatus)"
              >
                {{ maintenanceResultStatus }}
              </option>
            </select>
            <div v-if="v$.resultStatus.$anyDirty && v$.resultStatus.$invalid">
              <small class="form-text text-danger" v-for="error of v$.resultStatus.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-item-notes">{{
              t$('ocmmsApp.maintenanceExecutionItem.notes')
            }}</label>
            <textarea
              class="form-control"
              name="notes"
              id="maintenance-execution-item-notes"
              data-cy="notes"
              :class="{ valid: !v$.notes.$invalid, invalid: v$.notes.$invalid }"
              v-model="v$.notes.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-item-createdBy">{{
              t$('ocmmsApp.maintenanceExecutionItem.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="maintenance-execution-item-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-item-createdDate">{{
              t$('ocmmsApp.maintenanceExecutionItem.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="maintenance-execution-item-createdDate"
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
            <label class="form-control-label" for="maintenance-execution-item-lastModifiedBy">{{
              t$('ocmmsApp.maintenanceExecutionItem.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="maintenance-execution-item-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-item-lastModifiedDate">{{
              t$('ocmmsApp.maintenanceExecutionItem.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="maintenance-execution-item-lastModifiedDate"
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
            <label class="form-control-label" for="maintenance-execution-item">{{
              t$('ocmmsApp.maintenanceExecutionItem.execution')
            }}</label>
            <select
              class="form-select"
              id="maintenance-execution-item-execution"
              data-cy="execution"
              name="execution"
              v-model="maintenanceExecutionItem.execution"
              required
            >
              <option v-if="!maintenanceExecutionItem.execution" :value="null" selected></option>
              <option
                :value="
                  maintenanceExecutionItem.execution && maintenanceExecutionOption.id === maintenanceExecutionItem.execution.id
                    ? maintenanceExecutionItem.execution
                    : maintenanceExecutionOption
                "
                v-for="maintenanceExecutionOption in maintenanceExecutions"
                :key="maintenanceExecutionOption.id"
              >
                {{ maintenanceExecutionOption.executionCode }}
              </option>
            </select>
          </div>
          <div v-if="v$.execution.$anyDirty && v$.execution.$invalid">
            <small class="form-text text-danger" v-for="error of v$.execution.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-item">{{
              t$('ocmmsApp.maintenanceExecutionItem.inspectionStandardItem')
            }}</label>
            <select
              class="form-select"
              id="maintenance-execution-item-inspectionStandardItem"
              data-cy="inspectionStandardItem"
              name="inspectionStandardItem"
              v-model="maintenanceExecutionItem.inspectionStandardItem"
            >
              <option :value="null"></option>
              <option
                :value="
                  maintenanceExecutionItem.inspectionStandardItem &&
                  inspectionStandardItemOption.id === maintenanceExecutionItem.inspectionStandardItem.id
                    ? maintenanceExecutionItem.inspectionStandardItem
                    : inspectionStandardItemOption
                "
                v-for="inspectionStandardItemOption in inspectionStandardItems"
                :key="inspectionStandardItemOption.id"
              >
                {{ inspectionStandardItemOption.itemCode }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-item">{{
              t$('ocmmsApp.maintenanceExecutionItem.maintenanceStandardItem')
            }}</label>
            <select
              class="form-select"
              id="maintenance-execution-item-maintenanceStandardItem"
              data-cy="maintenanceStandardItem"
              name="maintenanceStandardItem"
              v-model="maintenanceExecutionItem.maintenanceStandardItem"
            >
              <option :value="null"></option>
              <option
                :value="
                  maintenanceExecutionItem.maintenanceStandardItem &&
                  maintenanceStandardItemOption.id === maintenanceExecutionItem.maintenanceStandardItem.id
                    ? maintenanceExecutionItem.maintenanceStandardItem
                    : maintenanceStandardItemOption
                "
                v-for="maintenanceStandardItemOption in maintenanceStandardItems"
                :key="maintenanceStandardItemOption.id"
              >
                {{ maintenanceStandardItemOption.itemCode }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-item">{{
              t$('ocmmsApp.maintenanceExecutionItem.overhaulStandardStep')
            }}</label>
            <select
              class="form-select"
              id="maintenance-execution-item-overhaulStandardStep"
              data-cy="overhaulStandardStep"
              name="overhaulStandardStep"
              v-model="maintenanceExecutionItem.overhaulStandardStep"
            >
              <option :value="null"></option>
              <option
                :value="
                  maintenanceExecutionItem.overhaulStandardStep &&
                  overhaulStandardStepOption.id === maintenanceExecutionItem.overhaulStandardStep.id
                    ? maintenanceExecutionItem.overhaulStandardStep
                    : overhaulStandardStepOption
                "
                v-for="overhaulStandardStepOption in overhaulStandardSteps"
                :key="overhaulStandardStepOption.id"
              >
                {{ overhaulStandardStepOption.stepCode }}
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
<script lang="ts" src="./maintenance-execution-item-update.component.ts"></script>
