import { describe, expect, it, vi } from 'vitest';
import axios from 'axios';
import { createI18n } from 'vue-i18n';
import TranslationService, { applyTranslationConfiguration } from './translation.service';

describe('applyTranslationConfiguration', () => {
  it('overrides the selected language without changing bundled messages', () => {
    const messages = { global: { title: 'Default', other: 'Other' } };
    const entries = [
      { key: 'global.title', zh: '中文', en: 'English' },
      { key: 'custom.label', zh: '新', en: 'New' },
    ];
    expect(applyTranslationConfiguration(messages, entries, 'zh-cn')).toEqual({
      global: { title: '中文', other: 'Other' },
      custom: { label: '新' },
    });
    expect(applyTranslationConfiguration(messages, entries, 'en')).toMatchObject({ global: { title: 'English' } });
    expect(messages.global.title).toBe('Default');
  });

  describe('TranslationService', () => {
    it('loads overrides, refreshes them after edits and falls back on request failure', async () => {
      const request = vi.spyOn(axios, 'get');
      const i18n = createI18n({ legacy: false, locale: 'en' });
      const service = new TranslationService(i18n.global);
      request.mockResolvedValueOnce({ data: [{ key: 'global.title', en: 'Changed', zh: '修改' }] });
      await service.refreshTranslation('en');
      expect(i18n.global.t('global.title')).toBe('Changed');

      request.mockResolvedValueOnce({ data: [] });
      await service.reloadTranslations();
      expect(i18n.global.t('global.title')).toBe('OCMMS');

      request.mockRejectedValueOnce(new Error('offline'));
      await expect(service.reloadTranslations()).rejects.toThrow('offline');
      expect(i18n.global.t('global.title')).toBe('OCMMS');

      request.mockResolvedValueOnce({ data: [{ key: 'global.title', en: 'Retry', zh: '重试' }] });
      await service.refreshTranslation('en');
      expect(i18n.global.t('global.title')).toBe('Retry');
      request.mockRestore();
    });
  });

  it('rejects unsafe and conflicting paths without corrupting messages', () => {
    const log = vi.spyOn(console, 'error').mockImplementation(() => {});
    const messages = { global: { title: 'Default' } };
    const result = applyTranslationConfiguration(
      messages,
      [
        { key: '__proto__.polluted', zh: 'x', en: 'x' },
        { key: 'global.title.child', zh: 'x', en: 'x' },
        { key: 'global', zh: 'x', en: 'x' },
      ],
      'en',
    );
    expect(result).toEqual(messages);
    expect(log).toHaveBeenCalledTimes(3);
    log.mockRestore();
  });

  it('updates literal dotted keys and preserves missing and empty translations', () => {
    const messages = { settings: { form: { firstname: 'First name', 'firstname.placeholder': 'Your first name' } }, missing: 'Default' };
    const result = applyTranslationConfiguration(
      messages,
      [
        { key: 'settings.form.firstname', en: 'Name', zh: '姓名' },
        { key: 'settings.form.firstname.placeholder', en: 'Enter name', zh: '输入姓名' },
        { key: 'missing', en: null, zh: '存在' },
        { key: 'empty', en: '', zh: '' },
      ],
      'en',
    );
    const i18n = createI18n({ legacy: false, locale: 'en', messages: { en: result } });
    expect(i18n.global.t('settings.form.firstname')).toBe('Name');
    expect(i18n.global.t("settings.form['firstname.placeholder']")).toBe('Enter name');
    expect(i18n.global.t('missing')).toBe('Default');
    expect(i18n.global.t('empty')).toBe('');
  });

  it('round-trips every bundled translation without changing either locale', async () => {
    const [zhModule, enModule] = await Promise.all([import('../../i18n/zh-cn/zh-cn.js'), import('../../i18n/en/en.js')]);
    function flatten(source: Record<string, unknown>, prefix = '', result: Record<string, string> = {}): Record<string, string> {
      for (const [key, value] of Object.entries(source)) {
        const path = prefix ? `${prefix}.${key}` : key;
        if (typeof value === 'string') result[path] = value;
        else if (value && typeof value === 'object') flatten(value as Record<string, unknown>, path, result);
      }
      return result;
    }
    const zh = flatten(zhModule.default);
    const en = flatten(enModule.default);
    const entries = [...new Set([...Object.keys(zh), ...Object.keys(en)])].sort().map(key => ({
      key,
      zh: zh[key] ?? null,
      en: en[key] ?? null,
    }));
    expect(applyTranslationConfiguration(zhModule.default, entries, 'zh-cn')).toEqual(zhModule.default);
    expect(applyTranslationConfiguration(enModule.default, entries, 'en')).toEqual(enModule.default);
  });
});
