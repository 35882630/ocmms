import { beforeEach, describe, expect, it, vi } from 'vitest';
import { flushPromises, mount } from '@vue/test-utils';
import axios from 'axios';
import TranslationManagement from './translation-management.vue';

const alerts = { showError: vi.fn(), showHttpError: vi.fn(), showSuccess: vi.fn() };
vi.mock('@/shared/alert/alert.service', () => ({ useAlertService: () => alerts }));

describe('translation management', () => {
  beforeEach(() => {
    vi.clearAllMocks();
  });

  it('edits an existing translation and refreshes the active locale', async () => {
    const get = vi.spyOn(axios, 'get').mockResolvedValue({ data: [] });
    const put = vi.spyOn(axios, 'put').mockResolvedValue({ data: {} });
    const reloadTranslations = vi.fn().mockResolvedValue(undefined);
    const wrapper = mount(TranslationManagement, { global: { provide: { translationService: { reloadTranslations } } } });
    await vi.waitFor(() => expect(wrapper.find('tbody button').exists()).toBe(true), { timeout: 10000 });
    await wrapper.get('#translation-search').setValue('global.title');
    await wrapper.get('tbody button').trigger('click');
    await wrapper.get('#translation-zh').setValue('标题');
    await wrapper.get('#translation-en').setValue('Title');
    await wrapper.get('form').trigger('submit');
    await flushPromises();
    expect(put).toHaveBeenCalledWith('api/admin/i18n/config', { key: 'global.title', zh: '标题', en: 'Title' });
    expect(reloadTranslations).toHaveBeenCalledOnce();
    expect(alerts.showSuccess).toHaveBeenCalledOnce();
    wrapper.unmount();
    get.mockRestore();
    put.mockRestore();
  });

  it('reports a swallowed authentication failure rather than claiming success', async () => {
    const get = vi.spyOn(axios, 'get').mockResolvedValue({ data: [] });
    const put = vi.spyOn(axios, 'put').mockResolvedValue(undefined);
    const reloadTranslations = vi.fn();
    const wrapper = mount(TranslationManagement, { global: { provide: { translationService: { reloadTranslations } } } });
    await vi.waitFor(() => expect(wrapper.find('tbody button').exists()).toBe(true), { timeout: 10000 });
    await wrapper.get('#translation-key').setValue('custom.label');
    await wrapper.get('#translation-zh').setValue('中文');
    await wrapper.get('#translation-en').setValue('English');
    await wrapper.get('form').trigger('submit');
    await flushPromises();
    expect(alerts.showError).toHaveBeenCalledOnce();
    expect(alerts.showSuccess).not.toHaveBeenCalled();
    expect(reloadTranslations).not.toHaveBeenCalled();
    wrapper.unmount();
    get.mockRestore();
    put.mockRestore();
  });

  it('saves an imported dotted key even when its prefix is another translation', async () => {
    const entry = { key: 'settings.form.firstname.placeholder', zh: '提示', en: '' };
    const get = vi.spyOn(axios, 'get').mockResolvedValue({ data: [entry] });
    const put = vi.spyOn(axios, 'put').mockResolvedValue({ data: entry });
    const reloadTranslations = vi.fn().mockResolvedValue(undefined);
    const wrapper = mount(TranslationManagement, { global: { provide: { translationService: { reloadTranslations } } } });
    await vi.waitFor(() => expect(wrapper.find('tbody button').exists()).toBe(true), { timeout: 10000 });
    await wrapper.get('#translation-search').setValue(entry.key);
    await wrapper.get('tbody button').trigger('click');
    await wrapper.get('form').trigger('submit');
    await flushPromises();
    expect(put).toHaveBeenCalledWith('api/admin/i18n/config', entry);
    expect(reloadTranslations).toHaveBeenCalledOnce();
    wrapper.unmount();
    get.mockRestore();
    put.mockRestore();
  });
});
