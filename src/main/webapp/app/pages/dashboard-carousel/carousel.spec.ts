import { mount } from '@vue/test-utils';
import axios from 'axios';
import { afterEach, describe, expect, it, vi } from 'vitest';
import Carousel from './carousel.vue';

vi.mock('vue-i18n', () => ({ useI18n: () => ({ t: (key: string) => key }) }));

afterEach(() => {
  vi.useRealTimers();
  vi.unstubAllGlobals();
  vi.restoreAllMocks();
});

describe('dashboard carousel', () => {
  it('cycles configured routes for their own durations and cleans up', async () => {
    vi.useFakeTimers();
    const get = vi.spyOn(axios, 'get').mockResolvedValue({
      data: {
        items: [
          { route: '/plant-dashboard', intervalSeconds: 2 },
          { route: '/attendance-events?area=1', intervalSeconds: 7 },
        ],
      },
    });
    const wrapper = mount(Carousel);
    await vi.advanceTimersByTimeAsync(0);
    expect(wrapper.get('iframe').attributes('src')).toBe('/plant-dashboard');
    vi.stubGlobal('innerWidth', 960);
    vi.stubGlobal('innerHeight', 540);
    window.dispatchEvent(new Event('resize'));
    await wrapper.vm.$nextTick();
    expect(wrapper.get('.plant-frame').attributes('style')).toContain('scale(0.5)');
    await vi.advanceTimersByTimeAsync(1999);
    expect(wrapper.get('iframe').attributes('src')).toBe('/plant-dashboard');
    await vi.advanceTimersByTimeAsync(1);
    expect(wrapper.get('iframe').attributes('src')).toBe('/attendance-events?area=1');
    await vi.advanceTimersByTimeAsync(6999);
    expect(wrapper.get('iframe').attributes('src')).toBe('/attendance-events?area=1');
    await vi.advanceTimersByTimeAsync(1);
    expect(wrapper.get('iframe').attributes('src')).toBe('/plant-dashboard');
    wrapper.unmount();
    const requests = get.mock.calls.length;
    await vi.advanceTimersByTimeAsync(30000);
    expect(get).toHaveBeenCalledTimes(requests);
    expect(vi.getTimerCount()).toBe(0);
  });

  it('keeps the previous configuration on failure and applies updates after recovery', async () => {
    vi.useFakeTimers();
    vi.spyOn(axios, 'get')
      .mockRejectedValueOnce(new Error('offline'))
      .mockResolvedValue({ data: { items: [{ route: '/home-display', intervalSeconds: 2 }] } });
    const wrapper = mount(Carousel);
    await vi.advanceTimersByTimeAsync(0);
    expect(wrapper.get('[role="status"]').text()).toContain('global.dashboardCarousel.unavailable');
    expect(wrapper.get('iframe').attributes('src')).toBe('/plant-dashboard');
    await vi.advanceTimersByTimeAsync(5000);
    expect(wrapper.find('[role="status"]').exists()).toBe(false);
    expect(wrapper.get('iframe').attributes('src')).toBe('/home-display');
    await vi.advanceTimersByTimeAsync(10000);
    expect(wrapper.get('iframe').attributes('src')).toBe('/home-display');
    wrapper.unmount();
  });

  it('rejects invalid responses and aborts a pending request on unmount', async () => {
    vi.useFakeTimers();
    let requestSignal: AbortSignal | undefined;
    vi.spyOn(axios, 'get')
      .mockResolvedValueOnce({ data: { items: [{ route: '//example.com', intervalSeconds: 1 }] } })
      .mockImplementationOnce((_url, config) => {
        requestSignal = config?.signal as AbortSignal;
        return new Promise(() => {});
      });
    const wrapper = mount(Carousel);
    await vi.advanceTimersByTimeAsync(0);
    expect(wrapper.find('[role="status"]').exists()).toBe(true);
    await vi.advanceTimersByTimeAsync(5000);
    expect(requestSignal?.aborted).toBe(false);
    wrapper.unmount();
    expect(requestSignal?.aborted).toBe(true);
    expect(vi.getTimerCount()).toBe(0);
  });
});
