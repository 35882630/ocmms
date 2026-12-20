<template>
  <div>
    <h2 id="page-heading" data-cy="RewardRecognitionHeading">
      <span id="reward-recognition">{{ t$('ocmmsApp.rewardRecognition.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.rewardRecognition.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'RewardRecognitionCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-reward-recognition"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.rewardRecognition.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && rewardRecognitions?.length === 0">
      <span>{{ t$('ocmmsApp.rewardRecognition.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="rewardRecognitions?.length > 0">
      <table class="table table-striped" aria-describedby="rewardRecognitions">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('ocmmsApp.rewardRecognition.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="description"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('department')">
              <span>{{ t$('ocmmsApp.rewardRecognition.department') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="department"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('avatar')">
              <span>{{ t$('ocmmsApp.rewardRecognition.avatar') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="avatar"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('enabled')">
              <span>{{ t$('ocmmsApp.rewardRecognition.enabled') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="enabled"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.rewardRecognition.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.rewardRecognition.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.rewardRecognition.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.rewardRecognition.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.rewardRecognition.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('member.fullName')">
              <span>{{ t$('ocmmsApp.rewardRecognition.member') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="member.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('release.orgName')">
              <span>{{ t$('ocmmsApp.rewardRecognition.release') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="release.orgName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="rewardRecognition in rewardRecognitions" :key="rewardRecognition.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'RewardRecognitionView', params: { rewardRecognitionId: rewardRecognition.id } }">{{
                rewardRecognition.id
              }}</router-link>
            </td>
            <td>{{ rewardRecognition.description }}</td>
            <td>{{ rewardRecognition.department }}</td>
            <td>{{ rewardRecognition.avatar }}</td>
            <td>{{ rewardRecognition.enabled }}</td>
            <td>{{ rewardRecognition.memo }}</td>
            <td>{{ rewardRecognition.createdBy }}</td>
            <td>{{ formatDateShort(rewardRecognition.createdDate) || '' }}</td>
            <td>{{ rewardRecognition.lastModifiedBy }}</td>
            <td>{{ formatDateShort(rewardRecognition.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="rewardRecognition.member">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: rewardRecognition.member.id } }">{{
                  rewardRecognition.member.fullName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="rewardRecognition.release">
                <router-link :to="{ name: 'OrganizationView', params: { organizationId: rewardRecognition.release.id } }">{{
                  rewardRecognition.release.orgName
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'RewardRecognitionView', params: { rewardRecognitionId: rewardRecognition.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'RewardRecognitionEdit', params: { rewardRecognitionId: rewardRecognition.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(rewardRecognition)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.rewardRecognition.delete.question" data-cy="rewardRecognitionDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-rewardRecognition-heading">{{ t$('ocmmsApp.rewardRecognition.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-rewardRecognition"
            data-cy="entityConfirmDeleteButton"
            @click="removeRewardRecognition"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="rewardRecognitions?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./reward-recognition.component.ts"></script>
