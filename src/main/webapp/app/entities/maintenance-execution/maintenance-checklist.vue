<template>
  <section class="card my-4">
    <div class="card-body">
      <h3>{{ t('maintenanceChecklist.title') }}</h3>
      <p>{{ t('maintenanceChecklist.description') }}</p>
      <div class="d-flex flex-wrap gap-2 mb-3">
        <button class="btn btn-outline-primary" type="button" :disabled="busy" @click="printBlank">
          {{ t('maintenanceChecklist.printBlank') }}
        </button>
        <button v-if="!checklist && !loading && !loadFailed" class="btn btn-primary" type="button" :disabled="busy" @click="create">
          {{ t('maintenanceChecklist.create') }}
        </button>
      </div>
      <p v-if="loading">{{ t('maintenanceChecklist.loading') }}</p>
      <template v-if="checklist">
        <p v-if="checklist.completedAt" class="alert alert-success">
          {{ t('maintenanceChecklist.completed') }}: {{ checklist.completedBy }} / {{ checklist.completedAt }}
        </p>
        <p v-else class="alert alert-warning">{{ t('maintenanceChecklist.completionRule') }}</p>
        <div v-for="(item, index) in items" :key="index" class="border rounded p-3 mb-3">
          <div class="d-flex justify-content-between align-items-center">
            <h4>{{ t('maintenanceChecklist.item') }} {{ index + 1 }}</h4>
            <button v-if="!completed" type="button" class="btn btn-outline-danger btn-sm" :disabled="busy" @click="items.splice(index, 1)">
              {{ t('maintenanceChecklist.remove') }}
            </button>
          </div>
          <div class="row g-2">
            <label class="col-md-6"
              >{{ t('maintenanceChecklist.controlPoint') }}
              <input v-model="item.controlPoint" class="form-control" maxlength="255" :disabled="completed || busy" />
            </label>
            <label class="col-md-6"
              >{{ t('maintenanceChecklist.originalState') }}
              <input v-model="item.originalState" class="form-control" maxlength="500" :disabled="completed || busy" />
            </label>
            <label class="col-md-8"
              >{{ t('maintenanceChecklist.actionTaken') }}
              <input v-model="item.actionTaken" class="form-control" maxlength="500" :disabled="completed || busy" />
            </label>
            <label class="col-md-4"
              >{{ t('maintenanceChecklist.operatorName') }}
              <input v-model="item.operatorName" class="form-control" maxlength="100" :disabled="completed || busy" />
            </label>
            <label class="col-md-4"
              >{{ t('maintenanceChecklist.status') }}
              <select v-model="item.restorationStatus" class="form-select" :disabled="completed || busy">
                <option value="PENDING">{{ t('maintenanceChecklist.pending') }}</option>
                <option value="NOT_RESTORED">{{ t('maintenanceChecklist.notRestored') }}</option>
                <option value="RESTORED">{{ t('maintenanceChecklist.restored') }}</option>
              </select>
            </label>
            <label class="col-md-8"
              >{{ t('maintenanceChecklist.actualState') }}
              <input v-model="item.actualState" class="form-control" maxlength="500" :disabled="completed || busy" />
            </label>
            <label class="col-md-4"
              >{{ t('maintenanceChecklist.checkerName') }}
              <input v-model="item.checkerName" class="form-control" maxlength="100" :disabled="completed || busy" />
            </label>
            <label class="col-md-4"
              >{{ t('maintenanceChecklist.checkedAt') }}
              <input v-model="item.checkedAt" type="datetime-local" class="form-control" :disabled="completed || busy" />
            </label>
            <label class="col-md-4"
              >{{ t('maintenanceChecklist.remarks') }}
              <input v-model="item.remarks" class="form-control" maxlength="1000" :disabled="completed || busy" />
            </label>
          </div>
        </div>
        <button
          v-if="!completed"
          type="button"
          class="btn btn-outline-secondary mb-3"
          :disabled="busy || items.length >= 200"
          @click="addItem"
        >
          {{ t('maintenanceChecklist.addItem') }}
        </button>
        <h4>{{ t('maintenanceChecklist.archives') }}</h4>
        <p>{{ t('maintenanceChecklist.uploadHelp') }}</p>
        <ul>
          <li v-for="file in checklist.archives" :key="file.id">
            <button type="button" class="btn btn-link p-0" :disabled="busy" @click="downloadArchive(file)">{{ file.fileName }}</button>
            — {{ file.uploadedBy }} / {{ file.uploadedAt }}
          </li>
        </ul>
        <label v-if="!completed" class="form-label">
          {{ t('maintenanceChecklist.upload') }}
          <input
            type="file"
            class="form-control"
            accept=".pdf,.jpg,.jpeg,.png,application/pdf,image/jpeg,image/png"
            :disabled="busy"
            @change="upload"
          />
        </label>
        <div v-if="!completed" class="d-flex flex-wrap gap-2 mt-3">
          <button type="button" class="btn btn-primary" :disabled="busy" @click="save">{{ t('maintenanceChecklist.save') }}</button>
          <button type="button" class="btn btn-success" :disabled="busy" @click="complete">{{ t('maintenanceChecklist.complete') }}</button>
        </div>
      </template>
    </div>
  </section>
</template>

<script setup lang="ts">
import axios from 'axios';
import { computed, onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useAlertService } from '@/shared/alert/alert.service';
import { downloadReportBlob } from '@/shared/report-export';

type Status = 'PENDING' | 'NOT_RESTORED' | 'RESTORED';
interface Item {
  controlPoint: string;
  originalState: string;
  actionTaken: string;
  operatorName: string;
  restorationStatus: Status;
  actualState: string;
  checkerName: string;
  checkedAt: string | null;
  remarks: string;
}
interface Archive {
  id: number;
  fileName: string;
  contentType: string;
  uploadedBy: string;
  uploadedAt: string;
}
interface Checklist {
  id: number;
  version: number;
  completedAt: string | null;
  completedBy: string | null;
  items: Item[];
  archives: Archive[];
}

const props = defineProps<{ executionId: number }>();
const { t } = useI18n();
const alerts = useAlertService();
const checklist = ref<Checklist | null>(null);
const items = ref<Item[]>([]);
const loading = ref(true);
const loadFailed = ref(false);
const busy = ref(false);
const completed = computed(() => !!checklist.value?.completedAt);
const base = computed(() => `api/maintenance-executions/${props.executionId}/checklist`);

function showError(error: unknown) {
  if (axios.isAxiosError(error)) {
    const detail = error.response?.data?.detail;
    const messages: Record<string, string> = {
      'At least one checklist item is required': 'emptyItems',
      'Every item must include its operation and restoration confirmation': 'incompleteItems',
      'The signed original checklist must be uploaded': 'missingArchive',
      'Checklist has changed; reload it before saving': 'stale',
      'Completed checklists cannot be changed': 'alreadyCompleted',
      'File must be between 1 byte and 5 MB': 'fileSize',
      'Only PDF, JPEG and PNG files are allowed': 'fileType',
    };
    const key = typeof detail === 'string' ? messages[detail] : undefined;
    alerts.showError(
      key
        ? t(`maintenanceChecklist.errors.${key}`).toString()
        : typeof detail === 'string'
          ? detail
          : t('maintenanceChecklist.failed').toString(),
    );
  } else alerts.showError(error instanceof Error ? error.message : t('maintenanceChecklist.failed').toString());
}

function setChecklist(value: Checklist) {
  checklist.value = value;
  items.value = value.items.map(item => ({ ...item }));
}

function addItem() {
  items.value.push({
    controlPoint: '',
    originalState: '',
    actionTaken: '',
    operatorName: '',
    restorationStatus: 'PENDING',
    actualState: '',
    checkerName: '',
    checkedAt: null,
    remarks: '',
  });
}

async function load() {
  try {
    const response = await axios.get<Checklist | ''>(base.value);
    if (response.data) setChecklist(response.data);
  } catch (error) {
    loadFailed.value = true;
    showError(error);
  } finally {
    loading.value = false;
  }
}

async function create() {
  busy.value = true;
  try {
    const response = await axios.post<Checklist>(base.value);
    setChecklist(response.data);
    addItem();
  } catch (error) {
    showError(error);
  } finally {
    busy.value = false;
  }
}

async function saveDraft() {
  if (!checklist.value) throw new Error(t('maintenanceChecklist.failed').toString());
  const response = await axios.put<Checklist>(base.value, {
    version: checklist.value.version,
    items: items.value.map(item => ({ ...item, checkedAt: item.checkedAt || null })),
  });
  setChecklist(response.data);
}

async function save() {
  busy.value = true;
  try {
    await saveDraft();
    alerts.showSuccess(t('maintenanceChecklist.saved').toString());
  } catch (error) {
    showError(error);
  } finally {
    busy.value = false;
  }
}

async function complete() {
  if (!window.confirm(t('maintenanceChecklist.confirmComplete').toString())) return;
  busy.value = true;
  try {
    await saveDraft();
    const response = await axios.post<Checklist>(`${base.value}/complete`, { version: checklist.value?.version });
    setChecklist(response.data);
    alerts.showSuccess(t('maintenanceChecklist.completed').toString());
  } catch (error) {
    showError(error);
  } finally {
    busy.value = false;
  }
}

async function upload(event: Event) {
  const input = event.target as HTMLInputElement;
  const file = input.files?.[0];
  if (!file || !checklist.value) return;
  busy.value = true;
  try {
    const form = new FormData();
    form.append('file', file);
    const response = await axios.post<Checklist>(`${base.value}/archives`, form);
    checklist.value.archives = response.data.archives;
    alerts.showSuccess(t('maintenanceChecklist.uploaded').toString());
  } catch (error) {
    showError(error);
  } finally {
    input.value = '';
    busy.value = false;
  }
}

async function printBlank() {
  busy.value = true;
  try {
    const response = await axios.get<Blob>(`${base.value}/blank.pdf`, { responseType: 'blob' });
    downloadReportBlob(response.data, `maintenance-checklist-${props.executionId}`, 'PDF');
  } catch (error) {
    showError(error);
  } finally {
    busy.value = false;
  }
}

async function downloadArchive(file: Archive) {
  busy.value = true;
  try {
    const response = await axios.get<Blob>(`${base.value}/archives/${file.id}`, { responseType: 'blob' });
    const url = URL.createObjectURL(response.data);
    const link = document.createElement('a');
    link.href = url;
    link.download = file.fileName;
    document.body.append(link);
    link.click();
    link.remove();
    window.setTimeout(() => URL.revokeObjectURL(url), 0);
  } catch (error) {
    showError(error);
  } finally {
    busy.value = false;
  }
}

onMounted(load);
</script>
