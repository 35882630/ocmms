<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.functionalLocation.home.createOrEditLabel" data-cy="FunctionalLocationCreateUpdateHeading">
          {{ t$('ocmmsApp.functionalLocation.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="functionalLocation.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="functionalLocation.id" readonly />
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="root"
              id="functional-location-root"
              data-cy="root"
              :class="{ valid: !v$.root.$invalid, invalid: v$.root.$invalid }"
              v-model="v$.root.$model"
            />
            <label class="form-check-label" for="functional-location-root">{{ t$('ocmmsApp.functionalLocation.root') }}</label>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="functional-location-tag">{{ t$('ocmmsApp.functionalLocation.tag') }}</label>
            <input
              type="text"
              class="form-control"
              name="tag"
              id="functional-location-tag"
              data-cy="tag"
              :class="{ valid: !v$.tag.$invalid, invalid: v$.tag.$invalid }"
              v-model="v$.tag.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="functional-location-description">{{
              t$('ocmmsApp.functionalLocation.description')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="functional-location-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="functional-location-memo">{{ t$('ocmmsApp.functionalLocation.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="functional-location-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="functional-location-createdBy">{{ t$('ocmmsApp.functionalLocation.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="functional-location-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="functional-location-createdDate">{{
              t$('ocmmsApp.functionalLocation.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="functional-location-createdDate"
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
            <label class="form-control-label" for="functional-location-lastModifiedBy">{{
              t$('ocmmsApp.functionalLocation.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="functional-location-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="functional-location-lastModifiedDate">{{
              t$('ocmmsApp.functionalLocation.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="functional-location-lastModifiedDate"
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
            <label class="form-control-label" for="functional-location">{{ t$('ocmmsApp.functionalLocation.abcIndicator') }}</label>
            <select
              class="form-select"
              id="functional-location-abcIndicator"
              data-cy="abcIndicator"
              name="abcIndicator"
              v-model="functionalLocation.abcIndicator"
            >
              <option :value="null"></option>
              <option
                :value="
                  functionalLocation.abcIndicator && abcIndicatorOption.id === functionalLocation.abcIndicator.id
                    ? functionalLocation.abcIndicator
                    : abcIndicatorOption
                "
                v-for="abcIndicatorOption in abcIndicators"
                :key="abcIndicatorOption.id"
              >
                {{ abcIndicatorOption.indicator }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="functional-location">{{ t$('ocmmsApp.functionalLocation.organization') }}</label>
            <select
              class="form-select"
              id="functional-location-organization"
              data-cy="organization"
              name="organization"
              v-model="functionalLocation.organization"
            >
              <option :value="null"></option>
              <option
                :value="
                  functionalLocation.organization && organizationOption.id === functionalLocation.organization.id
                    ? functionalLocation.organization
                    : organizationOption
                "
                v-for="organizationOption in organizations"
                :key="organizationOption.id"
              >
                {{ organizationOption.orgName }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="functional-location">{{ t$('ocmmsApp.functionalLocation.plantSection') }}</label>
            <select
              class="form-select"
              id="functional-location-plantSection"
              data-cy="plantSection"
              name="plantSection"
              v-model="functionalLocation.plantSection"
            >
              <option :value="null"></option>
              <option
                :value="
                  functionalLocation.plantSection && plantSectionOption.id === functionalLocation.plantSection.id
                    ? functionalLocation.plantSection
                    : plantSectionOption
                "
                v-for="plantSectionOption in plantSections"
                :key="plantSectionOption.id"
              >
                {{ plantSectionOption.description }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="functional-location">{{ t$('ocmmsApp.functionalLocation.plantLocation') }}</label>
            <select
              class="form-select"
              id="functional-location-plantLocation"
              data-cy="plantLocation"
              name="plantLocation"
              v-model="functionalLocation.plantLocation"
            >
              <option :value="null"></option>
              <option
                :value="
                  functionalLocation.plantLocation && plantLocationOption.id === functionalLocation.plantLocation.id
                    ? functionalLocation.plantLocation
                    : plantLocationOption
                "
                v-for="plantLocationOption in plantLocations"
                :key="plantLocationOption.id"
              >
                {{ plantLocationOption.description }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="functional-location">{{ t$('ocmmsApp.functionalLocation.owner') }}</label>
            <select class="form-select" id="functional-location-owner" data-cy="owner" name="owner" v-model="functionalLocation.owner">
              <option :value="null"></option>
              <option
                :value="
                  functionalLocation.owner && organizationMemberOption.id === functionalLocation.owner.id
                    ? functionalLocation.owner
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
            <label class="form-control-label" for="functional-location">{{ t$('ocmmsApp.functionalLocation.parentLocation') }}</label>
            <select
              class="form-select"
              id="functional-location-parentLocation"
              data-cy="parentLocation"
              name="parentLocation"
              v-model="functionalLocation.parentLocation"
            >
              <option :value="null"></option>
              <option
                :value="
                  functionalLocation.parentLocation && functionalLocationOption.id === functionalLocation.parentLocation.id
                    ? functionalLocation.parentLocation
                    : functionalLocationOption
                "
                v-for="functionalLocationOption in functionalLocations"
                :key="functionalLocationOption.id"
              >
                {{ functionalLocationOption.tag }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label for="functional-location">{{ t$('ocmmsApp.functionalLocation.workTask') }}</label>
            <select
              class="form-select"
              id="functional-location-workTasks"
              data-cy="workTask"
              multiple
              name="workTask"
              v-if="functionalLocation.workTasks !== undefined"
              v-model="functionalLocation.workTasks"
            >
              <option
                :value="getSelected(functionalLocation.workTasks, workTaskOption, 'id')"
                v-for="workTaskOption in workTasks"
                :key="workTaskOption.id"
              >
                {{ workTaskOption.id }}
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
<script lang="ts" src="./functional-location-update.component.ts"></script>
