<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="productLabelTemplate">
        <h2 class="jh-entity-heading" data-cy="productLabelTemplateDetailsHeading">
          <span>{{ t$('ocmmsApp.productLabelTemplate.detail.title') }}</span> {{ productLabelTemplate.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.productLabelTemplate.labelTextFirstLine') }}</span>
          </dt>
          <dd>
            <span>{{ productLabelTemplate.labelTextFirstLine }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productLabelTemplate.labelTextSecondLine') }}</span>
          </dt>
          <dd>
            <span>{{ productLabelTemplate.labelTextSecondLine }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productLabelTemplate.labelBarcodeText') }}</span>
          </dt>
          <dd>
            <span>{{ productLabelTemplate.labelBarcodeText }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productLabelTemplate.labelDesc') }}</span>
          </dt>
          <dd>
            <span>{{ productLabelTemplate.labelDesc }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productLabelTemplate.code') }}</span>
          </dt>
          <dd>
            <span>{{ productLabelTemplate.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productLabelTemplate.memo') }}</span>
          </dt>
          <dd>
            <span>{{ productLabelTemplate.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productLabelTemplate.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ productLabelTemplate.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productLabelTemplate.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="productLabelTemplate.createdDate">{{ formatDateLong(productLabelTemplate.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productLabelTemplate.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ productLabelTemplate.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productLabelTemplate.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="productLabelTemplate.lastModifiedDate">{{ formatDateLong(productLabelTemplate.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productLabelTemplate.developedBy') }}</span>
          </dt>
          <dd>
            <div v-if="productLabelTemplate.developedBy">
              <router-link
                :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: productLabelTemplate.developedBy.id } }"
                >{{ productLabelTemplate.developedBy.fullName }}</router-link
              >
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productLabelTemplate.approvedBy') }}</span>
          </dt>
          <dd>
            <div v-if="productLabelTemplate.approvedBy">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: productLabelTemplate.approvedBy.id } }">{{
                productLabelTemplate.approvedBy.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productLabelTemplate.organization') }}</span>
          </dt>
          <dd>
            <div v-if="productLabelTemplate.organization">
              <router-link :to="{ name: 'OrganizationView', params: { organizationId: productLabelTemplate.organization.id } }">{{
                productLabelTemplate.organization.orgName
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="productLabelTemplate.id"
          :to="{ name: 'ProductLabelTemplateEdit', params: { productLabelTemplateId: productLabelTemplate.id } }"
          custom
          v-slot="{ navigate }"
        >
          <button @click="navigate" class="btn btn-primary">
            <font-awesome-icon icon="pencil-alt"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.edit') }}</span>
          </button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./product-label-template-details.component.ts"></script>
