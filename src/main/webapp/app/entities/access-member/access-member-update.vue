<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.accessMember.home.createOrEditLabel" data-cy="AccessMemberCreateUpdateHeading">
          {{ t$('ocmmsApp.accessMember.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="accessMember.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="accessMember.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="access-member-orgIndexCode">{{ t$('ocmmsApp.accessMember.orgIndexCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="orgIndexCode"
              id="access-member-orgIndexCode"
              data-cy="orgIndexCode"
              :class="{ valid: !v$.orgIndexCode.$invalid, invalid: v$.orgIndexCode.$invalid }"
              v-model="v$.orgIndexCode.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="access-member-orgName">{{ t$('ocmmsApp.accessMember.orgName') }}</label>
            <input
              type="text"
              class="form-control"
              name="orgName"
              id="access-member-orgName"
              data-cy="orgName"
              :class="{ valid: !v$.orgName.$invalid, invalid: v$.orgName.$invalid }"
              v-model="v$.orgName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="access-member-personId">{{ t$('ocmmsApp.accessMember.personId') }}</label>
            <input
              type="text"
              class="form-control"
              name="personId"
              id="access-member-personId"
              data-cy="personId"
              :class="{ valid: !v$.personId.$invalid, invalid: v$.personId.$invalid }"
              v-model="v$.personId.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="access-member-personName">{{ t$('ocmmsApp.accessMember.personName') }}</label>
            <input
              type="text"
              class="form-control"
              name="personName"
              id="access-member-personName"
              data-cy="personName"
              :class="{ valid: !v$.personName.$invalid, invalid: v$.personName.$invalid }"
              v-model="v$.personName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="access-member-inAndOutType">{{ t$('ocmmsApp.accessMember.inAndOutType') }}</label>
            <input
              type="text"
              class="form-control"
              name="inAndOutType"
              id="access-member-inAndOutType"
              data-cy="inAndOutType"
              :class="{ valid: !v$.inAndOutType.$invalid, invalid: v$.inAndOutType.$invalid }"
              v-model="v$.inAndOutType.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="access-member-lastEventTime">{{ t$('ocmmsApp.accessMember.lastEventTime') }}</label>
            <div class="d-flex">
              <input
                id="access-member-lastEventTime"
                data-cy="lastEventTime"
                type="datetime-local"
                class="form-control"
                name="lastEventTime"
                :class="{ valid: !v$.lastEventTime.$invalid, invalid: v$.lastEventTime.$invalid }"
                :value="convertDateTimeFromServer(v$.lastEventTime.$model)"
                @change="updateZonedDateTimeField('lastEventTime', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="access-member-createdBy">{{ t$('ocmmsApp.accessMember.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="access-member-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="access-member-createdDate">{{ t$('ocmmsApp.accessMember.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="access-member-createdDate"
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
            <label class="form-control-label" for="access-member-lastModifiedBy">{{ t$('ocmmsApp.accessMember.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="access-member-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="access-member-lastModifiedDate">{{
              t$('ocmmsApp.accessMember.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="access-member-lastModifiedDate"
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
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="isHost"
              id="access-member-isHost"
              data-cy="isHost"
              :class="{ valid: !v$.isHost.$invalid, invalid: v$.isHost.$invalid }"
              v-model="v$.isHost.$model"
            />
            <label class="form-check-label" for="access-member-isHost">{{ t$('ocmmsApp.accessMember.isHost') }}</label>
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
<script lang="ts" src="./access-member-update.component.ts"></script>
