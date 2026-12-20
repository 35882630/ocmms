<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.visitorRegistration.home.createOrEditLabel" data-cy="VisitorRegistrationCreateUpdateHeading">
          {{ t$('ocmmsApp.visitorRegistration.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="visitorRegistration.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="visitorRegistration.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="visitor-registration-visitorPhone">{{
              t$('ocmmsApp.visitorRegistration.visitorPhone')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="visitorPhone"
              id="visitor-registration-visitorPhone"
              data-cy="visitorPhone"
              :class="{ valid: !v$.visitorPhone.$invalid, invalid: v$.visitorPhone.$invalid }"
              v-model="v$.visitorPhone.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="visitor-registration-visitorName">{{
              t$('ocmmsApp.visitorRegistration.visitorName')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="visitorName"
              id="visitor-registration-visitorName"
              data-cy="visitorName"
              :class="{ valid: !v$.visitorName.$invalid, invalid: v$.visitorName.$invalid }"
              v-model="v$.visitorName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="visitor-registration-purpose">{{ t$('ocmmsApp.visitorRegistration.purpose') }}</label>
            <input
              type="text"
              class="form-control"
              name="purpose"
              id="visitor-registration-purpose"
              data-cy="purpose"
              :class="{ valid: !v$.purpose.$invalid, invalid: v$.purpose.$invalid }"
              v-model="v$.purpose.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="visitor-registration-createdBy">{{
              t$('ocmmsApp.visitorRegistration.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="visitor-registration-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="visitor-registration-createdDate">{{
              t$('ocmmsApp.visitorRegistration.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="visitor-registration-createdDate"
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
            <label class="form-control-label" for="visitor-registration-lastModifiedBy">{{
              t$('ocmmsApp.visitorRegistration.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="visitor-registration-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="visitor-registration-lastModifiedDate">{{
              t$('ocmmsApp.visitorRegistration.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="visitor-registration-lastModifiedDate"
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
            <label class="form-control-label" for="visitor-registration">{{ t$('ocmmsApp.visitorRegistration.baggeNumber') }}</label>
            <select
              class="form-select"
              id="visitor-registration-baggeNumber"
              data-cy="baggeNumber"
              name="baggeNumber"
              v-model="visitorRegistration.baggeNumber"
            >
              <option :value="null"></option>
              <option
                :value="
                  visitorRegistration.baggeNumber && accessMemberOption.id === visitorRegistration.baggeNumber.id
                    ? visitorRegistration.baggeNumber
                    : accessMemberOption
                "
                v-for="accessMemberOption in accessMembers"
                :key="accessMemberOption.id"
              >
                {{ accessMemberOption.personName }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="visitor-registration">{{ t$('ocmmsApp.visitorRegistration.host') }}</label>
            <select class="form-select" id="visitor-registration-host" data-cy="host" name="host" v-model="visitorRegistration.host">
              <option :value="null"></option>
              <option
                :value="
                  visitorRegistration.host && accessMemberOption.id === visitorRegistration.host.id
                    ? visitorRegistration.host
                    : accessMemberOption
                "
                v-for="accessMemberOption in accessMembers"
                :key="accessMemberOption.id"
              >
                {{ accessMemberOption.personName }}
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
<script lang="ts" src="./visitor-registration-update.component.ts"></script>
