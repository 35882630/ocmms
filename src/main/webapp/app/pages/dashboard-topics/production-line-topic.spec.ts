import { mount } from '@vue/test-utils';
import { afterEach, describe, expect, it, vi } from 'vitest';
import ProductionLineTopic from './production-line-topic.vue';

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

function response(line: number, plan: number, throughput: number) {
  const value = (item: unknown) => ({ values: [item] });
  return {
    [`line${line}_status`]: {
      title: `Line ${line} live`,
      subTopicMap: {
        pocustomer: value('Customer'),
        product: value('grade'),
        poplan: value(plan),
        throughput: value(throughput),
        totaloutput: value(345),
      },
    },
  };
}

describe('production line topic', () => {
  it.each([
    [11, 'plant', 1500, 0.7],
    [14, 'home', 1000, 0.6],
    [15, 'home', 250, 0.8],
  ])('renders line %i data and its gauge range', async (line, variant, maximum, threshold) => {
    vi.useFakeTimers();
    const fetchMock = vi.fn(async (_url: string) => ({ ok: true, json: async () => response(line, 100, 75) }));
    vi.stubGlobal('fetch', fetchMock);
    const wrapper = mount(ProductionLineTopic, { props: { line, variant } });
    await vi.advanceTimersByTimeAsync(0);
    expect(fetchMock.mock.calls[0][0]).toBe(`/api/dashboard/LINE${line}_STATUS`);
    expect(wrapper.get(`#chart-line${line}-customer`).text()).toBe('Customer');
    expect(wrapper.get(`#chart-line${line}-completionrate`).text()).toBe('75%');
    expect(wrapper.get(`#actual-line${line}-bar`).attributes('style')).toContain('width: 75%');
    expect(wrapper.getComponent({ name: 'VChart' }).props('option')).toMatchObject({
      series: [
        {
          max: maximum,
          axisLine: { lineStyle: { color: [expect.anything(), [threshold, expect.any(String)], expect.anything()] } },
          data: [{ name: 'GRADE', value: 345 }],
        },
      ],
    });
    await vi.advanceTimersByTimeAsync(5000);
    expect(fetchMock).toHaveBeenCalledTimes(2);
    wrapper.unmount();
    await vi.advanceTimersByTimeAsync(5000);
    expect(fetchMock).toHaveBeenCalledTimes(2);
  });

  it('caps completion, handles zero plans, and reloads when the line changes', async () => {
    vi.useFakeTimers();
    const fetchMock = vi.fn(async (url: string) => ({
      ok: true,
      json: async () => (url.includes('LINE11') ? response(11, 100, 120) : response(15, 0, 10)),
    }));
    vi.stubGlobal('fetch', fetchMock);
    const wrapper = mount(ProductionLineTopic, { props: { line: 11 } });
    await vi.advanceTimersByTimeAsync(0);
    expect(wrapper.get('#chart-line11-completionrate').text()).toBe('100%');
    await wrapper.setProps({ line: 15 });
    await vi.advanceTimersByTimeAsync(0);
    expect(fetchMock.mock.calls.at(-1)?.[0]).toBe('/api/dashboard/LINE15_STATUS');
    expect(wrapper.get('#chart-line15-completionrate').text()).toBe('0%');
    wrapper.unmount();
  });
});
