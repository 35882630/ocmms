<template>
  <div ref="rootRef" class="jhi-search-select" data-search-select @focusout="handleFocusOut">
    <div class="jhi-search-select__control" :class="$attrs.class" @click="focusInput">
      <template v-if="multiple">
        <span v-for="option in selectedOptions" :key="option.key" class="jhi-search-select__tag" :title="option.label">
          <span class="jhi-search-select__tag-label">{{ option.label }}</span>
          <button
            type="button"
            class="jhi-search-select__remove"
            :aria-label="t('global.entityFormSelect.remove', { label: option.label })"
            @mousedown.prevent
            @click.stop="removeSelection(option.value)"
          >
            <span aria-hidden="true">&times;</span>
          </button>
        </span>
      </template>
      <input
        ref="inputRef"
        v-bind="forwardedInputAttrs"
        class="jhi-search-select__input"
        type="text"
        role="combobox"
        :value="inputValue"
        :placeholder="inputPlaceholder"
        :aria-required="required ? 'true' : undefined"
        :aria-invalid="hasInvalidClass() ? 'true' : 'false'"
        :aria-expanded="isOpen ? 'true' : 'false'"
        aria-autocomplete="list"
        aria-haspopup="listbox"
        :aria-controls="listId"
        :aria-activedescendant="activeDescendantId"
        autocomplete="off"
        spellcheck="false"
        @focus="openMenu"
        @input="handleInput"
        @keydown="handleKeyDown"
      />
      <button
        v-if="!multiple && hasSelection && !isOpen"
        type="button"
        class="jhi-search-select__clear"
        :aria-label="t('global.entityFormSelect.clear')"
        @mousedown.prevent
        @click.stop="clearSelection"
      >
        <span aria-hidden="true">&times;</span>
      </button>
      <span class="jhi-search-select__caret" aria-hidden="true"></span>
    </div>
    <input v-for="(value, index) in hiddenValues" :key="`selected-${index}`" type="hidden" :name="inputName" :value="value" />
    <div v-show="isOpen" ref="menuRef" class="jhi-search-select__menu" @scroll.passive="handleScroll">
      <ul :id="listId" class="jhi-search-select__options" role="listbox" :aria-multiselectable="multiple ? 'true' : undefined">
        <li
          v-for="(option, index) in displayedOptions"
          :id="optionId(index)"
          :key="option.key"
          role="option"
          :aria-selected="isSelected(option.value) ? 'true' : 'false'"
          :aria-disabled="option.disabled ? 'true' : undefined"
          :class="{ 'is-active': index === activeIndex, 'is-disabled': option.disabled }"
          class="jhi-search-select__option"
          @mousedown.prevent
          @mouseenter="setActiveIndex(index)"
          @click="selectOption(option)"
        >
          {{ option.label }}
        </li>
      </ul>
      <p v-if="isDebouncing || isLoading" class="jhi-search-select__status" role="status" aria-live="polite">
        {{ loadingText }}
      </p>
      <div v-else-if="searchError" class="jhi-search-select__status jhi-search-select__error" role="alert">
        <span>{{ t('global.entityFormSelect.loadError') }}</span>
        <button type="button" class="btn btn-link btn-sm" @mousedown.prevent @click="retrySearch">
          {{ t('global.entityFormSelect.retry') }}
        </button>
      </div>
      <p v-else-if="searchAll && !normalizedQuery" class="jhi-search-select__status" role="status">
        {{ t('global.entityFormSelect.typeToSearchAll') }}
      </p>
      <p v-else-if="normalizedQuery && displayedOptions.length === 0" class="jhi-search-select__status" role="status">
        {{ t('global.entityFormSelect.noResults') }}
      </p>
      <button
        v-if="remoteHasMore && !isLoading && !isDebouncing && !searchError"
        type="button"
        class="jhi-search-select__load-more"
        @mousedown.prevent
        @click="loadMore"
      >
        {{ t('global.entityFormSelect.loadMore') }}
      </button>
    </div>
  </div>
</template>

<script lang="ts">
import axios from 'axios';

import {
  Comment,
  Fragment,
  Text,
  computed,
  defineComponent,
  getCurrentInstance,
  isVNode,
  nextTick,
  onBeforeUnmount,
  onMounted,
  ref,
  useAttrs,
  useSlots,
  watch,
  type PropType,
  type VNodeChild,
} from 'vue';
import { useI18n } from 'vue-i18n';

interface SearchOption {
  value: unknown;
  label: string;
  key: string | number;
  disabled: boolean;
}

function normalizeText(value: string): string {
  return value
    .normalize('NFD')
    .replace(/[\u0300-\u036f]/g, '')
    .toLocaleLowerCase();
}

function normalizeLabel(value: string): string {
  return value.replace(/\s+/g, ' ').trim();
}

function getVNodeText(node: VNodeChild): string {
  if (typeof node === 'string' || typeof node === 'number') {
    return String(node);
  }
  if (Array.isArray(node)) {
    return node.map(getVNodeText).join('');
  }
  if (!isVNode(node) || node.type === Comment) {
    return '';
  }
  if (node.type === Text) {
    return String(node.children ?? '');
  }
  return getVNodeText(node.children as VNodeChild);
}

function collectOptions(nodes: VNodeChild, options: SearchOption[] = []): SearchOption[] {
  if (Array.isArray(nodes)) {
    nodes.forEach(node => collectOptions(node, options));
    return options;
  }
  if (!isVNode(nodes) || nodes.type === Comment) {
    return options;
  }
  if (nodes.type === Fragment) {
    collectOptions(nodes.children as VNodeChild, options);
    return options;
  }
  if (typeof nodes.type === 'string' && nodes.type.toLowerCase() === 'option') {
    const label = normalizeLabel(getVNodeText(nodes.children as VNodeChild));
    const optionValue = nodes.props?.value;
    const value = optionValue === undefined ? label : optionValue;
    if (value === null && !label) {
      return options;
    }
    options.push({
      value,
      label,
      key: (nodes.key as string | number | null) ?? options.length,
      disabled: nodes.props?.disabled !== undefined && nodes.props.disabled !== false,
    });
    return options;
  }
  return options;
}

function valueIdentity(value: unknown): string | number | object | undefined | null {
  if (value === null || value === undefined) {
    return value;
  }
  if (typeof value !== 'object') {
    return value as string | number;
  }
  const record = value as Record<string, unknown>;
  if (record.id !== null && record.id !== undefined) {
    return `id:${String(record.id)}`;
  }
  if (record.login !== null && record.login !== undefined) {
    return `login:${String(record.login).toLocaleLowerCase()}`;
  }
  if (record.code !== null && record.code !== undefined) {
    return `code:${String(record.code).toLocaleLowerCase()}`;
  }
  return value;
}

function sameValue(left: unknown, right: unknown): boolean {
  return valueIdentity(left) === valueIdentity(right);
}

function getPathValue(value: unknown, path: string): unknown {
  return path.split('.').reduce<unknown>((current, segment) => {
    if (current === null || current === undefined || typeof current !== 'object') {
      return undefined;
    }
    return (current as Record<string, unknown>)[segment];
  }, value);
}

export default defineComponent({
  name: 'JhiSearchSelect',
  inheritAttrs: false,
  props: {
    modelValue: { type: [String, Number, Boolean, Object, Array, Date] as PropType<unknown>, default: null },
    required: { type: Boolean, default: false },
    multiple: { type: Boolean, default: false },
    searchUrl: { type: String, default: '' },
    searchFields: { type: String, default: '' },
    searchExactFields: { type: String, default: '' },
    searchAll: { type: Boolean, default: false },
    searchSort: { type: String, default: 'id' },
    labelFields: { type: String, default: '' },
    localSearchFields: { type: String, default: '' },
  },
  emits: ['update:modelValue'],
  setup(props, { emit }) {
    const attrs = useAttrs();
    const slots = useSlots();
    const { t } = useI18n();
    const instanceId = getCurrentInstance()?.uid ?? 0;
    const listId = `jhi-search-select-${instanceId}-listbox`;
    const rootRef = ref<HTMLElement | null>(null);
    const inputRef = ref<HTMLInputElement | null>(null);
    const menuRef = ref<HTMLElement | null>(null);
    const isOpen = ref(false);
    const searchTerm = ref('');
    const activeIndex = ref(-1);
    const remoteOptions = ref<SearchOption[]>([]);
    const remoteHasMore = ref(false);
    const remotePage = ref(0);
    const isLoading = ref(false);
    const isDebouncing = ref(false);
    const searchError = ref(false);
    const currentQuery = ref('');
    const currentPage = ref(0);
    let searchTimer: ReturnType<typeof setTimeout> | undefined;
    let searchSequence = 0;
    let searchController: AbortController | undefined;
    let allOptions: unknown[] | undefined;
    let allOptionsPromise: Promise<unknown[]> | undefined;
    let allMatchingOptions: SearchOption[] = [];

    const inputId = computed(() => (typeof attrs.id === 'string' ? attrs.id : undefined));
    const inputName = computed(() => (typeof attrs.name === 'string' ? attrs.name : undefined));
    const dataCy = computed(() => (typeof attrs['data-cy'] === 'string' ? attrs['data-cy'] : undefined));
    const hasClass = (classes: unknown, className: string): boolean => {
      if (typeof classes === 'string') {
        return classes.split(/\s+/).includes(className);
      }
      if (Array.isArray(classes)) {
        return classes.some(value => hasClass(value, className));
      }
      return typeof classes === 'object' && classes !== null && Boolean((classes as Record<string, unknown>)[className]);
    };
    const hasInvalidClass = (): boolean => hasClass(attrs.class, 'invalid');
    const forwardedInputAttrs = computed(() => {
      const forwarded: Record<string, unknown> = {};
      Object.entries(attrs).forEach(([key, value]) => {
        if (!['class', 'name', 'required', 'multiple', 'id', 'data-cy'].includes(key)) {
          forwarded[key] = value;
        }
      });
      forwarded.id = inputId.value;
      forwarded['data-cy'] = dataCy.value;
      return forwarded;
    });
    const slotOptions = computed(() => collectOptions(slots.default?.() ?? []));
    const normalizedQuery = computed(() => normalizeText(searchTerm.value.trim()));
    const labelFieldNames = computed(() =>
      props.labelFields
        .split(',')
        .map(field => field.trim())
        .filter(Boolean),
    );
    const searchFieldNames = computed(() =>
      props.searchFields
        .split(',')
        .map(field => field.trim())
        .filter(Boolean),
    );
    const exactFieldNames = computed(() =>
      props.searchExactFields
        .split(',')
        .map(field => field.trim())
        .filter(Boolean),
    );
    const localSearchFieldNames = computed(() =>
      props.localSearchFields
        .split(',')
        .map(field => field.trim())
        .filter(Boolean),
    );

    const labelFromValue = (value: unknown): string => {
      if (value === null || value === undefined) {
        return '';
      }
      if (typeof value !== 'object') {
        return String(value);
      }
      const fields = labelFieldNames.value.length > 0 ? labelFieldNames.value : ['label', 'name', 'code', 'id'];
      const labels = fields
        .map(field => getPathValue(value, field))
        .filter(fieldValue => fieldValue !== null && fieldValue !== undefined && String(fieldValue).trim() !== '')
        .map(String);
      return normalizeLabel(labels.join(' - '));
    };

    const optionFromValue = (value: unknown, key: string | number): SearchOption => ({
      value,
      label: labelFromValue(value),
      key,
      disabled: false,
    });

    const remoteOptionsFromValues = (values: unknown[]): SearchOption[] =>
      values.map((value, index) => optionFromValue(value, `remote-${String(valueIdentity(value) ?? index)}`));

    const allOptionsForLabel = computed(() => [...slotOptions.value, ...remoteOptions.value]);
    const labelForSelectedValue = (value: unknown): string =>
      allOptionsForLabel.value.find(option => sameValue(option.value, value))?.label ?? labelFromValue(value);

    const selectedValues = computed(() => {
      if (props.multiple) {
        return Array.isArray(props.modelValue) ? props.modelValue.filter(value => value !== null && value !== undefined) : [];
      }
      return props.modelValue === null || props.modelValue === undefined ? [] : [props.modelValue];
    });
    const selectedOptions = computed(() =>
      selectedValues.value.map((value, index) => ({
        value,
        label: labelForSelectedValue(value),
        key: `selected-${String(valueIdentity(value) ?? index)}`,
      })),
    );
    const hasSelection = computed(() => selectedValues.value.length > 0);
    const hiddenValues = computed(() =>
      selectedValues.value
        .map(value => {
          if (value !== null && typeof value === 'object') {
            const record = value as Record<string, unknown>;
            return record.id ?? record.login ?? record.code;
          }
          return value;
        })
        .filter((value): value is string | number | boolean => ['string', 'number', 'boolean'].includes(typeof value)),
    );

    const inputValue = computed(() => {
      if (isOpen.value) {
        return searchTerm.value;
      }
      return props.multiple ? '' : (selectedOptions.value[0]?.label ?? '');
    });
    const inputPlaceholder = computed(() =>
      !props.multiple && !isOpen.value && hasSelection.value ? '' : t('global.entityFormSelect.searchPlaceholder'),
    );
    const loadingText = computed(() => (props.searchAll ? t('global.entityFormSelect.loadingAll') : t('global.entityFormSelect.loading')));

    const optionMatchesQuery = (option: SearchOption, query: string): boolean => {
      if (!query) {
        return true;
      }
      const searchableValues = [
        option.label,
        ...localSearchFieldNames.value.map(field => {
          const value = getPathValue(option.value, field);
          return value === null || value === undefined ? '' : String(value);
        }),
      ];
      return searchableValues.some(value => normalizeText(value).includes(query));
    };

    const localMatches = computed(() => slotOptions.value.filter(option => optionMatchesQuery(option, normalizedQuery.value)));
    const displayedOptions = computed(() => {
      if (props.searchAll && !normalizedQuery.value) {
        return [];
      }
      if (props.searchAll && normalizedQuery.value) {
        return mergeOptions(localMatches.value, remoteOptions.value);
      }
      if (!normalizedQuery.value) {
        return slotOptions.value;
      }
      return mergeOptions(localMatches.value, remoteOptions.value);
    });

    const activeDescendantId = computed(() =>
      isOpen.value && activeIndex.value >= 0 && activeIndex.value < displayedOptions.value.length ? optionId(activeIndex.value) : undefined,
    );

    function optionId(index: number): string {
      return `${listId}-option-${index}`;
    }

    function mergeOptions(left: SearchOption[], right: SearchOption[]): SearchOption[] {
      const merged = [...left];
      right.forEach(option => {
        if (!merged.some(existing => sameValue(existing.value, option.value))) {
          merged.push(option);
        }
      });
      return merged;
    }

    function isSelected(value: unknown): boolean {
      return selectedValues.value.some(selected => sameValue(selected, value));
    }

    function openMenu(): void {
      if (!isOpen.value) {
        isOpen.value = true;
        searchTerm.value = '';
        activeIndex.value = -1;
      }
    }

    function closeMenu(): void {
      isOpen.value = false;
      searchTerm.value = '';
      activeIndex.value = -1;
      clearSearchTimer();
      searchController?.abort();
      searchController = undefined;
      isDebouncing.value = false;
      isLoading.value = false;
      searchError.value = false;
    }

    function focusInput(): void {
      inputRef.value?.focus();
    }

    function clearSearchTimer(): void {
      if (searchTimer !== undefined) {
        clearTimeout(searchTimer);
        searchTimer = undefined;
      }
    }

    function getSearchRequests(query: string, page: number): Record<string, unknown>[] {
      const base = { page, size: 50, sort: `${props.searchSort},asc` };
      const requests: Record<string, unknown>[] = searchFieldNames.value.map(field => ({ ...base, [`${field}.contains`]: query }));
      if (/^\d+$/.test(query)) {
        exactFieldNames.value.forEach(field => requests.push({ ...base, [`${field}.equals`]: query }));
      }
      return requests;
    }

    async function searchCriteria(query: string, sequence: number, page: number): Promise<void> {
      const requests = getSearchRequests(query, page);
      if (requests.length === 0) {
        remoteOptions.value = [];
        remoteHasMore.value = false;
        return;
      }
      const controller = new AbortController();
      searchController = controller;
      currentPage.value = page;
      try {
        const responses = await Promise.all(
          requests.map(params => axios.get<unknown[]>(props.searchUrl, { params, signal: controller.signal })),
        );
        if (sequence !== searchSequence) {
          return;
        }
        const pageValues = responses.flatMap(response => (Array.isArray(response.data) ? response.data : []));
        if (responses.some(response => !Array.isArray(response.data))) {
          throw new Error('Expected an array of search results');
        }
        const mappedOptions = remoteOptionsFromValues(pageValues);
        remoteOptions.value = page === 0 ? mergeOptions([], mappedOptions) : mergeOptions(remoteOptions.value, mappedOptions);
        remotePage.value = page;
        remoteHasMore.value = responses.some(response => {
          const total = Number(response.headers?.['x-total-count']);
          return Number.isFinite(total) ? (page + 1) * 50 < total : response.data.length === 50;
        });
        searchError.value = false;
      } catch (error) {
        if (axios.isCancel(error) || sequence !== searchSequence) {
          return;
        }
        searchError.value = true;
        remoteHasMore.value = false;
      } finally {
        if (sequence === searchSequence) {
          isLoading.value = false;
          searchController = undefined;
        }
      }
    }

    async function fetchAllOptions(): Promise<unknown[]> {
      if (allOptions) {
        return allOptions;
      }
      if (allOptionsPromise) {
        return allOptionsPromise;
      }
      allOptionsPromise = (async () => {
        const values: unknown[] = [];
        const pageSize = 100;
        let page = 0;
        while (true) {
          const response = await axios.get<unknown[]>(props.searchUrl, {
            params: { page, size: pageSize, sort: `${props.searchSort},asc` },
          });
          if (!Array.isArray(response.data)) {
            throw new Error('Expected an array of user results');
          }
          values.push(...response.data);
          const total = Number(response.headers?.['x-total-count']);
          if (values.length === 0 || (Number.isFinite(total) ? values.length >= total : response.data.length < pageSize)) {
            break;
          }
          page += 1;
        }
        return values;
      })();
      try {
        allOptions = await allOptionsPromise;
        return allOptions;
      } finally {
        allOptionsPromise = undefined;
      }
    }

    async function searchAllOptions(query: string, sequence: number): Promise<void> {
      try {
        const values = await fetchAllOptions();
        if (sequence !== searchSequence) {
          return;
        }
        allMatchingOptions = remoteOptionsFromValues(values).filter(option => optionMatchesQuery(option, query));
        remoteOptions.value = allMatchingOptions.slice(0, 50);
        remoteHasMore.value = allMatchingOptions.length > remoteOptions.value.length;
        searchError.value = false;
      } catch {
        if (sequence !== searchSequence) {
          return;
        }
        allOptionsPromise = undefined;
        searchError.value = true;
      } finally {
        if (sequence === searchSequence) {
          isLoading.value = false;
        }
      }
    }

    function startSearch(query: string): void {
      clearSearchTimer();
      searchController?.abort();
      searchController = undefined;
      searchSequence += 1;
      const sequence = searchSequence;
      currentQuery.value = query;
      currentPage.value = 0;
      remoteOptions.value = [];
      remoteHasMore.value = false;
      remotePage.value = 0;
      allMatchingOptions = [];
      searchError.value = false;
      isLoading.value = false;
      isDebouncing.value = Boolean(query && (props.searchAll || props.searchUrl));
      if (!query || !props.searchUrl) {
        isDebouncing.value = false;
        return;
      }
      searchTimer = setTimeout(() => {
        searchTimer = undefined;
        isDebouncing.value = false;
        isLoading.value = true;
        if (props.searchAll) {
          void searchAllOptions(query, sequence);
        } else {
          void searchCriteria(query, sequence, 0).finally(() => {
            if (sequence === searchSequence) {
              isLoading.value = false;
            }
          });
        }
      }, 250);
    }

    async function loadMore(): Promise<void> {
      if (!remoteHasMore.value || isLoading.value || !currentQuery.value) {
        return;
      }
      if (props.searchAll) {
        const nextCount = remoteOptions.value.length + 50;
        remoteOptions.value = allMatchingOptions.slice(0, nextCount);
        remoteHasMore.value = nextCount < allMatchingOptions.length;
        return;
      }
      isLoading.value = true;
      await searchCriteria(currentQuery.value, searchSequence, remotePage.value + 1);
    }

    function retrySearch(): void {
      searchError.value = false;
      isLoading.value = true;
      if (props.searchAll) {
        void searchAllOptions(currentQuery.value, searchSequence);
      } else {
        void searchCriteria(currentQuery.value, searchSequence, currentPage.value);
      }
    }

    function handleInput(event: Event): void {
      searchTerm.value = (event.target as HTMLInputElement).value;
      activeIndex.value = -1;
    }

    function setActiveIndex(index: number): void {
      if (!displayedOptions.value[index]?.disabled) {
        activeIndex.value = index;
      }
    }

    function moveActiveIndex(direction: 1 | -1): void {
      const options = displayedOptions.value;
      if (options.length === 0) {
        activeIndex.value = -1;
        return;
      }
      let candidate = activeIndex.value;
      for (let count = 0; count < options.length; count += 1) {
        candidate = (candidate + direction + options.length) % options.length;
        if (!options[candidate].disabled) {
          activeIndex.value = candidate;
          nextTick(() => document.getElementById(optionId(candidate))?.scrollIntoView?.({ block: 'nearest' }));
          return;
        }
      }
      activeIndex.value = -1;
    }

    function handleKeyDown(event: KeyboardEvent): void {
      if (event.key === 'ArrowDown' || event.key === 'ArrowUp') {
        event.preventDefault();
        if (!isOpen.value) {
          openMenu();
        }
        moveActiveIndex(event.key === 'ArrowDown' ? 1 : -1);
      } else if (event.key === 'Enter') {
        if (!isOpen.value) {
          event.preventDefault();
          openMenu();
        } else if (activeIndex.value >= 0 && displayedOptions.value[activeIndex.value]) {
          event.preventDefault();
          selectOption(displayedOptions.value[activeIndex.value]);
        }
      } else if (event.key === 'Escape' && isOpen.value) {
        event.preventDefault();
        closeMenu();
      } else if (event.key === 'Backspace' && props.multiple && !searchTerm.value && selectedValues.value.length > 0) {
        removeSelection(selectedValues.value[selectedValues.value.length - 1]);
      }
    }

    function selectOption(option: SearchOption): void {
      if (option.disabled) {
        return;
      }
      if (props.multiple) {
        const selected = selectedValues.value;
        const existingIndex = selected.findIndex(value => sameValue(value, option.value));
        const nextValues = existingIndex >= 0 ? selected.filter((_, index) => index !== existingIndex) : [...selected, option.value];
        emit('update:modelValue', nextValues);
        searchTerm.value = '';
        activeIndex.value = -1;
        nextTick(focusInput);
        return;
      }
      emit('update:modelValue', option.value);
      closeMenu();
    }

    function removeSelection(value: unknown): void {
      emit(
        'update:modelValue',
        selectedValues.value.filter(selected => !sameValue(selected, value)),
      );
      nextTick(focusInput);
    }

    function clearSelection(): void {
      emit('update:modelValue', null);
      nextTick(focusInput);
    }

    function handleFocusOut(event: FocusEvent): void {
      const nextTarget = event.relatedTarget;
      if (nextTarget instanceof Node && rootRef.value?.contains(nextTarget)) {
        return;
      }
      closeMenu();
    }

    function handleScroll(): void {
      const menu = menuRef.value;
      if (menu && menu.scrollHeight - menu.scrollTop - menu.clientHeight < 48) {
        void loadMore();
      }
    }

    watch(searchTerm, value => {
      if (isOpen.value) {
        startSearch(value.trim());
      }
    });

    onMounted(() => {
      const label = rootRef.value?.closest('.mb-3')?.querySelector('label');
      if (label instanceof HTMLLabelElement && inputId.value) {
        label.htmlFor = inputId.value;
      }
    });

    onBeforeUnmount(() => {
      clearSearchTimer();
      searchController?.abort();
      searchSequence += 1;
    });

    return {
      activeDescendantId,
      activeIndex,
      clearSelection,
      dataCy,
      displayedOptions,
      focusInput,
      forwardedInputAttrs,
      handleFocusOut,
      handleInput,
      handleKeyDown,
      handleScroll,
      hasSelection,
      hiddenValues,
      inputId,
      inputName,
      inputPlaceholder,
      inputRef,
      inputValue,
      isDebouncing,
      isLoading,
      isOpen,
      isSelected,
      labelForSelectedValue,
      listId,
      loadMore,
      loadingText,
      menuRef,
      normalizedQuery,
      optionId,
      openMenu,
      remoteHasMore,
      removeSelection,
      retrySearch,
      rootRef,
      searchError,
      selectOption,
      selectedOptions,
      setActiveIndex,
      t,
      hasInvalidClass,
    };
  },
});
</script>

<style scoped>
.jhi-search-select {
  position: relative;
  width: 100%;
  min-width: 0;
}

.jhi-search-select__control {
  position: relative;
  display: flex;
  min-height: calc(1.5em + 0.75rem + 2px);
  align-items: center;
  flex-wrap: wrap;
  gap: 0.25rem;
  padding: 0.25rem 2.5rem 0.25rem 0.75rem;
  border: 1px solid var(--bs-border-color);
  border-radius: var(--bs-border-radius);
  background-color: var(--bs-body-bg);
  color: var(--bs-body-color);
  cursor: text;
  transition:
    border-color 0.15s ease-in-out,
    box-shadow 0.15s ease-in-out;
}

.jhi-search-select__control.form-select {
  appearance: none;
  background-image: none;
}

.jhi-search-select__control:has(.jhi-search-select__input:focus-visible) {
  border-color: var(--bs-primary);
  outline: 2px solid var(--bs-primary);
  outline-offset: 2px;
  box-shadow: 0 0 0 0.25rem rgba(var(--bs-primary-rgb), 0.2);
}

.jhi-search-select__control.invalid {
  border-color: var(--bs-form-invalid-border-color, var(--bs-danger));
}

.jhi-search-select__control.valid {
  border-color: var(--bs-form-valid-border-color, var(--bs-success));
}

.jhi-search-select__input {
  flex: 1 1 5rem;
  min-width: 3rem;
  padding: 0;
  border: 0;
  background: transparent;
  color: inherit;
  font: inherit;
}

.jhi-search-select__input:focus-visible {
  outline: none;
}

.jhi-search-select__input::placeholder {
  color: var(--bs-secondary-color);
  opacity: 1;
}

.jhi-search-select__tag {
  display: inline-flex;
  max-width: 100%;
  align-items: center;
  gap: 0.125rem;
  padding: 0.125rem 0.25rem 0.125rem 0.5rem;
  border-radius: var(--bs-border-radius-pill);
  background-color: var(--bs-secondary-bg);
  color: var(--bs-body-color);
  font-size: 0.875rem;
}

.jhi-search-select__tag-label {
  min-width: 0;
  overflow-wrap: anywhere;
}

.jhi-search-select__remove,
.jhi-search-select__clear {
  display: inline-grid;
  min-width: 1.75rem;
  min-height: 1.75rem;
  place-items: center;
  padding: 0;
  border: 0;
  border-radius: var(--bs-border-radius-pill);
  background: transparent;
  color: inherit;
  font: inherit;
  line-height: 1;
  cursor: pointer;
  touch-action: manipulation;
}

.jhi-search-select__remove:focus-visible,
.jhi-search-select__clear:focus-visible,
.jhi-search-select__load-more:focus-visible {
  outline: 2px solid var(--bs-primary);
  outline-offset: 2px;
}

.jhi-search-select__caret {
  position: absolute;
  top: 50%;
  right: 0.9rem;
  width: 0;
  height: 0;
  border-top: 0.3rem solid currentColor;
  border-right: 0.25rem solid transparent;
  border-left: 0.25rem solid transparent;
  opacity: 0.65;
  pointer-events: none;
  transform: translateY(-30%);
}

.jhi-search-select__menu {
  position: absolute;
  z-index: 20;
  top: calc(100% + 0.25rem);
  right: 0;
  left: 0;
  max-height: min(18rem, 40vh);
  overflow: auto;
  border: 1px solid var(--bs-border-color);
  border-radius: var(--bs-border-radius);
  background: var(--bs-body-bg);
  box-shadow: var(--bs-box-shadow);
  color: var(--bs-body-color);
  overscroll-behavior: contain;
}

.jhi-search-select__options {
  margin: 0;
  padding: 0.25rem;
  list-style: none;
}

.jhi-search-select__option {
  min-height: 2.5rem;
  padding: 0.5rem 0.75rem;
  border-radius: var(--bs-border-radius-sm);
  overflow-wrap: anywhere;
  cursor: pointer;
}

.jhi-search-select__option.is-active {
  background: var(--bs-tertiary-bg);
  outline: 1px solid var(--bs-primary);
  outline-offset: -1px;
}

.jhi-search-select__option.is-disabled {
  color: var(--bs-secondary-color);
  cursor: not-allowed;
}

.jhi-search-select__option:active {
  background: var(--bs-secondary-bg);
}

.jhi-search-select__status {
  margin: 0;
  padding: 0.5rem 0.75rem;
  color: var(--bs-secondary-color);
  font-size: 0.875rem;
}

.jhi-search-select__error {
  color: var(--bs-danger-text, var(--bs-danger));
}

.jhi-search-select__load-more {
  display: block;
  width: 100%;
  min-height: 2.75rem;
  padding: 0.5rem 0.75rem;
  border: 0;
  border-top: 1px solid var(--bs-border-color);
  background: transparent;
  color: var(--bs-link-color);
  text-align: center;
  cursor: pointer;
  touch-action: manipulation;
}

@media (hover: hover) and (pointer: fine) {
  .jhi-search-select__option:not(.is-disabled):hover,
  .jhi-search-select__remove:hover,
  .jhi-search-select__clear:hover,
  .jhi-search-select__load-more:hover {
    background: var(--bs-tertiary-bg);
  }
}

@media (pointer: coarse) {
  .jhi-search-select__control {
    min-height: 2.75rem;
  }

  .jhi-search-select__option {
    min-height: 2.75rem;
  }

  .jhi-search-select__remove,
  .jhi-search-select__clear {
    min-width: 2.75rem;
    min-height: 2.75rem;
  }
}

@media (prefers-reduced-motion: reduce) {
  .jhi-search-select__control {
    transition: none;
  }
}
</style>
