import { mount } from '@vue/test-utils';
import { afterEach, describe, expect, it, vi } from 'vitest';
import SherTopic from './sher-topic.vue';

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

afterEach(() => {
  vi.useRealTimers();
  vi.unstubAllGlobals();
  vi.restoreAllMocks();
});

const data = {
  sher: {
    title: 'Live SHER',
    subTopicMap: {
      first: { legend: 'First', category: ['Jan'], values: [1] },
      second: { legend: 'Second', category: ['Jan'], values: [2] },
      third: { legend: 'Third', category: ['Jan'], values: [3] },
    },
  },
};

describe('SHER topic', () => {
  it('fetches and refreshes independently with the matching chart options', async () => {
    vi.useFakeTimers();
    const fetchMock = vi.fn(async () => ({ ok: true, json: async () => data }));
    vi.stubGlobal('fetch', fetchMock);
    const wrapper = mount(SherTopic, { props: { variant: 'plant', refreshInterval: 1000 } });
    await vi.advanceTimersByTimeAsync(0);
    expect(wrapper.get('#chart-sher-title').text()).toBe('Live SHER');
    expect(wrapper.getComponent({ name: 'VChart' }).props('option')).toMatchObject({
      series: expect.arrayContaining([expect.objectContaining({ name: 'Third', data: [3] })]),
    });
    await vi.advanceTimersByTimeAsync(1000);
    expect(fetchMock).toHaveBeenCalledTimes(2);
    wrapper.unmount();
    await vi.advanceTimersByTimeAsync(2000);
    expect(fetchMock).toHaveBeenCalledTimes(2);
  });

  it('reports an error, retains the last chart and recovers on refresh', async () => {
    vi.useFakeTimers();
    vi.spyOn(console, 'error').mockImplementation(() => {});
    vi.stubGlobal(
      'fetch',
      vi
        .fn()
        .mockResolvedValueOnce({ ok: true, json: async () => data })
        .mockResolvedValueOnce({ ok: false, status: 503 })
        .mockResolvedValueOnce({ ok: true, json: async () => data }),
    );
    const wrapper = mount(SherTopic, { props: { variant: 'home', refreshInterval: 1000 } });
    await vi.advanceTimersByTimeAsync(1000);
    expect(wrapper.get('[role="status"]').text()).toContain('数据更新失败');
    expect(wrapper.get('#chart-sher-title').text()).toBe('Live SHER');
    await vi.advanceTimersByTimeAsync(1000);
    expect(wrapper.find('[role="status"]').exists()).toBe(false);
    wrapper.unmount();
  });

  it('aborts in-flight requests and ignores responses after unmount', async () => {
    let finish!: (value: typeof data) => void;
    const pending = new Promise<typeof data>(resolve => (finish = resolve));
    let signal: AbortSignal | undefined;
    vi.stubGlobal(
      'fetch',
      vi.fn(async (_url, options: { signal: AbortSignal }) => {
        signal = options.signal;
        return { ok: true, json: () => pending };
      }),
    );
    const wrapper = mount(SherTopic);
    await Promise.resolve();
    wrapper.unmount();
    expect(signal?.aborted).toBe(true);
    finish(data);
    await Promise.resolve();
  });
});
