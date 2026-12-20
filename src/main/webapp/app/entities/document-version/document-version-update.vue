<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.documentVersion.home.createOrEditLabel" data-cy="DocumentVersionCreateUpdateHeading">
          {{ t$('ocmmsApp.documentVersion.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="documentVersion.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="documentVersion.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-version-versionNumber">{{
              t$('ocmmsApp.documentVersion.versionNumber')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="versionNumber"
              id="document-version-versionNumber"
              data-cy="versionNumber"
              :class="{ valid: !v$.versionNumber.$invalid, invalid: v$.versionNumber.$invalid }"
              v-model.number="v$.versionNumber.$model"
              required
            />
            <div v-if="v$.versionNumber.$anyDirty && v$.versionNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.versionNumber.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-version-versionLabel">{{ t$('ocmmsApp.documentVersion.versionLabel') }}</label>
            <input
              type="text"
              class="form-control"
              name="versionLabel"
              id="document-version-versionLabel"
              data-cy="versionLabel"
              :class="{ valid: !v$.versionLabel.$invalid, invalid: v$.versionLabel.$invalid }"
              v-model="v$.versionLabel.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-version-changeType">{{ t$('ocmmsApp.documentVersion.changeType') }}</label>
            <select
              class="form-select"
              name="changeType"
              :class="{ valid: !v$.changeType.$invalid, invalid: v$.changeType.$invalid }"
              v-model="v$.changeType.$model"
              id="document-version-changeType"
              data-cy="changeType"
              required
            >
              <option
                v-for="documentVersionChangeType in documentVersionChangeTypeValues"
                :key="documentVersionChangeType"
                :value="documentVersionChangeType"
                :label="t$('ocmmsApp.DocumentVersionChangeType.' + documentVersionChangeType)"
              >
                {{ documentVersionChangeType }}
              </option>
            </select>
            <div v-if="v$.changeType.$anyDirty && v$.changeType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.changeType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-version-previousVersionNumber">{{
              t$('ocmmsApp.documentVersion.previousVersionNumber')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="previousVersionNumber"
              id="document-version-previousVersionNumber"
              data-cy="previousVersionNumber"
              :class="{ valid: !v$.previousVersionNumber.$invalid, invalid: v$.previousVersionNumber.$invalid }"
              v-model.number="v$.previousVersionNumber.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-version-originalFileName">{{
              t$('ocmmsApp.documentVersion.originalFileName')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="originalFileName"
              id="document-version-originalFileName"
              data-cy="originalFileName"
              :class="{ valid: !v$.originalFileName.$invalid, invalid: v$.originalFileName.$invalid }"
              v-model="v$.originalFileName.$model"
              required
            />
            <div v-if="v$.originalFileName.$anyDirty && v$.originalFileName.$invalid">
              <small class="form-text text-danger" v-for="error of v$.originalFileName.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-version-storageKey">{{ t$('ocmmsApp.documentVersion.storageKey') }}</label>
            <input
              type="text"
              class="form-control"
              name="storageKey"
              id="document-version-storageKey"
              data-cy="storageKey"
              :class="{ valid: !v$.storageKey.$invalid, invalid: v$.storageKey.$invalid }"
              v-model="v$.storageKey.$model"
              required
            />
            <div v-if="v$.storageKey.$anyDirty && v$.storageKey.$invalid">
              <small class="form-text text-danger" v-for="error of v$.storageKey.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-version-contentType">{{ t$('ocmmsApp.documentVersion.contentType') }}</label>
            <input
              type="text"
              class="form-control"
              name="contentType"
              id="document-version-contentType"
              data-cy="contentType"
              :class="{ valid: !v$.contentType.$invalid, invalid: v$.contentType.$invalid }"
              v-model="v$.contentType.$model"
              required
            />
            <div v-if="v$.contentType.$anyDirty && v$.contentType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.contentType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-version-sizeBytes">{{ t$('ocmmsApp.documentVersion.sizeBytes') }}</label>
            <input
              type="number"
              class="form-control"
              name="sizeBytes"
              id="document-version-sizeBytes"
              data-cy="sizeBytes"
              :class="{ valid: !v$.sizeBytes.$invalid, invalid: v$.sizeBytes.$invalid }"
              v-model.number="v$.sizeBytes.$model"
              required
            />
            <div v-if="v$.sizeBytes.$anyDirty && v$.sizeBytes.$invalid">
              <small class="form-text text-danger" v-for="error of v$.sizeBytes.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-version-sha256">{{ t$('ocmmsApp.documentVersion.sha256') }}</label>
            <input
              type="text"
              class="form-control"
              name="sha256"
              id="document-version-sha256"
              data-cy="sha256"
              :class="{ valid: !v$.sha256.$invalid, invalid: v$.sha256.$invalid }"
              v-model="v$.sha256.$model"
              required
            />
            <div v-if="v$.sha256.$anyDirty && v$.sha256.$invalid">
              <small class="form-text text-danger" v-for="error of v$.sha256.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-version-changeSummary">{{
              t$('ocmmsApp.documentVersion.changeSummary')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="changeSummary"
              id="document-version-changeSummary"
              data-cy="changeSummary"
              :class="{ valid: !v$.changeSummary.$invalid, invalid: v$.changeSummary.$invalid }"
              v-model="v$.changeSummary.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-version-createdAt">{{ t$('ocmmsApp.documentVersion.createdAt') }}</label>
            <div class="d-flex">
              <input
                id="document-version-createdAt"
                data-cy="createdAt"
                type="datetime-local"
                class="form-control"
                name="createdAt"
                :class="{ valid: !v$.createdAt.$invalid, invalid: v$.createdAt.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.createdAt.$model)"
                @change="updateZonedDateTimeField('createdAt', $event)"
              />
            </div>
            <div v-if="v$.createdAt.$anyDirty && v$.createdAt.$invalid">
              <small class="form-text text-danger" v-for="error of v$.createdAt.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-version-createdBy">{{ t$('ocmmsApp.documentVersion.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="document-version-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-version-createdDate">{{ t$('ocmmsApp.documentVersion.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="document-version-createdDate"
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
            <label class="form-control-label" for="document-version-lastModifiedBy">{{
              t$('ocmmsApp.documentVersion.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="document-version-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-version-lastModifiedDate">{{
              t$('ocmmsApp.documentVersion.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="document-version-lastModifiedDate"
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
            <label class="form-control-label" for="document-version">{{ t$('ocmmsApp.documentVersion.document') }}</label>
            <select
              class="form-select"
              id="document-version-document"
              data-cy="document"
              name="document"
              v-model="documentVersion.document"
              required
            >
              <option v-if="!documentVersion.document" :value="null" selected></option>
              <option
                :value="
                  documentVersion.document && documentOption.id === documentVersion.document.id ? documentVersion.document : documentOption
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
            <label class="form-control-label" for="document-version">{{ t$('ocmmsApp.documentVersion.uploadedBy') }}</label>
            <select
              class="form-select"
              id="document-version-uploadedBy"
              data-cy="uploadedBy"
              name="uploadedBy"
              v-model="documentVersion.uploadedBy"
              required
            >
              <option v-if="!documentVersion.uploadedBy" :value="null" selected></option>
              <option
                :value="
                  documentVersion.uploadedBy && organizationMemberOption.id === documentVersion.uploadedBy.id
                    ? documentVersion.uploadedBy
                    : organizationMemberOption
                "
                v-for="organizationMemberOption in organizationMembers"
                :key="organizationMemberOption.id"
              >
                {{ organizationMemberOption.fullName }}
              </option>
            </select>
          </div>
          <div v-if="v$.uploadedBy.$anyDirty && v$.uploadedBy.$invalid">
            <small class="form-text text-danger" v-for="error of v$.uploadedBy.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./document-version-update.component.ts"></script>
