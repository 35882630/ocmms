<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.productionShiftSchedule.home.createOrEditLabel" data-cy="ProductionShiftScheduleCreateUpdateHeading">
          {{ t$('ocmmsApp.productionShiftSchedule.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="productionShiftSchedule.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="productionShiftSchedule.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-shift-schedule-scheduleCode">{{
              t$('ocmmsApp.productionShiftSchedule.scheduleCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="scheduleCode"
              id="production-shift-schedule-scheduleCode"
              data-cy="scheduleCode"
              :class="{ valid: !v$.scheduleCode.$invalid, invalid: v$.scheduleCode.$invalid }"
              v-model="v$.scheduleCode.$model"
              required
            />
            <div v-if="v$.scheduleCode.$anyDirty && v$.scheduleCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.scheduleCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-shift-schedule-workDate">{{
              t$('ocmmsApp.productionShiftSchedule.workDate')
            }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="production-shift-schedule-workDate"
                  v-model="v$.workDate.$model"
                  name="workDate"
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
                id="production-shift-schedule-workDate"
                data-cy="workDate"
                type="text"
                class="form-control"
                name="workDate"
                :class="{ valid: !v$.workDate.$invalid, invalid: v$.workDate.$invalid }"
                v-model="v$.workDate.$model"
                required
              />
            </b-input-group>
            <div v-if="v$.workDate.$anyDirty && v$.workDate.$invalid">
              <small class="form-text text-danger" v-for="error of v$.workDate.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-shift-schedule-plannedStart">{{
              t$('ocmmsApp.productionShiftSchedule.plannedStart')
            }}</label>
            <div class="d-flex">
              <input
                id="production-shift-schedule-plannedStart"
                data-cy="plannedStart"
                type="datetime-local"
                class="form-control"
                name="plannedStart"
                :class="{ valid: !v$.plannedStart.$invalid, invalid: v$.plannedStart.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.plannedStart.$model)"
                @change="updateZonedDateTimeField('plannedStart', $event)"
              />
            </div>
            <div v-if="v$.plannedStart.$anyDirty && v$.plannedStart.$invalid">
              <small class="form-text text-danger" v-for="error of v$.plannedStart.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-shift-schedule-plannedEnd">{{
              t$('ocmmsApp.productionShiftSchedule.plannedEnd')
            }}</label>
            <div class="d-flex">
              <input
                id="production-shift-schedule-plannedEnd"
                data-cy="plannedEnd"
                type="datetime-local"
                class="form-control"
                name="plannedEnd"
                :class="{ valid: !v$.plannedEnd.$invalid, invalid: v$.plannedEnd.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.plannedEnd.$model)"
                @change="updateZonedDateTimeField('plannedEnd', $event)"
              />
            </div>
            <div v-if="v$.plannedEnd.$anyDirty && v$.plannedEnd.$invalid">
              <small class="form-text text-danger" v-for="error of v$.plannedEnd.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-shift-schedule-plannedQuantity">{{
              t$('ocmmsApp.productionShiftSchedule.plannedQuantity')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="plannedQuantity"
              id="production-shift-schedule-plannedQuantity"
              data-cy="plannedQuantity"
              :class="{ valid: !v$.plannedQuantity.$invalid, invalid: v$.plannedQuantity.$invalid }"
              v-model.number="v$.plannedQuantity.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-shift-schedule-status">{{
              t$('ocmmsApp.productionShiftSchedule.status')
            }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="production-shift-schedule-status"
              data-cy="status"
              required
            >
              <option
                v-for="shiftScheduleStatus in shiftScheduleStatusValues"
                :key="shiftScheduleStatus"
                :value="shiftScheduleStatus"
                :label="t$('ocmmsApp.ShiftScheduleStatus.' + shiftScheduleStatus)"
              >
                {{ shiftScheduleStatus }}
              </option>
            </select>
            <div v-if="v$.status.$anyDirty && v$.status.$invalid">
              <small class="form-text text-danger" v-for="error of v$.status.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-shift-schedule-memo">{{ t$('ocmmsApp.productionShiftSchedule.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="production-shift-schedule-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-shift-schedule-createdBy">{{
              t$('ocmmsApp.productionShiftSchedule.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="production-shift-schedule-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-shift-schedule-createdDate">{{
              t$('ocmmsApp.productionShiftSchedule.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="production-shift-schedule-createdDate"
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
            <label class="form-control-label" for="production-shift-schedule-lastModifiedBy">{{
              t$('ocmmsApp.productionShiftSchedule.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="production-shift-schedule-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-shift-schedule-lastModifiedDate">{{
              t$('ocmmsApp.productionShiftSchedule.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="production-shift-schedule-lastModifiedDate"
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
            <label class="form-control-label" for="production-shift-schedule">{{ t$('ocmmsApp.productionShiftSchedule.workShift') }}</label>
            <select
              class="form-select"
              id="production-shift-schedule-workShift"
              data-cy="workShift"
              name="workShift"
              v-model="productionShiftSchedule.workShift"
              required
            >
              <option v-if="!productionShiftSchedule.workShift" :value="null" selected></option>
              <option
                :value="
                  productionShiftSchedule.workShift && workShiftOption.id === productionShiftSchedule.workShift.id
                    ? productionShiftSchedule.workShift
                    : workShiftOption
                "
                v-for="workShiftOption in workShifts"
                :key="workShiftOption.id"
              >
                {{ workShiftOption.shiftCode }}
              </option>
            </select>
          </div>
          <div v-if="v$.workShift.$anyDirty && v$.workShift.$invalid">
            <small class="form-text text-danger" v-for="error of v$.workShift.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-shift-schedule">{{
              t$('ocmmsApp.productionShiftSchedule.plantSection')
            }}</label>
            <select
              class="form-select"
              id="production-shift-schedule-plantSection"
              data-cy="plantSection"
              name="plantSection"
              v-model="productionShiftSchedule.plantSection"
              required
            >
              <option v-if="!productionShiftSchedule.plantSection" :value="null" selected></option>
              <option
                :value="
                  productionShiftSchedule.plantSection && plantSectionOption.id === productionShiftSchedule.plantSection.id
                    ? productionShiftSchedule.plantSection
                    : plantSectionOption
                "
                v-for="plantSectionOption in plantSections"
                :key="plantSectionOption.id"
              >
                {{ plantSectionOption.code }}
              </option>
            </select>
          </div>
          <div v-if="v$.plantSection.$anyDirty && v$.plantSection.$invalid">
            <small class="form-text text-danger" v-for="error of v$.plantSection.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="production-shift-schedule">{{
              t$('ocmmsApp.productionShiftSchedule.processOrder')
            }}</label>
            <select
              class="form-select"
              id="production-shift-schedule-processOrder"
              data-cy="processOrder"
              name="processOrder"
              v-model="productionShiftSchedule.processOrder"
            >
              <option :value="null"></option>
              <option
                :value="
                  productionShiftSchedule.processOrder && processOrderOption.id === productionShiftSchedule.processOrder.id
                    ? productionShiftSchedule.processOrder
                    : processOrderOption
                "
                v-for="processOrderOption in processOrders"
                :key="processOrderOption.id"
              >
                {{ processOrderOption.processOrder }}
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
<script lang="ts" src="./production-shift-schedule-update.component.ts"></script>
