<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.documentAccess.home.createOrEditLabel" data-cy="DocumentAccessCreateUpdateHeading">
          {{ t$('ocmmsApp.documentAccess.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="documentAccess.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="documentAccess.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-access-permission">{{ t$('ocmmsApp.documentAccess.permission') }}</label>
            <select
              class="form-select"
              name="permission"
              :class="{ valid: !v$.permission.$invalid, invalid: v$.permission.$invalid }"
              v-model="v$.permission.$model"
              id="document-access-permission"
              data-cy="permission"
              required
            >
              <option
                v-for="accessPermission in accessPermissionValues"
                :key="accessPermission"
                :value="accessPermission"
                :label="t$('ocmmsApp.AccessPermission.' + accessPermission)"
              >
                {{ accessPermission }}
              </option>
            </select>
            <div v-if="v$.permission.$anyDirty && v$.permission.$invalid">
              <small class="form-text text-danger" v-for="error of v$.permission.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-access-grantedAt">{{ t$('ocmmsApp.documentAccess.grantedAt') }}</label>
            <div class="d-flex">
              <input
                id="document-access-grantedAt"
                data-cy="grantedAt"
                type="datetime-local"
                class="form-control"
                name="grantedAt"
                :class="{ valid: !v$.grantedAt.$invalid, invalid: v$.grantedAt.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.grantedAt.$model)"
                @change="updateZonedDateTimeField('grantedAt', $event)"
              />
            </div>
            <div v-if="v$.grantedAt.$anyDirty && v$.grantedAt.$invalid">
              <small class="form-text text-danger" v-for="error of v$.grantedAt.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-access-createdBy">{{ t$('ocmmsApp.documentAccess.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="document-access-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-access-createdDate">{{ t$('ocmmsApp.documentAccess.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="document-access-createdDate"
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
            <label class="form-control-label" for="document-access-lastModifiedBy">{{
              t$('ocmmsApp.documentAccess.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="document-access-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-access-lastModifiedDate">{{
              t$('ocmmsApp.documentAccess.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="document-access-lastModifiedDate"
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
            <label class="form-control-label" for="document-access">{{ t$('ocmmsApp.documentAccess.document') }}</label>
            <select
              class="form-select"
              id="document-access-document"
              data-cy="document"
              name="document"
              v-model="documentAccess.document"
              required
            >
              <option v-if="!documentAccess.document" :value="null" selected></option>
              <option
                :value="
                  documentAccess.document && documentOption.id === documentAccess.document.id ? documentAccess.document : documentOption
                "
                v-for="documentOption in documents"
                :key="documentOption.id"
              >
                {{ documentOption.title }}
              </option>
            </select>
          </div>
          <div v-if="v$.document.$anyDirty && v$.document.$invalid">
            <small class="form-text text-danger" v-for="error of v$.document.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-access">{{ t$('ocmmsApp.documentAccess.member') }}</label>
            <select class="form-select" id="document-access-member" data-cy="member" name="member" v-model="documentAccess.member" required>
              <option v-if="!documentAccess.member" :value="null" selected></option>
              <option
                :value="
                  documentAccess.member && organizationMemberOption.id === documentAccess.member.id
                    ? documentAccess.member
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
          <div class="mb-3">
            <label class="form-control-label" for="document-access">{{ t$('ocmmsApp.documentAccess.grantedBy') }}</label>
            <select
              class="form-select"
              id="document-access-grantedBy"
              data-cy="grantedBy"
              name="grantedBy"
              v-model="documentAccess.grantedBy"
            >
              <option :value="null"></option>
              <option
                :value="
                  documentAccess.grantedBy && organizationMemberOption.id === documentAccess.grantedBy.id
                    ? documentAccess.grantedBy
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
<script lang="ts" src="./document-access-update.component.ts"></script>
