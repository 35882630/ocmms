<template>
  <div>
    <h2 id="page-heading" data-cy="MaintenanceConditionRuleHeading">
      <span id="maintenance-condition-rule">{{ t$('ocmmsApp.maintenanceConditionRule.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('ocmmsApp.maintenanceConditionRule.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'MaintenanceConditionRuleCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-maintenance-condition-rule"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('ocmmsApp.maintenanceConditionRule.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && maintenanceConditionRules?.length === 0">
      <span>{{ t$('ocmmsApp.maintenanceConditionRule.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="maintenanceConditionRules?.length > 0">
      <table class="table table-striped" aria-describedby="maintenanceConditionRules">
        <thead>
          <tr>
            <th scope="col">
              <span>{{ t$('global.field.id') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceConditionRule.ruleCode') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceConditionRule.name') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceConditionRule.monitoredParameter') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceConditionRule.comparisonOperator') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceConditionRule.thresholdValue') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceConditionRule.upperThresholdValue') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceConditionRule.persistenceMinutes') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceConditionRule.enabled') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceConditionRule.memo') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceConditionRule.createdBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceConditionRule.createdDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceConditionRule.lastModifiedBy') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceConditionRule.lastModifiedDate') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceConditionRule.standard') }}</span>
            </th>
            <th scope="col">
              <span>{{ t$('ocmmsApp.maintenanceConditionRule.otTagConfiguration') }}</span>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="maintenanceConditionRule in maintenanceConditionRules" :key="maintenanceConditionRule.id" data-cy="entityTable">
            <td>
              <router-link
                :to="{ name: 'MaintenanceConditionRuleView', params: { maintenanceConditionRuleId: maintenanceConditionRule.id } }"
                >{{ maintenanceConditionRule.id }}</router-link
              >
            </td>
            <td>{{ maintenanceConditionRule.ruleCode }}</td>
            <td>{{ maintenanceConditionRule.name }}</td>
            <td>{{ maintenanceConditionRule.monitoredParameter }}</td>
            <td>{{ t$('ocmmsApp.ConditionComparisonOperator.' + maintenanceConditionRule.comparisonOperator) }}</td>
            <td>{{ maintenanceConditionRule.thresholdValue }}</td>
            <td>{{ maintenanceConditionRule.upperThresholdValue }}</td>
            <td>{{ maintenanceConditionRule.persistenceMinutes }}</td>
            <td>{{ maintenanceConditionRule.enabled }}</td>
            <td>{{ maintenanceConditionRule.memo }}</td>
            <td>{{ maintenanceConditionRule.createdBy }}</td>
            <td>{{ formatDateShort(maintenanceConditionRule.createdDate) || '' }}</td>
            <td>{{ maintenanceConditionRule.lastModifiedBy }}</td>
            <td>{{ formatDateShort(maintenanceConditionRule.lastModifiedDate) || '' }}</td>
            <td>
              <div v-if="maintenanceConditionRule.standard">
                <router-link
                  :to="{ name: 'MaintenanceStandardView', params: { maintenanceStandardId: maintenanceConditionRule.standard.id } }"
                  >{{ maintenanceConditionRule.standard.standardCode }}</router-link
                >
              </div>
            </td>
            <td>
              <div v-if="maintenanceConditionRule.otTagConfiguration">
                <router-link
                  :to="{ name: 'OtTagConfigurationView', params: { otTagConfigurationId: maintenanceConditionRule.otTagConfiguration.id } }"
                  >{{ maintenanceConditionRule.otTagConfiguration.tagName }}</router-link
                >
              </div>
            </td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'MaintenanceConditionRuleView', params: { maintenanceConditionRuleId: maintenanceConditionRule.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'MaintenanceConditionRuleEdit', params: { maintenanceConditionRuleId: maintenanceConditionRule.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button @click="prepareRemove(maintenanceConditionRule)" variant="danger" class="btn btn-sm" data-cy="entityDeleteButton">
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
        <span id="ocmmsApp.maintenanceConditionRule.delete.question" data-cy="maintenanceConditionRuleDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-maintenanceConditionRule-heading">
          {{ t$('ocmmsApp.maintenanceConditionRule.delete.question', { id: removeId }) }}
        </p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-maintenanceConditionRule"
            data-cy="entityConfirmDeleteButton"
            @click="removeMaintenanceConditionRule"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
  </div>
</template>

<script lang="ts" src="./maintenance-condition-rule.component.ts"></script>
