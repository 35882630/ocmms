<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.organizationMember.home.createOrEditLabel" data-cy="OrganizationMemberCreateUpdateHeading">
          {{ t$('ocmmsApp.organizationMember.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="organizationMember.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="organizationMember.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization-member-personId">{{ t$('ocmmsApp.organizationMember.personId') }}</label>
            <input
              type="text"
              class="form-control"
              name="personId"
              id="organization-member-personId"
              data-cy="personId"
              :class="{ valid: !v$.personId.$invalid, invalid: v$.personId.$invalid }"
              v-model="v$.personId.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization-member-department">{{
              t$('ocmmsApp.organizationMember.department')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="department"
              id="organization-member-department"
              data-cy="department"
              :class="{ valid: !v$.department.$invalid, invalid: v$.department.$invalid }"
              v-model="v$.department.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization-member-fullName">{{ t$('ocmmsApp.organizationMember.fullName') }}</label>
            <input
              type="text"
              class="form-control"
              name="fullName"
              id="organization-member-fullName"
              data-cy="fullName"
              :class="{ valid: !v$.fullName.$invalid, invalid: v$.fullName.$invalid }"
              v-model="v$.fullName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization-member-phone">{{ t$('ocmmsApp.organizationMember.phone') }}</label>
            <input
              type="text"
              class="form-control"
              name="phone"
              id="organization-member-phone"
              data-cy="phone"
              :class="{ valid: !v$.phone.$invalid, invalid: v$.phone.$invalid }"
              v-model="v$.phone.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization-member-enrollmentDate">{{
              t$('ocmmsApp.organizationMember.enrollmentDate')
            }}</label>
            <div class="d-flex">
              <input
                id="organization-member-enrollmentDate"
                data-cy="enrollmentDate"
                type="datetime-local"
                class="form-control"
                name="enrollmentDate"
                :class="{ valid: !v$.enrollmentDate.$invalid, invalid: v$.enrollmentDate.$invalid }"
                :value="convertDateTimeFromServer(v$.enrollmentDate.$model)"
                @change="updateZonedDateTimeField('enrollmentDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization-member-resignationDate">{{
              t$('ocmmsApp.organizationMember.resignationDate')
            }}</label>
            <div class="d-flex">
              <input
                id="organization-member-resignationDate"
                data-cy="resignationDate"
                type="datetime-local"
                class="form-control"
                name="resignationDate"
                :class="{ valid: !v$.resignationDate.$invalid, invalid: v$.resignationDate.$invalid }"
                :value="convertDateTimeFromServer(v$.resignationDate.$model)"
                @change="updateZonedDateTimeField('resignationDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization-member-memo">{{ t$('ocmmsApp.organizationMember.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="organization-member-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization-member-memberType">{{
              t$('ocmmsApp.organizationMember.memberType')
            }}</label>
            <select
              class="form-select"
              name="memberType"
              :class="{ valid: !v$.memberType.$invalid, invalid: v$.memberType.$invalid }"
              v-model="v$.memberType.$model"
              id="organization-member-memberType"
              data-cy="memberType"
            >
              <option
                v-for="memberType in memberTypeValues"
                :key="memberType"
                :value="memberType"
                :label="t$('ocmmsApp.MemberType.' + memberType)"
              >
                {{ memberType }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization-member-createdBy">{{ t$('ocmmsApp.organizationMember.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="organization-member-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization-member-createdDate">{{
              t$('ocmmsApp.organizationMember.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="organization-member-createdDate"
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
            <label class="form-control-label" for="organization-member-lastModifiedBy">{{
              t$('ocmmsApp.organizationMember.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="organization-member-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization-member-lastModifiedDate">{{
              t$('ocmmsApp.organizationMember.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="organization-member-lastModifiedDate"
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
            <label class="form-control-label" for="organization-member">{{ t$('ocmmsApp.organizationMember.user') }}</label>
            <select class="form-select" id="organization-member-user" data-cy="user" name="user" v-model="organizationMember.user">
              <option :value="null"></option>
              <option
                :value="organizationMember.user && userOption.id === organizationMember.user.id ? organizationMember.user : userOption"
                v-for="userOption in users"
                :key="userOption.id"
              >
                {{ userOption.login }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization-member">{{ t$('ocmmsApp.organizationMember.organization') }}</label>
            <select
              class="form-select"
              id="organization-member-organization"
              data-cy="organization"
              name="organization"
              v-model="organizationMember.organization"
            >
              <option :value="null"></option>
              <option
                :value="
                  organizationMember.organization && organizationOption.id === organizationMember.organization.id
                    ? organizationMember.organization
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
<script lang="ts" src="./organization-member-update.component.ts"></script>
