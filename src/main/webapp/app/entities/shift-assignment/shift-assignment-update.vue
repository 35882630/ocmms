<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.shiftAssignment.home.createOrEditLabel" data-cy="ShiftAssignmentCreateUpdateHeading">
          {{ t$('ocmmsApp.shiftAssignment.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="shiftAssignment.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="shiftAssignment.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="shift-assignment-assignmentCode">{{
              t$('ocmmsApp.shiftAssignment.assignmentCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="assignmentCode"
              id="shift-assignment-assignmentCode"
              data-cy="assignmentCode"
              :class="{ valid: !v$.assignmentCode.$invalid, invalid: v$.assignmentCode.$invalid }"
              v-model="v$.assignmentCode.$model"
              required
            />
            <div v-if="v$.assignmentCode.$anyDirty && v$.assignmentCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.assignmentCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="shift-assignment-assignmentRole">{{
              t$('ocmmsApp.shiftAssignment.assignmentRole')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="assignmentRole"
              id="shift-assignment-assignmentRole"
              data-cy="assignmentRole"
              :class="{ valid: !v$.assignmentRole.$invalid, invalid: v$.assignmentRole.$invalid }"
              v-model="v$.assignmentRole.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="shift-assignment-status">{{ t$('ocmmsApp.shiftAssignment.status') }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="shift-assignment-status"
              data-cy="status"
              required
            >
              <option
                v-for="shiftAssignmentStatus in shiftAssignmentStatusValues"
                :key="shiftAssignmentStatus"
                :value="shiftAssignmentStatus"
                :label="t$('ocmmsApp.ShiftAssignmentStatus.' + shiftAssignmentStatus)"
              >
                {{ shiftAssignmentStatus }}
              </option>
            </select>
            <div v-if="v$.status.$anyDirty && v$.status.$invalid">
              <small class="form-text text-danger" v-for="error of v$.status.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="shift-assignment-assignedAt">{{ t$('ocmmsApp.shiftAssignment.assignedAt') }}</label>
            <div class="d-flex">
              <input
                id="shift-assignment-assignedAt"
                data-cy="assignedAt"
                type="datetime-local"
                class="form-control"
                name="assignedAt"
                :class="{ valid: !v$.assignedAt.$invalid, invalid: v$.assignedAt.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.assignedAt.$model)"
                @change="updateZonedDateTimeField('assignedAt', $event)"
              />
            </div>
            <div v-if="v$.assignedAt.$anyDirty && v$.assignedAt.$invalid">
              <small class="form-text text-danger" v-for="error of v$.assignedAt.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="shift-assignment-memo">{{ t$('ocmmsApp.shiftAssignment.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="shift-assignment-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="shift-assignment-createdBy">{{ t$('ocmmsApp.shiftAssignment.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="shift-assignment-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="shift-assignment-createdDate">{{ t$('ocmmsApp.shiftAssignment.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="shift-assignment-createdDate"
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
            <label class="form-control-label" for="shift-assignment-lastModifiedBy">{{
              t$('ocmmsApp.shiftAssignment.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="shift-assignment-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="shift-assignment-lastModifiedDate">{{
              t$('ocmmsApp.shiftAssignment.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="shift-assignment-lastModifiedDate"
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
            <label class="form-control-label" for="shift-assignment">{{ t$('ocmmsApp.shiftAssignment.schedule') }}</label>
            <select
              class="form-select"
              id="shift-assignment-schedule"
              data-cy="schedule"
              name="schedule"
              v-model="shiftAssignment.schedule"
              required
            >
              <option v-if="!shiftAssignment.schedule" :value="null" selected></option>
              <option
                :value="
                  shiftAssignment.schedule && productionShiftScheduleOption.id === shiftAssignment.schedule.id
                    ? shiftAssignment.schedule
                    : productionShiftScheduleOption
                "
                v-for="productionShiftScheduleOption in productionShiftSchedules"
                :key="productionShiftScheduleOption.id"
              >
                {{ productionShiftScheduleOption.scheduleCode }}
              </option>
            </select>
          </div>
          <div v-if="v$.schedule.$anyDirty && v$.schedule.$invalid">
            <small class="form-text text-danger" v-for="error of v$.schedule.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="shift-assignment">{{ t$('ocmmsApp.shiftAssignment.member') }}</label>
            <select
              class="form-select"
              id="shift-assignment-member"
              data-cy="member"
              name="member"
              v-model="shiftAssignment.member"
              required
            >
              <option v-if="!shiftAssignment.member" :value="null" selected></option>
              <option
                :value="
                  shiftAssignment.member && organizationMemberOption.id === shiftAssignment.member.id
                    ? shiftAssignment.member
                    : organizationMemberOption
                "
                v-for="organizationMemberOption in organizationMembers"
                :key="organizationMemberOption.id"
              >
                {{ organizationMemberOption.fullName }}
              </option>
            </select>
          </div>
          <div v-if="v$.member.$anyDirty && v$.member.$invalid">
            <small class="form-text text-danger" v-for="error of v$.member.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./shift-assignment-update.component.ts"></script>
