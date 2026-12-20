<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.workShift.home.createOrEditLabel" data-cy="WorkShiftCreateUpdateHeading">
          {{ t$('ocmmsApp.workShift.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="workShift.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="workShift.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-shift-shiftCode">{{ t$('ocmmsApp.workShift.shiftCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="shiftCode"
              id="work-shift-shiftCode"
              data-cy="shiftCode"
              :class="{ valid: !v$.shiftCode.$invalid, invalid: v$.shiftCode.$invalid }"
              v-model="v$.shiftCode.$model"
              required
            />
            <div v-if="v$.shiftCode.$anyDirty && v$.shiftCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.shiftCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-shift-name">{{ t$('ocmmsApp.workShift.name') }}</label>
            <input
              type="text"
              class="form-control"
              name="name"
              id="work-shift-name"
              data-cy="name"
              :class="{ valid: !v$.name.$invalid, invalid: v$.name.$invalid }"
              v-model="v$.name.$model"
              required
            />
            <div v-if="v$.name.$anyDirty && v$.name.$invalid">
              <small class="form-text text-danger" v-for="error of v$.name.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-shift-shiftType">{{ t$('ocmmsApp.workShift.shiftType') }}</label>
            <select
              class="form-select"
              name="shiftType"
              :class="{ valid: !v$.shiftType.$invalid, invalid: v$.shiftType.$invalid }"
              v-model="v$.shiftType.$model"
              id="work-shift-shiftType"
              data-cy="shiftType"
              required
            >
              <option
                v-for="workShiftType in workShiftTypeValues"
                :key="workShiftType"
                :value="workShiftType"
                :label="t$('ocmmsApp.WorkShiftType.' + workShiftType)"
              >
                {{ workShiftType }}
              </option>
            </select>
            <div v-if="v$.shiftType.$anyDirty && v$.shiftType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.shiftType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-shift-startTime">{{ t$('ocmmsApp.workShift.startTime') }}</label>
            <div class="d-flex">
              <input
                id="work-shift-startTime"
                data-cy="startTime"
                type="datetime-local"
                class="form-control"
                name="startTime"
                :class="{ valid: !v$.startTime.$invalid, invalid: v$.startTime.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.startTime.$model)"
                @change="updateZonedDateTimeField('startTime', $event)"
              />
            </div>
            <div v-if="v$.startTime.$anyDirty && v$.startTime.$invalid">
              <small class="form-text text-danger" v-for="error of v$.startTime.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-shift-endTime">{{ t$('ocmmsApp.workShift.endTime') }}</label>
            <div class="d-flex">
              <input
                id="work-shift-endTime"
                data-cy="endTime"
                type="datetime-local"
                class="form-control"
                name="endTime"
                :class="{ valid: !v$.endTime.$invalid, invalid: v$.endTime.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.endTime.$model)"
                @change="updateZonedDateTimeField('endTime', $event)"
              />
            </div>
            <div v-if="v$.endTime.$anyDirty && v$.endTime.$invalid">
              <small class="form-text text-danger" v-for="error of v$.endTime.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-shift-breakMinutes">{{ t$('ocmmsApp.workShift.breakMinutes') }}</label>
            <input
              type="number"
              class="form-control"
              name="breakMinutes"
              id="work-shift-breakMinutes"
              data-cy="breakMinutes"
              :class="{ valid: !v$.breakMinutes.$invalid, invalid: v$.breakMinutes.$invalid }"
              v-model.number="v$.breakMinutes.$model"
              required
            />
            <div v-if="v$.breakMinutes.$anyDirty && v$.breakMinutes.$invalid">
              <small class="form-text text-danger" v-for="error of v$.breakMinutes.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="crossesMidnight"
              id="work-shift-crossesMidnight"
              data-cy="crossesMidnight"
              :class="{ valid: !v$.crossesMidnight.$invalid, invalid: v$.crossesMidnight.$invalid }"
              v-model="v$.crossesMidnight.$model"
              required
            />
            <label class="form-check-label" for="work-shift-crossesMidnight">{{ t$('ocmmsApp.workShift.crossesMidnight') }}</label>
            <div v-if="v$.crossesMidnight.$anyDirty && v$.crossesMidnight.$invalid">
              <small class="form-text text-danger" v-for="error of v$.crossesMidnight.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="active"
              id="work-shift-active"
              data-cy="active"
              :class="{ valid: !v$.active.$invalid, invalid: v$.active.$invalid }"
              v-model="v$.active.$model"
              required
            />
            <label class="form-check-label" for="work-shift-active">{{ t$('ocmmsApp.workShift.active') }}</label>
            <div v-if="v$.active.$anyDirty && v$.active.$invalid">
              <small class="form-text text-danger" v-for="error of v$.active.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-shift-createdBy">{{ t$('ocmmsApp.workShift.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="work-shift-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-shift-createdDate">{{ t$('ocmmsApp.workShift.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="work-shift-createdDate"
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
            <label class="form-control-label" for="work-shift-lastModifiedBy">{{ t$('ocmmsApp.workShift.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="work-shift-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-shift-lastModifiedDate">{{ t$('ocmmsApp.workShift.lastModifiedDate') }}</label>
            <div class="d-flex">
              <input
                id="work-shift-lastModifiedDate"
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
<script lang="ts" src="./work-shift-update.component.ts"></script>
