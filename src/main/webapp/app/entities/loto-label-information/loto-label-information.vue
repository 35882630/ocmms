<template>
  <div>
    <h2 id="page-heading" data-cy="LotoLabelInformationHeading">
      <span id="loto-label-information">{{ t$('ocmmsApp.lotoLabelInformation.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.lotoLabelInformation.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'LotoLabelInformationCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-loto-label-information"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.lotoLabelInformation.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && lotoLabelInformations?.length === 0">
      <span>{{ t$('ocmmsApp.lotoLabelInformation.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="lotoLabelInformations?.length > 0">
      <table class="table table-striped" aria-describedby="lotoLabelInformations">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('barContent')">
              <span>{{ t$('ocmmsApp.lotoLabelInformation.barContent') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="barContent"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lotoTag')">
              <span>{{ t$('ocmmsApp.lotoLabelInformation.lotoTag') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lotoTag"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('nextReviewDate')">
              <span>{{ t$('ocmmsApp.lotoLabelInformation.nextReviewDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="nextReviewDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('note')">
              <span>{{ t$('ocmmsApp.lotoLabelInformation.note') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="note"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('deviceDescription')">
              <span>{{ t$('ocmmsApp.lotoLabelInformation.deviceDescription') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="deviceDescription"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('location')">
              <span>{{ t$('ocmmsApp.lotoLabelInformation.location') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="location"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.lotoLabelInformation.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('status')">
              <span>{{ t$('ocmmsApp.lotoLabelInformation.status') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="status"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('developedDate')">
              <span>{{ t$('ocmmsApp.lotoLabelInformation.developedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="developedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('reviewedDate')">
              <span>{{ t$('ocmmsApp.lotoLabelInformation.reviewedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="reviewedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('processComment')">
              <span>{{ t$('ocmmsApp.lotoLabelInformation.processComment') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="processComment"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('releasedDate')">
              <span>{{ t$('ocmmsApp.lotoLabelInformation.releasedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="releasedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('version')">
              <span>{{ t$('ocmmsApp.lotoLabelInformation.version') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="version"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.lotoLabelInformation.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.lotoLabelInformation.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.lotoLabelInformation.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.lotoLabelInformation.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('developedBy.fullName')">
              <span>{{ t$('ocmmsApp.lotoLabelInformation.developedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="developedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('reviewedBy.fullName')">
              <span>{{ t$('ocmmsApp.lotoLabelInformation.reviewedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="reviewedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('releasedBy.fullName')">
              <span>{{ t$('ocmmsApp.lotoLabelInformation.releasedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="releasedBy.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lotoGeneralInformation.title')">
              <span>{{ t$('ocmmsApp.lotoLabelInformation.lotoGeneralInformation') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                field-name="lotoGeneralInformation.title"
              ></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="lotoLabelInformation in lotoLabelInformations" :key="lotoLabelInformation.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'LotoLabelInformationView', params: { lotoLabelInformationId: lotoLabelInformation.id } }">{{
                lotoLabelInformation.id
              }}</router-link>
            </td>
            <td>{{ lotoLabelInformation.barContent }}</td>
            <td>{{ lotoLabelInformation.lotoTag }}</td>
            <td>{{ lotoLabelInformation.nextReviewDate }}</td>
            <td>{{ lotoLabelInformation.note }}</td>
            <td>{{ lotoLabelInformation.deviceDescription }}</td>
            <td>{{ lotoLabelInformation.location }}</td>
            <td>{{ lotoLabelInformation.memo }}</td>
            <td>{{ t$('ocmmsApp.LotoStatus.' + lotoLabelInformation.status) }}</td>
            <td>{{ formatDateShort(lotoLabelInformation.developedDate) || '' }}</td>
            <td>{{ formatDateShort(lotoLabelInformation.reviewedDate) || '' }}</td>
            <td>{{ lotoLabelInformation.processComment }}</td>
            <td>{{ formatDateShort(lotoLabelInformation.releasedDate) || '' }}</td>
            <td>{{ lotoLabelInformation.version }}</td>
            <td>{{ lotoLabelInformation.createdBy }}</td>
            <td>{{ formatDateShort(lotoLabelInformation.createdDate) || '' }}</td>
            <td>{{ lotoLabelInformation.lastModifiedBy }}</td>
            <td>{{ formatDateShort(lotoLabelInformation.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="lotoLabelInformation.developedBy">
                <router-link
                  :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: lotoLabelInformation.developedBy.id } }"
                  >{{ lotoLabelInformation.developedBy.fullName }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="lotoLabelInformation.reviewedBy">
                <router-link
                  :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: lotoLabelInformation.reviewedBy.id } }"
                  >{{ lotoLabelInformation.reviewedBy.fullName }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="lotoLabelInformation.releasedBy">
                <router-link
                  :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: lotoLabelInformation.releasedBy.id } }"
                  >{{ lotoLabelInformation.releasedBy.fullName }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="lotoLabelInformation.lotoGeneralInformation">
                <router-link
                  :to="{
                    name: 'LotoGeneralInformationView',
                    params: { lotoGeneralInformationId: lotoLabelInformation.lotoGeneralInformation.id },
                  }"
                  >{{ lotoLabelInformation.lotoGeneralInformation.title }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'LotoLabelInformationView', params: { lotoLabelInformationId: lotoLabelInformation.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'LotoLabelInformationEdit', params: { lotoLabelInformationId: lotoLabelInformation.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(lotoLabelInformation)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.lotoLabelInformation.delete.question" data-cy="lotoLabelInformationDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-lotoLabelInformation-heading">{{ t$('ocmmsApp.lotoLabelInformation.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-lotoLabelInformation"
            data-cy="entityConfirmDeleteButton"
            @click="removeLotoLabelInformation"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="lotoLabelInformations?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./loto-label-information.component.ts"></script>
