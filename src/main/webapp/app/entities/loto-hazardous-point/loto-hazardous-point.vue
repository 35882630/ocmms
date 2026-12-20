<template>
  <div>
    <h2 id="page-heading" data-cy="LotoHazardousPointHeading">
      <span id="loto-hazardous-point">{{ t$('ocmmsApp.lotoHazardousPoint.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.lotoHazardousPoint.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'LotoHazardousPointCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-loto-hazardous-point"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.lotoHazardousPoint.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && lotoHazardousPoints?.length === 0">
      <span>{{ t$('ocmmsApp.lotoHazardousPoint.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="lotoHazardousPoints?.length > 0">
      <table class="table table-striped" aria-describedby="lotoHazardousPoints">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('location')">
              <span>{{ t$('ocmmsApp.lotoHazardousPoint.location') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="location"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('method')">
              <span>{{ t$('ocmmsApp.lotoHazardousPoint.method') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="method"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('note')">
              <span>{{ t$('ocmmsApp.lotoHazardousPoint.note') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="note"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('pointTag')">
              <span>{{ t$('ocmmsApp.lotoHazardousPoint.pointTag') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="pointTag"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('verification')">
              <span>{{ t$('ocmmsApp.lotoHazardousPoint.verification') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="verification"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('energyDimension')">
              <span>{{ t$('ocmmsApp.lotoHazardousPoint.energyDimension') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="energyDimension"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('energyRelease')">
              <span>{{ t$('ocmmsApp.lotoHazardousPoint.energyRelease') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="energyRelease"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('status')">
              <span>{{ t$('ocmmsApp.lotoHazardousPoint.status') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="status"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('version')">
              <span>{{ t$('ocmmsApp.lotoHazardousPoint.version') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="version"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.lotoHazardousPoint.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.lotoHazardousPoint.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.lotoHazardousPoint.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.lotoHazardousPoint.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lotoPotentialHazardous.code')">
              <span>{{ t$('ocmmsApp.lotoHazardousPoint.lotoPotentialHazardous') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="lotoPotentialHazardous.code"
              ></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('developedBy.fullName')">
              <span>{{ t$('ocmmsApp.lotoHazardousPoint.developedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="developedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('reviewedBy.fullName')">
              <span>{{ t$('ocmmsApp.lotoHazardousPoint.reviewedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="reviewedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('releasedBy.fullName')">
              <span>{{ t$('ocmmsApp.lotoHazardousPoint.releasedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="releasedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="lotoHazardousPoint in lotoHazardousPoints" :key="lotoHazardousPoint.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'LotoHazardousPointView', params: { lotoHazardousPointId: lotoHazardousPoint.id } }">{{
                lotoHazardousPoint.id
              }}</router-link>
            </td>
            <td>{{ lotoHazardousPoint.location }}</td>
            <td>{{ lotoHazardousPoint.method }}</td>
            <td>{{ lotoHazardousPoint.note }}</td>
            <td>{{ lotoHazardousPoint.pointTag }}</td>
            <td>{{ lotoHazardousPoint.verification }}</td>
            <td>{{ lotoHazardousPoint.energyDimension }}</td>
            <td>{{ lotoHazardousPoint.energyRelease }}</td>
            <td>{{ t$('ocmmsApp.LotoStatus.' + lotoHazardousPoint.status) }}</td>
            <td>{{ lotoHazardousPoint.version }}</td>
            <td>{{ lotoHazardousPoint.createdBy }}</td>
            <td>{{ formatDateShort(lotoHazardousPoint.createdDate) || '' }}</td>
            <td>{{ lotoHazardousPoint.lastModifiedBy }}</td>
            <td>{{ formatDateShort(lotoHazardousPoint.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="lotoHazardousPoint.lotoPotentialHazardous">
                <router-link
                  :to="{
                    name: 'LotoPotentialHazardousView',
                    params: { lotoPotentialHazardousId: lotoHazardousPoint.lotoPotentialHazardous.id },
                  }"
                  >{{ lotoHazardousPoint.lotoPotentialHazardous.code }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="lotoHazardousPoint.developedBy">
                <router-link
                  :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: lotoHazardousPoint.developedBy.id } }"
                  >{{ lotoHazardousPoint.developedBy.fullName }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="lotoHazardousPoint.reviewedBy">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: lotoHazardousPoint.reviewedBy.id } }">{{
                  lotoHazardousPoint.reviewedBy.fullName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="lotoHazardousPoint.releasedBy">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: lotoHazardousPoint.releasedBy.id } }">{{
                  lotoHazardousPoint.releasedBy.fullName
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'LotoHazardousPointView', params: { lotoHazardousPointId: lotoHazardousPoint.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'LotoHazardousPointEdit', params: { lotoHazardousPointId: lotoHazardousPoint.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(lotoHazardousPoint)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.lotoHazardousPoint.delete.question" data-cy="lotoHazardousPointDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-lotoHazardousPoint-heading">{{ t$('ocmmsApp.lotoHazardousPoint.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-lotoHazardousPoint"
            data-cy="entityConfirmDeleteButton"
            @click="removeLotoHazardousPoint"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="lotoHazardousPoints?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./loto-hazardous-point.component.ts"></script>
