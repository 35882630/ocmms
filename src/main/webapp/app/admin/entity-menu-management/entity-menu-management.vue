<template>
  <div>
    <h2 class="d-flex align-items-center justify-content-between">
      <span>{{ t$('global.entityMenuManagement.title') }}</span>
      <button class="btn btn-info" type="button" :disabled="isLoading" @click="loadConfiguration">
        <font-awesome-icon icon="sync" :spin="isLoading" />
        {{ t$('global.entityMenuManagement.refresh') }}
      </button>
    </h2>

    <div class="btn-group mb-3" role="tablist" :aria-label="t$('global.entityMenuManagement.title')">
      <button
        v-for="tab in tabs"
        :key="tab.id"
        class="btn"
        :class="activeTab === tab.id ? 'btn-primary' : 'btn-outline-primary'"
        type="button"
        role="tab"
        :aria-selected="activeTab === tab.id"
        @click="activeTab = tab.id"
      >
        {{ t$(tab.label) }}
      </button>
    </div>

    <section v-if="activeTab === 'groups'">
      <form class="card card-body mb-3" @submit.prevent="saveGroup">
        <div class="row g-3">
          <div class="col-md-4">
            <label class="form-label" for="menu-group-code">{{ t$('global.entityMenuManagement.code') }}</label>
            <input id="menu-group-code" v-model.trim="groupForm.code" class="form-control" maxlength="50" required />
          </div>
          <div class="col-md-4">
            <label class="form-label" for="menu-group-label">{{ t$('global.entityMenuManagement.labelKey') }}</label>
            <input id="menu-group-label" v-model.trim="groupForm.labelKey" class="form-control" maxlength="200" required />
          </div>
          <div class="col-md-4">
            <label class="form-label" for="menu-group-authorities">{{ t$('global.entityMenuManagement.authorities') }}</label>
            <input
              id="menu-group-authorities"
              v-model.trim="groupForm.authorities"
              class="form-control"
              :placeholder="t$('global.entityMenuManagement.authoritiesHint')"
              maxlength="2000"
            />
          </div>
          <div class="col-md-3">
            <label class="form-label" for="menu-group-order">{{ t$('global.entityMenuManagement.displayOrder') }}</label>
            <input id="menu-group-order" v-model.number="groupForm.displayOrder" class="form-control" type="number" min="0" required />
          </div>
          <div class="col-md-3 d-flex align-items-end">
            <label class="form-check">
              <input v-model="groupForm.active" class="form-check-input" type="checkbox" />
              <span class="form-check-label">{{ t$('global.entityMenuManagement.active') }}</span>
            </label>
          </div>
        </div>
        <div class="mt-3 d-flex gap-2">
          <button class="btn btn-primary" type="submit" :disabled="isSaving">{{ t$('entity.action.save') }}</button>
          <button class="btn btn-secondary" type="button" @click="resetGroup">{{ t$('entity.action.cancel') }}</button>
          <button v-if="groupForm.id !== null" class="btn btn-outline-secondary" type="button" @click="resetGroup">
            {{ t$('global.entityMenuManagement.create') }}
          </button>
        </div>
      </form>

      <div class="table-responsive">
        <table class="table table-striped">
          <thead>
            <tr>
              <th>{{ t$('global.entityMenuManagement.code') }}</th>
              <th>{{ t$('global.entityMenuManagement.labelKey') }}</th>
              <th>{{ t$('global.entityMenuManagement.authorities') }}</th>
              <th>{{ t$('global.entityMenuManagement.displayOrder') }}</th>
              <th>{{ t$('global.entityMenuManagement.active') }}</th>
              <th>{{ t$('global.entityMenuManagement.actions') }}</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="group in configuration.groups" :key="group.id">
              <td>{{ group.code }}</td>
              <td>{{ group.labelKey }}</td>
              <td>{{ group.authorities }}</td>
              <td>{{ group.displayOrder }}</td>
              <td>{{ group.active }}</td>
              <td class="text-nowrap">
                <button class="btn btn-primary btn-sm me-2" type="button" @click="editGroup(group)">
                  {{ t$('entity.action.edit') }}
                </button>
                <button class="btn btn-danger btn-sm" type="button" @click="deleteGroup(group)">
                  {{ t$('entity.action.delete') }}
                </button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </section>

    <section v-else-if="activeTab === 'subgroups'">
      <form class="card card-body mb-3" @submit.prevent="saveSubgroup">
        <div class="row g-3">
          <div class="col-md-3">
            <label class="form-label" for="menu-subgroup-parent">{{ t$('global.entityMenuManagement.group') }}</label>
            <select id="menu-subgroup-parent" v-model.number="subgroupForm.groupId" class="form-select" required>
              <option v-for="group in configuration.groups" :key="group.id" :value="group.id">{{ group.code }}</option>
            </select>
          </div>
          <div class="col-md-3">
            <label class="form-label" for="menu-subgroup-code">{{ t$('global.entityMenuManagement.code') }}</label>
            <input id="menu-subgroup-code" v-model.trim="subgroupForm.code" class="form-control" maxlength="50" required />
          </div>
          <div class="col-md-3">
            <label class="form-label" for="menu-subgroup-label">{{ t$('global.entityMenuManagement.labelKey') }}</label>
            <input id="menu-subgroup-label" v-model.trim="subgroupForm.labelKey" class="form-control" maxlength="200" required />
          </div>
          <div class="col-md-3">
            <label class="form-label" for="menu-subgroup-authorities">{{ t$('global.entityMenuManagement.authorities') }}</label>
            <input
              id="menu-subgroup-authorities"
              v-model.trim="subgroupForm.authorities"
              class="form-control"
              :placeholder="t$('global.entityMenuManagement.authoritiesHint')"
              maxlength="2000"
            />
          </div>
          <div class="col-md-3">
            <label class="form-label" for="menu-subgroup-order">{{ t$('global.entityMenuManagement.displayOrder') }}</label>
            <input
              id="menu-subgroup-order"
              v-model.number="subgroupForm.displayOrder"
              class="form-control"
              type="number"
              min="0"
              required
            />
          </div>
          <div class="col-md-3 d-flex align-items-end">
            <label class="form-check">
              <input v-model="subgroupForm.active" class="form-check-input" type="checkbox" />
              <span class="form-check-label">{{ t$('global.entityMenuManagement.active') }}</span>
            </label>
          </div>
        </div>
        <div class="mt-3 d-flex gap-2">
          <button class="btn btn-primary" type="submit" :disabled="isSaving || configuration.groups.length === 0">
            {{ t$('entity.action.save') }}
          </button>
          <button class="btn btn-secondary" type="button" @click="resetSubgroup">{{ t$('entity.action.cancel') }}</button>
          <button v-if="subgroupForm.id !== null" class="btn btn-outline-secondary" type="button" @click="resetSubgroup">
            {{ t$('global.entityMenuManagement.create') }}
          </button>
        </div>
      </form>

      <div class="table-responsive">
        <table class="table table-striped">
          <thead>
            <tr>
              <th>{{ t$('global.entityMenuManagement.group') }}</th>
              <th>{{ t$('global.entityMenuManagement.code') }}</th>
              <th>{{ t$('global.entityMenuManagement.labelKey') }}</th>
              <th>{{ t$('global.entityMenuManagement.authorities') }}</th>
              <th>{{ t$('global.entityMenuManagement.displayOrder') }}</th>
              <th>{{ t$('global.entityMenuManagement.active') }}</th>
              <th>{{ t$('global.entityMenuManagement.actions') }}</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="subgroup in configuration.subgroups" :key="subgroup.id">
              <td>{{ subgroup.groupCode }}</td>
              <td>{{ subgroup.code }}</td>
              <td>{{ subgroup.labelKey }}</td>
              <td>{{ subgroup.authorities }}</td>
              <td>{{ subgroup.displayOrder }}</td>
              <td>{{ subgroup.active }}</td>
              <td class="text-nowrap">
                <button class="btn btn-primary btn-sm me-2" type="button" @click="editSubgroup(subgroup)">
                  {{ t$('entity.action.edit') }}
                </button>
                <button class="btn btn-danger btn-sm" type="button" @click="deleteSubgroup(subgroup)">
                  {{ t$('entity.action.delete') }}
                </button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </section>

    <section v-else>
      <form class="card card-body mb-3" @submit.prevent="saveEntry">
        <div class="row g-3">
          <div class="col-md-3">
            <label class="form-label" for="menu-entry-subgroup">{{ t$('global.entityMenuManagement.subgroup') }}</label>
            <select id="menu-entry-subgroup" v-model.number="entryForm.subgroupId" class="form-select" required>
              <option v-for="subgroup in configuration.subgroups" :key="subgroup.id" :value="subgroup.id">
                {{ subgroup.groupCode }} / {{ subgroup.code }}
              </option>
            </select>
          </div>
          <div class="col-md-3">
            <label class="form-label" for="menu-entry-path">{{ t$('global.entityMenuManagement.path') }}</label>
            <input id="menu-entry-path" v-model.trim="entryForm.path" class="form-control" maxlength="256" required />
          </div>
          <div class="col-md-3">
            <label class="form-label" for="menu-entry-label">{{ t$('global.entityMenuManagement.labelKey') }}</label>
            <input id="menu-entry-label" v-model.trim="entryForm.labelKey" class="form-control" maxlength="200" required />
          </div>
          <div class="col-md-3">
            <label class="form-label" for="menu-entry-authorities">{{ t$('global.entityMenuManagement.authorities') }}</label>
            <input
              id="menu-entry-authorities"
              v-model.trim="entryForm.authorities"
              class="form-control"
              :placeholder="t$('global.entityMenuManagement.authoritiesHint')"
              maxlength="2000"
            />
          </div>
          <div class="col-md-3">
            <label class="form-label" for="menu-entry-order">{{ t$('global.entityMenuManagement.displayOrder') }}</label>
            <input id="menu-entry-order" v-model.number="entryForm.displayOrder" class="form-control" type="number" min="0" required />
          </div>
          <div class="col-md-3 d-flex align-items-end gap-3">
            <label class="form-check">
              <input v-model="entryForm.newWindow" class="form-check-input" type="checkbox" />
              <span class="form-check-label">{{ t$('global.entityMenuManagement.newWindow') }}</span>
            </label>
            <label class="form-check">
              <input v-model="entryForm.active" class="form-check-input" type="checkbox" />
              <span class="form-check-label">{{ t$('global.entityMenuManagement.active') }}</span>
            </label>
          </div>
        </div>
        <div class="mt-3 d-flex gap-2">
          <button class="btn btn-primary" type="submit" :disabled="isSaving || configuration.subgroups.length === 0">
            {{ t$('entity.action.save') }}
          </button>
          <button class="btn btn-secondary" type="button" @click="resetEntry">{{ t$('entity.action.cancel') }}</button>
          <button v-if="entryForm.id !== null" class="btn btn-outline-secondary" type="button" @click="resetEntry">
            {{ t$('global.entityMenuManagement.create') }}
          </button>
        </div>
      </form>

      <div class="table-responsive">
        <table class="table table-striped">
          <thead>
            <tr>
              <th>{{ t$('global.entityMenuManagement.path') }}</th>
              <th>{{ t$('global.entityMenuManagement.subgroup') }}</th>
              <th>{{ t$('global.entityMenuManagement.labelKey') }}</th>
              <th>{{ t$('global.entityMenuManagement.authorities') }}</th>
              <th>{{ t$('global.entityMenuManagement.displayOrder') }}</th>
              <th>{{ t$('global.entityMenuManagement.active') }}</th>
              <th>{{ t$('global.entityMenuManagement.actions') }}</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="entry in configuration.entries" :key="entry.id">
              <td>{{ entry.path }}</td>
              <td>{{ entry.groupCode }} / {{ entry.subgroupCode }}</td>
              <td>{{ entry.labelKey }}</td>
              <td>{{ entry.authorities }}</td>
              <td>{{ entry.displayOrder }}</td>
              <td>{{ entry.active }}</td>
              <td class="text-nowrap">
                <button class="btn btn-primary btn-sm me-2" type="button" @click="editEntry(entry)">
                  {{ t$('entity.action.edit') }}
                </button>
                <button class="btn btn-danger btn-sm" type="button" @click="deleteEntry(entry)">
                  {{ t$('entity.action.delete') }}
                </button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </section>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import axios from 'axios';

import { useAlertService } from '@/shared/alert/alert.service';
import {
  createEmptyEntityMenuConfiguration,
  type EntityMenuConfiguration,
  type EntityMenuEntry,
  type EntityMenuGroup,
  type EntityMenuSubgroup,
} from '@/core/jhi-navbar/entity-menu-data';
import EntityMenuService from '@/core/jhi-navbar/entity-menu.service';

const { t: translate } = useI18n();
const t$ = (key: string) => translate(key).toString();
const alertService = useAlertService();
const entityMenuService = new EntityMenuService();
const configuration = ref<EntityMenuConfiguration>(createEmptyEntityMenuConfiguration());
const isLoading = ref(false);
const isSaving = ref(false);
const activeTab = ref<'groups' | 'subgroups' | 'entries'>('groups');
const tabs = [
  { id: 'groups', label: 'global.entityMenuManagement.groups' },
  { id: 'subgroups', label: 'global.entityMenuManagement.subgroups' },
  { id: 'entries', label: 'global.entityMenuManagement.entries' },
] as const;

const groupForm = ref<EntityMenuGroup>(newGroup());
const subgroupForm = ref<EntityMenuSubgroup>(newSubgroup());
const entryForm = ref<EntityMenuEntry>(newEntry());

function newGroup(): EntityMenuGroup {
  return { id: null, code: '', labelKey: '', authorities: '', displayOrder: 0, active: true };
}

function newSubgroup(): EntityMenuSubgroup {
  return {
    id: null,
    code: '',
    groupId: configuration.value.groups[0]?.id ?? 0,
    groupCode: '',
    labelKey: '',
    authorities: '',
    displayOrder: 0,
    active: true,
  };
}

function newEntry(): EntityMenuEntry {
  const subgroup = configuration.value.subgroups[0];
  return {
    id: null,
    path: '',
    labelKey: '',
    subgroupId: subgroup?.id ?? 0,
    subgroupCode: subgroup?.code ?? '',
    groupCode: subgroup?.groupCode ?? '',
    authorities: '',
    displayOrder: 0,
    newWindow: false,
    active: true,
  };
}

async function loadConfiguration(): Promise<void> {
  isLoading.value = true;
  try {
    configuration.value = await entityMenuService.getAdminConfiguration();
    if (subgroupForm.value.id === null) {
      subgroupForm.value.groupId = configuration.value.groups[0]?.id ?? 0;
    }
    if (entryForm.value.id === null) {
      const subgroup = configuration.value.subgroups[0];
      entryForm.value.subgroupId = subgroup?.id ?? 0;
      entryForm.value.subgroupCode = subgroup?.code ?? '';
      entryForm.value.groupCode = subgroup?.groupCode ?? '';
    }
  } catch (error) {
    showError(error);
  } finally {
    isLoading.value = false;
  }
}

function showError(error: unknown): void {
  if (axios.isAxiosError(error)) {
    alertService.showHttpError(error.response ?? { status: 0 });
  } else {
    alertService.showError(error instanceof Error ? error.message : t$('global.entityMenuManagement.requestFailed'));
  }
}

async function saveGroup(): Promise<void> {
  await save(async () => entityMenuService.saveGroup(groupForm.value), resetGroup);
}

async function saveSubgroup(): Promise<void> {
  await save(async () => entityMenuService.saveSubgroup(subgroupForm.value), resetSubgroup);
}

async function saveEntry(): Promise<void> {
  await save(async () => entityMenuService.saveEntry(entryForm.value), resetEntry);
}

async function save<T>(operation: () => Promise<T>, reset: () => void): Promise<void> {
  isSaving.value = true;
  try {
    await operation();
    alertService.showSuccess(t$('global.entityMenuManagement.saved'));
    reset();
    await loadConfiguration();
  } catch (error) {
    showError(error);
  } finally {
    isSaving.value = false;
  }
}

function resetGroup(): void {
  groupForm.value = newGroup();
}

function resetSubgroup(): void {
  subgroupForm.value = newSubgroup();
}

function resetEntry(): void {
  entryForm.value = newEntry();
}

function editGroup(group: EntityMenuGroup): void {
  groupForm.value = { ...group };
}

function editSubgroup(subgroup: EntityMenuSubgroup): void {
  subgroupForm.value = { ...subgroup };
}

function editEntry(entry: EntityMenuEntry): void {
  entryForm.value = { ...entry };
}

async function deleteGroup(group: EntityMenuGroup): Promise<void> {
  const id = group.id;
  if (id !== null && window.confirm(t$('global.entityMenuManagement.confirmDelete'))) {
    await remove(() => entityMenuService.deleteGroup(id));
  }
}

async function deleteSubgroup(subgroup: EntityMenuSubgroup): Promise<void> {
  const id = subgroup.id;
  if (id !== null && window.confirm(t$('global.entityMenuManagement.confirmDelete'))) {
    await remove(() => entityMenuService.deleteSubgroup(id));
  }
}

async function deleteEntry(entry: EntityMenuEntry): Promise<void> {
  const id = entry.id;
  if (id !== null && window.confirm(t$('global.entityMenuManagement.confirmDelete'))) {
    await remove(() => entityMenuService.deleteEntry(id));
  }
}

async function remove(operation: () => Promise<void>): Promise<void> {
  try {
    await operation();
    alertService.showSuccess(t$('global.entityMenuManagement.deleted'));
    await loadConfiguration();
  } catch (error) {
    showError(error);
  }
}

onMounted(loadConfiguration);
</script>
