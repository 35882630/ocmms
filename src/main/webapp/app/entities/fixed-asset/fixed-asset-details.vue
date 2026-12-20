<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="fixedAsset">
        <h2 class="jh-entity-heading" data-cy="fixedAssetDetailsHeading">
          <span>{{ t$('ocmmsApp.fixedAsset.detail.title') }}</span> {{ fixedAsset.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.fixedAsset.assetCode') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAsset.assetCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAsset.description') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAsset.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAsset.localDescription') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAsset.localDescription }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAsset.acquiredDate') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAsset.acquiredDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAsset.capitalizedDate') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAsset.capitalizedDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAsset.capitalizedValue') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAsset.capitalizedValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAsset.depreciationYear') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAsset.depreciationYear }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAsset.projectNumber') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAsset.projectNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAsset.contract') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAsset.contract }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAsset.department') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAsset.department }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAsset.location') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAsset.location }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAsset.room') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAsset.room }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAsset.memo') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAsset.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAsset.disposedDate') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAsset.disposedDate }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAsset.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAsset.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAsset.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="fixedAsset.createdDate">{{ formatDateLong(fixedAsset.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAsset.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAsset.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAsset.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="fixedAsset.lastModifiedDate">{{ formatDateLong(fixedAsset.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAsset.assetStatus') }}</span>
          </dt>
          <dd>
            <div v-if="fixedAsset.assetStatus">
              <router-link :to="{ name: 'AssetStatusView', params: { assetStatusId: fixedAsset.assetStatus.id } }">{{
                fixedAsset.assetStatus.description
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAsset.assetType') }}</span>
          </dt>
          <dd>
            <div v-if="fixedAsset.assetType">
              <router-link :to="{ name: 'AssetTypeView', params: { assetTypeId: fixedAsset.assetType.id } }">{{
                fixedAsset.assetType.description
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAsset.organization') }}</span>
          </dt>
          <dd>
            <div v-if="fixedAsset.organization">
              <router-link :to="{ name: 'OrganizationView', params: { organizationId: fixedAsset.organization.id } }">{{
                fixedAsset.organization.orgName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAsset.focalPoint') }}</span>
          </dt>
          <dd>
            <div v-if="fixedAsset.focalPoint">
              <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: fixedAsset.focalPoint.id } }">{{
                fixedAsset.focalPoint.fullName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAsset.capitalizedCurrency') }}</span>
          </dt>
          <dd>
            <div v-if="fixedAsset.capitalizedCurrency">
              <router-link :to="{ name: 'CurrencyView', params: { currencyId: fixedAsset.capitalizedCurrency.id } }">{{
                fixedAsset.capitalizedCurrency.code
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.fixedAsset.costCenter') }}</span>
          </dt>
          <dd>
            <div v-if="fixedAsset.costCenter">
              <router-link :to="{ name: 'CostCenterView', params: { costCenterId: fixedAsset.costCenter.id } }">{{
                fixedAsset.costCenter.description
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="fixedAsset.id"
          :to="{ name: 'FixedAssetEdit', params: { fixedAssetId: fixedAsset.id } }"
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

<script lang="ts" src="./fixed-asset-details.component.ts"></script>
