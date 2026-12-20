<template>
  <div>
    <h2 id="page-heading" data-cy="FunctionalLocationHeading">
      <span id="functional-location">{{ t$('ocmmsApp.functionalLocation.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.functionalLocation.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'FunctionalLocationCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-functional-location"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.functionalLocation.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && functionalLocations?.length === 0">
      <span>{{ t$('ocmmsApp.functionalLocation.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="functionalLocations?.length > 0">
      <table class="table table-striped" aria-describedby="functionalLocations">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('root')">
              <span>{{ t$('ocmmsApp.functionalLocation.root') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="root"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('tag')">
              <span>{{ t$('ocmmsApp.functionalLocation.tag') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="tag"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.functionalLocation.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.functionalLocation.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.functionalLocation.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.functionalLocation.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.functionalLocation.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.functionalLocation.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('abcIndicator.indicator')">
              <span>{{ t$('ocmmsApp.functionalLocation.abcIndicator') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="abcIndicator.indicator"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('organization.orgName')">
              <span>{{ t$('ocmmsApp.functionalLocation.organization') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="organization.orgName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plantSection.description')">
              <span>{{ t$('ocmmsApp.functionalLocation.plantSection') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plantSection.description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('plantLocation.description')">
              <span>{{ t$('ocmmsApp.functionalLocation.plantLocation') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="plantLocation.description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('owner.fullName')">
              <span>{{ t$('ocmmsApp.functionalLocation.owner') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="owner.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('parentLocation.tag')">
              <span>{{ t$('ocmmsApp.functionalLocation.parentLocation') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="parentLocation.tag"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="functionalLocation in functionalLocations" :key="functionalLocation.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'FunctionalLocationView', params: { functionalLocationId: functionalLocation.id } }">{{
                functionalLocation.id
              }}</router-link>
            </td>
            <td>{{ functionalLocation.root }}</td>
            <td>{{ functionalLocation.tag }}</td>
            <td>{{ functionalLocation.description }}</td>
            <td>{{ functionalLocation.memo }}</td>
            <td>{{ functionalLocation.createdBy }}</td>
            <td>{{ formatDateShort(functionalLocation.createdDate) || '' }}</td>
            <td>{{ functionalLocation.lastModifiedBy }}</td>
            <td>{{ formatDateShort(functionalLocation.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="functionalLocation.abcIndicator">
                <router-link :to="{ name: 'AbcIndicatorView', params: { abcIndicatorId: functionalLocation.abcIndicator.id } }">{{
                  functionalLocation.abcIndicator.indicator
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="functionalLocation.organization">
                <router-link :to="{ name: 'OrganizationView', params: { organizationId: functionalLocation.organization.id } }">{{
                  functionalLocation.organization.orgName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="functionalLocation.plantSection">
                <router-link :to="{ name: 'PlantSectionView', params: { plantSectionId: functionalLocation.plantSection.id } }">{{
                  functionalLocation.plantSection.description
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="functionalLocation.plantLocation">
                <router-link :to="{ name: 'PlantLocationView', params: { plantLocationId: functionalLocation.plantLocation.id } }">{{
                  functionalLocation.plantLocation.description
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="functionalLocation.owner">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: functionalLocation.owner.id } }">{{
                  functionalLocation.owner.fullName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="functionalLocation.parentLocation">
                <router-link
                  :to="{ name: 'FunctionalLocationView', params: { functionalLocationId: functionalLocation.parentLocation.id } }"
                  >{{ functionalLocation.parentLocation.tag }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'FunctionalLocationView', params: { functionalLocationId: functionalLocation.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'FunctionalLocationEdit', params: { functionalLocationId: functionalLocation.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(functionalLocation)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
                  <font-awesome-icon icon="trash"></font-awesome-icon>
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
        <span id="ocmmsApp.functionalLocation.delete.question" data-cy="functionalLocationDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-functionalLocation-heading">{{ t$('ocmmsApp.functionalLocation.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-functionalLocation"
            data-cy="entityConfirmDeleteButton"
            @click="removeFunctionalLocation"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="functionalLocations?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./functional-location.component.ts"></script>
