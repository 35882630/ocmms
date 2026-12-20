<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.maintenanceExecution.home.createOrEditLabel" data-cy="MaintenanceExecutionCreateUpdateHeading">
          {{ t$('ocmmsApp.maintenanceExecution.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="maintenanceExecution.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="maintenanceExecution.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-executionCode">{{
              t$('ocmmsApp.maintenanceExecution.executionCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="executionCode"
              id="maintenance-execution-executionCode"
              data-cy="executionCode"
              :class="{ valid: !v$.executionCode.$invalid, invalid: v$.executionCode.$invalid }"
              v-model="v$.executionCode.$model"
              required
            />
            <div v-if="v$.executionCode.$anyDirty && v$.executionCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.executionCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-status">{{ t$('ocmmsApp.maintenanceExecution.status') }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="maintenance-execution-status"
              data-cy="status"
              required
            >
              <option
                v-for="maintenanceExecutionStatus in maintenanceExecutionStatusValues"
                :key="maintenanceExecutionStatus"
                :value="maintenanceExecutionStatus"
                :label="t$('ocmmsApp.MaintenanceExecutionStatus.' + maintenanceExecutionStatus)"
              >
                {{ maintenanceExecutionStatus }}
              </option>
            </select>
            <div v-if="v$.status.$anyDirty && v$.status.$invalid">
              <small class="form-text text-danger" v-for="error of v$.status.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-result">{{ t$('ocmmsApp.maintenanceExecution.result') }}</label>
            <select
              class="form-select"
              name="result"
              :class="{ valid: !v$.result.$invalid, invalid: v$.result.$invalid }"
              v-model="v$.result.$model"
              id="maintenance-execution-result"
              data-cy="result"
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
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-actualStart">{{
              t$('ocmmsApp.maintenanceExecution.actualStart')
            }}</label>
            <div class="d-flex">
              <input
                id="maintenance-execution-actualStart"
                data-cy="actualStart"
                type="datetime-local"
                class="form-control"
                name="actualStart"
                :class="{ valid: !v$.actualStart.$invalid, invalid: v$.actualStart.$invalid }"
                :value="convertDateTimeFromServer(v$.actualStart.$model)"
                @change="updateZonedDateTimeField('actualStart', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-actualFinish">{{
              t$('ocmmsApp.maintenanceExecution.actualFinish')
            }}</label>
            <div class="d-flex">
              <input
                id="maintenance-execution-actualFinish"
                data-cy="actualFinish"
                type="datetime-local"
                class="form-control"
                name="actualFinish"
                :class="{ valid: !v$.actualFinish.$invalid, invalid: v$.actualFinish.$invalid }"
                :value="convertDateTimeFromServer(v$.actualFinish.$model)"
                @change="updateZonedDateTimeField('actualFinish', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-findings">{{
              t$('ocmmsApp.maintenanceExecution.findings')
            }}</label>
            <textarea
              class="form-control"
              name="findings"
              id="maintenance-execution-findings"
              data-cy="findings"
              :class="{ valid: !v$.findings.$invalid, invalid: v$.findings.$invalid }"
              v-model="v$.findings.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-workPerformed">{{
              t$('ocmmsApp.maintenanceExecution.workPerformed')
            }}</label>
            <textarea
              class="form-control"
              name="workPerformed"
              id="maintenance-execution-workPerformed"
              data-cy="workPerformed"
              :class="{ valid: !v$.workPerformed.$invalid, invalid: v$.workPerformed.$invalid }"
              v-model="v$.workPerformed.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-downtimeMinutes">{{
              t$('ocmmsApp.maintenanceExecution.downtimeMinutes')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="downtimeMinutes"
              id="maintenance-execution-downtimeMinutes"
              data-cy="downtimeMinutes"
              :class="{ valid: !v$.downtimeMinutes.$invalid, invalid: v$.downtimeMinutes.$invalid }"
              v-model.number="v$.downtimeMinutes.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-laborHours">{{
              t$('ocmmsApp.maintenanceExecution.laborHours')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="laborHours"
              id="maintenance-execution-laborHours"
              data-cy="laborHours"
              :class="{ valid: !v$.laborHours.$invalid, invalid: v$.laborHours.$invalid }"
              v-model.number="v$.laborHours.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-totalCost">{{
              t$('ocmmsApp.maintenanceExecution.totalCost')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="totalCost"
              id="maintenance-execution-totalCost"
              data-cy="totalCost"
              :class="{ valid: !v$.totalCost.$invalid, invalid: v$.totalCost.$invalid }"
              v-model.number="v$.totalCost.$model"
            />
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="followUpRequired"
              id="maintenance-execution-followUpRequired"
              data-cy="followUpRequired"
              :class="{ valid: !v$.followUpRequired.$invalid, invalid: v$.followUpRequired.$invalid }"
              v-model="v$.followUpRequired.$model"
              required
            />
            <label class="form-check-label" for="maintenance-execution-followUpRequired">{{
              t$('ocmmsApp.maintenanceExecution.followUpRequired')
            }}</label>
            <div v-if="v$.followUpRequired.$anyDirty && v$.followUpRequired.$invalid">
              <small class="form-text text-danger" v-for="error of v$.followUpRequired.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-followUpDescription">{{
              t$('ocmmsApp.maintenanceExecution.followUpDescription')
            }}</label>
            <textarea
              class="form-control"
              name="followUpDescription"
              id="maintenance-execution-followUpDescription"
              data-cy="followUpDescription"
              :class="{ valid: !v$.followUpDescription.$invalid, invalid: v$.followUpDescription.$invalid }"
              v-model="v$.followUpDescription.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-signoffNotes">{{
              t$('ocmmsApp.maintenanceExecution.signoffNotes')
            }}</label>
            <textarea
              class="form-control"
              name="signoffNotes"
              id="maintenance-execution-signoffNotes"
              data-cy="signoffNotes"
              :class="{ valid: !v$.signoffNotes.$invalid, invalid: v$.signoffNotes.$invalid }"
              v-model="v$.signoffNotes.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-createdBy">{{
              t$('ocmmsApp.maintenanceExecution.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="maintenance-execution-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-createdDate">{{
              t$('ocmmsApp.maintenanceExecution.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="maintenance-execution-createdDate"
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
            <label class="form-control-label" for="maintenance-execution-lastModifiedBy">{{
              t$('ocmmsApp.maintenanceExecution.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="maintenance-execution-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution-lastModifiedDate">{{
              t$('ocmmsApp.maintenanceExecution.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="maintenance-execution-lastModifiedDate"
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
            <label class="form-control-label" for="maintenance-execution">{{ t$('ocmmsApp.maintenanceExecution.plan') }}</label>
            <select
              class="form-select"
              id="maintenance-execution-plan"
              data-cy="plan"
              name="plan"
              v-model="maintenanceExecution.plan"
              required
            >
              <option v-if="!maintenanceExecution.plan" :value="null" selected></option>
              <option
                :value="
                  maintenanceExecution.plan && equipmentMaintenancePlanOption.id === maintenanceExecution.plan.id
                    ? maintenanceExecution.plan
                    : equipmentMaintenancePlanOption
                "
                v-for="equipmentMaintenancePlanOption in equipmentMaintenancePlans"
                :key="equipmentMaintenancePlanOption.id"
              >
                {{ equipmentMaintenancePlanOption.planCode }}
              </option>
            </select>
          </div>
          <div v-if="v$.plan.$anyDirty && v$.plan.$invalid">
            <small class="form-text text-danger" v-for="error of v$.plan.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="maintenance-execution">{{ t$('ocmmsApp.maintenanceExecution.executedBy') }}</label>
            <select
              class="form-select"
              id="maintenance-execution-executedBy"
              data-cy="executedBy"
              name="executedBy"
              v-model="maintenanceExecution.executedBy"
            >
              <option :value="null"></option>
              <option
                :value="
                  maintenanceExecution.executedBy && organizationMemberOption.id === maintenanceExecution.executedBy.id
                    ? maintenanceExecution.executedBy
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
<script lang="ts" src="./maintenance-execution-update.component.ts"></script>
