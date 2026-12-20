<template>
  <div>
    <h2>{{ t$('global.translationManagement.title') }}</h2>
    <p>{{ t$('global.translationManagement.hint') }}</p>
    <form class="card card-body mb-3" @submit.prevent="save">
      <label for="translation-key" class="form-label">Key</label>
      <input
        id="translation-key"
        v-model.trim="form.key"
        class="form-control mb-2"
        maxlength="200"
        pattern="[A-Za-z0-9_-]+(\.[A-Za-z0-9_-]+)*"
        required
      />
      <label for="translation-zh" class="form-label">中文</label>
      <textarea id="translation-zh" v-model="form.zh" class="form-control mb-2" maxlength="4000" />
      <label for="translation-en" class="form-label">English</label>
      <textarea id="translation-en" v-model="form.en" class="form-control mb-2" maxlength="4000" />
      <div class="d-flex gap-2">
        <button type="submit" class="btn btn-primary" :disabled="busy">{{ t$('entity.action.save') }}</button>
        <button type="button" class="btn btn-secondary" @click="reset">{{ t$('entity.action.cancel') }}</button>
      </div>
    </form>
    <label for="translation-search" class="form-label">{{ t$('global.translationManagement.search') }}</label>
    <input id="translation-search" v-model="search" class="form-control mb-3" type="search" />
    <div class="table-responsive">
      <table class="table table-striped">
        <thead>
          <tr>
            <th>Key</th>
            <th>中文</th>
            <th>English</th>
            <th>{{ t$('global.translationManagement.actions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="entry in visibleEntries" :key="entry.key">
            <td>{{ entry.key }}</td>
            <td>{{ entry.zh }}</td>
            <td>{{ entry.en }}</td>
            <td class="text-nowrap">
              <button type="button" class="btn btn-primary btn-sm me-2" @click="form = { ...entry }">{{ t$('entity.action.edit') }}</button>
              <button
                v-if="overrides.has(entry.key)"
                type="button"
                class="btn btn-danger btn-sm"
                :disabled="busy"
                @click="remove(entry.key)"
              >
                {{ t$('global.translationManagement.restore') }}
              </button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
    <div class="d-flex align-items-center gap-2">
      <button type="button" class="btn btn-outline-secondary" :disabled="page === 0" @click="page--">
        {{ t$('global.translationManagement.previous') }}
      </button>
      <span>{{ page + 1 }} / {{ pageCount }}</span>
      <button type="button" class="btn btn-outline-secondary" :disabled="page + 1 >= pageCount" @click="page++">
        {{ t$('global.translationManagement.next') }}
      </button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { computed, inject, onMounted, ref, watch } from 'vue';
import { useI18n } from 'vue-i18n';
import axios from 'axios';
import type TranslationService from '@/locale/translation.service';
import type { TranslationConfiguration } from '@/locale/translation.service';
import { useAlertService } from '@/shared/alert/alert.service';

const { t: translate } = useI18n();
const t$ = (key: string) => translate(key).toString();
const alerts = useAlertService();
const translationService = inject<TranslationService>('translationService');
if (!translationService) throw new Error('Translation service is unavailable');
const form = ref<TranslationConfiguration>({ key: '', zh: '', en: '' });
const entries = ref<TranslationConfiguration[]>([]);
const overrides = ref(new Set<string>());
const search = ref('');
const page = ref(0);
const busy = ref(false);
const filtered = computed(() => {
  const query = search.value.toLowerCase();
  return entries.value.filter(entry => [entry.key, entry.zh, entry.en].some(value => value?.toLowerCase().includes(query)));
});
const pageCount = computed(() => Math.max(1, Math.ceil(filtered.value.length / 50)));
const visibleEntries = computed(() => filtered.value.slice(page.value * 50, (page.value + 1) * 50));
watch(search, () => {
  page.value = 0;
});

function flatten(source: Record<string, unknown>, prefix = '', result: Record<string, string> = {}): Record<string, string> {
  for (const [key, value] of Object.entries(source)) {
    const path = prefix ? `${prefix}.${key}` : key;
    if (typeof value === 'string') result[path] = value;
    else if (value && typeof value === 'object' && !Array.isArray(value)) flatten(value as Record<string, unknown>, path, result);
  }
  return result;
}

function showError(error: unknown) {
  if (axios.isAxiosError(error)) alerts.showHttpError(error.response ?? { status: 0 });
  else alerts.showError(error instanceof Error ? error.message : t$('global.translationManagement.failed'));
}

async function load() {
  const [zhModule, enModule, response] = await Promise.all([
    import('../../../i18n/zh-cn/zh-cn.js'),
    import('../../../i18n/en/en.js'),
    axios.get<TranslationConfiguration[]>('api/i18n/config'),
  ]);
  const zh = flatten(zhModule.default);
  const en = flatten(enModule.default);
  const all = new Map<string, TranslationConfiguration>();
  for (const key of new Set([...Object.keys(zh), ...Object.keys(en)])) {
    all.set(key, { key, zh: zh[key] ?? '', en: en[key] ?? '' });
  }
  for (const entry of response.data) all.set(entry.key, entry);
  overrides.value = new Set(response.data.map(entry => entry.key));
  entries.value = [...all.values()].sort((a, b) => a.key.localeCompare(b.key));
}

function reset() {
  form.value = { key: '', zh: '', en: '' };
}

async function save() {
  const key = form.value.key;
  if (
    !entries.value.some(entry => entry.key === key) &&
    entries.value.some(entry => entry.key.startsWith(`${key}.`) || key.startsWith(`${entry.key}.`))
  ) {
    alerts.showError(t$('global.translationManagement.conflict'));
    return;
  }
  busy.value = true;
  try {
    const response = await axios.put('api/admin/i18n/config', form.value);
    if (!response) throw new Error(t$('global.translationManagement.failed'));
    reset();
    await load();
    await translationService.reloadTranslations();
    alerts.showSuccess(t$('global.translationManagement.saved'));
  } catch (error) {
    showError(error);
  } finally {
    busy.value = false;
  }
}

async function remove(key: string) {
  if (!window.confirm(t$('global.translationManagement.confirmRestore'))) return;
  busy.value = true;
  try {
    const response = await axios.delete('api/admin/i18n/config', { params: { key } });
    if (!response) throw new Error(t$('global.translationManagement.failed'));
    await load();
    await translationService.reloadTranslations();
    alerts.showSuccess(t$('global.translationManagement.restored'));
  } catch (error) {
    showError(error);
  } finally {
    busy.value = false;
  }
}

onMounted(() => {
  void load().catch(showError);
});
</script>
