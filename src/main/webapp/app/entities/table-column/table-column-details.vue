<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="tableColumn">
        <h2 class="jh-entity-heading" data-cy="tableColumnDetailsHeading">
          <span>{{ t$('ocmmsApp.tableColumn.detail.title') }}</span> {{ tableColumn.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.tableColumn.entityRoute') }}</span>
          </dt>
          <dd>
            <span>{{ tableColumn.entityRoute }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.tableColumn.tableName') }}</span>
          </dt>
          <dd>
            <span>{{ tableColumn.tableName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.tableColumn.fieldName') }}</span>
          </dt>
          <dd>
            <span>{{ tableColumn.fieldName }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.tableColumn.displayField') }}</span>
          </dt>
          <dd>
            <span>{{ tableColumn.displayField }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.tableColumn.sortField') }}</span>
          </dt>
          <dd>
            <span>{{ tableColumn.sortField }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.tableColumn.labelKey') }}</span>
          </dt>
          <dd>
            <span>{{ tableColumn.labelKey }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.tableColumn.sortable') }}</span>
          </dt>
          <dd>
            <span>{{ tableColumn.sortable }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.tableColumn.defaultVisible') }}</span>
          </dt>
          <dd>
            <span>{{ tableColumn.defaultVisible }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.tableColumn.width') }}</span>
          </dt>
          <dd>
            <span>{{ tableColumn.width }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.tableColumn.displayOrder') }}</span>
          </dt>
          <dd>
            <span>{{ tableColumn.displayOrder }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.tableColumn.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ tableColumn.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.tableColumn.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="tableColumn.createdDate">{{ formatDateLong(tableColumn.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.tableColumn.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ tableColumn.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.tableColumn.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="tableColumn.lastModifiedDate">{{ formatDateLong(tableColumn.lastModifiedDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="tableColumn.id"
          :to="{ name: 'TableColumnEdit', params: { tableColumnId: tableColumn.id } }"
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

<script lang="ts" src="./table-column-details.component.ts"></script>
