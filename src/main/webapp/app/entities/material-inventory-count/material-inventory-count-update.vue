<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.materialInventoryCount.home.createOrEditLabel" data-cy="MaterialInventoryCountCreateUpdateHeading">
          {{ t$('ocmmsApp.materialInventoryCount.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="materialInventoryCount.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="materialInventoryCount.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-inventoryCode">{{
              t$('ocmmsApp.materialInventoryCount.inventoryCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="inventoryCode"
              id="material-inventory-count-inventoryCode"
              data-cy="inventoryCode"
              :class="{ valid: !v$.inventoryCode.$invalid, invalid: v$.inventoryCode.$invalid }"
              v-model="v$.inventoryCode.$model"
              required
            />
            <div v-if="v$.inventoryCode.$anyDirty && v$.inventoryCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.inventoryCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-name">{{ t$('ocmmsApp.materialInventoryCount.name') }}</label>
            <input
              type="text"
              class="form-control"
              name="name"
              id="material-inventory-count-name"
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
            <label class="form-control-label" for="material-inventory-count-inventoryType">{{
              t$('ocmmsApp.materialInventoryCount.inventoryType')
            }}</label>
            <select
              class="form-select"
              name="inventoryType"
              :class="{ valid: !v$.inventoryType.$invalid, invalid: v$.inventoryType.$invalid }"
              v-model="v$.inventoryType.$model"
              id="material-inventory-count-inventoryType"
              data-cy="inventoryType"
              required
            >
              <option
                v-for="fixedAssetInventoryType in fixedAssetInventoryTypeValues"
                :key="fixedAssetInventoryType"
                :value="fixedAssetInventoryType"
                :label="t$('ocmmsApp.FixedAssetInventoryType.' + fixedAssetInventoryType)"
              >
                {{ fixedAssetInventoryType }}
              </option>
            </select>
            <div v-if="v$.inventoryType.$anyDirty && v$.inventoryType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.inventoryType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-status">{{
              t$('ocmmsApp.materialInventoryCount.status')
            }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="material-inventory-count-status"
              data-cy="status"
              required
            >
              <option
                v-for="fixedAssetInventoryStatus in fixedAssetInventoryStatusValues"
                :key="fixedAssetInventoryStatus"
                :value="fixedAssetInventoryStatus"
                :label="t$('ocmmsApp.FixedAssetInventoryStatus.' + fixedAssetInventoryStatus)"
              >
                {{ fixedAssetInventoryStatus }}
              </option>
            </select>
            <div v-if="v$.status.$anyDirty && v$.status.$invalid">
              <small class="form-text text-danger" v-for="error of v$.status.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-scopeDescription">{{
              t$('ocmmsApp.materialInventoryCount.scopeDescription')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="scopeDescription"
              id="material-inventory-count-scopeDescription"
              data-cy="scopeDescription"
              :class="{ valid: !v$.scopeDescription.$invalid, invalid: v$.scopeDescription.$invalid }"
              v-model="v$.scopeDescription.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-inventoryDate">{{
              t$('ocmmsApp.materialInventoryCount.inventoryDate')
            }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="material-inventory-count-inventoryDate"
                  v-model="v$.inventoryDate.$model"
                  name="inventoryDate"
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
                id="material-inventory-count-inventoryDate"
                data-cy="inventoryDate"
                type="text"
                class="form-control"
                name="inventoryDate"
                :class="{ valid: !v$.inventoryDate.$invalid, invalid: v$.inventoryDate.$invalid }"
                v-model="v$.inventoryDate.$model"
                required
              />
            </b-input-group>
            <div v-if="v$.inventoryDate.$anyDirty && v$.inventoryDate.$invalid">
              <small class="form-text text-danger" v-for="error of v$.inventoryDate.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-plannedStart">{{
              t$('ocmmsApp.materialInventoryCount.plannedStart')
            }}</label>
            <div class="d-flex">
              <input
                id="material-inventory-count-plannedStart"
                data-cy="plannedStart"
                type="datetime-local"
                class="form-control"
                name="plannedStart"
                :class="{ valid: !v$.plannedStart.$invalid, invalid: v$.plannedStart.$invalid }"
                :value="convertDateTimeFromServer(v$.plannedStart.$model)"
                @change="updateZonedDateTimeField('plannedStart', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-plannedFinish">{{
              t$('ocmmsApp.materialInventoryCount.plannedFinish')
            }}</label>
            <div class="d-flex">
              <input
                id="material-inventory-count-plannedFinish"
                data-cy="plannedFinish"
                type="datetime-local"
                class="form-control"
                name="plannedFinish"
                :class="{ valid: !v$.plannedFinish.$invalid, invalid: v$.plannedFinish.$invalid }"
                :value="convertDateTimeFromServer(v$.plannedFinish.$model)"
                @change="updateZonedDateTimeField('plannedFinish', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-startedAt">{{
              t$('ocmmsApp.materialInventoryCount.startedAt')
            }}</label>
            <div class="d-flex">
              <input
                id="material-inventory-count-startedAt"
                data-cy="startedAt"
                type="datetime-local"
                class="form-control"
                name="startedAt"
                :class="{ valid: !v$.startedAt.$invalid, invalid: v$.startedAt.$invalid }"
                :value="convertDateTimeFromServer(v$.startedAt.$model)"
                @change="updateZonedDateTimeField('startedAt', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-submittedAt">{{
              t$('ocmmsApp.materialInventoryCount.submittedAt')
            }}</label>
            <div class="d-flex">
              <input
                id="material-inventory-count-submittedAt"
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
            <label class="form-control-label" for="material-inventory-count-approvedAt">{{
              t$('ocmmsApp.materialInventoryCount.approvedAt')
            }}</label>
            <div class="d-flex">
              <input
                id="material-inventory-count-approvedAt"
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
            <label class="form-control-label" for="material-inventory-count-closedAt">{{
              t$('ocmmsApp.materialInventoryCount.closedAt')
            }}</label>
            <div class="d-flex">
              <input
                id="material-inventory-count-closedAt"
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
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-memo">{{ t$('ocmmsApp.materialInventoryCount.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="material-inventory-count-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-createdBy">{{
              t$('ocmmsApp.materialInventoryCount.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="material-inventory-count-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-createdDate">{{
              t$('ocmmsApp.materialInventoryCount.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="material-inventory-count-createdDate"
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
            <label class="form-control-label" for="material-inventory-count-lastModifiedBy">{{
              t$('ocmmsApp.materialInventoryCount.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="material-inventory-count-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-inventory-count-lastModifiedDate">{{
              t$('ocmmsApp.materialInventoryCount.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="material-inventory-count-lastModifiedDate"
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
            <label class="form-control-label" for="material-inventory-count">{{ t$('ocmmsApp.materialInventoryCount.coordinator') }}</label>
            <select
              class="form-select"
              id="material-inventory-count-coordinator"
              data-cy="coordinator"
              name="coordinator"
              v-model="materialInventoryCount.coordinator"
            >
              <option :value="null"></option>
              <option
                :value="
                  materialInventoryCount.coordinator && organizationMemberOption.id === materialInventoryCount.coordinator.id
                    ? materialInventoryCount.coordinator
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
            <label class="form-control-label" for="material-inventory-count">{{ t$('ocmmsApp.materialInventoryCount.approvedBy') }}</label>
            <select
              class="form-select"
              id="material-inventory-count-approvedBy"
              data-cy="approvedBy"
              name="approvedBy"
              v-model="materialInventoryCount.approvedBy"
            >
              <option :value="null"></option>
              <option
                :value="
                  materialInventoryCount.approvedBy && organizationMemberOption.id === materialInventoryCount.approvedBy.id
                    ? materialInventoryCount.approvedBy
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
<script lang="ts" src="./material-inventory-count-update.component.ts"></script>
