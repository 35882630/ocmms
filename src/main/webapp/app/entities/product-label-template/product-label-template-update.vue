<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.productLabelTemplate.home.createOrEditLabel" data-cy="ProductLabelTemplateCreateUpdateHeading">
          {{ t$('ocmmsApp.productLabelTemplate.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="productLabelTemplate.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="productLabelTemplate.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="product-label-template-labelTextFirstLine">{{
              t$('ocmmsApp.productLabelTemplate.labelTextFirstLine')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="labelTextFirstLine"
              id="product-label-template-labelTextFirstLine"
              data-cy="labelTextFirstLine"
              :class="{ valid: !v$.labelTextFirstLine.$invalid, invalid: v$.labelTextFirstLine.$invalid }"
              v-model="v$.labelTextFirstLine.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="product-label-template-labelTextSecondLine">{{
              t$('ocmmsApp.productLabelTemplate.labelTextSecondLine')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="labelTextSecondLine"
              id="product-label-template-labelTextSecondLine"
              data-cy="labelTextSecondLine"
              :class="{ valid: !v$.labelTextSecondLine.$invalid, invalid: v$.labelTextSecondLine.$invalid }"
              v-model="v$.labelTextSecondLine.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="product-label-template-labelBarcodeText">{{
              t$('ocmmsApp.productLabelTemplate.labelBarcodeText')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="labelBarcodeText"
              id="product-label-template-labelBarcodeText"
              data-cy="labelBarcodeText"
              :class="{ valid: !v$.labelBarcodeText.$invalid, invalid: v$.labelBarcodeText.$invalid }"
              v-model="v$.labelBarcodeText.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="product-label-template-labelDesc">{{
              t$('ocmmsApp.productLabelTemplate.labelDesc')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="labelDesc"
              id="product-label-template-labelDesc"
              data-cy="labelDesc"
              :class="{ valid: !v$.labelDesc.$invalid, invalid: v$.labelDesc.$invalid }"
              v-model="v$.labelDesc.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="product-label-template-code">{{ t$('ocmmsApp.productLabelTemplate.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="product-label-template-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="product-label-template-memo">{{ t$('ocmmsApp.productLabelTemplate.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="product-label-template-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="product-label-template-createdBy">{{
              t$('ocmmsApp.productLabelTemplate.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="product-label-template-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="product-label-template-createdDate">{{
              t$('ocmmsApp.productLabelTemplate.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="product-label-template-createdDate"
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
            <label class="form-control-label" for="product-label-template-lastModifiedBy">{{
              t$('ocmmsApp.productLabelTemplate.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="product-label-template-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="product-label-template-lastModifiedDate">{{
              t$('ocmmsApp.productLabelTemplate.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="product-label-template-lastModifiedDate"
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
            <label class="form-control-label" for="product-label-template">{{ t$('ocmmsApp.productLabelTemplate.developedBy') }}</label>
            <select
              class="form-select"
              id="product-label-template-developedBy"
              data-cy="developedBy"
              name="developedBy"
              v-model="productLabelTemplate.developedBy"
            >
              <option :value="null"></option>
              <option
                :value="
                  productLabelTemplate.developedBy && organizationMemberOption.id === productLabelTemplate.developedBy.id
                    ? productLabelTemplate.developedBy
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
            <label class="form-control-label" for="product-label-template">{{ t$('ocmmsApp.productLabelTemplate.approvedBy') }}</label>
            <select
              class="form-select"
              id="product-label-template-approvedBy"
              data-cy="approvedBy"
              name="approvedBy"
              v-model="productLabelTemplate.approvedBy"
            >
              <option :value="null"></option>
              <option
                :value="
                  productLabelTemplate.approvedBy && organizationMemberOption.id === productLabelTemplate.approvedBy.id
                    ? productLabelTemplate.approvedBy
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
            <label class="form-control-label" for="product-label-template">{{ t$('ocmmsApp.productLabelTemplate.organization') }}</label>
            <select
              class="form-select"
              id="product-label-template-organization"
              data-cy="organization"
              name="organization"
              v-model="productLabelTemplate.organization"
            >
              <option :value="null"></option>
              <option
                :value="
                  productLabelTemplate.organization && organizationOption.id === productLabelTemplate.organization.id
                    ? productLabelTemplate.organization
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
<script lang="ts" src="./product-label-template-update.component.ts"></script>
