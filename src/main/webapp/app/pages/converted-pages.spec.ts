import { flushPromises, mount } from '@vue/test-utils';
import { afterEach, describe, expect, it, vi } from 'vitest';

import AttendanceEvents from './attendance-events/attendance-events.vue';
import EhssDashboard from './ehss-dashboard/ehss-dashboard.vue';
import HomeDisplay from './home-display/home-display.vue';

vi.mock('../../../resources/static/js/echarts.min.js', () => ({ init: undefined, default: undefined }));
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

function mockCharts() {
  const charts = new Map<
    Element,
    { setOption: ReturnType<typeof vi.fn>; resize: ReturnType<typeof vi.fn>; dispose: ReturnType<typeof vi.fn> }
  >();
  vi.stubGlobal('echarts', {
    getInstanceByDom: (element: Element) => charts.get(element),
    init: (element: Element) => {
      const chart = { setOption: vi.fn(), resize: vi.fn(), dispose: vi.fn() };
      charts.set(element, chart);
      return chart;
    },
  });
  vi.stubGlobal(
    'ResizeObserver',
    class {
      observe() {}
      disconnect() {}
    },
  );
  return charts;
}

describe('converted dashboard pages', () => {
  it('renders the home display from the original APIs and stops polling after unmount', async () => {
    vi.useFakeTimers();
    vi.spyOn(console, 'error').mockImplementation(() => {});
    vi.spyOn(console, 'log').mockImplementation(() => {});
    mockCharts();
    const topic = (legend: string, value: number) => ({ legend, category: ['Jan'], values: [value] });
    const data: Record<string, unknown> = {
      SHER: { sher: { title: 'Live SHER', subTopicMap: { a: topic('A', 1), b: topic('B', 2), c: topic('C', 3) } } },
      PLANT_STATUS: { plant_status: { subTopicMap: { running: { values: [true] } } } },
    };
    const fetchMock = vi.fn(async (url: string) => {
      const key = url.split('/').pop()!;
      return key in data ? { ok: true, json: async () => data[key] } : { ok: false, status: 503 };
    });
    vi.stubGlobal('fetch', fetchMock);
    const wrapper = mount(HomeDisplay);
    await vi.advanceTimersByTimeAsync(0);

    expect(wrapper.get('#statusLabel').text()).toBe('OPERATING');
    expect(wrapper.get('#chart-sher-title').text()).toBe('Live SHER');
    expect(wrapper.getComponent({ name: 'VChart' }).props('option')).toMatchObject({ series: expect.any(Array) });
    await vi.advanceTimersByTimeAsync(5000);
    expect(fetchMock.mock.calls.filter(([url]) => url.endsWith('/PLANT_STATUS'))).toHaveLength(2);
    wrapper.unmount();
    const calls = fetchMock.mock.calls.length;
    await vi.advanceTimersByTimeAsync(300000);
    expect(fetchMock).toHaveBeenCalledTimes(calls);
  });

  it('loads EHSS carousel and concerns, and removes its keyboard handler on unmount', async () => {
    vi.useFakeTimers();
    vi.spyOn(console, 'error').mockImplementation(() => {});
    vi.spyOn(console, 'log').mockImplementation(() => {});
    mockCharts();
    const topic = (legend: string, value: number) => ({ legend, category: ['Jan'], values: [value] });
    const data: Record<string, unknown> = {
      SHER: { sher: { title: 'EHSS SHER', subTopicMap: { a: topic('A', 1), b: topic('B', 2), c: topic('C', 3) } } },
      LEARNING_FROM_INCIDENTS: {
        learning_from_incidents: {
          title: 'Lessons',
          subTopicMap: {
            lfi: {
              values: [
                [
                  { src: '/first.png', title: 'First' },
                  { src: '/second.png', title: 'Second' },
                ],
              ],
            },
          },
        },
      },
      CONCERNS_REPORTED: {
        concerns_reported: { title: 'Concerns', subTopicMap: { ongoing: { values: [[{ description: '<img src=x>', status: 'TODO' }]] } } },
      },
    };
    vi.stubGlobal(
      'fetch',
      vi.fn(async (url: string) => {
        const key = url.split('/').pop()!;
        return key in data ? { ok: true, json: async () => data[key] } : { ok: false, status: 503 };
      }),
    );
    const wrapper = mount(EhssDashboard);
    await vi.advanceTimersByTimeAsync(0);

    expect(wrapper.get('#chart-lfi-title').text()).toBe('Lessons');
    expect(wrapper.getComponent({ name: 'VChart' }).props('option')).toMatchObject({ series: expect.any(Array) });
    expect(wrapper.findAll('#track .slide')).toHaveLength(2);
    expect(wrapper.get('#scrollList').text()).toContain('<img src=x>');
    expect(wrapper.find('#scrollList img').exists()).toBe(false);
    await wrapper.get('#nextBtn').trigger('click');
    expect(wrapper.get('#currentNum').text()).toBe('2');
    wrapper.unmount();
    const key = new KeyboardEvent('keydown', { key: 'ArrowRight', cancelable: true });
    document.dispatchEvent(key);
    expect(key.defaultPrevented).toBe(false);
    expect(vi.getTimerCount()).toBe(0);
  });
});

describe('converted attendance page', () => {
  it('queries the API, locks controls while loading, and safely renders records', async () => {
    let finish!: (value: unknown) => void;
    const pending = new Promise(resolve => (finish = resolve));
    const fetchMock = vi.fn((url: string) => {
      expect(url).toContain('/api/acs/events');
      return pending;
    });
    vi.stubGlobal('fetch', fetchMock);
    const wrapper = mount(AttendanceEvents);
    const query = fetchMock.mock.calls[0][0] as string;
    expect(query).toContain('/api/acs/events?');
    expect(query).toContain('%2B08%3A00');
    expect((wrapper.get('#queryBtn').element as HTMLButtonElement).disabled).toBe(true);

    finish({
      ok: true,
      json: async () => [{ personName: '=1+1', eventName: '<img src=x>', eventTime: '2026-01-01 08:00:00' }],
    });
    await flushPromises();
    expect(wrapper.get('#totalCount').text()).toBe('1');
    expect(wrapper.get('#tableBody').text()).toContain('<img src=x>');
    expect(wrapper.find('#tableBody img').exists()).toBe(false);
    expect((wrapper.get('#queryBtn').element as HTMLButtonElement).disabled).toBe(false);
    const createUrl = vi.spyOn(URL, 'createObjectURL').mockReturnValue('blob:test');
    vi.spyOn(URL, 'revokeObjectURL').mockImplementation(() => {});
    vi.spyOn(HTMLAnchorElement.prototype, 'click').mockImplementation(() => {});
    await wrapper.get('#exportBtn').trigger('click');
    const blob = createUrl.mock.calls[0][0];
    expect(blob).toBeInstanceOf(Blob);
    if (blob instanceof Blob) expect(await blob.text()).toContain("'=1+1");
    await wrapper
      .findAll('button')
      .find(button => button.text() === '清空')!
      .trigger('click');
    await flushPromises();
    expect(fetchMock.mock.calls.at(-1)?.[0]).toBe('/api/acs/events');
    expect((wrapper.get('#startTime').element as HTMLInputElement).value).toBe('');
    wrapper.unmount();
  });
});
