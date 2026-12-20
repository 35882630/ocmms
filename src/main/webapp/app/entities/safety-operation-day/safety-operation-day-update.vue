<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.safetyOperationDay.home.createOrEditLabel" data-cy="SafetyOperationDayCreateUpdateHeading">
          {{ t$('ocmmsApp.safetyOperationDay.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="safetyOperationDay.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="safetyOperationDay.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="safety-operation-day-safetyDayType">{{
              t$('ocmmsApp.safetyOperationDay.safetyDayType')
            }}</label>
            <select
              class="form-select"
              name="safetyDayType"
              :class="{ valid: !v$.safetyDayType.$invalid, invalid: v$.safetyDayType.$invalid }"
              v-model="v$.safetyDayType.$model"
              id="safety-operation-day-safetyDayType"
              data-cy="safetyDayType"
            >
              <option
                v-for="safetyDayType in safetyDayTypeValues"
                :key="safetyDayType"
                :value="safetyDayType"
                :label="t$('ocmmsApp.SafetyDayType.' + safetyDayType)"
              >
                {{ safetyDayType }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="safety-operation-day-startDay">{{ t$('ocmmsApp.safetyOperationDay.startDay') }}</label>
            <div class="d-flex">
              <input
                id="safety-operation-day-startDay"
                data-cy="startDay"
                type="datetime-local"
                class="form-control"
                name="startDay"
                :class="{ valid: !v$.startDay.$invalid, invalid: v$.startDay.$invalid }"
                :value="convertDateTimeFromServer(v$.startDay.$model)"
                @change="updateZonedDateTimeField('startDay', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="safety-operation-day-days">{{ t$('ocmmsApp.safetyOperationDay.days') }}</label>
            <input
              type="number"
              class="form-control"
              name="days"
              id="safety-operation-day-days"
              data-cy="days"
              :class="{ valid: !v$.days.$invalid, invalid: v$.days.$invalid }"
              v-model.number="v$.days.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="safety-operation-day-endDay">{{ t$('ocmmsApp.safetyOperationDay.endDay') }}</label>
            <div class="d-flex">
              <input
                id="safety-operation-day-endDay"
                data-cy="endDay"
                type="datetime-local"
                class="form-control"
                name="endDay"
                :class="{ valid: !v$.endDay.$invalid, invalid: v$.endDay.$invalid }"
                :value="convertDateTimeFromServer(v$.endDay.$model)"
                @change="updateZonedDateTimeField('endDay', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="safety-operation-day-memo">{{ t$('ocmmsApp.safetyOperationDay.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="safety-operation-day-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="safety-operation-day-createdBy">{{ t$('ocmmsApp.safetyOperationDay.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="safety-operation-day-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="safety-operation-day-createdDate">{{
              t$('ocmmsApp.safetyOperationDay.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="safety-operation-day-createdDate"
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
            <label class="form-control-label" for="safety-operation-day-lastModifiedBy">{{
              t$('ocmmsApp.safetyOperationDay.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="safety-operation-day-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="safety-operation-day-lastModifiedDate">{{
              t$('ocmmsApp.safetyOperationDay.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="safety-operation-day-lastModifiedDate"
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
<script lang="ts" src="./safety-operation-day-update.component.ts"></script>
