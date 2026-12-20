<script setup lang="ts">
import axios from 'axios';
import { onMounted, reactive, ref } from 'vue';

interface VisitorCardOption {
  personId: string;
  personName: string | null;
}

interface HostOption {
  id: number;
  personName: string;
  orgIndexCode: string;
  orgName: string | null;
}

const cards = ref<VisitorCardOption[]>([]);
const hosts = ref<HostOption[]>([]);
const loadingOptions = ref(true);
const submitting = ref(false);
const feedback = ref<{ type: 'success' | 'error'; message: string } | null>(null);

const form = reactive({
  hostId: '' as number | '',
  cardPersonId: '',
  visitorName: '',
  phoneNo: '',
});

function errorMessage(error: unknown): string {
  if (axios.isAxiosError(error)) {
    return error.response?.data?.detail || error.response?.data?.message || error.message;
  }
  return error instanceof Error ? error.message : '请求失败，请稍后重试';
}

async function loadOptions() {
  loadingOptions.value = true;
  try {
    const { data } = await axios.get('/api/visitor-registration/options');
    hosts.value = data.hosts;
    cards.value = data.cards;
  } catch (error) {
    feedback.value = { type: 'error', message: `加载登记选项失败：${errorMessage(error)}` };
  } finally {
    loadingOptions.value = false;
  }
}

async function submitRegistration() {
  const host = hosts.value.find(item => item.id === Number(form.hostId));
  if (!host) {
    feedback.value = { type: 'error', message: '请选择被拜访者' };
    return;
  }

  feedback.value = null;
  submitting.value = true;
  try {
    const { data } = await axios.post('/api/visitor-registration', {
      orgIndexCode: host.orgIndexCode,
      personId: form.cardPersonId,
      personName: form.visitorName.trim(),
      phoneNo: form.phoneNo.trim(),
      hostName: host.personName,
    });
    feedback.value = { type: 'success', message: data.msg || '访客登记成功' };
    form.hostId = '';
    form.cardPersonId = '';
    form.visitorName = '';
    form.phoneNo = '';
  } catch (error) {
    feedback.value = { type: 'error', message: `访客登记失败：${errorMessage(error)}` };
  } finally {
    submitting.value = false;
  }
}

onMounted(loadOptions);
</script>

<template>
  <main class="visitor-registration">
    <section class="registration-card">
      <header class="page-header">
        <div class="header-icon" aria-hidden="true">访</div>
        <div>
          <p class="eyebrow">VISITOR MANAGEMENT</p>
          <h1>访客登记</h1>
          <p class="subtitle">请核对访客信息及访客卡后提交登记</p>
        </div>
      </header>

      <div v-if="feedback" class="feedback" :class="`feedback-${feedback.type}`" role="status" aria-live="polite">
        {{ feedback.message }}
      </div>

      <form class="registration-form" @submit.prevent="submitRegistration">
        <label class="field">
          <span>被拜访者 <b>*</b></span>
          <select v-model="form.hostId" required :disabled="loadingOptions || hosts.length === 0">
            <option value="" disabled>{{ loadingOptions ? '正在加载人员...' : '请选择被拜访者' }}</option>
            <option v-for="host in hosts" :key="host.id" :value="host.id">
              {{ host.personName }}{{ host.orgName ? `（${host.orgName}）` : '' }}
            </option>
          </select>
          <small v-if="!loadingOptions && hosts.length === 0">未找到已标记为被拜访者的 AccessMember</small>
        </label>

        <label class="field">
          <span>访客卡名 <b>*</b></span>
          <select v-model="form.cardPersonId" required :disabled="loadingOptions || cards.length === 0">
            <option value="" disabled>{{ loadingOptions ? '正在加载访客卡...' : '请选择访客卡' }}</option>
            <option v-for="card in cards" :key="card.personId" :value="card.personId">
              {{ card.personName || card.personId }}{{ card.personName ? `（${card.personId}）` : '' }}
            </option>
          </select>
          <small v-if="!loadingOptions && cards.length === 0">未找到已登记的访客卡，请先维护 AccessMember 数据</small>
        </label>

        <label class="field">
          <span>访客姓名 <b>*</b></span>
          <input v-model="form.visitorName" type="text" maxlength="64" autocomplete="name" placeholder="请输入访客姓名" required />
        </label>

        <label class="field">
          <span>联系电话 <b>*</b></span>
          <input
            v-model="form.phoneNo"
            type="tel"
            maxlength="20"
            autocomplete="tel"
            pattern="[0-9+() -]{6,20}"
            placeholder="请输入访客联系电话"
            required
          />
        </label>

        <button class="submit-button" type="submit" :disabled="submitting || loadingOptions">
          {{ submitting ? '正在提交...' : '确认登记' }}
        </button>
      </form>

      <p class="privacy-note">提交后将通过门禁平台更新所选访客卡信息</p>
    </section>
  </main>
</template>

<style scoped>
.visitor-registration {
  min-height: calc(100vh - 190px);
  display: grid;
  place-items: center;
  padding: 32px 16px;
  background: linear-gradient(145deg, #eff6ff 0%, #f8fafc 48%, #ecfeff 100%);
  color: #172554;
}

.registration-card {
  width: min(100%, 560px);
  padding: 36px;
  border: 1px solid #e2e8f0;
  border-radius: 20px;
  background: #fff;
  box-shadow: 0 24px 70px rgb(15 23 42 / 10%);
}

.page-header {
  display: flex;
  align-items: center;
  gap: 18px;
  margin-bottom: 28px;
}

.header-icon {
  width: 56px;
  height: 56px;
  display: grid;
  place-items: center;
  flex: 0 0 auto;
  border-radius: 16px;
  background: #dbeafe;
  color: #1d4ed8;
  font-size: 26px;
  font-weight: 700;
}

.eyebrow {
  margin: 0 0 4px;
  color: #2563eb;
  font-size: 11px;
  font-weight: 700;
  letter-spacing: 0.14em;
}

h1 {
  margin: 0;
  font-size: 26px;
  font-weight: 700;
}

.subtitle {
  margin: 5px 0 0;
  color: #64748b;
  font-size: 14px;
}

.registration-form {
  display: grid;
  gap: 18px;
}

.field {
  display: grid;
  gap: 8px;
  color: #334155;
  font-size: 14px;
  font-weight: 600;
}

.field b {
  color: #dc2626;
}

.field select,
.field input {
  width: 100%;
  min-height: 46px;
  padding: 0 13px;
  border: 1px solid #cbd5e1;
  border-radius: 9px;
  background: #fff;
  color: #0f172a;
  font: inherit;
  font-weight: 400;
}

.field select:focus,
.field input:focus {
  border-color: #3b82f6;
  outline: 3px solid rgb(59 130 246 / 15%);
}

.field select:disabled {
  background: #f8fafc;
  color: #94a3b8;
}

.field small {
  color: #b45309;
  font-weight: 400;
}

.submit-button {
  min-height: 48px;
  margin-top: 4px;
  border: 0;
  border-radius: 9px;
  background: #2563eb;
  color: #fff;
  cursor: pointer;
  font: inherit;
  font-weight: 700;
}

.submit-button:hover:not(:disabled) {
  background: #1d4ed8;
}

.submit-button:disabled {
  cursor: wait;
  opacity: 0.65;
}

.feedback {
  margin-bottom: 20px;
  padding: 12px 14px;
  border: 1px solid;
  border-radius: 9px;
  font-size: 14px;
}

.feedback-success {
  border-color: #86efac;
  background: #f0fdf4;
  color: #166534;
}

.feedback-error {
  border-color: #fca5a5;
  background: #fef2f2;
  color: #b91c1c;
}

.privacy-note {
  margin: 20px 0 0;
  color: #94a3b8;
  font-size: 12px;
  text-align: center;
}

@media (max-width: 520px) {
  .registration-card {
    padding: 26px 20px;
  }

  .page-header {
    gap: 13px;
  }
}
</style>
