<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.shortMessage.home.createOrEditLabel" data-cy="ShortMessageCreateUpdateHeading">
          {{ t$('ocmmsApp.shortMessage.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="shortMessage.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="shortMessage.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="short-message-message">{{ t$('ocmmsApp.shortMessage.message') }}</label>
            <input
              type="text"
              class="form-control"
              name="message"
              id="short-message-message"
              data-cy="message"
              :class="{ valid: !v$.message.$invalid, invalid: v$.message.$invalid }"
              v-model="v$.message.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="short-message-messageType">{{ t$('ocmmsApp.shortMessage.messageType') }}</label>
            <select
              class="form-select"
              name="messageType"
              :class="{ valid: !v$.messageType.$invalid, invalid: v$.messageType.$invalid }"
              v-model="v$.messageType.$model"
              id="short-message-messageType"
              data-cy="messageType"
            >
              <option
                v-for="messageType in messageTypeValues"
                :key="messageType"
                :value="messageType"
                :label="t$('ocmmsApp.MessageType.' + messageType)"
              >
                {{ messageType }}
              </option>
            </select>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="enabled"
              id="short-message-enabled"
              data-cy="enabled"
              :class="{ valid: !v$.enabled.$invalid, invalid: v$.enabled.$invalid }"
              v-model="v$.enabled.$model"
            />
            <label class="form-check-label" for="short-message-enabled">{{ t$('ocmmsApp.shortMessage.enabled') }}</label>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="short-message-startDay">{{ t$('ocmmsApp.shortMessage.startDay') }}</label>
            <div class="d-flex">
              <input
                id="short-message-startDay"
                data-cy="startDay"
                type="datetime-local"
                class="form-control"
                name="startDay"
                :class="{ valid: !v$.startDay.$invalid, invalid: v$.startDay.$invalid }"
                :value="convertDateTimeFromServer(v$.startDay.$model)"
                @change="updateZonedDateTimeField('startDay', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="short-message-endDate">{{ t$('ocmmsApp.shortMessage.endDate') }}</label>
            <div class="d-flex">
              <input
                id="short-message-endDate"
                data-cy="endDate"
                type="datetime-local"
                class="form-control"
                name="endDate"
                :class="{ valid: !v$.endDate.$invalid, invalid: v$.endDate.$invalid }"
                :value="convertDateTimeFromServer(v$.endDate.$model)"
                @change="updateZonedDateTimeField('endDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="short-message-memo">{{ t$('ocmmsApp.shortMessage.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="short-message-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="short-message">{{ t$('ocmmsApp.shortMessage.submitter') }}</label>
            <select class="form-select" id="short-message-submitter" data-cy="submitter" name="submitter" v-model="shortMessage.submitter">
              <option :value="null"></option>
              <option
                :value="
                  shortMessage.submitter && organizationMemberOption.id === shortMessage.submitter.id
                    ? shortMessage.submitter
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
            <label class="form-control-label" for="short-message">{{ t$('ocmmsApp.shortMessage.approver') }}</label>
            <select class="form-select" id="short-message-approver" data-cy="approver" name="approver" v-model="shortMessage.approver">
              <option :value="null"></option>
              <option
                :value="
                  shortMessage.approver && organizationMemberOption.id === shortMessage.approver.id
                    ? shortMessage.approver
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
<script lang="ts" src="./short-message-update.component.ts"></script>
