<template>
  <section class="card my-4" aria-labelledby="work-task-attachments-title">
    <div class="card-body">
      <h3 id="work-task-attachments-title">{{ t('ocmmsApp.workTask.attachments.title') }}</h3>
      <p>{{ t('ocmmsApp.workTask.attachments.help') }}</p>
      <p v-if="loading">{{ t('ocmmsApp.workTask.attachments.loading') }}</p>
      <p v-else-if="loadFailed" class="text-danger">
        {{ t('ocmmsApp.workTask.attachments.loadFailed') }}
        <button type="button" class="btn btn-link" @click="load">{{ t('ocmmsApp.workTask.attachments.retry') }}</button>
      </p>
      <p v-else-if="attachments.length === 0">{{ t('ocmmsApp.workTask.attachments.empty') }}</p>
      <ul v-else>
        <li v-for="attachment in attachments" :key="attachment.id">
          <button type="button" class="btn btn-link p-0" :disabled="busy" @click="download(attachment)">
            {{ attachment.fileName }}
          </button>
          <button type="button" class="btn btn-outline-secondary btn-sm ms-2" :disabled="busy" @click="previewAttachment(attachment)">
            {{ t('ocmmsApp.workTask.attachments.preview') }}
          </button>
          — {{ attachment.description }} — {{ attachment.uploadedBy }} / {{ formatDate(attachment.uploadedAt) }}
        </li>
      </ul>
      <section v-if="preview" class="border rounded p-3 mb-3" aria-labelledby="work-task-attachment-preview-title">
        <div class="d-flex justify-content-between align-items-center gap-2 mb-2">
          <h4 id="work-task-attachment-preview-title" class="mb-0">{{ preview.fileName }}</h4>
          <button type="button" class="btn btn-outline-secondary btn-sm" @click="preview = null">
            {{ t('ocmmsApp.workTask.attachments.closePreview') }}
          </button>
        </div>
        <template v-if="preview.contentType === 'application/pdf'">
          <p>{{ t('ocmmsApp.workTask.attachments.pdfPreviewHelp') }}</p>
          <iframe class="attachment-pdf" :src="preview.dataUrl" :title="preview.fileName"></iframe>
        </template>
        <img v-else class="attachment-image" :src="preview.dataUrl" :alt="preview.fileName" />
      </section>
      <form @submit.prevent="upload">
        <label class="form-label d-block">
          {{ t('ocmmsApp.workTask.attachments.description') }}
          <input v-model="description" class="form-control" maxlength="500" required :disabled="busy" />
        </label>
        <label class="form-label d-block">
          {{ t('ocmmsApp.workTask.attachments.file') }}
          <input
            ref="fileInput"
            class="form-control"
            type="file"
            accept=".pdf,.jpg,.jpeg,.png,application/pdf,image/jpeg,image/png"
            required
            :disabled="busy"
          />
        </label>
        <button class="btn btn-primary" type="submit" :disabled="busy || loading || loadFailed">
          {{ t('ocmmsApp.workTask.attachments.upload') }}
        </button>
      </form>
    </div>
  </section>
</template>

<script setup lang="ts">
import axios from 'axios';
import { onBeforeUnmount, onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useAlertService } from '@/shared/alert/alert.service';
import { useDateFormat } from '@/shared/composables';

interface Attachment {
  id: number;
  fileName: string;
  description: string;
  contentType: string;
  uploadedBy: string;
  uploadedAt: string;
}

const props = defineProps<{ workTaskId: number }>();
const { t } = useI18n();
const { formatDate } = useDateFormat();
const alerts = useAlertService();
const base = `api/work-tasks/${props.workTaskId}/attachments`;
const attachments = ref<Attachment[]>([]);
const description = ref('');
const fileInput = ref<HTMLInputElement | null>(null);
const loading = ref(true);
const loadFailed = ref(false);
const busy = ref(false);
const preview = ref<{ fileName: string; contentType: string; dataUrl: string } | null>(null);
const previewController = new AbortController();
let disposed = false;

function showError(error: unknown) {
  const detail = axios.isAxiosError(error) ? error.response?.data?.detail : undefined;
  const messages: Record<string, string> = {
    'File must be between 1 byte and 5 MB': 'fileSize',
    'Only PDF, JPEG and PNG files are allowed': 'fileType',
    'Description must be between 1 and 500 characters': 'descriptionRequired',
    'File name is required': 'fileName',
    'Invalid file name': 'fileName',
  };
  const key = typeof detail === 'string' ? messages[detail] : undefined;
  alerts.showError(t(`ocmmsApp.workTask.attachments.${key ?? 'failed'}`).toString());
}

async function load() {
  loading.value = true;
  loadFailed.value = false;
  try {
    const response = await axios.get<Attachment[]>(base);
    attachments.value = response.data;
  } catch (error) {
    loadFailed.value = true;
    showError(error);
  } finally {
    loading.value = false;
  }
}

async function upload() {
  const file = fileInput.value?.files?.[0];
  if (!file || !description.value.trim()) {
    alerts.showError(t('ocmmsApp.workTask.attachments.descriptionRequired').toString());
    return;
  }
  if (file.size === 0 || file.size > 5 * 1024 * 1024) {
    alerts.showError(t('ocmmsApp.workTask.attachments.fileSize').toString());
    return;
  }
  busy.value = true;
  try {
    const form = new FormData();
    form.append('file', file);
    form.append('description', description.value.trim());
    const response = await axios.post<Attachment>(base, form);
    attachments.value.push(response.data);
    description.value = '';
    if (fileInput.value) fileInput.value.value = '';
    alerts.showSuccess(t('ocmmsApp.workTask.attachments.uploaded').toString());
  } catch (error) {
    showError(error);
  } finally {
    busy.value = false;
  }
}

async function download(attachment: Attachment) {
  busy.value = true;
  try {
    const response = await axios.get<Blob>(`${base}/${attachment.id}`, { responseType: 'blob' });
    const url = URL.createObjectURL(response.data);
    const link = document.createElement('a');
    link.href = url;
    link.download = attachment.fileName;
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

async function previewAttachment(attachment: Attachment) {
  preview.value = null;
  if (!['application/pdf', 'image/jpeg', 'image/png'].includes(attachment.contentType)) {
    alerts.showError(t('ocmmsApp.workTask.attachments.previewUnsupported').toString());
    return;
  }
  busy.value = true;
  try {
    const response = await axios.get<Blob>(`${base}/${attachment.id}`, {
      responseType: 'blob',
      signal: previewController.signal,
    });
    if (response.data.type.split(';')[0].toLowerCase() !== attachment.contentType) {
      throw new Error('Unexpected attachment content type');
    }
    const dataUrl = await new Promise<string>((resolve, reject) => {
      const reader = new FileReader();
      reader.onload = () => {
        if (typeof reader.result === 'string') resolve(reader.result);
        else reject(new Error('Invalid attachment data'));
      };
      reader.onerror = () => reject(reader.error ?? new Error('Unable to read attachment'));
      reader.onabort = () => reject(new Error('Attachment reading was interrupted'));
      reader.readAsDataURL(new Blob([response.data], { type: attachment.contentType }));
    });
    if (!disposed) preview.value = { fileName: attachment.fileName, contentType: attachment.contentType, dataUrl };
  } catch {
    if (!disposed) alerts.showError(t('ocmmsApp.workTask.attachments.previewFailed').toString());
  } finally {
    if (!disposed) busy.value = false;
  }
}

onMounted(load);
onBeforeUnmount(() => {
  disposed = true;
  previewController.abort();
});
</script>

<style scoped>
.attachment-image {
  max-width: 100%;
  max-height: 70vh;
  object-fit: contain;
}

.attachment-pdf {
  width: 100%;
  height: 70vh;
  border: 0;
}
</style>
