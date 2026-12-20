import { mount } from '@vue/test-utils';
import { afterEach, describe, expect, it, vi } from 'vitest';
import SolarTopic from './solar-topic.vue';

vi.mock('vue-echarts', async () => {
  const { defineComponent, h } = await import('vue');
  return {
    default: defineComponent({
      name: 'VChart',
      props: { option: { type: Object, default: () => ({}) }, autoresize: Boolean, updateOptions: { type: Object, default: () => ({}) } },
      setup:
        (_props, { attrs }) =>
        () =>
          h('div', attrs),
    }),
  };
});

afterEach(() => {
  vi.useRealTimers();
  vi.unstubAllGlobals();
  vi.restoreAllMocks();
});

describe('solar topic', () => {
  it.each([
    ['plant', '#00d4ff'],
    ['home', '#00BFFF'],
  ])('renders %s chart and independently refreshes solar metrics', async (variant, color) => {
    vi.useFakeTimers();
    const fetchMock = vi.fn(async (url: string) => ({
      ok: true,
      json: async () =>
        url.endsWith('SUSTAINABILITY')
          ? {
              sustainability: {
                title: 'Energy mix',
                subTopicMap: {
                  externalgreenpower: { legend: 'External', category: ['Jan'], values: [30] },
                  internalsolarpower: { legend: 'Solar', category: ['Jan'], values: [20] },
                  gridpower: { legend: 'Grid', category: ['Jan'], values: [50] },
                },
              },
            }
          : { plant_solar: { title: 'Solar performance', subTopicMap: { first: { values: [997094] } } } },
    }));
    vi.stubGlobal('fetch', fetchMock);
    const wrapper = mount(SolarTopic, { props: { variant } });
    await vi.advanceTimersByTimeAsync(0);
    expect(wrapper.get('#chart-sustainability-title').text()).toBe('Energy mix');
    expect(wrapper.get('#solar-title').text()).toBe('Solar performance');
    expect(wrapper.get('#solarTotal').text()).toBe('1.000');
    expect(wrapper.get('#solarCo2').text()).toBe('473.771');
    expect(wrapper.get('#solarCoal').text()).toBe('398.964');
    const option = wrapper.getComponent({ name: 'VChart' }).props('option');
    expect(option.series).toEqual(
      expect.arrayContaining([expect.objectContaining({ name: 'External', data: [30], itemStyle: { color } })]),
    );
    await vi.advanceTimersByTimeAsync(5000);
    expect(fetchMock.mock.calls.filter(([url]) => url.endsWith('PLANT_SOLAR'))).toHaveLength(2);
    expect(fetchMock.mock.calls.filter(([url]) => url.endsWith('SUSTAINABILITY'))).toHaveLength(1);
    wrapper.unmount();
    await vi.advanceTimersByTimeAsync(300000);
    expect(fetchMock).toHaveBeenCalledTimes(3);
  });

  it('keeps the last solar values and reports failed metric updates', async () => {
    vi.useFakeTimers();
    vi.spyOn(console, 'error').mockImplementation(() => {});
    let metricCalls = 0;
    vi.stubGlobal(
      'fetch',
      vi.fn(async (url: string) => ({
        ok: true,
        json: async () =>
          url.endsWith('SUSTAINABILITY')
            ? {
                sustainability: {
                  title: 'Mix',
                  subTopicMap: { gridpower: { legend: 'Grid', category: ['Jan'], values: [1] } },
                },
              }
            : {
                plant_solar: {
                  title: 'Solar',
                  subTopicMap: { first: { values: [metricCalls++ === 0 ? 997094 : 'invalid'] } },
                },
              },
      })),
    );
    const wrapper = mount(SolarTopic);
    await vi.advanceTimersByTimeAsync(5000);
    expect(wrapper.get('#solarTotal').text()).toBe('1.000');
    expect(wrapper.get('[role="status"]').text()).toContain('数据更新失败');
    wrapper.unmount();
  });
});
