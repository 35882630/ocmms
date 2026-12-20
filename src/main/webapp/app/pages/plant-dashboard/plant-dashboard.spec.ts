import { mount } from '@vue/test-utils';
import { afterEach, describe, expect, it, vi } from 'vitest';

import PlantDashboard from './plant-dashboard.vue';

vi.mock('vue-echarts', async () => {
  const { defineComponent, h } = await import('vue');
  return {
    default: defineComponent({
      name: 'VChart',
      props: { option: { type: Object, default: () => ({}) }, autoresize: Boolean, updateOptions: { type: Object, default: () => ({}) } },
      setup: (_props, { attrs }) => {
        return () => h('div', attrs);
      },
    }),
  };
});

describe('plant dashboard', () => {
  afterEach(() => {
    vi.useRealTimers();
    vi.unstubAllGlobals();
    vi.restoreAllMocks();
  });

  it('renders backend data and charts, refreshes IoT data, and cleans up on unmount', async () => {
    vi.useFakeTimers();
    vi.spyOn(console, 'error').mockImplementation(() => {});
    vi.spyOn(console, 'log').mockImplementation(() => {});
    const topic = (legend: string, value: number) => ({ legend, category: ['Jan'], values: [value] });
    const responses: Record<string, unknown> = {
      SHER: {
        sher: { title: 'SHER live', subTopicMap: { first: topic('First', 1), second: topic('Second', 2), third: topic('Third', 3) } },
      },
      PLANT_STATUS: { plant_status: { subTopicMap: { running: { values: [true] } } } },
      LINE11_STATUS: {
        line11_status: {
          title: 'LINE 11 live',
          subTopicMap: {
            pocustomer: { values: ['Customer'] },
            product: { values: ['product'] },
            poplan: { values: [100] },
            throughput: { values: [75] },
            totaloutput: { values: [500] },
          },
        },
      },
      SHORT_MESSAGE: {
        short_message: { subTopicMap: { short_message: { values: [[{ messageType: 'NOTICE', message: 'Live message' }]] } } },
      },
      REWARD_RECOGNITION: {
        reward_recognition: { subTopicMap: { randr: { values: [[{ department: 'Operations', member: { fullName: 'Alex' } }]] } } },
      },
    };
    const fetchMock = vi.fn(async (url: string) => {
      const key = url.split('/').pop()!;
      return key in responses ? { ok: true, json: async () => responses[key] } : { ok: false, status: 503 };
    });
    vi.stubGlobal('fetch', fetchMock);

    const wrapper = mount(PlantDashboard, { attachTo: document.body });
    await vi.advanceTimersByTimeAsync(0);

    expect(wrapper.get('#statusLabel').text()).toBe('OPERATING');
    expect(wrapper.get('#footerTicker').text()).toBe('Live message');
    expect(wrapper.get('#marqueeTrack').text()).toContain('Operations · Alex');
    expect(wrapper.get('#chart-line11-customer').text()).toBe('Customer');
    expect(wrapper.get('#chart-line11-completionrate').text()).toBe('75%');
    expect(wrapper.getComponent({ name: 'VChart' }).props('option')).toMatchObject({
      series: expect.arrayContaining([expect.objectContaining({ name: 'Third', data: [3] })]),
    });
    const gaugeChart = wrapper.findAllComponents({ name: 'VChart' }).find(chart => chart.attributes('id') === 'chart-gauge-line11')!;
    expect(gaugeChart.props('option')).toMatchObject({ series: [{ max: 1500, data: [{ value: 500, name: 'PRODUCT' }] }] });
    await vi.advanceTimersByTimeAsync(5000);
    expect(fetchMock.mock.calls.filter(([url]) => url.endsWith('/PLANT_STATUS'))).toHaveLength(2);
    expect(fetchMock.mock.calls.filter(([url]) => url.endsWith('/SHER'))).toHaveLength(1);

    wrapper.unmount();
    const calls = fetchMock.mock.calls.length;
    await vi.advanceTimersByTimeAsync(300000);
    expect(fetchMock).toHaveBeenCalledTimes(calls);
  });

  it('does not render a response that finishes after the component unmounts', async () => {
    vi.useFakeTimers();
    vi.spyOn(console, 'error').mockImplementation(() => {});
    vi.spyOn(console, 'log').mockImplementation(() => {});
    let finish!: (data: unknown) => void;
    const pending = new Promise(resolve => (finish = resolve));
    let signal: AbortSignal | undefined;
    vi.stubGlobal(
      'fetch',
      vi.fn(async (url: string, options: { signal: AbortSignal }) => {
        if (url.endsWith('/SHER')) {
          signal = options.signal;
          return { ok: true, json: () => pending };
        }
        return { ok: false, status: 503 };
      }),
    );

    const wrapper = mount(PlantDashboard);
    await vi.advanceTimersByTimeAsync(0);
    wrapper.unmount();
    expect(signal?.aborted).toBe(true);
    finish({ sher: { title: 'Late response', subTopicMap: {} } });
    await vi.advanceTimersByTimeAsync(0);
    expect(wrapper.findComponent({ name: 'VChart' }).exists()).toBe(false);
  });
});
