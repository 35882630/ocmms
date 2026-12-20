<template>
  <section class="entity-directory" :aria-label="t('global.menu.entities.drawerTitle')">
    <div class="entity-directory__toolbar">
      <label class="visually-hidden" for="entity-directory-search">{{ t('global.menu.entities.search') }}</label>
      <input
        id="entity-directory-search"
        v-model.trim="search"
        class="form-control"
        type="search"
        :placeholder="t('global.menu.entities.search')"
      />
      <span class="entity-directory__count" aria-live="polite">
        {{ t('global.menu.entities.resultCount', { count: search ? searchResults.length : visibleEntries.length }) }}
      </span>
    </div>

    <nav
      v-if="!search && mobileLevel !== 'groups'"
      class="entity-directory__mobile-path"
      :aria-label="t('global.menu.entities.breadcrumbLabel')"
    >
      <button type="button" @click="mobileLevel = 'groups'">{{ t(activeGroupInfo.labelKey) }}</button>
      <template v-if="mobileLevel === 'items'">
        <span aria-hidden="true">/</span>
        <button type="button" @click="mobileLevel = 'subgroups'">{{ t(activeSubgroupInfo.labelKey) }}</button>
      </template>
    </nav>

    <div class="entity-directory__layout">
      <nav
        class="entity-directory__panel entity-directory__groups"
        :class="{ 'is-mobile-active': mobileLevel === 'groups' }"
        :aria-label="t('global.menu.entities.groupsLabel')"
      >
        <h2>{{ t('global.menu.entities.groupsLabel') }}</h2>
        <button
          v-for="group in visibleGroups"
          :key="group.code"
          type="button"
          class="entity-directory__choice"
          :aria-pressed="activeGroup === group.code"
          @click="selectGroup(group.code)"
        >
          <span>{{ t(group.labelKey) }}</span>
          <span class="entity-directory__count">{{ entriesForGroup(group.code).length }}</span>
        </button>
      </nav>

      <nav
        class="entity-directory__panel"
        :class="{ 'is-mobile-active': mobileLevel === 'subgroups' }"
        :aria-label="t('global.menu.entities.subgroupsLabel')"
      >
        <h2>{{ t('global.menu.entities.subgroupsLabel') }}</h2>
        <button
          v-for="subgroup in activeSubgroups"
          :key="subgroup.code"
          type="button"
          class="entity-directory__choice"
          :aria-pressed="activeSubgroup === subgroup.code"
          @click="selectSubgroup(subgroup.code)"
        >
          <span>{{ t(subgroup.labelKey) }}</span>
          <span class="entity-directory__count">{{ entriesForSubgroup(subgroup.code).length }}</span>
        </button>
      </nav>

      <nav
        class="entity-directory__panel entity-directory__entries"
        :class="{ 'is-mobile-active': mobileLevel === 'items' }"
        :aria-label="t('global.menu.entities.itemsLabel')"
      >
        <h2>{{ search ? t('global.menu.entities.searchResults') : t('global.menu.entities.itemsLabel') }}</h2>
        <template v-for="entry in visibleEntries" :key="entry.path">
          <a
            v-if="entry.newWindow"
            :href="entry.path"
            target="_blank"
            rel="noopener noreferrer"
            class="entity-directory__link"
            @click="emit('select')"
          >
            <span>{{ t(entry.labelKey) }}</span>
            <small v-if="search">{{ t(groupFor(entry).labelKey) }} / {{ t(subgroupFor(entry).labelKey) }}</small>
          </a>
          <router-link v-else :to="entry.path" class="entity-directory__link" @click="emit('select')">
            <span>{{ t(entry.labelKey) }}</span>
            <small v-if="search">{{ t(groupFor(entry).labelKey) }} / {{ t(subgroupFor(entry).labelKey) }}</small>
          </router-link>
        </template>
        <p v-if="visibleEntries.length === 0" class="entity-directory__empty">{{ t('global.menu.entities.noResults') }}</p>
      </nav>
    </div>
  </section>
</template>

<script setup lang="ts">
import { computed, ref, watch } from 'vue';
import { useI18n } from 'vue-i18n';

import { type EntityMenuConfiguration, type EntityMenuEntry, type EntityMenuGroup, type EntityMenuSubgroup } from './entity-menu-data';

const props = defineProps<{ configuration: EntityMenuConfiguration; entries: EntityMenuEntry[] }>();
const emit = defineEmits<{ select: [] }>();
const { t } = useI18n();
const search = ref('');
const activeGroup = ref('');
const activeSubgroup = ref('');
const mobileLevel = ref<'groups' | 'subgroups' | 'items'>('groups');
const query = computed(() => search.value.toLocaleLowerCase());
const visibleGroups = computed(() => props.configuration.groups.filter(group => entriesForGroup(group.code).length > 0));
const activeSubgroups = computed(() =>
  props.configuration.subgroups.filter(
    subgroup => subgroup.groupCode === activeGroup.value && entriesForSubgroup(subgroup.code).length > 0,
  ),
);
const searchResults = computed(() => props.entries.filter(entry => t(entry.labelKey).toLocaleLowerCase().includes(query.value)));
const visibleEntries = computed(() =>
  search.value
    ? searchResults.value
    : props.entries.filter(entry => entry.groupCode === activeGroup.value && entry.subgroupCode === activeSubgroup.value),
);
const activeGroupInfo = computed(() => props.configuration.groups.find(group => group.code === activeGroup.value) ?? emptyGroup);
const activeSubgroupInfo = computed(
  () => props.configuration.subgroups.find(subgroup => subgroup.code === activeSubgroup.value) ?? emptySubgroup,
);

const emptyGroup: EntityMenuGroup = { id: 0, code: '', labelKey: '', authorities: '', displayOrder: 0, active: false };
const emptySubgroup: EntityMenuSubgroup = {
  id: 0,
  code: '',
  groupId: 0,
  groupCode: '',
  labelKey: '',
  authorities: '',
  displayOrder: 0,
  active: false,
};

watch(
  () => [props.configuration, props.entries],
  () => {
    const groupsWithEntries = props.configuration.groups.filter(group => props.entries.some(entry => entry.groupCode === group.code));
    if (!groupsWithEntries.some(group => group.code === activeGroup.value) && groupsWithEntries[0]) {
      activeGroup.value = groupsWithEntries[0].code;
    }

    const subgroupsWithEntries = props.configuration.subgroups.filter(
      subgroup => subgroup.groupCode === activeGroup.value && props.entries.some(entry => entry.subgroupCode === subgroup.code),
    );
    if (!subgroupsWithEntries.some(subgroup => subgroup.code === activeSubgroup.value) && subgroupsWithEntries[0]) {
      activeSubgroup.value = subgroupsWithEntries[0].code;
    }
  },
  { immediate: true },
);

watch(search, value => {
  mobileLevel.value = value ? 'items' : 'groups';
});

function entriesForGroup(groupCode: string): EntityMenuEntry[] {
  return props.entries.filter(entry => entry.groupCode === groupCode);
}

function entriesForSubgroup(subgroupCode: string): EntityMenuEntry[] {
  return props.entries.filter(entry => entry.subgroupCode === subgroupCode);
}

function selectGroup(groupCode: string): void {
  activeGroup.value = groupCode;
  const firstSubgroup = props.configuration.subgroups.find(
    subgroup => subgroup.groupCode === groupCode && entriesForSubgroup(subgroup.code).length > 0,
  );
  if (firstSubgroup) {
    activeSubgroup.value = firstSubgroup.code;
  }
  mobileLevel.value = 'subgroups';
}

function selectSubgroup(subgroupCode: string): void {
  activeSubgroup.value = subgroupCode;
  mobileLevel.value = 'items';
}

function groupFor(entry: EntityMenuEntry): EntityMenuGroup {
  return props.configuration.groups.find(group => group.code === entry.groupCode) ?? emptyGroup;
}

function subgroupFor(entry: EntityMenuEntry): EntityMenuSubgroup {
  return props.configuration.subgroups.find(subgroup => subgroup.code === entry.subgroupCode) ?? emptySubgroup;
}
</script>

<style scoped>
.entity-directory {
  min-height: 100%;
  padding: 1.25rem;
}

.entity-directory__toolbar {
  display: flex;
  align-items: center;
  gap: 1rem;
  margin-bottom: 1rem;
}

.entity-directory__count {
  flex: 0 0 auto;
  color: var(--bs-secondary-color);
  font-size: 0.875rem;
  font-variant-numeric: tabular-nums;
}

.entity-directory__empty {
  margin: 1rem 0;
  color: var(--bs-secondary-color);
}

.entity-directory__mobile-path {
  display: none;
}

.entity-directory__layout {
  display: grid;
  grid-template-columns: minmax(12rem, 0.85fr) minmax(13rem, 1fr) minmax(19rem, 1.45fr);
  min-height: min(68dvh, 42rem);
  border: 1px solid var(--bs-border-color);
  border-radius: var(--bs-border-radius-lg);
}

.entity-directory__panel {
  display: flex;
  min-width: 0;
  flex-direction: column;
  gap: 0.25rem;
  padding: 1rem;
  overflow: auto;
}

.entity-directory__panel + .entity-directory__panel {
  border-left: 1px solid var(--bs-border-color);
}

.entity-directory__panel h2 {
  margin: 0 0 0.5rem;
  color: var(--bs-secondary-color);
  font-size: 0.875rem;
  font-weight: 600;
}

.entity-directory__choice {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 0.5rem;
  min-height: 2.75rem;
  padding: 0.5rem 0.625rem;
  border: 0;
  border-radius: var(--bs-border-radius);
  background: transparent;
  color: var(--bs-body-color);
  text-align: left;
}

.entity-directory__choice[aria-pressed='true'] {
  background: var(--bs-tertiary-bg);
  color: var(--bs-emphasis-color);
  font-weight: 600;
}

.entity-directory__choice:hover,
.entity-directory__link:hover {
  background: var(--bs-tertiary-bg);
}

.entity-directory__choice:active,
.entity-directory__link:active {
  background: var(--bs-secondary-bg);
}

.entity-directory__link {
  display: flex;
  min-width: 0;
  min-height: 2.75rem;
  flex-direction: column;
  justify-content: center;
  padding: 0.5rem 0.625rem;
  border-radius: var(--bs-border-radius);
  color: var(--bs-link-color);
  overflow-wrap: anywhere;
  text-underline-offset: 0.15em;
}

.entity-directory__link small {
  color: var(--bs-secondary-color);
}

@media (max-width: 767.98px) {
  .entity-directory__layout {
    grid-template-columns: minmax(0, 1fr);
    min-height: 0;
    border: 0;
    border-radius: 0;
  }

  .entity-directory__panel {
    display: none;
    max-height: none;
    padding: 0.75rem 0;
    overflow: visible;
  }

  .entity-directory__panel.is-mobile-active {
    display: flex;
  }

  .entity-directory__mobile-path {
    display: flex;
    align-items: center;
    flex-wrap: wrap;
    gap: 0.5rem;
    min-height: 2.75rem;
    margin-bottom: 0.75rem;
    color: var(--bs-secondary-color);
  }

  .entity-directory__mobile-path button {
    min-height: 2.75rem;
    padding: 0.375rem 0.5rem;
    border: 0;
    border-radius: var(--bs-border-radius);
    background: transparent;
    color: var(--bs-link-color);
    text-decoration: underline;
    text-underline-offset: 0.15em;
  }

  .entity-directory__panel + .entity-directory__panel {
    border-top: 1px solid var(--bs-border-color);
    border-left: 0;
  }

  .entity-directory__entries {
    max-height: none;
  }
}

@media (max-width: 575.98px) {
  .entity-directory {
    padding: 1rem;
  }

  .entity-directory__toolbar {
    align-items: stretch;
    flex-direction: column;
    gap: 0.5rem;
  }
}
</style>
