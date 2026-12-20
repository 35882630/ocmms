import { describe, expect, it, vi } from 'vitest';
import { flushPromises, mount, RouterLinkStub } from '@vue/test-utils';
import { ref } from 'vue';
import axios from 'axios';

import AuthenticatedHome from './home-authenticated.vue';
import HomeDashboardService from './home-dashboard.service';

describe('AuthenticatedHome', () => {
  it('posts the approval to the LOTO completion endpoint', async () => {
    const post = vi.spyOn(axios, 'post').mockResolvedValueOnce({ data: 'ok' });
    const data = { taskId: 'task-1', businessId: 5, comment: 'Checked', approvalAction: 'APPROVE' as const };
    try {
      await new HomeDashboardService().completeLotoTask(data);
      expect(post).toHaveBeenCalledWith('api/loto/complete', data);
    } finally {
      post.mockRestore();
    }
  });

  it('shows empty states and recovers after a failed dashboard request', async () => {
    const dashboardService = {
      getDashboard: vi.fn().mockRejectedValueOnce(new Error('Unavailable')).mockResolvedValue({
        notices: [],
        tasks: [],
        approvals: [],
      }),
      getLotoTasks: vi.fn().mockResolvedValue([]),
    };

    const wrapper = mount(AuthenticatedHome, {
      global: {
        stubs: { RouterLink: RouterLinkStub },
        provide: {
          currentUsername: ref('alice'),
          homeDashboardService: dashboardService,
        },
      },
    });

    await flushPromises();
    expect(wrapper.get('[role="alert"]').exists()).toBe(true);

    await wrapper.get('[role="alert"] button').trigger('click');
    await flushPromises();

    expect(dashboardService.getDashboard).toHaveBeenCalledTimes(2);
    expect(wrapper.find('[role="alert"]').exists()).toBe(false);
    expect(wrapper.findAll('.home-dashboard__empty')).toHaveLength(4);
  });

  it('loads and displays the current user dashboard data', async () => {
    const dashboardService = {
      getDashboard: vi.fn().mockResolvedValue({
        notices: [{ id: 1, message: 'Safety notice', messageType: 'NOTICE', createdDate: '2026-01-01T00:00:00Z' }],
        tasks: [
          {
            id: 2,
            taskNumber: 'WO-2',
            description: 'Inspect pump',
            plannedCompletionDate: '2026-01-03T00:00:00Z',
            observationStatusCode: 'NEW',
          },
        ],
        approvals: [
          {
            id: 3,
            stepNumber: 1,
            stage: 'SAFETY',
            assignedAt: '2026-01-02T00:00:00Z',
            permitNumber: 'WP-3',
            permitTitle: 'Hot work',
          },
        ],
      }),
      getLotoTasks: vi.fn().mockResolvedValue([
        {
          id: 'task-1',
          name: 'Review',
          taskDefinitionKey: 'reviewTask',
          createTime: '2026-01-02T00:00:00Z',
          labelId: 5,
          labelTag: 'LOTO-5',
          hazardousPointIds: [9],
        },
      ]),
    };

    const wrapper = mount(AuthenticatedHome, {
      global: {
        stubs: { RouterLink: RouterLinkStub },
        provide: {
          currentUsername: ref('alice'),
          homeDashboardService: dashboardService,
        },
      },
    });

    await flushPromises();

    expect(dashboardService.getDashboard).toHaveBeenCalledOnce();
    expect(wrapper.vm.username).toBe('alice');
    expect(wrapper.vm.dashboard.tasks).toHaveLength(1);
    expect(wrapper.vm.dashboard.approvals).toHaveLength(1);
    expect(wrapper.text()).toContain('Safety notice');
    expect(wrapper.text()).toContain('Inspect pump');
    expect(wrapper.text()).toContain('Hot work');
    expect(wrapper.text()).toContain('LOTO-5');
    expect(wrapper.text()).toContain('Review');
    expect(wrapper.findAllComponents(RouterLinkStub).map(link => link.props('to'))).toContainEqual({
      name: 'LotoHazardousPointView',
      params: { lotoHazardousPointId: 9 },
    });
    expect(wrapper.findAllComponents(RouterLinkStub).map(link => link.props('to'))).toContainEqual({
      name: 'LotoLabelInformationView',
      params: { lotoLabelInformationId: 5 },
    });
  });

  it('keeps the dashboard visible and retries a failed LOTO request', async () => {
    const dashboardService = {
      getDashboard: vi.fn().mockResolvedValue({ notices: [], tasks: [], approvals: [] }),
      getLotoTasks: vi.fn().mockRejectedValueOnce(new Error('Unavailable')).mockResolvedValue([]),
    };
    const wrapper = mount(AuthenticatedHome, {
      global: { stubs: { RouterLink: RouterLinkStub }, provide: { homeDashboardService: dashboardService } },
    });

    await flushPromises();
    expect(wrapper.find('.home-dashboard__tasks').exists()).toBe(true);
    await wrapper.get('.home-dashboard__loto [role="alert"] button').trigger('click');
    await flushPromises();
    expect(dashboardService.getLotoTasks).toHaveBeenCalledTimes(2);
    expect(wrapper.find('.home-dashboard__loto [role="alert"]').exists()).toBe(false);
  });

  it.each(['APPROVE', 'REJECT'] as const)('submits the selected %s decision and refreshes the tasks', async action => {
    const task = {
      id: 'task-1',
      name: 'Review',
      taskDefinitionKey: 'reviewTask',
      createTime: '2026-01-02T00:00:00Z',
      labelId: 5,
      labelTag: 'LOTO-5',
      hazardousPointIds: [],
    };
    const dashboardService = {
      getDashboard: vi.fn().mockResolvedValue({ notices: [], tasks: [], approvals: [] }),
      getLotoTasks: vi.fn().mockResolvedValueOnce([task]).mockResolvedValueOnce([]),
      completeLotoTask: vi.fn().mockResolvedValue(undefined),
    };
    const wrapper = mount(AuthenticatedHome, {
      global: { stubs: { RouterLink: RouterLinkStub }, provide: { homeDashboardService: dashboardService } },
    });
    await flushPromises();
    const form = wrapper.get('.home-dashboard__loto form');
    expect(form.get('button').attributes('disabled')).toBeDefined();
    await form.get('textarea').setValue('Safety checked');
    await form.get('select').setValue(action);
    await form.trigger('submit');
    await flushPromises();

    expect(dashboardService.completeLotoTask).toHaveBeenCalledWith({
      taskId: 'task-1',
      businessId: 5,
      comment: 'Safety checked',
      approvalAction: action,
    });
    expect(dashboardService.getLotoTasks).toHaveBeenCalledTimes(2);
    expect(wrapper.find('.home-dashboard__loto form').exists()).toBe(false);
    expect(wrapper.find('.home-dashboard__loto .alert-success').exists()).toBe(true);
  });

  it('keeps the entered values on failure and prevents duplicate submissions', async () => {
    let rejectSubmission: (reason: Error) => void = () => {};
    const dashboardService = {
      getDashboard: vi.fn().mockResolvedValue({ notices: [], tasks: [], approvals: [] }),
      getLotoTasks: vi.fn().mockResolvedValue([
        { id: 'task-1', name: 'Review', taskDefinitionKey: 'reviewTask', labelId: 5, hazardousPointIds: [] },
        { id: 'task-2', name: 'Submit', taskDefinitionKey: 'devSubmit', labelId: 6, hazardousPointIds: [] },
      ]),
      completeLotoTask: vi.fn().mockReturnValue(new Promise((_resolve, reject) => (rejectSubmission = reject))),
    };
    const wrapper = mount(AuthenticatedHome, {
      global: { stubs: { RouterLink: RouterLinkStub }, provide: { homeDashboardService: dashboardService } },
    });
    await flushPromises();
    const forms = wrapper.findAll('.home-dashboard__loto form');
    expect(forms[1].get('option[value="REJECT"]').attributes('disabled')).toBeDefined();
    await forms[0].get('textarea').setValue('Needs changes');
    await forms[0].get('select').setValue('REJECT');
    await forms[0].trigger('submit');
    await forms[0].trigger('submit');
    expect(dashboardService.completeLotoTask).toHaveBeenCalledOnce();
    expect(forms[1].get('button').attributes('disabled')).toBeDefined();
    rejectSubmission(new Error('Unavailable'));
    await flushPromises();
    expect(forms[0].get('[role="alert"]').exists()).toBe(true);
    expect((forms[0].get('textarea').element as HTMLTextAreaElement).value).toBe('Needs changes');
    expect((forms[0].get('select').element as HTMLSelectElement).value).toBe('REJECT');
  });
});
