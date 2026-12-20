import { type Ref, defineComponent, inject, onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';

import { useDateFormat } from '@/shared/composables';

import HomeDashboardService, { type IHomeDashboard, type IHomeLotoTask, type LotoApprovalAction } from './home-dashboard.service';

export default defineComponent({
  name: 'AuthenticatedHome',
  setup() {
    const { t: t$ } = useI18n();
    const { formatDateShort } = useDateFormat();
    const username = inject<Ref<string>>('currentUsername', ref(''));
    const dashboardService = inject<HomeDashboardService>('homeDashboardService', () => new HomeDashboardService(), true);

    const dashboard = ref<IHomeDashboard>({
      notices: [],
      tasks: [],
      approvals: [],
    });
    const isLoading = ref(true);
    const loadError = ref(false);
    const lotoTasks = ref<IHomeLotoTask[]>([]);
    const lotoLoading = ref(true);
    const lotoError = ref(false);
    const lotoForms = ref<Record<string, { comment: string; approvalAction: LotoApprovalAction | '' }>>({});
    const submittingLotoId = ref<string | null>(null);
    const lotoSubmitErrorId = ref<string | null>(null);
    const lotoSubmitted = ref(false);

    const loadDashboardData = async () => {
      isLoading.value = true;
      loadError.value = false;
      try {
        dashboard.value = await dashboardService.getDashboard();
      } catch {
        loadError.value = true;
      } finally {
        isLoading.value = false;
      }
    };

    const loadLotoTasks = async () => {
      lotoLoading.value = true;
      lotoError.value = false;
      try {
        const tasks = await dashboardService.getLotoTasks();
        lotoForms.value = Object.fromEntries(tasks.map(task => [task.id, lotoForms.value[task.id] ?? { comment: '', approvalAction: '' }]));
        lotoTasks.value = tasks;
      } catch {
        lotoError.value = true;
      } finally {
        lotoLoading.value = false;
      }
    };

    const submitLotoTask = async (task: IHomeLotoTask) => {
      const form = lotoForms.value[task.id];
      if (submittingLotoId.value || !form?.approvalAction || (task.taskDefinitionKey === 'devSubmit' && form.approvalAction === 'REJECT')) {
        return;
      }
      submittingLotoId.value = task.id;
      lotoSubmitErrorId.value = null;
      lotoSubmitted.value = false;
      try {
        await dashboardService.completeLotoTask({
          taskId: task.id,
          businessId: task.labelId,
          comment: form.comment,
          approvalAction: form.approvalAction,
        });
        lotoTasks.value = lotoTasks.value.filter(item => item.id !== task.id);
        lotoSubmitted.value = true;
        await loadLotoTasks();
      } catch {
        lotoSubmitErrorId.value = task.id;
      } finally {
        submittingLotoId.value = null;
      }
    };

    const loadDashboard = () => Promise.all([loadDashboardData(), loadLotoTasks()]);

    onMounted(loadDashboard);

    return {
      username,
      dashboard,
      isLoading,
      loadError,
      loadDashboard,
      lotoTasks,
      lotoLoading,
      lotoError,
      loadLotoTasks,
      lotoForms,
      submittingLotoId,
      lotoSubmitErrorId,
      lotoSubmitted,
      submitLotoTask,
      formatDateShort,
      t$,
    };
  },
});
