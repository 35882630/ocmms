<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.lotoHazardousPoint.home.createOrEditLabel" data-cy="LotoHazardousPointCreateUpdateHeading">
          {{ t$('ocmmsApp.lotoHazardousPoint.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="lotoHazardousPoint.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="lotoHazardousPoint.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-hazardous-point-location">{{ t$('ocmmsApp.lotoHazardousPoint.location') }}</label>
            <input
              type="text"
              class="form-control"
              name="location"
              id="loto-hazardous-point-location"
              data-cy="location"
              :class="{ valid: !v$.location.$invalid, invalid: v$.location.$invalid }"
              v-model="v$.location.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-hazardous-point-method">{{ t$('ocmmsApp.lotoHazardousPoint.method') }}</label>
            <input
              type="text"
              class="form-control"
              name="method"
              id="loto-hazardous-point-method"
              data-cy="method"
              :class="{ valid: !v$.method.$invalid, invalid: v$.method.$invalid }"
              v-model="v$.method.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-hazardous-point-note">{{ t$('ocmmsApp.lotoHazardousPoint.note') }}</label>
            <input
              type="text"
              class="form-control"
              name="note"
              id="loto-hazardous-point-note"
              data-cy="note"
              :class="{ valid: !v$.note.$invalid, invalid: v$.note.$invalid }"
              v-model="v$.note.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-hazardous-point-pointTag">{{ t$('ocmmsApp.lotoHazardousPoint.pointTag') }}</label>
            <input
              type="text"
              class="form-control"
              name="pointTag"
              id="loto-hazardous-point-pointTag"
              data-cy="pointTag"
              :class="{ valid: !v$.pointTag.$invalid, invalid: v$.pointTag.$invalid }"
              v-model="v$.pointTag.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-hazardous-point-verification">{{
              t$('ocmmsApp.lotoHazardousPoint.verification')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="verification"
              id="loto-hazardous-point-verification"
              data-cy="verification"
              :class="{ valid: !v$.verification.$invalid, invalid: v$.verification.$invalid }"
              v-model="v$.verification.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-hazardous-point-energyDimension">{{
              t$('ocmmsApp.lotoHazardousPoint.energyDimension')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="energyDimension"
              id="loto-hazardous-point-energyDimension"
              data-cy="energyDimension"
              :class="{ valid: !v$.energyDimension.$invalid, invalid: v$.energyDimension.$invalid }"
              v-model="v$.energyDimension.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-hazardous-point-energyRelease">{{
              t$('ocmmsApp.lotoHazardousPoint.energyRelease')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="energyRelease"
              id="loto-hazardous-point-energyRelease"
              data-cy="energyRelease"
              :class="{ valid: !v$.energyRelease.$invalid, invalid: v$.energyRelease.$invalid }"
              v-model="v$.energyRelease.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-hazardous-point-status">{{ t$('ocmmsApp.lotoHazardousPoint.status') }}</label>
            <select
              class="form-select"
              name="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              id="loto-hazardous-point-status"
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
            <label class="form-control-label" for="loto-hazardous-point-version">{{ t$('ocmmsApp.lotoHazardousPoint.version') }}</label>
            <input
              type="number"
              class="form-control"
              name="version"
              id="loto-hazardous-point-version"
              data-cy="version"
              :class="{ valid: !v$.version.$invalid, invalid: v$.version.$invalid }"
              v-model.number="v$.version.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-hazardous-point-createdBy">{{ t$('ocmmsApp.lotoHazardousPoint.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="loto-hazardous-point-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-hazardous-point-createdDate">{{
              t$('ocmmsApp.lotoHazardousPoint.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="loto-hazardous-point-createdDate"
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
            <label class="form-control-label" for="loto-hazardous-point-lastModifiedBy">{{
              t$('ocmmsApp.lotoHazardousPoint.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="loto-hazardous-point-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-hazardous-point-lastModifiedDate">{{
              t$('ocmmsApp.lotoHazardousPoint.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="loto-hazardous-point-lastModifiedDate"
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
            <label class="form-control-label" for="loto-hazardous-point">{{
              t$('ocmmsApp.lotoHazardousPoint.lotoPotentialHazardous')
            }}</label>
            <select
              class="form-select"
              id="loto-hazardous-point-lotoPotentialHazardous"
              data-cy="lotoPotentialHazardous"
              name="lotoPotentialHazardous"
              v-model="lotoHazardousPoint.lotoPotentialHazardous"
            >
              <option :value="null"></option>
              <option
                :value="
                  lotoHazardousPoint.lotoPotentialHazardous &&
                  lotoPotentialHazardousOption.id === lotoHazardousPoint.lotoPotentialHazardous.id
                    ? lotoHazardousPoint.lotoPotentialHazardous
                    : lotoPotentialHazardousOption
                "
                v-for="lotoPotentialHazardousOption in lotoPotentialHazardouses"
                :key="lotoPotentialHazardousOption.id"
              >
                {{ lotoPotentialHazardousOption.code }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-hazardous-point">{{ t$('ocmmsApp.lotoHazardousPoint.developedBy') }}</label>
            <select
              class="form-select"
              id="loto-hazardous-point-developedBy"
              data-cy="developedBy"
              name="developedBy"
              v-model="lotoHazardousPoint.developedBy"
            >
              <option :value="null"></option>
              <option
                :value="
                  lotoHazardousPoint.developedBy && organizationMemberOption.id === lotoHazardousPoint.developedBy.id
                    ? lotoHazardousPoint.developedBy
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
            <label class="form-control-label" for="loto-hazardous-point">{{ t$('ocmmsApp.lotoHazardousPoint.reviewedBy') }}</label>
            <select
              class="form-select"
              id="loto-hazardous-point-reviewedBy"
              data-cy="reviewedBy"
              name="reviewedBy"
              v-model="lotoHazardousPoint.reviewedBy"
            >
              <option :value="null"></option>
              <option
                :value="
                  lotoHazardousPoint.reviewedBy && organizationMemberOption.id === lotoHazardousPoint.reviewedBy.id
                    ? lotoHazardousPoint.reviewedBy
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
            <label class="form-control-label" for="loto-hazardous-point">{{ t$('ocmmsApp.lotoHazardousPoint.releasedBy') }}</label>
            <select
              class="form-select"
              id="loto-hazardous-point-releasedBy"
              data-cy="releasedBy"
              name="releasedBy"
              v-model="lotoHazardousPoint.releasedBy"
            >
              <option :value="null"></option>
              <option
                :value="
                  lotoHazardousPoint.releasedBy && organizationMemberOption.id === lotoHazardousPoint.releasedBy.id
                    ? lotoHazardousPoint.releasedBy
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
            <label for="loto-hazardous-point">{{ t$('ocmmsApp.lotoHazardousPoint.lotoLabelInformation') }}</label>
            <select
              class="form-select"
              id="loto-hazardous-point-lotoLabelInformations"
              data-cy="lotoLabelInformation"
              multiple
              name="lotoLabelInformation"
              v-if="lotoHazardousPoint.lotoLabelInformations !== undefined"
              v-model="lotoHazardousPoint.lotoLabelInformations"
            >
              <option
                :value="getSelected(lotoHazardousPoint.lotoLabelInformations, lotoLabelInformationOption, 'id')"
                v-for="lotoLabelInformationOption in lotoLabelInformations"
                :key="lotoLabelInformationOption.id"
              >
                {{ lotoLabelInformationOption.lotoTag }}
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
<script lang="ts" src="./loto-hazardous-point-update.component.ts"></script>
