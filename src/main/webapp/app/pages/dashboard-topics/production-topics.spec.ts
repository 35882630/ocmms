import { mount } from '@vue/test-utils';
import { afterEach, describe, expect, it, vi } from 'vitest';
import HeadcountTopic from './headcount-topic.vue';
import ProductPortfolioTopic from './product-portfolio-topic.vue';
import CustomerQualityTopic from './customer-quality-topic.vue';
import QrOsfTopic from './qr-osf-topic.vue';
import CapacityTopic from './capacity-topic.vue';
import EnergyIntensityTopic from './energy-intensity-topic.vue';
import ConcernIndexTopic from './concern-index-topic.vue';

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

describe('production topics', () => {
  const metric = (legend: string, value: number) => ({ legend, values: [value], category: ['Jan'] });

  it.each([
    ['plant', '#00d4ff', 12],
    ['home', '#00BFFF', 26],
  ])('renders %s headcount data and the total', async (variant, firstColor, fontSize) => {
    vi.useFakeTimers();
    const fetchMock = vi.fn(async (_url: string) => ({
      ok: true,
      json: async () => ({
        real_time_attendance: {
          title: 'Live headcount',
          subTopicMap: { headcount: { values: [1, 2, 3, 4], category: ['A', 'B', 'C', 'D'] } },
        },
      }),
    }));
    vi.stubGlobal('fetch', fetchMock);
    const wrapper = mount(HeadcountTopic, { props: { variant } });
    await vi.advanceTimersByTimeAsync(0);
    expect(fetchMock.mock.calls[0][0]).toBe('/api/dashboard/REAL_TIME_ATTENDANCE');
    expect(wrapper.get('#chart-headcount-title').text()).toBe('Live headcount');
    expect(wrapper.getComponent({ name: 'VChart' }).props('option')).toMatchObject({
      series: [
        {
          label: { fontSize },
          data: [
            { name: 'A', value: 1, itemStyle: { color: firstColor } },
            { name: 'C', value: 3 },
            { name: 'B', value: 2 },
            { name: 'D', value: 4 },
          ],
        },
      ],
      graphic: [{ style: { text: '10\nTOTAL' } }],
    });
    wrapper.unmount();
  });

  it.each([
    ['plant', '#00d4ff', 8],
    ['home', '#00BFFF', 16],
  ])('renders %s product portfolio data', async (variant, firstColor, symbolSize) => {
    vi.useFakeTimers();
    const fetchMock = vi.fn(async (_url: string) => ({
      ok: true,
      json: async () => ({
        product_portfolio: {
          title: 'Live portfolio',
          subTopicMap: {
            item: { legend: 'ITEM', category: ['Jan'], values: [50] },
            grade: { legend: 'GRADE', category: ['Jan'], values: [20] },
          },
        },
      }),
    }));
    vi.stubGlobal('fetch', fetchMock);
    const wrapper = mount(ProductPortfolioTopic, { props: { variant } });
    await vi.advanceTimersByTimeAsync(0);
    expect(fetchMock.mock.calls[0][0]).toBe('/api/dashboard/PRODUCT_PORTFOLIO');
    expect(wrapper.get('#chart-npi-title').text()).toBe('Live portfolio');
    expect(wrapper.getComponent({ name: 'VChart' }).props('option')).toMatchObject({
      xAxis: { data: ['Jan'] },
      series: [
        { name: 'GRADE', data: [20], symbolSize, itemStyle: { color: firstColor } },
        { name: 'ITEM', data: [50] },
      ],
    });
    wrapper.unmount();
  });

  it.each([
    ['plant', '#00d4ff', '20%'],
    ['home', '#00BFFF', '28%'],
  ])('renders %s customer quality data', async (variant, firstColor, barWidth) => {
    vi.useFakeTimers();
    const fetchMock = vi.fn(async (_url: string) => ({
      ok: true,
      json: async () => ({
        customer_voice_iqc_issue: {
          title: 'Live quality',
          subTopicMap: {
            customer: { legend: 'Customer', category: ['Jan'], values: [2] },
            iqc: { legend: 'IQC', category: ['Jan'], values: [3] },
          },
        },
      }),
    }));
    vi.stubGlobal('fetch', fetchMock);
    const wrapper = mount(CustomerQualityTopic, { props: { variant } });
    await vi.advanceTimersByTimeAsync(0);
    expect(fetchMock.mock.calls[0][0]).toBe('/api/dashboard/CUSTOMER_VOICE_IQC_ISSUE');
    expect(wrapper.get('#chart-customervoice-iqc-title').text()).toBe('Live quality');
    expect(wrapper.getComponent({ name: 'VChart' }).props('option')).toMatchObject({
      xAxis: { data: ['Jan'] },
      series: [
        { name: 'Customer', data: [2], barWidth, itemStyle: { color: firstColor } },
        { name: 'IQC', data: [3] },
      ],
    });
    wrapper.unmount();
  });

  it.each([
    ['plant', '#ffb84d', 8],
    ['home', '#FFCD00', 16],
  ])('renders %s QR and OSF data', async (variant, firstColor, symbolSize) => {
    vi.useFakeTimers();
    const fetchMock = vi.fn(async (_url: string) => ({
      ok: true,
      json: async () => ({
        qr_osf: {
          title: 'Live QR and OSF',
          subTopicMap: {
            qr: { legend: 'QR', category: ['Jan'], values: [98] },
            osf: { legend: 'OSF', category: ['Jan'], values: [99] },
          },
        },
      }),
    }));
    vi.stubGlobal('fetch', fetchMock);
    const wrapper = mount(QrOsfTopic, { props: { variant } });
    await vi.advanceTimersByTimeAsync(0);
    expect(fetchMock.mock.calls[0][0]).toBe('/api/dashboard/QR_OSF');
    expect(wrapper.get('#chart-qrosf-title').text()).toBe('Live QR and OSF');
    expect(wrapper.getComponent({ name: 'VChart' }).props('option')).toMatchObject({
      yAxis: { min: 95, max: 100 },
      series: [
        { name: 'QR', data: [98], symbolSize, itemStyle: { color: firstColor } },
        { name: 'OSF', data: [99] },
      ],
    });
    wrapper.unmount();
  });

  it.each([
    {
      component: CapacityTopic,
      endpoint: 'TTFG_OPMH',
      dataKey: 'ttfg_opmh',
      titleId: 'chart-ttfg-title',
      subTopicMap: { effectivecapacity: metric('Capacity', 1), ttfg: metric('TTFG', 2), opmh: metric('OPMH', 3) },
      firstSeries: 'Capacity (t)',
      secondSeries: 'TTFG (t)',
    },
    {
      component: EnergyIntensityTopic,
      endpoint: 'ENERGY_INTENSITY',
      dataKey: 'energy_intensity',
      titleId: 'chart-intensity-title',
      subTopicMap: { electric: metric('Electric', 1), water: metric('Water', 2) },
      firstSeries: 'Electric (kW·h/t)',
      secondSeries: 'Water (m³/t)',
    },
    {
      component: ConcernIndexTopic,
      endpoint: 'CONCERN_INDEX',
      dataKey: 'concern_index',
      titleId: 'chart-concern-reported-title',
      subTopicMap: { total: metric('Total', 1), pc: metric('Per capita', 2), otcr: metric('Closure', 3) },
      firstSeries: 'Total',
      secondSeries: 'Per capita',
    },
  ])(
    'renders $endpoint data for both screen styles',
    async ({ component, endpoint, dataKey, titleId, subTopicMap, firstSeries, secondSeries }) => {
      vi.useFakeTimers();
      const fetchMock = vi.fn(async (_url: string) => ({
        ok: true,
        json: async () => ({ [dataKey]: { title: 'Live topic', subTopicMap } }),
      }));
      vi.stubGlobal('fetch', fetchMock);
      for (const [variant, firstColor] of [
        ['plant', '#00d4ff'],
        ['home', '#00BFFF'],
      ]) {
        const wrapper = mount(component, { props: { variant } });
        await vi.advanceTimersByTimeAsync(0);
        expect(fetchMock.mock.calls.at(-1)?.[0]).toBe(`/api/dashboard/${endpoint}`);
        expect(wrapper.get(`#${titleId}`).text()).toBe('Live topic');
        expect(wrapper.getComponent({ name: 'VChart' }).props('option')).toMatchObject({
          xAxis: { data: ['Jan'] },
          series: [
            { name: firstSeries, data: [1], itemStyle: { color: firstColor } },
            { name: secondSeries, data: [2] },
            ...(endpoint === 'ENERGY_INTENSITY' ? [] : [{ data: [3] }]),
          ],
        });
        wrapper.unmount();
      }
    },
  );
});
