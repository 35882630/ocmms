<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.materialOutstock.home.createOrEditLabel" data-cy="MaterialOutstockCreateUpdateHeading">
          {{ t$('ocmmsApp.materialOutstock.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="materialOutstock.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="materialOutstock.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-outstock-outstockDate">{{
              t$('ocmmsApp.materialOutstock.outstockDate')
            }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="material-outstock-outstockDate"
                  v-model="v$.outstockDate.$model"
                  name="outstockDate"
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
                id="material-outstock-outstockDate"
                data-cy="outstockDate"
                type="text"
                class="form-control"
                name="outstockDate"
                :class="{ valid: !v$.outstockDate.$invalid, invalid: v$.outstockDate.$invalid }"
                v-model="v$.outstockDate.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-outstock-quantity">{{ t$('ocmmsApp.materialOutstock.quantity') }}</label>
            <input
              type="number"
              class="form-control"
              name="quantity"
              id="material-outstock-quantity"
              data-cy="quantity"
              :class="{ valid: !v$.quantity.$invalid, invalid: v$.quantity.$invalid }"
              v-model.number="v$.quantity.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-outstock-memo">{{ t$('ocmmsApp.materialOutstock.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="material-outstock-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-outstock-createdBy">{{ t$('ocmmsApp.materialOutstock.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="material-outstock-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-outstock-createdDate">{{ t$('ocmmsApp.materialOutstock.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="material-outstock-createdDate"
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
            <label class="form-control-label" for="material-outstock-lastModifiedBy">{{
              t$('ocmmsApp.materialOutstock.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="material-outstock-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-outstock-lastModifiedDate">{{
              t$('ocmmsApp.materialOutstock.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="material-outstock-lastModifiedDate"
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
            <label class="form-control-label" for="material-outstock">{{ t$('ocmmsApp.materialOutstock.receiver') }}</label>
            <select
              class="form-select"
              id="material-outstock-receiver"
              data-cy="receiver"
              name="receiver"
              v-model="materialOutstock.receiver"
            >
              <option :value="null"></option>
              <option
                :value="
                  materialOutstock.receiver && organizationMemberOption.id === materialOutstock.receiver.id
                    ? materialOutstock.receiver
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
            <label class="form-control-label" for="material-outstock">{{ t$('ocmmsApp.materialOutstock.keeper') }}</label>
            <select class="form-select" id="material-outstock-keeper" data-cy="keeper" name="keeper" v-model="materialOutstock.keeper">
              <option :value="null"></option>
              <option
                :value="
                  materialOutstock.keeper && organizationMemberOption.id === materialOutstock.keeper.id
                    ? materialOutstock.keeper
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
            <label class="form-control-label" for="material-outstock">{{ t$('ocmmsApp.materialOutstock.workTask') }}</label>
            <select
              class="form-select"
              id="material-outstock-workTask"
              data-cy="workTask"
              name="workTask"
              v-model="materialOutstock.workTask"
            >
              <option :value="null"></option>
              <option
                :value="
                  materialOutstock.workTask && workTaskOption.id === materialOutstock.workTask.id
                    ? materialOutstock.workTask
                    : workTaskOption
                "
                v-for="workTaskOption in workTasks"
                :key="workTaskOption.id"
              >
                {{ workTaskOption.description }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-outstock">{{ t$('ocmmsApp.materialOutstock.materialInstock') }}</label>
            <select
              class="form-select"
              id="material-outstock-materialInstock"
              data-cy="materialInstock"
              name="materialInstock"
              v-model="materialOutstock.materialInstock"
            >
              <option :value="null"></option>
              <option
                :value="
                  materialOutstock.materialInstock && materialInstockOption.id === materialOutstock.materialInstock.id
                    ? materialOutstock.materialInstock
                    : materialInstockOption
                "
                v-for="materialInstockOption in materialInstocks"
                :key="materialInstockOption.id"
              >
                {{ materialInstockOption.id }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-outstock">{{ t$('ocmmsApp.materialOutstock.materialInventory') }}</label>
            <select
              class="form-select"
              id="material-outstock-materialInventory"
              data-cy="materialInventory"
              name="materialInventory"
              v-model="materialOutstock.materialInventory"
            >
              <option :value="null"></option>
              <option
                :value="
                  materialOutstock.materialInventory && materialInventoryOption.id === materialOutstock.materialInventory.id
                    ? materialOutstock.materialInventory
                    : materialInventoryOption
                "
                v-for="materialInventoryOption in materialInventories"
                :key="materialInventoryOption.id"
              >
                {{ materialInventoryOption.id }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-outstock">{{ t$('ocmmsApp.materialOutstock.procurementInformation') }}</label>
            <select
              class="form-select"
              id="material-outstock-procurementInformation"
              data-cy="procurementInformation"
              name="procurementInformation"
              v-model="materialOutstock.procurementInformation"
            >
              <option :value="null"></option>
              <option
                :value="
                  materialOutstock.procurementInformation && procurementInformationOption.id === materialOutstock.procurementInformation.id
                    ? materialOutstock.procurementInformation
                    : procurementInformationOption
                "
                v-for="procurementInformationOption in procurementInformations"
                :key="procurementInformationOption.id"
              >
                {{ procurementInformationOption.id }}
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
<script lang="ts" src="./material-outstock-update.component.ts"></script>
