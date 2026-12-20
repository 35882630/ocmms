<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.processAlarmChangeLog.home.createOrEditLabel" data-cy="ProcessAlarmChangeLogCreateUpdateHeading">
          {{ t$('ocmmsApp.processAlarmChangeLog.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="processAlarmChangeLog.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="processAlarmChangeLog.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-change-log-changedAttribute">{{
              t$('ocmmsApp.processAlarmChangeLog.changedAttribute')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="changedAttribute"
              id="process-alarm-change-log-changedAttribute"
              data-cy="changedAttribute"
              :class="{ valid: !v$.changedAttribute.$invalid, invalid: v$.changedAttribute.$invalid }"
              v-model="v$.changedAttribute.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-change-log-beforeValue">{{
              t$('ocmmsApp.processAlarmChangeLog.beforeValue')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="beforeValue"
              id="process-alarm-change-log-beforeValue"
              data-cy="beforeValue"
              :class="{ valid: !v$.beforeValue.$invalid, invalid: v$.beforeValue.$invalid }"
              v-model="v$.beforeValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-change-log-newValue">{{
              t$('ocmmsApp.processAlarmChangeLog.newValue')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="newValue"
              id="process-alarm-change-log-newValue"
              data-cy="newValue"
              :class="{ valid: !v$.newValue.$invalid, invalid: v$.newValue.$invalid }"
              v-model="v$.newValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-change-log-changeReason">{{
              t$('ocmmsApp.processAlarmChangeLog.changeReason')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="changeReason"
              id="process-alarm-change-log-changeReason"
              data-cy="changeReason"
              :class="{ valid: !v$.changeReason.$invalid, invalid: v$.changeReason.$invalid }"
              v-model="v$.changeReason.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-change-log-changeDate">{{
              t$('ocmmsApp.processAlarmChangeLog.changeDate')
            }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="process-alarm-change-log-changeDate"
                  v-model="v$.changeDate.$model"
                  name="changeDate"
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
                id="process-alarm-change-log-changeDate"
                data-cy="changeDate"
                type="text"
                class="form-control"
                name="changeDate"
                :class="{ valid: !v$.changeDate.$invalid, invalid: v$.changeDate.$invalid }"
                v-model="v$.changeDate.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-change-log-memo">{{ t$('ocmmsApp.processAlarmChangeLog.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="process-alarm-change-log-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-change-log-createdBy">{{
              t$('ocmmsApp.processAlarmChangeLog.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="process-alarm-change-log-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-change-log-createdDate">{{
              t$('ocmmsApp.processAlarmChangeLog.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="process-alarm-change-log-createdDate"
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
            <label class="form-control-label" for="process-alarm-change-log-lastModifiedBy">{{
              t$('ocmmsApp.processAlarmChangeLog.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="process-alarm-change-log-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="process-alarm-change-log-lastModifiedDate">{{
              t$('ocmmsApp.processAlarmChangeLog.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="process-alarm-change-log-lastModifiedDate"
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
            <label class="form-control-label" for="process-alarm-change-log">{{ t$('ocmmsApp.processAlarmChangeLog.releasedBy') }}</label>
            <select
              class="form-select"
              id="process-alarm-change-log-releasedBy"
              data-cy="releasedBy"
              name="releasedBy"
              v-model="processAlarmChangeLog.releasedBy"
            >
              <option :value="null"></option>
              <option
                :value="
                  processAlarmChangeLog.releasedBy && organizationMemberOption.id === processAlarmChangeLog.releasedBy.id
                    ? processAlarmChangeLog.releasedBy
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
            <label class="form-control-label" for="process-alarm-change-log">{{ t$('ocmmsApp.processAlarmChangeLog.reviewedBy') }}</label>
            <select
              class="form-select"
              id="process-alarm-change-log-reviewedBy"
              data-cy="reviewedBy"
              name="reviewedBy"
              v-model="processAlarmChangeLog.reviewedBy"
            >
              <option :value="null"></option>
              <option
                :value="
                  processAlarmChangeLog.reviewedBy && organizationMemberOption.id === processAlarmChangeLog.reviewedBy.id
                    ? processAlarmChangeLog.reviewedBy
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
            <label class="form-control-label" for="process-alarm-change-log">{{ t$('ocmmsApp.processAlarmChangeLog.developedBy') }}</label>
            <select
              class="form-select"
              id="process-alarm-change-log-developedBy"
              data-cy="developedBy"
              name="developedBy"
              v-model="processAlarmChangeLog.developedBy"
            >
              <option :value="null"></option>
              <option
                :value="
                  processAlarmChangeLog.developedBy && organizationMemberOption.id === processAlarmChangeLog.developedBy.id
                    ? processAlarmChangeLog.developedBy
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
            <label class="form-control-label" for="process-alarm-change-log">{{
              t$('ocmmsApp.processAlarmChangeLog.processAlarmDefinition')
            }}</label>
            <select
              class="form-select"
              id="process-alarm-change-log-processAlarmDefinition"
              data-cy="processAlarmDefinition"
              name="processAlarmDefinition"
              v-model="processAlarmChangeLog.processAlarmDefinition"
            >
              <option :value="null"></option>
              <option
                :value="
                  processAlarmChangeLog.processAlarmDefinition &&
                  processAlarmDefinitionOption.id === processAlarmChangeLog.processAlarmDefinition.id
                    ? processAlarmChangeLog.processAlarmDefinition
                    : processAlarmDefinitionOption
                "
                v-for="processAlarmDefinitionOption in processAlarmDefinitions"
                :key="processAlarmDefinitionOption.id"
              >
                {{ processAlarmDefinitionOption.description }}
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
<script lang="ts" src="./process-alarm-change-log-update.component.ts"></script>
