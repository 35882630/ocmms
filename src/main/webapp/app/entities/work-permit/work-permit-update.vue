<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.workPermit.home.createOrEditLabel" data-cy="WorkPermitCreateUpdateHeading">
          {{ t$('ocmmsApp.workPermit.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="workPermit.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="workPermit.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-permitNumber">{{ t$('ocmmsApp.workPermit.permitNumber') }}</label>
            <input
              type="text"
              class="form-control"
              name="permitNumber"
              id="work-permit-permitNumber"
              data-cy="permitNumber"
              :class="{ valid: !v$.permitNumber.$invalid, invalid: v$.permitNumber.$invalid }"
              v-model="v$.permitNumber.$model"
              required
            />
            <div v-if="v$.permitNumber.$anyDirty && v$.permitNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.permitNumber.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-title">{{ t$('ocmmsApp.workPermit.title') }}</label>
            <input
              type="text"
              class="form-control"
              name="title"
              id="work-permit-title"
              data-cy="title"
              :class="{ valid: !v$.title.$invalid, invalid: v$.title.$invalid }"
              v-model="v$.title.$model"
              required
            />
            <div v-if="v$.title.$anyDirty && v$.title.$invalid">
              <small class="form-text text-danger" v-for="error of v$.title.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-workDescription">{{ t$('ocmmsApp.workPermit.workDescription') }}</label>
            <input
              type="text"
              class="form-control"
              name="workDescription"
              id="work-permit-workDescription"
              data-cy="workDescription"
              :class="{ valid: !v$.workDescription.$invalid, invalid: v$.workDescription.$invalid }"
              v-model="v$.workDescription.$model"
              required
            />
            <div v-if="v$.workDescription.$anyDirty && v$.workDescription.$invalid">
              <small class="form-text text-danger" v-for="error of v$.workDescription.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-worksite">{{ t$('ocmmsApp.workPermit.worksite') }}</label>
            <input
              type="text"
              class="form-control"
              name="worksite"
              id="work-permit-worksite"
              data-cy="worksite"
              :class="{ valid: !v$.worksite.$invalid, invalid: v$.worksite.$invalid }"
              v-model="v$.worksite.$model"
              required
            />
            <div v-if="v$.worksite.$anyDirty && v$.worksite.$invalid">
              <small class="form-text text-danger" v-for="error of v$.worksite.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-permitType">{{ t$('ocmmsApp.workPermit.permitType') }}</label>
            <select
              class="form-select"
              name="permitType"
              :class="{ valid: !v$.permitType.$invalid, invalid: v$.permitType.$invalid }"
              v-model="v$.permitType.$model"
              id="work-permit-permitType"
              data-cy="permitType"
              required
            >
              <option
                v-for="workPermitType in workPermitTypeValues"
                :key="workPermitType"
                :value="workPermitType"
                :label="t$('ocmmsApp.WorkPermitType.' + workPermitType)"
              >
                {{ workPermitType }}
              </option>
            </select>
            <div v-if="v$.permitType.$anyDirty && v$.permitType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.permitType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-status">{{ t$('ocmmsApp.workPermit.status') }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="work-permit-status"
              data-cy="status"
              required
            >
              <option
                v-for="workPermitStatus in workPermitStatusValues"
                :key="workPermitStatus"
                :value="workPermitStatus"
                :label="t$('ocmmsApp.WorkPermitStatus.' + workPermitStatus)"
              >
                {{ workPermitStatus }}
              </option>
            </select>
            <div v-if="v$.status.$anyDirty && v$.status.$invalid">
              <small class="form-text text-danger" v-for="error of v$.status.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-plannedStart">{{ t$('ocmmsApp.workPermit.plannedStart') }}</label>
            <div class="d-flex">
              <input
                id="work-permit-plannedStart"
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
            <label class="form-control-label" for="work-permit-plannedEnd">{{ t$('ocmmsApp.workPermit.plannedEnd') }}</label>
            <div class="d-flex">
              <input
                id="work-permit-plannedEnd"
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
            <label class="form-control-label" for="work-permit-submittedAt">{{ t$('ocmmsApp.workPermit.submittedAt') }}</label>
            <div class="d-flex">
              <input
                id="work-permit-submittedAt"
                data-cy="submittedAt"
                type="datetime-local"
                class="form-control"
                name="submittedAt"
                :class="{ valid: !v$.submittedAt.$invalid, invalid: v$.submittedAt.$invalid }"
                :value="convertDateTimeFromServer(v$.submittedAt.$model)"
                @change="updateZonedDateTimeField('submittedAt', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-approvedAt">{{ t$('ocmmsApp.workPermit.approvedAt') }}</label>
            <div class="d-flex">
              <input
                id="work-permit-approvedAt"
                data-cy="approvedAt"
                type="datetime-local"
                class="form-control"
                name="approvedAt"
                :class="{ valid: !v$.approvedAt.$invalid, invalid: v$.approvedAt.$invalid }"
                :value="convertDateTimeFromServer(v$.approvedAt.$model)"
                @change="updateZonedDateTimeField('approvedAt', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-closedAt">{{ t$('ocmmsApp.workPermit.closedAt') }}</label>
            <div class="d-flex">
              <input
                id="work-permit-closedAt"
                data-cy="closedAt"
                type="datetime-local"
                class="form-control"
                name="closedAt"
                :class="{ valid: !v$.closedAt.$invalid, invalid: v$.closedAt.$invalid }"
                :value="convertDateTimeFromServer(v$.closedAt.$model)"
                @change="updateZonedDateTimeField('closedAt', $event)"
              />
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="emergency"
              id="work-permit-emergency"
              data-cy="emergency"
              :class="{ valid: !v$.emergency.$invalid, invalid: v$.emergency.$invalid }"
              v-model="v$.emergency.$model"
              required
            />
            <label class="form-check-label" for="work-permit-emergency">{{ t$('ocmmsApp.workPermit.emergency') }}</label>
            <div v-if="v$.emergency.$anyDirty && v$.emergency.$invalid">
              <small class="form-text text-danger" v-for="error of v$.emergency.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-createdBy">{{ t$('ocmmsApp.workPermit.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="work-permit-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-createdDate">{{ t$('ocmmsApp.workPermit.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="work-permit-createdDate"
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
            <label class="form-control-label" for="work-permit-lastModifiedBy">{{ t$('ocmmsApp.workPermit.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="work-permit-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-lastModifiedDate">{{ t$('ocmmsApp.workPermit.lastModifiedDate') }}</label>
            <div class="d-flex">
              <input
                id="work-permit-lastModifiedDate"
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
            <label class="form-control-label" for="work-permit">{{ t$('ocmmsApp.workPermit.requester') }}</label>
            <select
              class="form-select"
              id="work-permit-requester"
              data-cy="requester"
              name="requester"
              v-model="workPermit.requester"
              required
            >
              <option v-if="!workPermit.requester" :value="null" selected></option>
              <option
                :value="
                  workPermit.requester && organizationMemberOption.id === workPermit.requester.id
                    ? workPermit.requester
                    : organizationMemberOption
                "
                v-for="organizationMemberOption in organizationMembers"
                :key="organizationMemberOption.id"
              >
                {{ organizationMemberOption.fullName }}
              </option>
            </select>
          </div>
          <div v-if="v$.requester.$anyDirty && v$.requester.$invalid">
            <small class="form-text text-danger" v-for="error of v$.requester.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit">{{ t$('ocmmsApp.workPermit.functionalLocation') }}</label>
            <select
              class="form-select"
              id="work-permit-functionalLocation"
              data-cy="functionalLocation"
              name="functionalLocation"
              v-model="workPermit.functionalLocation"
            >
              <option :value="null"></option>
              <option
                :value="
                  workPermit.functionalLocation && functionalLocationOption.id === workPermit.functionalLocation.id
                    ? workPermit.functionalLocation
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
            <label class="form-control-label" for="work-permit">{{ t$('ocmmsApp.workPermit.equipment') }}</label>
            <select class="form-select" id="work-permit-equipment" data-cy="equipment" name="equipment" v-model="workPermit.equipment">
              <option :value="null"></option>
              <option
                :value="workPermit.equipment && equipmentOption.id === workPermit.equipment.id ? workPermit.equipment : equipmentOption"
                v-for="equipmentOption in equipments"
                :key="equipmentOption.id"
              >
                {{ equipmentOption.tag }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label for="work-permit">{{ t$('ocmmsApp.workPermit.supportingDocuments') }}</label>
            <select
              class="form-select"
              id="work-permit-supportingDocumentses"
              data-cy="supportingDocuments"
              multiple
              name="supportingDocuments"
              v-if="workPermit.supportingDocumentses !== undefined"
              v-model="workPermit.supportingDocumentses"
            >
              <option
                :value="getSelected(workPermit.supportingDocumentses, documentOption, 'id')"
                v-for="documentOption in documents"
                :key="documentOption.id"
              >
                {{ documentOption.title }}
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
<script lang="ts" src="./work-permit-update.component.ts"></script>
