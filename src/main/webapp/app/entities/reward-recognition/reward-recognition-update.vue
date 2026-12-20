<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.rewardRecognition.home.createOrEditLabel" data-cy="RewardRecognitionCreateUpdateHeading">
          {{ t$('ocmmsApp.rewardRecognition.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="rewardRecognition.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="rewardRecognition.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="reward-recognition-description">{{
              t$('ocmmsApp.rewardRecognition.description')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="reward-recognition-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="reward-recognition-department">{{ t$('ocmmsApp.rewardRecognition.department') }}</label>
            <input
              type="text"
              class="form-control"
              name="department"
              id="reward-recognition-department"
              data-cy="department"
              :class="{ valid: !v$.department.$invalid, invalid: v$.department.$invalid }"
              v-model="v$.department.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="reward-recognition-avatar">{{ t$('ocmmsApp.rewardRecognition.avatar') }}</label>
            <input
              type="text"
              class="form-control"
              name="avatar"
              id="reward-recognition-avatar"
              data-cy="avatar"
              :class="{ valid: !v$.avatar.$invalid, invalid: v$.avatar.$invalid }"
              v-model="v$.avatar.$model"
            />
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="enabled"
              id="reward-recognition-enabled"
              data-cy="enabled"
              :class="{ valid: !v$.enabled.$invalid, invalid: v$.enabled.$invalid }"
              v-model="v$.enabled.$model"
            />
            <label class="form-check-label" for="reward-recognition-enabled">{{ t$('ocmmsApp.rewardRecognition.enabled') }}</label>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="reward-recognition-memo">{{ t$('ocmmsApp.rewardRecognition.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="reward-recognition-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="reward-recognition-createdBy">{{ t$('ocmmsApp.rewardRecognition.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="reward-recognition-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="reward-recognition-createdDate">{{
              t$('ocmmsApp.rewardRecognition.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="reward-recognition-createdDate"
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
            <label class="form-control-label" for="reward-recognition-lastModifiedBy">{{
              t$('ocmmsApp.rewardRecognition.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="reward-recognition-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="reward-recognition-lastModifiedDate">{{
              t$('ocmmsApp.rewardRecognition.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="reward-recognition-lastModifiedDate"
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
            <label class="form-control-label" for="reward-recognition">{{ t$('ocmmsApp.rewardRecognition.member') }}</label>
            <select class="form-select" id="reward-recognition-member" data-cy="member" name="member" v-model="rewardRecognition.member">
              <option :value="null"></option>
              <option
                :value="
                  rewardRecognition.member && organizationMemberOption.id === rewardRecognition.member.id
                    ? rewardRecognition.member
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
            <label class="form-control-label" for="reward-recognition">{{ t$('ocmmsApp.rewardRecognition.release') }}</label>
            <select
              class="form-select"
              id="reward-recognition-release"
              data-cy="release"
              name="release"
              v-model="rewardRecognition.release"
            >
              <option :value="null"></option>
              <option
                :value="
                  rewardRecognition.release && organizationOption.id === rewardRecognition.release.id
                    ? rewardRecognition.release
                    : organizationOption
                "
                v-for="organizationOption in organizations"
                :key="organizationOption.id"
              >
                {{ organizationOption.orgName }}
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
<script lang="ts" src="./reward-recognition-update.component.ts"></script>
