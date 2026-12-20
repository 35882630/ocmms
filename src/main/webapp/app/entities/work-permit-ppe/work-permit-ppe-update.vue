<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.workPermitPpe.home.createOrEditLabel" data-cy="WorkPermitPpeCreateUpdateHeading">
          {{ t$('ocmmsApp.workPermitPpe.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="workPermitPpe.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="workPermitPpe.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-ppe-quantityRequired">{{
              t$('ocmmsApp.workPermitPpe.quantityRequired')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="quantityRequired"
              id="work-permit-ppe-quantityRequired"
              data-cy="quantityRequired"
              :class="{ valid: !v$.quantityRequired.$invalid, invalid: v$.quantityRequired.$invalid }"
              v-model.number="v$.quantityRequired.$model"
              required
            />
            <div v-if="v$.quantityRequired.$anyDirty && v$.quantityRequired.$invalid">
              <small class="form-text text-danger" v-for="error of v$.quantityRequired.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="verified"
              id="work-permit-ppe-verified"
              data-cy="verified"
              :class="{ valid: !v$.verified.$invalid, invalid: v$.verified.$invalid }"
              v-model="v$.verified.$model"
              required
            />
            <label class="form-check-label" for="work-permit-ppe-verified">{{ t$('ocmmsApp.workPermitPpe.verified') }}</label>
            <div v-if="v$.verified.$anyDirty && v$.verified.$invalid">
              <small class="form-text text-danger" v-for="error of v$.verified.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-ppe-verificationNote">{{
              t$('ocmmsApp.workPermitPpe.verificationNote')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="verificationNote"
              id="work-permit-ppe-verificationNote"
              data-cy="verificationNote"
              :class="{ valid: !v$.verificationNote.$invalid, invalid: v$.verificationNote.$invalid }"
              v-model="v$.verificationNote.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-ppe-verifiedAt">{{ t$('ocmmsApp.workPermitPpe.verifiedAt') }}</label>
            <div class="d-flex">
              <input
                id="work-permit-ppe-verifiedAt"
                data-cy="verifiedAt"
                type="datetime-local"
                class="form-control"
                name="verifiedAt"
                :class="{ valid: !v$.verifiedAt.$invalid, invalid: v$.verifiedAt.$invalid }"
                :value="convertDateTimeFromServer(v$.verifiedAt.$model)"
                @change="updateZonedDateTimeField('verifiedAt', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-ppe-createdBy">{{ t$('ocmmsApp.workPermitPpe.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="work-permit-ppe-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-ppe-createdDate">{{ t$('ocmmsApp.workPermitPpe.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="work-permit-ppe-createdDate"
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
            <label class="form-control-label" for="work-permit-ppe-lastModifiedBy">{{ t$('ocmmsApp.workPermitPpe.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="work-permit-ppe-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-ppe-lastModifiedDate">{{
              t$('ocmmsApp.workPermitPpe.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="work-permit-ppe-lastModifiedDate"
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
            <label class="form-control-label" for="work-permit-ppe">{{ t$('ocmmsApp.workPermitPpe.workPermit') }}</label>
            <select
              class="form-select"
              id="work-permit-ppe-workPermit"
              data-cy="workPermit"
              name="workPermit"
              v-model="workPermitPpe.workPermit"
              required
            >
              <option v-if="!workPermitPpe.workPermit" :value="null" selected></option>
              <option
                :value="
                  workPermitPpe.workPermit && workPermitOption.id === workPermitPpe.workPermit.id
                    ? workPermitPpe.workPermit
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
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-ppe">{{ t$('ocmmsApp.workPermitPpe.ppeType') }}</label>
            <select
              class="form-select"
              id="work-permit-ppe-ppeType"
              data-cy="ppeType"
              name="ppeType"
              v-model="workPermitPpe.ppeType"
              required
            >
              <option v-if="!workPermitPpe.ppeType" :value="null" selected></option>
              <option
                :value="workPermitPpe.ppeType && ppeTypeOption.id === workPermitPpe.ppeType.id ? workPermitPpe.ppeType : ppeTypeOption"
                v-for="ppeTypeOption in ppeTypes"
                :key="ppeTypeOption.id"
              >
                {{ ppeTypeOption.ppeCode }}
              </option>
            </select>
          </div>
          <div v-if="v$.ppeType.$anyDirty && v$.ppeType.$invalid">
            <small class="form-text text-danger" v-for="error of v$.ppeType.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="work-permit-ppe">{{ t$('ocmmsApp.workPermitPpe.verifiedBy') }}</label>
            <select
              class="form-select"
              id="work-permit-ppe-verifiedBy"
              data-cy="verifiedBy"
              name="verifiedBy"
              v-model="workPermitPpe.verifiedBy"
            >
              <option :value="null"></option>
              <option
                :value="
                  workPermitPpe.verifiedBy && organizationMemberOption.id === workPermitPpe.verifiedBy.id
                    ? workPermitPpe.verifiedBy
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
<script lang="ts" src="./work-permit-ppe-update.component.ts"></script>
