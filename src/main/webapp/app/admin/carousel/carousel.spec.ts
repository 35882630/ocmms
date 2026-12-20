import { flushPromises, mount } from '@vue/test-utils';
import axios from 'axios';
import { afterEach, describe, expect, it, vi } from 'vitest';
import Carousel from './carousel.vue';
import { HTMLButtonElement } from 'happy-dom';

const alerts = vi.hoisted(() => ({ showError: vi.fn(), showSuccess: vi.fn() }));
vi.mock('@/shared/alert/alert.service', () => ({ useAlertService: () => alerts }));
vi.mock('vue-i18n', () => ({ useI18n: () => ({ t: (key: string) => key }) }));
vi.mock('vue-router', () => ({
  useRouter: () => ({ resolve: (route: string) => ({ matched: route.startsWith('/missing') ? [] : [{}] }) }),
}));

afterEach(() => {
  vi.restoreAllMocks();
  vi.clearAllMocks();
});

describe('dashboard carousel settings', () => {
  it('adds, reorders and saves routes with independent durations', async () => {
    vi.spyOn(axios, 'get').mockResolvedValue({ data: { items: [{ route: '/plant-dashboard', intervalSeconds: 10 }] } });
    const put = vi.spyOn(axios, 'put').mockImplementation(async (_url, data) => ({ data }));
    const wrapper = mount(Carousel, { global: { stubs: ['router-link'] } });
    await flushPromises();
    await wrapper.get('button.btn-outline-primary').trigger('click');
    await wrapper.get('#carousel-route-1').setValue('/attendance-events?area=1');
    await wrapper.get('#carousel-interval-1').setValue('15');
    await wrapper.findAll('button.btn-outline-secondary')[2].trigger('click');
    await wrapper.get('form').trigger('submit');
    await flushPromises();
    expect(put).toHaveBeenCalledWith('api/admin/dashboard/carousel', {
      items: [
        { route: '/attendance-events?area=1', intervalSeconds: 15 },
        { route: '/plant-dashboard', intervalSeconds: 10 },
      ],
    });
    expect(alerts.showSuccess).toHaveBeenCalledOnce();
    wrapper.unmount();
  });

  it('rejects unknown and unsafe routes without saving', async () => {
    vi.spyOn(axios, 'get').mockResolvedValue({ data: { items: [{ route: '/home-display', intervalSeconds: 10 }] } });
    const put = vi.spyOn(axios, 'put');
    const wrapper = mount(Carousel, { global: { stubs: ['router-link'] } });
    await flushPromises();
    for (const route of ['/missing', '/example.com', '/dashboard-carousel', '/other/../dashboard-carousel']) {
      await wrapper.get('#carousel-route-0').setValue(route);
      await wrapper.get('form').trigger('submit');
    }
    expect(put).not.toHaveBeenCalled();
    expect(alerts.showError).toHaveBeenCalledTimes(4);
    wrapper.unmount();
  });

  it('disables saving after a load failure and allows retry', async () => {
    vi.spyOn(axios, 'get')
      .mockRejectedValueOnce(new Error('offline'))
      .mockResolvedValueOnce({ data: { items: [{ route: '/home-display', intervalSeconds: 10 }] } });
    const wrapper = mount(Carousel, { global: { stubs: ['router-link'] } });
    await flushPromises();
    expect((wrapper.get('button[type="submit"]').element as HTMLButtonElement).disabled).toBe(true);
    expect(alerts.showError).toHaveBeenCalledOnce();
    await wrapper.get('button.btn-secondary').trigger('click');
    await flushPromises();
    expect((wrapper.get('button[type="submit"]').element as HTMLButtonElement).disabled).toBe(false);
    wrapper.unmount();
  });
});
