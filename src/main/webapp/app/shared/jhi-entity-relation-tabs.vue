<template>
  <section v-if="tabs.length > 0" class="entity-relation-tabs mt-4" aria-live="polite">
    <b-tabs v-model="activeTab" content-class="mt-3" lazy>
      <b-tab v-for="tab in tabs" :key="tab.key" :title="tab.label">
        <div v-if="tab.rows.length === 0" class="alert alert-light border">
          {{ emptyLabel }}
        </div>
        <div v-else class="table-responsive">
          <table class="table table-sm table-striped" :aria-label="tab.label">
            <thead>
              <tr>
                <th v-for="column in tab.columns" :key="column.key" scope="col">{{ column.label }}</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="row in tab.rows" :key="String(row.id ?? row.key)">
                <td v-for="column in tab.columns" :key="column.key">{{ valueFor(row, column) }}</td>
              </tr>
            </tbody>
          </table>
        </div>
      </b-tab>
    </b-tabs>
  </section>
</template>

<script setup lang="ts">
import { ref, watch } from 'vue';

export interface EntityRelationColumn {
  key: string;
  label: string;
}

export interface EntityRelationTab {
  key: string;
  label: string;
  columns: EntityRelationColumn[];
  rows: Array<Record<string, unknown>>;
}

const props = defineProps<{
  tabs: EntityRelationTab[];
  emptyLabel: string;
}>();

const activeTab = ref(0);

watch(
  () => props.tabs.length,
  length => {
    if (activeTab.value >= length) {
      activeTab.value = 0;
    }
  },
);

const valueFor = (row: Record<string, unknown>, column: EntityRelationColumn): string => {
  const value = row[column.key];
  return value === null || value === undefined ? '' : String(value);
};
</script>
