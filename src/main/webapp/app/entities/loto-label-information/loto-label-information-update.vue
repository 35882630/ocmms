<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.lotoLabelInformation.home.createOrEditLabel" data-cy="LotoLabelInformationCreateUpdateHeading">
          {{ t$('ocmmsApp.lotoLabelInformation.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="lotoLabelInformation.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="lotoLabelInformation.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-label-information-barContent">{{
              t$('ocmmsApp.lotoLabelInformation.barContent')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="barContent"
              id="loto-label-information-barContent"
              data-cy="barContent"
              :class="{ valid: !v$.barContent.$invalid, invalid: v$.barContent.$invalid }"
              v-model="v$.barContent.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-label-information-lotoTag">{{ t$('ocmmsApp.lotoLabelInformation.lotoTag') }}</label>
            <input
              type="text"
              class="form-control"
              name="lotoTag"
              id="loto-label-information-lotoTag"
              data-cy="lotoTag"
              :class="{ valid: !v$.lotoTag.$invalid, invalid: v$.lotoTag.$invalid }"
              v-model="v$.lotoTag.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-label-information-nextReviewDate">{{
              t$('ocmmsApp.lotoLabelInformation.nextReviewDate')
            }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="loto-label-information-nextReviewDate"
                  v-model="v$.nextReviewDate.$model"
                  name="nextReviewDate"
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
                id="loto-label-information-nextReviewDate"
                data-cy="nextReviewDate"
                type="text"
                class="form-control"
                name="nextReviewDate"
                :class="{ valid: !v$.nextReviewDate.$invalid, invalid: v$.nextReviewDate.$invalid }"
                v-model="v$.nextReviewDate.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-label-information-note">{{ t$('ocmmsApp.lotoLabelInformation.note') }}</label>
            <input
              type="text"
              class="form-control"
              name="note"
              id="loto-label-information-note"
              data-cy="note"
              :class="{ valid: !v$.note.$invalid, invalid: v$.note.$invalid }"
              v-model="v$.note.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-label-information-deviceDescription">{{
              t$('ocmmsApp.lotoLabelInformation.deviceDescription')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="deviceDescription"
              id="loto-label-information-deviceDescription"
              data-cy="deviceDescription"
              :class="{ valid: !v$.deviceDescription.$invalid, invalid: v$.deviceDescription.$invalid }"
              v-model="v$.deviceDescription.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-label-information-location">{{
              t$('ocmmsApp.lotoLabelInformation.location')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="location"
              id="loto-label-information-location"
              data-cy="location"
              :class="{ valid: !v$.location.$invalid, invalid: v$.location.$invalid }"
              v-model="v$.location.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-label-information-memo">{{ t$('ocmmsApp.lotoLabelInformation.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="loto-label-information-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-label-information-status">{{ t$('ocmmsApp.lotoLabelInformation.status') }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="loto-label-information-status"
              data-cy="status"
            >
              <option
                v-for="lotoStatus in lotoStatusValues"
                :key="lotoStatus"
                :value="lotoStatus"
                :label="t$('ocmmsApp.LotoStatus.' + lotoStatus)"
              >
                {{ lotoStatus }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-label-information-developedDate">{{
              t$('ocmmsApp.lotoLabelInformation.developedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="loto-label-information-developedDate"
                data-cy="developedDate"
                type="datetime-local"
                class="form-control"
                name="developedDate"
                :class="{ valid: !v$.developedDate.$invalid, invalid: v$.developedDate.$invalid }"
                :value="convertDateTimeFromServer(v$.developedDate.$model)"
                @change="updateZonedDateTimeField('developedDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-label-information-reviewedDate">{{
              t$('ocmmsApp.lotoLabelInformation.reviewedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="loto-label-information-reviewedDate"
                data-cy="reviewedDate"
                type="datetime-local"
                class="form-control"
                name="reviewedDate"
                :class="{ valid: !v$.reviewedDate.$invalid, invalid: v$.reviewedDate.$invalid }"
                :value="convertDateTimeFromServer(v$.reviewedDate.$model)"
                @change="updateZonedDateTimeField('reviewedDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-label-information-processComment">{{
              t$('ocmmsApp.lotoLabelInformation.processComment')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="processComment"
              id="loto-label-information-processComment"
              data-cy="processComment"
              :class="{ valid: !v$.processComment.$invalid, invalid: v$.processComment.$invalid }"
              v-model="v$.processComment.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-label-information-releasedDate">{{
              t$('ocmmsApp.lotoLabelInformation.releasedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="loto-label-information-releasedDate"
                data-cy="releasedDate"
                type="datetime-local"
                class="form-control"
                name="releasedDate"
                :class="{ valid: !v$.releasedDate.$invalid, invalid: v$.releasedDate.$invalid }"
                :value="convertDateTimeFromServer(v$.releasedDate.$model)"
                @change="updateZonedDateTimeField('releasedDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-label-information-version">{{ t$('ocmmsApp.lotoLabelInformation.version') }}</label>
            <input
              type="number"
              class="form-control"
              name="version"
              id="loto-label-information-version"
              data-cy="version"
              :class="{ valid: !v$.version.$invalid, invalid: v$.version.$invalid }"
              v-model.number="v$.version.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-label-information-createdBy">{{
              t$('ocmmsApp.lotoLabelInformation.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="loto-label-information-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-label-information-createdDate">{{
              t$('ocmmsApp.lotoLabelInformation.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="loto-label-information-createdDate"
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
            <label class="form-control-label" for="loto-label-information-lastModifiedBy">{{
              t$('ocmmsApp.lotoLabelInformation.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="loto-label-information-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-label-information-lastModifiedDate">{{
              t$('ocmmsApp.lotoLabelInformation.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="loto-label-information-lastModifiedDate"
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
            <label class="form-control-label" for="loto-label-information">{{ t$('ocmmsApp.lotoLabelInformation.developedBy') }}</label>
            <select
              class="form-select"
              id="loto-label-information-developedBy"
              data-cy="developedBy"
              name="developedBy"
              v-model="lotoLabelInformation.developedBy"
            >
              <option :value="null"></option>
              <option
                :value="
                  lotoLabelInformation.developedBy && organizationMemberOption.id === lotoLabelInformation.developedBy.id
                    ? lotoLabelInformation.developedBy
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
            <label class="form-control-label" for="loto-label-information">{{ t$('ocmmsApp.lotoLabelInformation.reviewedBy') }}</label>
            <select
              class="form-select"
              id="loto-label-information-reviewedBy"
              data-cy="reviewedBy"
              name="reviewedBy"
              v-model="lotoLabelInformation.reviewedBy"
            >
              <option :value="null"></option>
              <option
                :value="
                  lotoLabelInformation.reviewedBy && organizationMemberOption.id === lotoLabelInformation.reviewedBy.id
                    ? lotoLabelInformation.reviewedBy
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
            <label class="form-control-label" for="loto-label-information">{{ t$('ocmmsApp.lotoLabelInformation.releasedBy') }}</label>
            <select
              class="form-select"
              id="loto-label-information-releasedBy"
              data-cy="releasedBy"
              name="releasedBy"
              v-model="lotoLabelInformation.releasedBy"
            >
              <option :value="null"></option>
              <option
                :value="
                  lotoLabelInformation.releasedBy && organizationMemberOption.id === lotoLabelInformation.releasedBy.id
                    ? lotoLabelInformation.releasedBy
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
            <label class="form-control-label" for="loto-label-information">{{
              t$('ocmmsApp.lotoLabelInformation.lotoGeneralInformation')
            }}</label>
            <select
              class="form-select"
              id="loto-label-information-lotoGeneralInformation"
              data-cy="lotoGeneralInformation"
              name="lotoGeneralInformation"
              v-model="lotoLabelInformation.lotoGeneralInformation"
            >
              <option :value="null"></option>
              <option
                :value="
                  lotoLabelInformation.lotoGeneralInformation &&
                  lotoGeneralInformationOption.id === lotoLabelInformation.lotoGeneralInformation.id
                    ? lotoLabelInformation.lotoGeneralInformation
                    : lotoGeneralInformationOption
                "
                v-for="lotoGeneralInformationOption in lotoGeneralInformations"
                :key="lotoGeneralInformationOption.id"
              >
                {{ lotoGeneralInformationOption.title }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label for="loto-label-information">{{ t$('ocmmsApp.lotoLabelInformation.lotoHazardousPoint') }}</label>
            <select
              class="form-select"
              id="loto-label-information-lotoHazardousPoints"
              data-cy="lotoHazardousPoint"
              multiple
              name="lotoHazardousPoint"
              v-if="lotoLabelInformation.lotoHazardousPoints !== undefined"
              v-model="lotoLabelInformation.lotoHazardousPoints"
            >
              <option
                :value="getSelected(lotoLabelInformation.lotoHazardousPoints, lotoHazardousPointOption, 'id')"
                v-for="lotoHazardousPointOption in lotoHazardousPoints"
                :key="lotoHazardousPointOption.id"
              >
                {{ lotoHazardousPointOption.id }}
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
<script lang="ts" src="./loto-label-information-update.component.ts"></script>
