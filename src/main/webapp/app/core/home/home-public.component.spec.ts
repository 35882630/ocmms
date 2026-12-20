import { describe, expect, it, vi } from 'vitest';
import { flushPromises, mount } from '@vue/test-utils';

import { createTestingPinia } from '@pinia/testing';

import HomePublic from './home-public.vue';

describe('PublicHome', () => {
  it('loads and displays public notices', async () => {
    const homeDashboardService = {
      getPublicNotices: vi.fn().mockResolvedValue([
        {
          id: 1,
          message: 'Planned maintenance',
          messageType: 'NOTICE',
          createdDate: '2026-01-01T00:00:00Z',
        },
      ]),
    };

    const wrapper = mount(HomePublic, {
      global: {
        plugins: [createTestingPinia()],
        stubs: { 'router-link': true },
        provide: { homeDashboardService },
      },
    });

    await flushPromises();

    expect(homeDashboardService.getPublicNotices).toHaveBeenCalledOnce();
    expect(wrapper.text()).toContain('Planned maintenance');
  });

  it('offers a retry when public notices fail to load', async () => {
    const homeDashboardService = {
      getPublicNotices: vi.fn().mockResolvedValue([]),
    };
    homeDashboardService.getPublicNotices.mockRejectedValueOnce(new Error('Unavailable'));
    const wrapper = mount(HomePublic, {
      global: {
        plugins: [createTestingPinia()],
        stubs: { 'router-link': true },
        provide: { homeDashboardService },
      },
    });

    await flushPromises();
    expect(wrapper.get('[role="alert"]').exists()).toBe(true);

    homeDashboardService.getPublicNotices.mockResolvedValueOnce([]);
    await wrapper.get('[role="alert"] button').trigger('click');
    await flushPromises();

    expect(homeDashboardService.getPublicNotices).toHaveBeenCalledTimes(2);
    expect(wrapper.find('[role="alert"]').exists()).toBe(false);
  });
});
