import { mount } from '@vue/test-utils';
import { afterEach, describe, expect, it, vi } from 'vitest';
import SafetyDaysTopic from './safety-days-topic.vue';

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

describe('safety days topic', () => {
  it.each([
    ['plant', '#00ff87', '#ffb84d', 12, false],
    ['home', '#00BFFF', '#FFCD00', 28, true],
    ['ehss', '#00BFFF', '#FFCD00', 26, false],
  ])('renders %s with its original chart styling and data', async (variant, firstColor, secondColor, legendSize, showXAxis) => {
    vi.useFakeTimers();
    const fetchMock = vi.fn(async (_url: string) => ({
      ok: true,
      json: async () => ({
        consecutive_safety_days: {
          title: 'Safety days live',
          subTopicMap: {
            first: { legend: 'First', values: [123] },
            second: { legend: 'Second', values: [456] },
          },
        },
      }),
    }));
    vi.stubGlobal('fetch', fetchMock);
    const wrapper = mount(SafetyDaysTopic, { props: { variant, refreshInterval: 1000 } });
    await vi.advanceTimersByTimeAsync(0);
    expect(fetchMock.mock.calls[0][0]).toBe('/api/dashboard/CONSECUTIVE_SAFETY_DAYS');
    expect(wrapper.get('#chart-safety-title').text()).toBe('Safety days live');
    expect(wrapper.getComponent({ name: 'VChart' }).props('option')).toMatchObject({
      legend: { textStyle: { fontSize: legendSize }, data: ['First', 'Second'] },
      xAxis: { show: showXAxis },
      series: [
        { name: 'First', data: [123], itemStyle: { color: firstColor } },
        { name: 'Second', data: [456], itemStyle: { color: secondColor } },
      ],
    });
    await vi.advanceTimersByTimeAsync(1000);
    expect(fetchMock).toHaveBeenCalledTimes(2);
    wrapper.unmount();
    await vi.advanceTimersByTimeAsync(1000);
    expect(fetchMock).toHaveBeenCalledTimes(2);
  });
});
