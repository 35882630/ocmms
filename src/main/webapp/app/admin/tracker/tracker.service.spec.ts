import { beforeEach, describe, expect, it, vi } from 'vitest';
import { type Ref, ref } from 'vue';
import { type Router, createMemoryHistory, createRouter } from 'vue-router';

import { shallowMount } from '@vue/test-utils';
import { Subject } from 'rxjs';

import type TrackerService from './tracker.service';
import { useTrackerService } from './tracker.service';

describe('Tracker Service', () => {
  let trackerService: TrackerService;
  let TrackerApp: any;
  let authenticated: Ref<boolean>;

  let mockStomp: any;
  let router: Router;

  beforeEach(() => {
    router = createRouter({ history: createMemoryHistory(), routes: [] });
    vi.spyOn(router.currentRoute, 'value', 'get').mockReturnValue({ fullPath: '/' } as any);
    router.afterEach = vi.fn();
    authenticated = ref(false);

    const watch$ = new Subject<any>();

    mockStomp = {
      publish: vi.fn(),
      watch: vi.fn().mockReturnValue(watch$),
      configure: vi.fn(),
      activate: vi.fn(),
      deactivate: vi.fn(),
      connectionState$: new Subject<any>(),
    };

    TrackerApp = {
      name: 'TrackerApp',
      template: `
        <div></div>
      `,
      setup() {
        trackerService = useTrackerService({ stomp: mockStomp });
        trackerService.buildUrl = () => '';
      },
    };
  });

  it('Should subscribe router activity', async () => {
    shallowMount(TrackerApp, {
      global: {
        plugins: [router],
        provide: {
          authenticated,
        },
      },
    });
    expect(router.afterEach).toHaveBeenCalledOnce();
  });

  it('Should call activate on authenticated', async () => {
    // WHEN
    authenticated.value = true;
    const wrapper = shallowMount(TrackerApp, {
      global: {
        plugins: [router],
        provide: {
          authenticated,
        },
      },
    });
    await wrapper.vm.$nextTick();

    // THEN
    expect(mockStomp.activate).toHaveBeenCalledOnce();
  });

  it('Should send activity on connected', async () => {
    // GIVEN
    vi.spyOn(router.currentRoute, 'value', 'get').mockReturnValue({ fullPath: '/admin' } as any);
    const wrapper = shallowMount(TrackerApp, {
      global: {
        plugins: [router],
        provide: {
          authenticated,
        },
      },
    });

    // WHEN
    mockStomp.connectionState$.next(1);
    await wrapper.vm.$nextTick();

    // THEN
    expect(mockStomp.publish).toHaveBeenCalledExactlyOnceWith({ destination: '/topic/activity', body: JSON.stringify({ page: '/admin' }) });
  });

  it('Should disconnect on logout', async () => {
    // GIVEN
    authenticated.value = true;
    const wrapper = shallowMount(TrackerApp, {
      global: {
        plugins: [router],
        provide: {
          authenticated,
        },
      },
    });
    await wrapper.vm.n;

    // WHEN
    authenticated.value = false;
    await wrapper.vm.$nextTick();

    // THEN
    expect(mockStomp.deactivate).toHaveBeenCalledOnce();
  });
});
