<template>
  <div>
    <h2 id="page-heading" data-cy="FixedAssetHeading">
      <span id="fixed-asset">{{ t$('ocmmsApp.fixedAsset.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.fixedAsset.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'FixedAssetCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-fixed-asset"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.fixedAsset.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && fixedAssets?.length === 0">
      <span>{{ t$('ocmmsApp.fixedAsset.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="fixedAssets?.length > 0">
      <table class="table table-striped" aria-describedby="fixedAssets">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('assetCode')">
              <span>{{ t$('ocmmsApp.fixedAsset.assetCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="assetCode"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.fixedAsset.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('localDescription')">
              <span>{{ t$('ocmmsApp.fixedAsset.localDescription') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="localDescription"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('acquiredDate')">
              <span>{{ t$('ocmmsApp.fixedAsset.acquiredDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="acquiredDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('capitalizedDate')">
              <span>{{ t$('ocmmsApp.fixedAsset.capitalizedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="capitalizedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('capitalizedValue')">
              <span>{{ t$('ocmmsApp.fixedAsset.capitalizedValue') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="capitalizedValue"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('depreciationYear')">
              <span>{{ t$('ocmmsApp.fixedAsset.depreciationYear') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="depreciationYear"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('projectNumber')">
              <span>{{ t$('ocmmsApp.fixedAsset.projectNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="projectNumber"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('contract')">
              <span>{{ t$('ocmmsApp.fixedAsset.contract') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="contract"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('department')">
              <span>{{ t$('ocmmsApp.fixedAsset.department') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="department"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('location')">
              <span>{{ t$('ocmmsApp.fixedAsset.location') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="location"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('room')">
              <span>{{ t$('ocmmsApp.fixedAsset.room') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="room"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.fixedAsset.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('disposedDate')">
              <span>{{ t$('ocmmsApp.fixedAsset.disposedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="disposedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.fixedAsset.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.fixedAsset.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.fixedAsset.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.fixedAsset.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('assetStatus.description')">
              <span>{{ t$('ocmmsApp.fixedAsset.assetStatus') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="assetStatus.description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('assetType.description')">
              <span>{{ t$('ocmmsApp.fixedAsset.assetType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="assetType.description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('organization.orgName')">
              <span>{{ t$('ocmmsApp.fixedAsset.organization') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="organization.orgName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('focalPoint.fullName')">
              <span>{{ t$('ocmmsApp.fixedAsset.focalPoint') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="focalPoint.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('capitalizedCurrency.code')">
              <span>{{ t$('ocmmsApp.fixedAsset.capitalizedCurrency') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="capitalizedCurrency.code"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('costCenter.description')">
              <span>{{ t$('ocmmsApp.fixedAsset.costCenter') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="costCenter.description"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="fixedAsset in fixedAssets" :key="fixedAsset.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'FixedAssetView', params: { fixedAssetId: fixedAsset.id } }">{{ fixedAsset.id }}</router-link>
            </td>
            <td>{{ fixedAsset.assetCode }}</td>
            <td>{{ fixedAsset.description }}</td>
            <td>{{ fixedAsset.localDescription }}</td>
            <td>{{ fixedAsset.acquiredDate }}</td>
            <td>{{ fixedAsset.capitalizedDate }}</td>
            <td>{{ fixedAsset.capitalizedValue }}</td>
            <td>{{ fixedAsset.depreciationYear }}</td>
            <td>{{ fixedAsset.projectNumber }}</td>
            <td>{{ fixedAsset.contract }}</td>
            <td>{{ fixedAsset.department }}</td>
            <td>{{ fixedAsset.location }}</td>
            <td>{{ fixedAsset.room }}</td>
            <td>{{ fixedAsset.memo }}</td>
            <td>{{ fixedAsset.disposedDate }}</td>
            <td>{{ fixedAsset.createdBy }}</td>
            <td>{{ formatDateShort(fixedAsset.createdDate) || '' }}</td>
            <td>{{ fixedAsset.lastModifiedBy }}</td>
            <td>{{ formatDateShort(fixedAsset.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="fixedAsset.assetStatus">
                <router-link :to="{ name: 'AssetStatusView', params: { assetStatusId: fixedAsset.assetStatus.id } }">{{
                  fixedAsset.assetStatus.description
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="fixedAsset.assetType">
                <router-link :to="{ name: 'AssetTypeView', params: { assetTypeId: fixedAsset.assetType.id } }">{{
                  fixedAsset.assetType.description
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="fixedAsset.organization">
                <router-link :to="{ name: 'OrganizationView', params: { organizationId: fixedAsset.organization.id } }">{{
                  fixedAsset.organization.orgName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="fixedAsset.focalPoint">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: fixedAsset.focalPoint.id } }">{{
                  fixedAsset.focalPoint.fullName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="fixedAsset.capitalizedCurrency">
                <router-link :to="{ name: 'CurrencyView', params: { currencyId: fixedAsset.capitalizedCurrency.id } }">{{
                  fixedAsset.capitalizedCurrency.code
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="fixedAsset.costCenter">
                <router-link :to="{ name: 'CostCenterView', params: { costCenterId: fixedAsset.costCenter.id } }">{{
                  fixedAsset.costCenter.description
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'FixedAssetView', params: { fixedAssetId: fixedAsset.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'FixedAssetEdit', params: { fixedAssetId: fixedAsset.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(fixedAsset)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
                  <font-awesome-icon icon="times"></font-awesome-icon>
                  <span class="d-none d-md-inline">{{ t$('entity.action.delete') }}</span>
                </b-button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
    <b-modal ref="removeEntity" id="removeEntity">
      <template #title>
        <span id="ocmmsApp.fixedAsset.delete.question" data-cy="fixedAssetDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-fixedAsset-heading">{{ t$('ocmmsApp.fixedAsset.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-fixedAsset"
            data-cy="entityConfirmDeleteButton"
            @click="removeFixedAsset"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="fixedAssets?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./fixed-asset.component.ts"></script>
