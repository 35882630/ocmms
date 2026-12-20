<template>
  <div>
    <h2 id="page-heading" data-cy="ShortMessageHeading">
      <span id="short-message">{{ t$('ocmmsApp.shortMessage.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.shortMessage.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ShortMessageCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-short-message"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.shortMessage.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && shortMessages?.length === 0">
      <span>{{ t$('ocmmsApp.shortMessage.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="shortMessages?.length > 0">
      <table class="table table-striped" aria-describedby="shortMessages">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="id"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('message')">
              <span>{{ t$('ocmmsApp.shortMessage.message') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="message"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('messageType')">
              <span>{{ t$('ocmmsApp.shortMessage.messageType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="messageType"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('enabled')">
              <span>{{ t$('ocmmsApp.shortMessage.enabled') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="enabled"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('startDay')">
              <span>{{ t$('ocmmsApp.shortMessage.startDay') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="startDay"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('endDate')">
              <span>{{ t$('ocmmsApp.shortMessage.endDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="endDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('ocmmsApp.shortMessage.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="memo"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('ocmmsApp.shortMessage.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('ocmmsApp.shortMessage.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="createdDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('ocmmsApp.shortMessage.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedBy"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('ocmmsApp.shortMessage.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="lastModifiedDate"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('submitter.fullName')">
              <span>{{ t$('ocmmsApp.shortMessage.submitter') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="submitter.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('approver.fullName')">
              <span>{{ t$('ocmmsApp.shortMessage.approver') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" field-name="approver.fullName"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="shortMessage in shortMessages" :key="shortMessage.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ShortMessageView', params: { shortMessageId: shortMessage.id } }">{{
                shortMessage.id
              }}</router-link>
            </td>
            <td>{{ shortMessage.message }}</td>
            <td>{{ t$('ocmmsApp.MessageType.' + shortMessage.messageType) }}</td>
            <td>{{ shortMessage.enabled }}</td>
            <td>{{ formatDateShort(shortMessage.startDay) || '' }}</td>
            <td>{{ formatDateShort(shortMessage.endDate) || '' }}</td>
            <td>{{ shortMessage.memo }}</td>
            <td>{{ shortMessage.createdBy }}</td>
            <td>{{ formatDateShort(shortMessage.createdDate) || '' }}</td>
            <td>{{ shortMessage.lastModifiedBy }}</td>
            <td>{{ formatDateShort(shortMessage.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="shortMessage.submitter">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: shortMessage.submitter.id } }">{{
                  shortMessage.submitter.fullName
                }}</router-link>
              </div>
            </td>
            <td>
              <div v-if="shortMessage.approver">
                <router-link :to="{ name: 'OrganizationMemberView', params: { organizationMemberId: shortMessage.approver.id } }">{{
                  shortMessage.approver.fullName
                }}</router-link>
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'ShortMessageView', params: { shortMessageId: shortMessage.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'ShortMessageEdit', params: { shortMessageId: shortMessage.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(shortMessage)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.shortMessage.delete.question" data-cy="shortMessageDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-shortMessage-heading">{{ t$('ocmmsApp.shortMessage.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-shortMessage"
            data-cy="entityConfirmDeleteButton"
            @click="removeShortMessage"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="shortMessages?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./short-message.component.ts"></script>
