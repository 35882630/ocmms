<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.documentChange.home.createOrEditLabel" data-cy="DocumentChangeCreateUpdateHeading">
          {{ t$('ocmmsApp.documentChange.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="documentChange.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="documentChange.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-change-changeType">{{ t$('ocmmsApp.documentChange.changeType') }}</label>
            <select
              class="form-select"
              name="changeType"
              :class="{ valid: !v$.changeType.$invalid, invalid: v$.changeType.$invalid }"
              v-model="v$.changeType.$model"
              id="document-change-changeType"
              data-cy="changeType"
              required
            >
              <option
                v-for="documentChangeType in documentChangeTypeValues"
                :key="documentChangeType"
                :value="documentChangeType"
                :label="t$('ocmmsApp.DocumentChangeType.' + documentChangeType)"
              >
                {{ documentChangeType }}
              </option>
            </select>
            <div v-if="v$.changeType.$anyDirty && v$.changeType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.changeType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-change-changedAt">{{ t$('ocmmsApp.documentChange.changedAt') }}</label>
            <div class="d-flex">
              <input
                id="document-change-changedAt"
                data-cy="changedAt"
                type="datetime-local"
                class="form-control"
                name="changedAt"
                :class="{ valid: !v$.changedAt.$invalid, invalid: v$.changedAt.$invalid }"
                required
                :value="convertDateTimeFromServer(v$.changedAt.$model)"
                @change="updateZonedDateTimeField('changedAt', $event)"
              />
            </div>
            <div v-if="v$.changedAt.$anyDirty && v$.changedAt.$invalid">
              <small class="form-text text-danger" v-for="error of v$.changedAt.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-change-summary">{{ t$('ocmmsApp.documentChange.summary') }}</label>
            <input
              type="text"
              class="form-control"
              name="summary"
              id="document-change-summary"
              data-cy="summary"
              :class="{ valid: !v$.summary.$invalid, invalid: v$.summary.$invalid }"
              v-model="v$.summary.$model"
              required
            />
            <div v-if="v$.summary.$anyDirty && v$.summary.$invalid">
              <small class="form-text text-danger" v-for="error of v$.summary.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-change-changedFields">{{ t$('ocmmsApp.documentChange.changedFields') }}</label>
            <input
              type="text"
              class="form-control"
              name="changedFields"
              id="document-change-changedFields"
              data-cy="changedFields"
              :class="{ valid: !v$.changedFields.$invalid, invalid: v$.changedFields.$invalid }"
              v-model="v$.changedFields.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-change-previousTitle">{{ t$('ocmmsApp.documentChange.previousTitle') }}</label>
            <input
              type="text"
              class="form-control"
              name="previousTitle"
              id="document-change-previousTitle"
              data-cy="previousTitle"
              :class="{ valid: !v$.previousTitle.$invalid, invalid: v$.previousTitle.$invalid }"
              v-model="v$.previousTitle.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-change-currentTitle">{{ t$('ocmmsApp.documentChange.currentTitle') }}</label>
            <input
              type="text"
              class="form-control"
              name="currentTitle"
              id="document-change-currentTitle"
              data-cy="currentTitle"
              :class="{ valid: !v$.currentTitle.$invalid, invalid: v$.currentTitle.$invalid }"
              v-model="v$.currentTitle.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-change-previousParentCode">{{
              t$('ocmmsApp.documentChange.previousParentCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="previousParentCode"
              id="document-change-previousParentCode"
              data-cy="previousParentCode"
              :class="{ valid: !v$.previousParentCode.$invalid, invalid: v$.previousParentCode.$invalid }"
              v-model="v$.previousParentCode.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-change-currentParentCode">{{
              t$('ocmmsApp.documentChange.currentParentCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="currentParentCode"
              id="document-change-currentParentCode"
              data-cy="currentParentCode"
              :class="{ valid: !v$.currentParentCode.$invalid, invalid: v$.currentParentCode.$invalid }"
              v-model="v$.currentParentCode.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-change-previousVersionNumber">{{
              t$('ocmmsApp.documentChange.previousVersionNumber')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="previousVersionNumber"
              id="document-change-previousVersionNumber"
              data-cy="previousVersionNumber"
              :class="{ valid: !v$.previousVersionNumber.$invalid, invalid: v$.previousVersionNumber.$invalid }"
              v-model.number="v$.previousVersionNumber.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-change-currentVersionNumber">{{
              t$('ocmmsApp.documentChange.currentVersionNumber')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="currentVersionNumber"
              id="document-change-currentVersionNumber"
              data-cy="currentVersionNumber"
              :class="{ valid: !v$.currentVersionNumber.$invalid, invalid: v$.currentVersionNumber.$invalid }"
              v-model.number="v$.currentVersionNumber.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-change-previousContentHash">{{
              t$('ocmmsApp.documentChange.previousContentHash')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="previousContentHash"
              id="document-change-previousContentHash"
              data-cy="previousContentHash"
              :class="{ valid: !v$.previousContentHash.$invalid, invalid: v$.previousContentHash.$invalid }"
              v-model="v$.previousContentHash.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-change-currentContentHash">{{
              t$('ocmmsApp.documentChange.currentContentHash')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="currentContentHash"
              id="document-change-currentContentHash"
              data-cy="currentContentHash"
              :class="{ valid: !v$.currentContentHash.$invalid, invalid: v$.currentContentHash.$invalid }"
              v-model="v$.currentContentHash.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-change-beforeMetadata">{{
              t$('ocmmsApp.documentChange.beforeMetadata')
            }}</label>
            <textarea
              class="form-control"
              name="beforeMetadata"
              id="document-change-beforeMetadata"
              data-cy="beforeMetadata"
              :class="{ valid: !v$.beforeMetadata.$invalid, invalid: v$.beforeMetadata.$invalid }"
              v-model="v$.beforeMetadata.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-change-afterMetadata">{{ t$('ocmmsApp.documentChange.afterMetadata') }}</label>
            <textarea
              class="form-control"
              name="afterMetadata"
              id="document-change-afterMetadata"
              data-cy="afterMetadata"
              :class="{ valid: !v$.afterMetadata.$invalid, invalid: v$.afterMetadata.$invalid }"
              v-model="v$.afterMetadata.$model"
            ></textarea>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-change-createdBy">{{ t$('ocmmsApp.documentChange.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="document-change-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-change-createdDate">{{ t$('ocmmsApp.documentChange.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="document-change-createdDate"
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
            <label class="form-control-label" for="document-change-lastModifiedBy">{{
              t$('ocmmsApp.documentChange.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="document-change-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-change-lastModifiedDate">{{
              t$('ocmmsApp.documentChange.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="document-change-lastModifiedDate"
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
            <label class="form-control-label" for="document-change">{{ t$('ocmmsApp.documentChange.document') }}</label>
            <select
              class="form-select"
              id="document-change-document"
              data-cy="document"
              name="document"
              v-model="documentChange.document"
              required
            >
              <option v-if="!documentChange.document" :value="null" selected></option>
              <option
                :value="
                  documentChange.document && documentOption.id === documentChange.document.id ? documentChange.document : documentOption
                "
                v-for="documentOption in documents"
                :key="documentOption.id"
              >
                {{ documentOption.documentCode }}
              </option>
            </select>
          </div>
          <div v-if="v$.document.$anyDirty && v$.document.$invalid">
            <small class="form-text text-danger" v-for="error of v$.document.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-change">{{ t$('ocmmsApp.documentChange.documentVersion') }}</label>
            <select
              class="form-select"
              id="document-change-documentVersion"
              data-cy="documentVersion"
              name="documentVersion"
              v-model="documentChange.documentVersion"
            >
              <option :value="null"></option>
              <option
                :value="
                  documentChange.documentVersion && documentVersionOption.id === documentChange.documentVersion.id
                    ? documentChange.documentVersion
                    : documentVersionOption
                "
                v-for="documentVersionOption in documentVersions"
                :key="documentVersionOption.id"
              >
                {{ documentVersionOption.versionNumber }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-change">{{ t$('ocmmsApp.documentChange.changedBy') }}</label>
            <select
              class="form-select"
              id="document-change-changedBy"
              data-cy="changedBy"
              name="changedBy"
              v-model="documentChange.changedBy"
              required
            >
              <option v-if="!documentChange.changedBy" :value="null" selected></option>
              <option
                :value="
                  documentChange.changedBy && organizationMemberOption.id === documentChange.changedBy.id
                    ? documentChange.changedBy
                    : organizationMemberOption
                "
                v-for="organizationMemberOption in organizationMembers"
                :key="organizationMemberOption.id"
              >
                {{ organizationMemberOption.fullName }}
              </option>
            </select>
          </div>
          <div v-if="v$.changedBy.$anyDirty && v$.changedBy.$invalid">
            <small class="form-text text-danger" v-for="error of v$.changedBy.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./document-change-update.component.ts"></script>
