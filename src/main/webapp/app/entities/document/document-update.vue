<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.document.home.createOrEditLabel" data-cy="DocumentCreateUpdateHeading">
          {{ t$('ocmmsApp.document.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="document.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="document.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-documentCode">{{ t$('ocmmsApp.document.documentCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="documentCode"
              id="document-documentCode"
              data-cy="documentCode"
              :class="{ valid: !v$.documentCode.$invalid, invalid: v$.documentCode.$invalid }"
              v-model="v$.documentCode.$model"
              required
            />
            <div v-if="v$.documentCode.$anyDirty && v$.documentCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.documentCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-title">{{ t$('ocmmsApp.document.title') }}</label>
            <input
              type="text"
              class="form-control"
              name="title"
              id="document-title"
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
            <label class="form-control-label" for="document-description">{{ t$('ocmmsApp.document.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="document-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-category">{{ t$('ocmmsApp.document.category') }}</label>
            <input
              type="text"
              class="form-control"
              name="category"
              id="document-category"
              data-cy="category"
              :class="{ valid: !v$.category.$invalid, invalid: v$.category.$invalid }"
              v-model="v$.category.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-status">{{ t$('ocmmsApp.document.status') }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="document-status"
              data-cy="status"
              required
            >
              <option
                v-for="documentStatus in documentStatusValues"
                :key="documentStatus"
                :value="documentStatus"
                :label="t$('ocmmsApp.DocumentStatus.' + documentStatus)"
              >
                {{ documentStatus }}
              </option>
            </select>
            <div v-if="v$.status.$anyDirty && v$.status.$invalid">
              <small class="form-text text-danger" v-for="error of v$.status.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-nodeType">{{ t$('ocmmsApp.document.nodeType') }}</label>
            <select
              class="form-select"
              name="nodeType"
              :class="{ valid: !v$.nodeType.$invalid, invalid: v$.nodeType.$invalid }"
              v-model="v$.nodeType.$model"
              id="document-nodeType"
              data-cy="nodeType"
              required
            >
              <option
                v-for="documentNodeType in documentNodeTypeValues"
                :key="documentNodeType"
                :value="documentNodeType"
                :label="t$('ocmmsApp.DocumentNodeType.' + documentNodeType)"
              >
                {{ documentNodeType }}
              </option>
            </select>
            <div v-if="v$.nodeType.$anyDirty && v$.nodeType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.nodeType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-sortOrder">{{ t$('ocmmsApp.document.sortOrder') }}</label>
            <input
              type="number"
              class="form-control"
              name="sortOrder"
              id="document-sortOrder"
              data-cy="sortOrder"
              :class="{ valid: !v$.sortOrder.$invalid, invalid: v$.sortOrder.$invalid }"
              v-model.number="v$.sortOrder.$model"
              required
            />
            <div v-if="v$.sortOrder.$anyDirty && v$.sortOrder.$invalid">
              <small class="form-text text-danger" v-for="error of v$.sortOrder.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-currentVersion">{{ t$('ocmmsApp.document.currentVersion') }}</label>
            <input
              type="number"
              class="form-control"
              name="currentVersion"
              id="document-currentVersion"
              data-cy="currentVersion"
              :class="{ valid: !v$.currentVersion.$invalid, invalid: v$.currentVersion.$invalid }"
              v-model.number="v$.currentVersion.$model"
              required
            />
            <div v-if="v$.currentVersion.$anyDirty && v$.currentVersion.$invalid">
              <small class="form-text text-danger" v-for="error of v$.currentVersion.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-createdBy">{{ t$('ocmmsApp.document.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="document-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-createdDate">{{ t$('ocmmsApp.document.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="document-createdDate"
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
            <label class="form-control-label" for="document-lastModifiedBy">{{ t$('ocmmsApp.document.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="document-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document-lastModifiedDate">{{ t$('ocmmsApp.document.lastModifiedDate') }}</label>
            <div class="d-flex">
              <input
                id="document-lastModifiedDate"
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
            <label class="form-control-label" for="document">{{ t$('ocmmsApp.document.parent') }}</label>
            <select class="form-select" id="document-parent" data-cy="parent" name="parent" v-model="document.parent">
              <option :value="null"></option>
              <option
                :value="document.parent && documentOption.id === document.parent.id ? document.parent : documentOption"
                v-for="documentOption in documents"
                :key="documentOption.id"
              >
                {{ documentOption.title }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="document">{{ t$('ocmmsApp.document.owner') }}</label>
            <select class="form-select" id="document-owner" data-cy="owner" name="owner" v-model="document.owner" required>
              <option v-if="!document.owner" :value="null" selected></option>
              <option
                :value="document.owner && organizationMemberOption.id === document.owner.id ? document.owner : organizationMemberOption"
                v-for="organizationMemberOption in organizationMembers"
                :key="organizationMemberOption.id"
              >
                {{ organizationMemberOption.fullName }}
              </option>
            </select>
          </div>
          <div v-if="v$.owner.$anyDirty && v$.owner.$invalid">
            <small class="form-text text-danger" v-for="error of v$.owner.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label for="document">{{ t$('ocmmsApp.document.workPermit') }}</label>
            <select
              class="form-select"
              id="document-workPermits"
              data-cy="workPermit"
              multiple
              name="workPermit"
              v-if="document.workPermits !== undefined"
              v-model="document.workPermits"
            >
              <option
                :value="getSelected(document.workPermits, workPermitOption, 'id')"
                v-for="workPermitOption in workPermits"
                :key="workPermitOption.id"
              >
                {{ workPermitOption.id }}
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
<script lang="ts" src="./document-update.component.ts"></script>
