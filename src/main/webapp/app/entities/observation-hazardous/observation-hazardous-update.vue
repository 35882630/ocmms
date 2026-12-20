<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.observationHazardous.home.createOrEditLabel" data-cy="ObservationHazardousCreateUpdateHeading">
          {{ t$('ocmmsApp.observationHazardous.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="observationHazardous.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="observationHazardous.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="observation-hazardous-description">{{
              t$('ocmmsApp.observationHazardous.description')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="observation-hazardous-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="observation-hazardous-submitDate">{{
              t$('ocmmsApp.observationHazardous.submitDate')
            }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="observation-hazardous-submitDate"
                  v-model="v$.submitDate.$model"
                  name="submitDate"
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
                id="observation-hazardous-submitDate"
                data-cy="submitDate"
                type="text"
                class="form-control"
                name="submitDate"
                :class="{ valid: !v$.submitDate.$invalid, invalid: v$.submitDate.$invalid }"
                v-model="v$.submitDate.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="observation-hazardous-observationDateTime">{{
              t$('ocmmsApp.observationHazardous.observationDateTime')
            }}</label>
            <div class="d-flex">
              <input
                id="observation-hazardous-observationDateTime"
                data-cy="observationDateTime"
                type="datetime-local"
                class="form-control"
                name="observationDateTime"
                :class="{ valid: !v$.observationDateTime.$invalid, invalid: v$.observationDateTime.$invalid }"
                :value="convertDateTimeFromServer(v$.observationDateTime.$model)"
                @change="updateZonedDateTimeField('observationDateTime', $event)"
              />
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="highPotential"
              id="observation-hazardous-highPotential"
              data-cy="highPotential"
              :class="{ valid: !v$.highPotential.$invalid, invalid: v$.highPotential.$invalid }"
              v-model="v$.highPotential.$model"
            />
            <label class="form-check-label" for="observation-hazardous-highPotential">{{
              t$('ocmmsApp.observationHazardous.highPotential')
            }}</label>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="observation-hazardous-memo">{{ t$('ocmmsApp.observationHazardous.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="observation-hazardous-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="observation-hazardous-rewardPoint">{{
              t$('ocmmsApp.observationHazardous.rewardPoint')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="rewardPoint"
              id="observation-hazardous-rewardPoint"
              data-cy="rewardPoint"
              :class="{ valid: !v$.rewardPoint.$invalid, invalid: v$.rewardPoint.$invalid }"
              v-model.number="v$.rewardPoint.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="observation-hazardous-plannedCompletionTime">{{
              t$('ocmmsApp.observationHazardous.plannedCompletionTime')
            }}</label>
            <div class="d-flex">
              <input
                id="observation-hazardous-plannedCompletionTime"
                data-cy="plannedCompletionTime"
                type="datetime-local"
                class="form-control"
                name="plannedCompletionTime"
                :class="{ valid: !v$.plannedCompletionTime.$invalid, invalid: v$.plannedCompletionTime.$invalid }"
                :value="convertDateTimeFromServer(v$.plannedCompletionTime.$model)"
                @change="updateZonedDateTimeField('plannedCompletionTime', $event)"
              />
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="overDue"
              id="observation-hazardous-overDue"
              data-cy="overDue"
              :class="{ valid: !v$.overDue.$invalid, invalid: v$.overDue.$invalid }"
              v-model="v$.overDue.$model"
            />
            <label class="form-check-label" for="observation-hazardous-overDue">{{ t$('ocmmsApp.observationHazardous.overDue') }}</label>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="observation-hazardous-actualCompletionTime">{{
              t$('ocmmsApp.observationHazardous.actualCompletionTime')
            }}</label>
            <div class="d-flex">
              <input
                id="observation-hazardous-actualCompletionTime"
                data-cy="actualCompletionTime"
                type="datetime-local"
                class="form-control"
                name="actualCompletionTime"
                :class="{ valid: !v$.actualCompletionTime.$invalid, invalid: v$.actualCompletionTime.$invalid }"
                :value="convertDateTimeFromServer(v$.actualCompletionTime.$model)"
                @change="updateZonedDateTimeField('actualCompletionTime', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="observation-hazardous-code">{{ t$('ocmmsApp.observationHazardous.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="observation-hazardous-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="observation-hazardous-severity">{{
              t$('ocmmsApp.observationHazardous.severity')
            }}</label>
            <select
              class="form-select"
              name="severity"
              :class="{ valid: !v$.severity.$invalid, invalid: v$.severity.$invalid }"
              v-model="v$.severity.$model"
              id="observation-hazardous-severity"
              data-cy="severity"
            >
              <option
                v-for="incidentSeverity in incidentSeverityValues"
                :key="incidentSeverity"
                :value="incidentSeverity"
                :label="t$('ocmmsApp.IncidentSeverity.' + incidentSeverity)"
              >
                {{ incidentSeverity }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="observation-hazardous-category">{{
              t$('ocmmsApp.observationHazardous.category')
            }}</label>
            <select
              class="form-select"
              name="category"
              :class="{ valid: !v$.category.$invalid, invalid: v$.category.$invalid }"
              v-model="v$.category.$model"
              id="observation-hazardous-category"
              data-cy="category"
            >
              <option
                v-for="incidentCategory in incidentCategoryValues"
                :key="incidentCategory"
                :value="incidentCategory"
                :label="t$('ocmmsApp.IncidentCategory.' + incidentCategory)"
              >
                {{ incidentCategory }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="observation-hazardous-type">{{ t$('ocmmsApp.observationHazardous.type') }}</label>
            <select
              class="form-select"
              name="type"
              :class="{ valid: !v$.type.$invalid, invalid: v$.type.$invalid }"
              v-model="v$.type.$model"
              id="observation-hazardous-type"
              data-cy="type"
            >
              <option
                v-for="incidentType in incidentTypeValues"
                :key="incidentType"
                :value="incidentType"
                :label="t$('ocmmsApp.IncidentType.' + incidentType)"
              >
                {{ incidentType }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="observation-hazardous-status">{{ t$('ocmmsApp.observationHazardous.status') }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="observation-hazardous-status"
              data-cy="status"
            >
              <option
                v-for="observationStatus in observationStatusValues"
                :key="observationStatus"
                :value="observationStatus"
                :label="t$('ocmmsApp.ObservationStatus.' + observationStatus)"
              >
                {{ observationStatus }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="observation-hazardous-createdBy">{{
              t$('ocmmsApp.observationHazardous.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="observation-hazardous-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="observation-hazardous-createdDate">{{
              t$('ocmmsApp.observationHazardous.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="observation-hazardous-createdDate"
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
            <label class="form-control-label" for="observation-hazardous-lastModifiedBy">{{
              t$('ocmmsApp.observationHazardous.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="observation-hazardous-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="observation-hazardous-lastModifiedDate">{{
              t$('ocmmsApp.observationHazardous.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="observation-hazardous-lastModifiedDate"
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
            <label class="form-control-label" for="observation-hazardous">{{ t$('ocmmsApp.observationHazardous.submitter') }}</label>
            <select
              class="form-select"
              id="observation-hazardous-submitter"
              data-cy="submitter"
              name="submitter"
              v-model="observationHazardous.submitter"
            >
              <option :value="null"></option>
              <option
                :value="
                  observationHazardous.submitter && organizationMemberOption.id === observationHazardous.submitter.id
                    ? observationHazardous.submitter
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
            <label class="form-control-label" for="observation-hazardous">{{ t$('ocmmsApp.observationHazardous.owner') }}</label>
            <select class="form-select" id="observation-hazardous-owner" data-cy="owner" name="owner" v-model="observationHazardous.owner">
              <option :value="null"></option>
              <option
                :value="
                  observationHazardous.owner && organizationMemberOption.id === observationHazardous.owner.id
                    ? observationHazardous.owner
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
            <label class="form-control-label" for="observation-hazardous">{{
              t$('ocmmsApp.observationHazardous.functionalLocation')
            }}</label>
            <select
              class="form-select"
              id="observation-hazardous-functionalLocation"
              data-cy="functionalLocation"
              name="functionalLocation"
              v-model="observationHazardous.functionalLocation"
            >
              <option :value="null"></option>
              <option
                :value="
                  observationHazardous.functionalLocation && functionalLocationOption.id === observationHazardous.functionalLocation.id
                    ? observationHazardous.functionalLocation
                    : functionalLocationOption
                "
                v-for="functionalLocationOption in functionalLocations"
                :key="functionalLocationOption.id"
              >
                {{ functionalLocationOption.tag }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="observation-hazardous">{{ t$('ocmmsApp.observationHazardous.equipment') }}</label>
            <select
              class="form-select"
              id="observation-hazardous-equipment"
              data-cy="equipment"
              name="equipment"
              v-model="observationHazardous.equipment"
            >
              <option :value="null"></option>
              <option
                :value="
                  observationHazardous.equipment && equipmentOption.id === observationHazardous.equipment.id
                    ? observationHazardous.equipment
                    : equipmentOption
                "
                v-for="equipmentOption in equipments"
                :key="equipmentOption.id"
              >
                {{ equipmentOption.tag }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="observation-hazardous">{{ t$('ocmmsApp.observationHazardous.abcIndicator') }}</label>
            <select
              class="form-select"
              id="observation-hazardous-abcIndicator"
              data-cy="abcIndicator"
              name="abcIndicator"
              v-model="observationHazardous.abcIndicator"
            >
              <option :value="null"></option>
              <option
                :value="
                  observationHazardous.abcIndicator && abcIndicatorOption.id === observationHazardous.abcIndicator.id
                    ? observationHazardous.abcIndicator
                    : abcIndicatorOption
                "
                v-for="abcIndicatorOption in abcIndicators"
                :key="abcIndicatorOption.id"
              >
                {{ abcIndicatorOption.riskLevel }}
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
<script lang="ts" src="./observation-hazardous-update.component.ts"></script>
