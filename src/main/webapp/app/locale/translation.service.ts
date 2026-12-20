import { type Composer } from 'vue-i18n';

import axios from 'axios';
import dayjs from 'dayjs';

import languages from '@/shared/config/languages';

export interface TranslationConfiguration {
  key: string;
  zh: string | null;
  en: string | null;
}

interface Messages {
  [key: string]: string | Messages;
}

export function applyTranslationConfiguration(messages: Messages, entries: TranslationConfiguration[], language: string): Messages {
  const result: Messages = JSON.parse(JSON.stringify(messages));
  for (const entry of entries) {
    const segments = entry.key.split('.');
    if (segments.some(segment => !/^[A-Za-z0-9_-]+$/.test(segment) || ['__proto__', 'constructor', 'prototype'].includes(segment))) {
      console.error(`Invalid translation key: ${entry.key}`);
      continue;
    }
    const value = language === 'zh-cn' ? entry.zh : entry.en;
    if (value === null) continue;
    let target = result;
    let valid = true;
    let last = segments[segments.length - 1];
    for (let index = 0; index < segments.length - 1; index++) {
      const remainder = segments.slice(index).join('.');
      if (typeof target[remainder] === 'string') {
        last = remainder;
        break;
      }
      const segment = segments[index];
      if (typeof target[segment] === 'string') {
        console.error(`Translation key conflicts with an existing message: ${entry.key}`);
        valid = false;
        break;
      }
      target[segment] ??= {};
      target = target[segment] as Messages;
    }
    if (valid && typeof target[last] !== 'object') {
      target[last] = value;
    } else if (valid) {
      console.error(`Translation key conflicts with an existing message: ${entry.key}`);
    }
  }
  return result;
}

export default class TranslationService {
  private readonly i18n: Composer;
  private readonly languages = languages();
  private readonly loadedLanguages: Set<string> = new Set();

  constructor(i18n: Composer) {
    this.i18n = i18n;
  }

  async refreshTranslation(newLanguage: string) {
    if (this.i18n && !this.loadedLanguages.has(newLanguage)) {
      const translations = await import(`../../i18n/${newLanguage}/${newLanguage}.js`);
      this.i18n.setLocaleMessage(newLanguage, translations.default);
      const response = await axios.get<TranslationConfiguration[]>('api/i18n/config');
      this.i18n.setLocaleMessage(newLanguage, applyTranslationConfiguration(translations.default, response.data, newLanguage));
      this.loadedLanguages.add(newLanguage);
    }
  }

  async reloadTranslations() {
    this.loadedLanguages.clear();
    await this.refreshTranslation(this.i18n.locale.value);
  }

  setLocale(lang: string) {
    dayjs.locale(lang);
    this.i18n.locale.value = lang;
    axios.defaults.headers.common['Accept-Language'] = lang;
    document.querySelector('html').setAttribute('lang', lang);
  }

  isLanguageSupported(lang: string) {
    return Boolean(this.languages[lang]);
  }

  getLocalStoreLanguage(): string | null {
    return localStorage.getItem('currentLanguage');
  }
}
