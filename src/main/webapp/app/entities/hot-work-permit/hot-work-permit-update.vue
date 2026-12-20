<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.hotWorkPermit.home.createOrEditLabel" data-cy="HotWorkPermitCreateUpdateHeading">
          {{ t$('ocmmsApp.hotWorkPermit.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="hotWorkPermit.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="hotWorkPermit.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="hot-work-permit-activityType">{{ t$('ocmmsApp.hotWorkPermit.activityType') }}</label>
            <input
              type="text"
              class="form-control"
              name="activityType"
              id="hot-work-permit-activityType"
              data-cy="activityType"
              :class="{ valid: !v$.activityType.$invalid, invalid: v$.activityType.$invalid }"
              v-model="v$.activityType.$model"
              required
            />
            <div v-if="v$.activityType.$anyDirty && v$.activityType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.activityType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="fireWatchRequired"
              id="hot-work-permit-fireWatchRequired"
              data-cy="fireWatchRequired"
              :class="{ valid: !v$.fireWatchRequired.$invalid, invalid: v$.fireWatchRequired.$invalid }"
              v-model="v$.fireWatchRequired.$model"
              required
            />
            <label class="form-check-label" for="hot-work-permit-fireWatchRequired">{{
              t$('ocmmsApp.hotWorkPermit.fireWatchRequired')
            }}</label>
            <div v-if="v$.fireWatchRequired.$anyDirty && v$.fireWatchRequired.$invalid">
              <small class="form-text text-danger" v-for="error of v$.fireWatchRequired.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="hot-work-permit-fireWatchName">{{ t$('ocmmsApp.hotWorkPermit.fireWatchName') }}</label>
            <input
              type="text"
              class="form-control"
              name="fireWatchName"
              id="hot-work-permit-fireWatchName"
              data-cy="fireWatchName"
              :class="{ valid: !v$.fireWatchName.$invalid, invalid: v$.fireWatchName.$invalid }"
              v-model="v$.fireWatchName.$model"
            />
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="fireExtinguisherAvailable"
              id="hot-work-permit-fireExtinguisherAvailable"
              data-cy="fireExtinguisherAvailable"
              :class="{ valid: !v$.fireExtinguisherAvailable.$invalid, invalid: v$.fireExtinguisherAvailable.$invalid }"
              v-model="v$.fireExtinguisherAvailable.$model"
              required
            />
            <label class="form-check-label" for="hot-work-permit-fireExtinguisherAvailable">{{
              t$('ocmmsApp.hotWorkPermit.fireExtinguisherAvailable')
            }}</label>
            <div v-if="v$.fireExtinguisherAvailable.$anyDirty && v$.fireExtinguisherAvailable.$invalid">
              <small class="form-text text-danger" v-for="error of v$.fireExtinguisherAvailable.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="combustibleMaterialsCleared"
              id="hot-work-permit-combustibleMaterialsCleared"
              data-cy="combustibleMaterialsCleared"
              :class="{ valid: !v$.combustibleMaterialsCleared.$invalid, invalid: v$.combustibleMaterialsCleared.$invalid }"
              v-model="v$.combustibleMaterialsCleared.$model"
              required
            />
            <label class="form-check-label" for="hot-work-permit-combustibleMaterialsCleared">{{
              t$('ocmmsApp.hotWorkPermit.combustibleMaterialsCleared')
            }}</label>
            <div v-if="v$.combustibleMaterialsCleared.$anyDirty && v$.combustibleMaterialsCleared.$invalid">
              <small class="form-text text-danger" v-for="error of v$.combustibleMaterialsCleared.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="gasTestRequired"
              id="hot-work-permit-gasTestRequired"
              data-cy="gasTestRequired"
              :class="{ valid: !v$.gasTestRequired.$invalid, invalid: v$.gasTestRequired.$invalid }"
              v-model="v$.gasTestRequired.$model"
              required
            />
            <label class="form-check-label" for="hot-work-permit-gasTestRequired">{{ t$('ocmmsApp.hotWorkPermit.gasTestRequired') }}</label>
            <div v-if="v$.gasTestRequired.$anyDirty && v$.gasTestRequired.$invalid">
              <small class="form-text text-danger" v-for="error of v$.gasTestRequired.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="hot-work-permit-gasTestResult">{{ t$('ocmmsApp.hotWorkPermit.gasTestResult') }}</label>
            <input
              type="number"
              class="form-control"
              name="gasTestResult"
              id="hot-work-permit-gasTestResult"
              data-cy="gasTestResult"
              :class="{ valid: !v$.gasTestResult.$invalid, invalid: v$.gasTestResult.$invalid }"
              v-model.number="v$.gasTestResult.$model"
            />
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="fireBlanketUsed"
              id="hot-work-permit-fireBlanketUsed"
              data-cy="fireBlanketUsed"
              :class="{ valid: !v$.fireBlanketUsed.$invalid, invalid: v$.fireBlanketUsed.$invalid }"
              v-model="v$.fireBlanketUsed.$model"
              required
            />
            <label class="form-check-label" for="hot-work-permit-fireBlanketUsed">{{ t$('ocmmsApp.hotWorkPermit.fireBlanketUsed') }}</label>
            <div v-if="v$.fireBlanketUsed.$anyDirty && v$.fireBlanketUsed.$invalid">
              <small class="form-text text-danger" v-for="error of v$.fireBlanketUsed.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="hot-work-permit-createdBy">{{ t$('ocmmsApp.hotWorkPermit.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="hot-work-permit-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="hot-work-permit-createdDate">{{ t$('ocmmsApp.hotWorkPermit.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="hot-work-permit-createdDate"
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
            <label class="form-control-label" for="hot-work-permit-lastModifiedBy">{{ t$('ocmmsApp.hotWorkPermit.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="hot-work-permit-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="hot-work-permit-lastModifiedDate">{{
              t$('ocmmsApp.hotWorkPermit.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="hot-work-permit-lastModifiedDate"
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
            <label class="form-control-label" for="hot-work-permit">{{ t$('ocmmsApp.hotWorkPermit.workPermit') }}</label>
            <select
              class="form-select"
              id="hot-work-permit-workPermit"
              data-cy="workPermit"
              name="workPermit"
              v-model="hotWorkPermit.workPermit"
              required
            >
              <option v-if="!hotWorkPermit.workPermit" :value="null" selected></option>
              <option
                :value="
                  hotWorkPermit.workPermit && workPermitOption.id === hotWorkPermit.workPermit.id
                    ? hotWorkPermit.workPermit
                    : workPermitOption
                "
                v-for="workPermitOption in workPermits"
                :key="workPermitOption.id"
              >
                {{ workPermitOption.permitNumber }}
              </option>
            </select>
          </div>
          <div v-if="v$.workPermit.$anyDirty && v$.workPermit.$invalid">
            <small class="form-text text-danger" v-for="error of v$.workPermit.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./hot-work-permit-update.component.ts"></script>
