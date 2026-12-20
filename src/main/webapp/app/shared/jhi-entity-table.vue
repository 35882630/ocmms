<template>
  <div class="entity-table" :class="{ 'is-dense': tableColumnCount > 6 }">
    <Teleport :to="toolbarTarget ?? 'body'" :disabled="!toolbarTarget">
      <div v-if="dataColumnCount > 0" class="entity-table__toolbar">
        <div class="entity-table__toolbar-actions">
          <button
            v-if="filterAvailable"
            :id="filterButtonId"
            class="btn btn-outline-secondary entity-table__trigger"
            type="button"
            :aria-expanded="filterOpen"
            :aria-controls="filterPanelId"
            @click="toggleFilterPanel"
          >
            {{ t('global.entityTable.filterColumns') }}
          </button>
          <div ref="pickerElement" class="entity-table__picker" @focusout="handlePickerFocusOut">
            <button
              :id="pickerButtonId"
              ref="pickerButton"
              class="btn btn-outline-secondary entity-table__trigger"
              type="button"
              :aria-expanded="menuOpen"
              :aria-controls="pickerMenuId"
              @click="toggleMenu"
            >
              {{ t('global.entityTable.customizeColumns') }}
            </button>
            <div :id="pickerMenuId" ref="pickerMenu" v-show="menuOpen" class="dropdown-menu entity-table__menu" :class="{ show: menuOpen }">
              <input
                v-if="columnOptions.length > 15"
                v-model="columnSearch"
                class="form-control entity-table__search"
                type="search"
                :aria-label="t('global.entityTable.searchColumns')"
                :placeholder="t('global.entityTable.searchColumns')"
              />
              <fieldset class="entity-table__options">
                <legend class="visually-hidden">{{ t('global.entityTable.columnPickerLabel') }}</legend>
                <label v-for="column in filteredColumnOptions" :key="column.index" class="entity-table__option">
                  <input
                    type="checkbox"
                    :checked="selectedColumnIndexes.includes(column.index)"
                    @change="updateColumnVisibility(column.index, $event)"
                  />
                  <span>{{ column.label }}</span>
                </label>
              </fieldset>
              <p v-if="columnSearch && filteredColumnOptions.length === 0" class="entity-table__no-results">
                {{ t('global.entityTable.noMatchingColumns') }}
              </p>
              <div class="entity-table__menu-actions">
                <button type="button" class="btn btn-outline-secondary" @click="selectAllColumns">
                  {{ t('global.entityTable.selectAllColumns') }}
                </button>
                <button type="button" class="btn btn-outline-secondary" @click="restoreDefaultColumns">
                  {{ t('global.entityTable.restoreDefaultColumns') }}
                </button>
              </div>
              <p v-if="storageError" class="entity-table__storage-error" role="alert">
                {{ t('global.entityTable.settingsUnavailable') }}
              </p>
            </div>
          </div>
          <div class="entity-table__toolbar-extra">
            <div class="d-flex gap-1" role="group" :aria-label="t('global.entityTable.reportExportGroup')">
              <select
                v-model="selectedReportId"
                class="form-select"
                data-cy="entityReportSelect"
                :aria-label="t('global.entityTable.selectReport')"
                :disabled="isLoadingReports || reportOptions.length === 0 || isExportingReport"
              >
                <option :value="null">{{ t('global.entityTable.selectReport') }}</option>
                <option v-for="report in reportOptions" :key="report.id" :value="report.id">
                  {{ report.name }}
                </option>
              </select>
              <select
                v-model="selectedReportType"
                class="form-select"
                data-cy="entityReportFormatSelect"
                :aria-label="t('global.entityTable.reportFormat')"
                :disabled="!selectedReport || isExportingReport"
              >
                <option value="PDF">PDF</option>
                <option value="XLS">XLS</option>
                <option value="HTML">HTML</option>
                <option value="CSV">CSV</option>
              </select>
              <button
                type="button"
                class="btn btn-outline-primary"
                data-cy="entityReportExportAllButton"
                :disabled="!canExportReport"
                @click="exportAllReports"
              >
                {{ t('global.entityTable.reportExportAll') }}
              </button>
            </div>
          </div>
        </div>
        <span class="entity-table__summary" aria-live="polite">
          {{ t('global.entityTable.columnSummary', { visible: visibleColumnCount, total: dataColumnCount }) }}
        </span>
      </div>
    </Teleport>
    <div v-if="filterAvailable && filterOpen" :id="filterPanelId" class="entity-table__filter-panel">
      <fieldset class="entity-table__filter-fields">
        <legend>{{ t('global.entityTable.filterFields') }}</legend>
        <label v-for="field in filterOptions" :key="field.field" class="entity-table__filter-field">
          <span
            >{{ field.label }}<span v-if="field.isRelation"> {{ t('global.entityTable.filterById') }}</span></span
          >
          <select
            v-if="supportsRange(field)"
            v-model="filterValues[field.field].operator"
            class="form-select"
            :aria-label="t('global.entityTable.filterOperator') + ': ' + field.label"
          >
            <option value="equals">{{ t('global.entityTable.operatorEquals') }}</option>
            <option value="greaterThan">{{ t('global.entityTable.operatorGreaterThan') }}</option>
            <option value="greaterThanOrEqual">{{ t('global.entityTable.operatorGreaterThanOrEqual') }}</option>
            <option value="lessThan">{{ t('global.entityTable.operatorLessThan') }}</option>
            <option value="lessThanOrEqual">{{ t('global.entityTable.operatorLessThanOrEqual') }}</option>
            <option value="between">{{ t('global.entityTable.operatorBetween') }}</option>
          </select>
          <select
            v-if="field.filterType === 'boolean'"
            v-model="filterValues[field.field].value"
            class="form-select"
            :aria-label="t('global.entityTable.filterExactPlaceholder') + ': ' + field.label"
          >
            <option value=""></option>
            <option value="true">{{ t('global.entityTable.filterTrue') }}</option>
            <option value="false">{{ t('global.entityTable.filterFalse') }}</option>
          </select>
          <div class="entity-table__filter-inputs">
            <input
              v-if="field.filterType !== 'boolean'"
              v-model="filterValues[field.field].value"
              class="form-control"
              :type="filterInputType(field)"
              :step="field.filterType === 'number' ? 'any' : undefined"
              :aria-label="t(filterPlaceholderKey(field, filterValues[field.field]?.operator)) + ': ' + field.label"
              :placeholder="t(filterPlaceholderKey(field, filterValues[field.field]?.operator))"
            />
            <input
              v-if="supportsRange(field) && filterValues[field.field]?.operator === 'between'"
              v-model="filterValues[field.field].endValue"
              class="form-control"
              :type="filterInputType(field)"
              :step="field.filterType === 'number' ? 'any' : undefined"
              :aria-label="t('global.entityTable.filterToPlaceholder') + ': ' + field.label"
              :placeholder="t('global.entityTable.filterToPlaceholder')"
            />
          </div>
        </label>
      </fieldset>
      <p v-if="hasInvalidRange" class="entity-table__filter-error" role="alert">
        {{ t('global.entityTable.filterRangeError') }}
      </p>
      <div class="entity-table__filter-actions">
        <button type="button" class="btn btn-primary" :disabled="hasInvalidRange" @click="applyFilters">
          {{ t('global.entityTable.applyFilters') }}
        </button>
        <button type="button" class="btn btn-outline-secondary" @click="clearFilters">
          {{ t('global.entityTable.clearFilters') }}
        </button>
      </div>
    </div>
    <div :id="tableId" ref="tableContainer" class="table-responsive entity-table__viewport">
      <slot />
    </div>
  </div>
</template>

<script setup lang="ts">
import { computed, inject, nextTick, onBeforeUnmount, onMounted, provide, ref, useId } from 'vue';
import { useI18n } from 'vue-i18n';

import { useAlertService } from '@/shared/alert/alert.service';
import { applyEntityTableFilters, getEntityTableFilters, hasEntityTableFilterHandler } from '@/shared/entity-table-filters';
import { getEntityTableFilterType, type EntityTableFilterType } from '@/shared/entity-table-filter-metadata';
import { getFrontendTableColumns, type FrontendTableColumn } from '@/shared/frontend-table-configuration';
import { type IReportDefine } from '@/shared/model/report-define.model';
import {
  downloadReportBlob,
  type ReportFileFormat,
  reportExportContextKey,
  requestAllReportExport,
  requestItemReportExport,
} from '@/shared/report-export';
import ReportDefineService from '@/entities/report-define/report-define.service';

interface ColumnOption {
  index: number;
  label: string;
}

interface FilterOption {
  field: string;
  label: string;
  isRelation: boolean;
  filterType: EntityTableFilterType;
}

type RangeOperator = 'equals' | 'greaterThan' | 'greaterThanOrEqual' | 'lessThan' | 'lessThanOrEqual' | 'between';

interface FilterValue {
  operator: RangeOperator;
  value: string | number;
  endValue: string | number;
}

const unsupportedSortFields: Record<string, string[]> = {
  'document-change': ['afterMetadata', 'beforeMetadata'],
  project: ['description'],
  'project-execution-record': ['nextSteps', 'issues', 'completedWork'],
  'project-summary': ['lessonsLearned', 'executiveSummary', 'risksAndIssues', 'nextSteps', 'completedMilestones'],
  'project-task': ['description'],
  'rfid-read-record': ['rawPayload'],
  'solar-fault-diagnosis': ['evidence'],
};

const { t } = useI18n();
const reportDefineService = inject('reportDefineService', () => new ReportDefineService());
const alertService = inject('alertService', () => useAlertService(), true);
const tableId = `entity-table-${useId()}`;
const toolbarTarget = ref<HTMLElement | null>(null);
const pickerButtonId = `${tableId}-picker-button`;
const pickerMenuId = `${tableId}-picker-menu`;
const filterButtonId = `${tableId}-filter-button`;
const filterPanelId = `${tableId}-filter-panel`;
const tableContainer = ref<HTMLDivElement | null>(null);
const pickerElement = ref<HTMLDivElement | null>(null);
const pickerButton = ref<HTMLButtonElement | null>(null);
const pickerMenu = ref<HTMLDivElement | null>(null);
const tableElement = ref<HTMLTableElement | null>(null);
const tableColumnCount = ref(0);
const columnOptions = ref<ColumnOption[]>([]);
const filterOptions = ref<FilterOption[]>([]);
const filterValues = ref<Record<string, FilterValue>>({});
const columnSearch = ref('');
const selectedColumnIndexes = ref<number[]>([]);
const columnConfiguration = ref<Map<string, FrontendTableColumn>>(new Map());
const headerFields = ref<string[]>([]);
const isMobile = ref(false);
const hasUserPreference = ref(false);
const menuOpen = ref(false);
const filterOpen = ref(false);
const storageError = ref(false);
const filterAvailable = hasEntityTableFilterHandler();
const entityName = ref('');
const reportDefines = ref<IReportDefine[]>([]);
const selectedReportId = ref<number | null>(null);
const selectedReportType = ref<ReportFileFormat>('PDF');
const isLoadingReports = ref(false);
const isExportingReport = ref(false);
let mobileMediaQuery: MediaQueryList | null = null;
let tableObserver: MutationObserver | null = null;
let storageKey = '';
let disposed = false;

const normalizeEntityName = (value: string) => value.replace(/[^a-z0-9]/gi, '').toLocaleLowerCase();
const dataColumnCount = computed(() => Math.max(0, tableColumnCount.value - 1));
const reportOptions = computed(() => {
  const entityKey = normalizeEntityName(entityName.value);
  return reportDefines.value.filter(report => {
    const reportEntityKey = normalizeEntityName(report.entityName?.split('.').pop() ?? '');
    return entityKey !== '' && reportEntityKey === entityKey;
  });
});
const selectedReport = computed(() => reportOptions.value.find(report => report.id === selectedReportId.value) ?? null);
const canExportReport = computed(() => selectedReport.value?.id != null && !isExportingReport.value);
const visibleColumnLimit = computed(() => (isMobile.value ? 2 : 5));
const visibleColumnCount = computed(() => selectedColumnIndexes.value.length);
const filteredColumnOptions = computed(() => {
  const query = columnSearch.value.trim().toLocaleLowerCase();
  return query ? columnOptions.value.filter(column => column.label.toLocaleLowerCase().includes(query)) : columnOptions.value;
});
const supportsRange = (field: FilterOption) =>
  field.filterType === 'number' || field.filterType === 'date' || field.filterType === 'datetime';
const hasInvalidRange = computed(() =>
  filterOptions.value.some(field => {
    const filterValue = filterValues.value[field.field];
    if (!supportsRange(field) || filterValue?.operator !== 'between') {
      return false;
    }

    const start = normalizeFilterInput(filterValue.value);
    const end = normalizeFilterInput(filterValue.endValue);
    if (!start || !end) {
      return true;
    }
    if (field.filterType === 'number') {
      const startNumber = Number(start);
      const endNumber = Number(end);
      return !Number.isFinite(startNumber) || !Number.isFinite(endNumber) || startNumber > endNumber;
    }
    return start > end;
  }),
);
const filterInputType = (field: FilterOption) => {
  if (field.filterType === 'number' || field.isRelation || field.field.endsWith('Id')) {
    return 'number';
  }
  if (field.filterType === 'date') {
    return 'date';
  }
  if (field.filterType === 'datetime') {
    return 'datetime-local';
  }
  return 'text';
};
const filterPlaceholderKey = (field: FilterOption, operator?: RangeOperator) => {
  if (field.filterType === 'string') {
    return 'global.entityTable.filterContainsPlaceholder';
  }
  if (field.filterType === 'exact') {
    return 'global.entityTable.filterExactPlaceholder';
  }
  return operator === 'between' ? 'global.entityTable.filterFromPlaceholder' : 'global.entityTable.filterValuePlaceholder';
};
const retrieveReportDefines = async () => {
  isLoadingReports.value = true;
  try {
    reportDefines.value = await reportDefineService().retrieveForDropdown();
  } catch (error) {
    alertService.showHttpError(error.response);
  } finally {
    isLoadingReports.value = false;
  }
};

const performReportExport = async (id: number | null) => {
  const report = selectedReport.value;
  if (report?.id == null) {
    alertService.showError(t('global.entityTable.reportSelectRequired').toString());
    return;
  }
  if (isExportingReport.value) {
    return;
  }

  isExportingReport.value = true;
  try {
    const blob =
      id === null
        ? await requestAllReportExport(report.id, selectedReportType.value)
        : await requestItemReportExport(report.id, selectedReportType.value, id);
    downloadReportBlob(blob, report.name ?? report.title, selectedReportType.value);
  } catch {
    alertService.showError(t('global.entityTable.reportExportFailed').toString());
  } finally {
    isExportingReport.value = false;
  }
};

const exportAllReports = () => performReportExport(null);
const exportItemReport = (id: number | undefined) => {
  if (id == null) {
    alertService.showError(t('global.entityTable.reportInvalidItem').toString());
    return;
  }
  return performReportExport(id);
};

provide(reportExportContextKey, {
  canExport: canExportReport,
  exportItemReport,
});

const updateViewport = (event: MediaQueryListEvent) => {
  isMobile.value = event.matches;
  if (!hasUserPreference.value) {
    selectedColumnIndexes.value = defaultColumnIndexes();
    applyColumnVisibility();
  }
};

const defaultColumnIndexes = () => {
  if (!columnConfiguration.value.size) {
    return Array.from({ length: Math.min(dataColumnCount.value, visibleColumnLimit.value) }, (_, index) => index);
  }
  const indexes = headerFields.value.flatMap((field, index) => {
    const column = columnConfiguration.value.get(field);
    return (column ? column.defaultVisible : index < 5) ? [index] : [];
  });
  indexes.sort((a, b) => {
    const first = columnConfiguration.value.get(headerFields.value[a])?.displayOrder ?? a;
    const second = columnConfiguration.value.get(headerFields.value[b])?.displayOrder ?? b;
    return first - second || a - b;
  });
  return isMobile.value ? indexes.slice(0, 2) : indexes;
};

const applyColumnVisibility = () => {
  const table = tableElement.value;
  if (!table) {
    return;
  }

  const visibleIndexes = new Set(selectedColumnIndexes.value);
  const configs = headerFields.value.map(field => columnConfiguration.value.get(field));
  const orderedIndexes = configs.map((column, index) => ({ index, order: column?.displayOrder ?? index }));
  orderedIndexes.sort((a, b) => a.order - b.order || a.index - b.index);
  const reordered = orderedIndexes.some((item, index) => item.index !== index);
  table.classList.toggle('entity-table__ordered', reordered);
  for (const row of Array.from(table.rows)) {
    for (const cell of Array.from(row.cells)) {
      const isActionColumn = cell.cellIndex === tableColumnCount.value - 1;
      cell.classList.toggle('entity-table__column-hidden', !isActionColumn && !visibleIndexes.has(cell.cellIndex));
      const column = configs[cell.cellIndex];
      cell.style.order = reordered ? String(isActionColumn ? 2147483647 : (column?.displayOrder ?? cell.cellIndex)) : '';
      cell.style.width = column?.width ? `${column.width}px` : '';
      cell.style.minWidth = column?.width ? `${column.width}px` : '';
      cell.style.flexBasis = reordered ? `${column?.width || 160}px` : '';
      if (cell instanceof HTMLTableCellElement && cell.tagName === 'TH' && column) {
        const indicator = cell.querySelector<HTMLElement>('[data-filter-field]');
        if (indicator) indicator.style.display = column.sortable ? '' : 'none';
        cell.setAttribute('aria-disabled', String(!column.sortable));
      }
    }
  }
};

const preventDisabledSort = (event: Event) => {
  const target = event.target;
  if (!(target instanceof Element)) return;
  const header = target.closest<HTMLTableCellElement>('th[data-table-field]');
  const field = header?.dataset.tableField;
  if (field && columnConfiguration.value.get(field)?.sortable === false) {
    event.preventDefault();
    event.stopPropagation();
  }
};

const persistColumnIndexes = () => {
  try {
    window.localStorage.setItem(storageKey, JSON.stringify(selectedColumnIndexes.value));
    storageError.value = false;
  } catch {
    storageError.value = true;
  }
};

const loadColumnIndexes = () => {
  try {
    const saved = window.localStorage.getItem(storageKey);
    if (saved !== null) {
      const parsed: unknown = JSON.parse(saved);
      if (!Array.isArray(parsed) || !parsed.every(index => typeof index === 'number' && Number.isInteger(index))) {
        throw new TypeError('Saved column preferences are invalid');
      }

      selectedColumnIndexes.value = [...new Set(parsed.filter(index => index >= 0 && index < dataColumnCount.value))];
      hasUserPreference.value = true;
      return;
    }
  } catch {
    storageError.value = true;
  }

  selectedColumnIndexes.value = defaultColumnIndexes();
};

const selectAllColumns = () => {
  selectedColumnIndexes.value = Array.from({ length: dataColumnCount.value }, (_, index) => index);
  hasUserPreference.value = true;
  persistColumnIndexes();
  applyColumnVisibility();
};

const restoreDefaultColumns = () => {
  selectedColumnIndexes.value = defaultColumnIndexes();
  hasUserPreference.value = false;
  try {
    window.localStorage.removeItem(storageKey);
    storageError.value = false;
  } catch {
    storageError.value = true;
  }
  applyColumnVisibility();
};

const toggleFilterPanel = () => {
  filterOpen.value = !filterOpen.value;
};

const createFilterValue = (): FilterValue => ({ operator: 'equals', value: '', endValue: '' });

const normalizeFilterInput = (value: string | number): string => String(value).trim();

const serializeFilterValue = (field: FilterOption, value: string | number): string => {
  const trimmedValue = normalizeFilterInput(value);
  return field.filterType === 'datetime' && trimmedValue ? new Date(trimmedValue).toISOString() : trimmedValue;
};

const applyFilters = () => {
  const filters: Record<string, string> = {};
  for (const field of filterOptions.value) {
    const filterValue = filterValues.value[field.field] ?? createFilterValue();
    const value = serializeFilterValue(field, filterValue.value);
    if (field.filterType === 'string') {
      if (value) {
        filters[`${field.field}.contains`] = value;
      }
    } else if (supportsRange(field)) {
      if (filterValue.operator === 'between') {
        filters[`${field.field}.greaterThanOrEqual`] = value;
        filters[`${field.field}.lessThanOrEqual`] = serializeFilterValue(field, filterValue.endValue);
      } else if (value) {
        filters[`${field.field}.${filterValue.operator}`] = value;
      }
    } else if (value) {
      filters[`${field.field}.equals`] = value;
    }
  }
  applyEntityTableFilters(filters);
  filterOpen.value = false;
};

const clearFilters = () => {
  filterValues.value = Object.fromEntries(filterOptions.value.map(field => [field.field, createFilterValue()]));
  applyFilters();
};

const restoreFilterValue = (field: FilterOption, savedFilters: Record<string, string>): FilterValue => {
  const filterValue = createFilterValue();
  const prefix = `${field.field}.`;
  if (field.filterType === 'string') {
    filterValue.value = savedFilters[`${prefix}contains`] ?? '';
    return filterValue;
  }
  if (!supportsRange(field)) {
    filterValue.value = savedFilters[`${prefix}equals`] ?? '';
    return filterValue;
  }

  const lowerBound = savedFilters[`${prefix}greaterThanOrEqual`];
  const upperBound = savedFilters[`${prefix}lessThanOrEqual`];
  if (lowerBound !== undefined && upperBound !== undefined) {
    filterValue.operator = 'between';
    filterValue.value = deserializeFilterValue(field, lowerBound);
    filterValue.endValue = deserializeFilterValue(field, upperBound);
    return filterValue;
  }

  for (const operator of ['greaterThan', 'greaterThanOrEqual', 'lessThan', 'lessThanOrEqual'] as const) {
    const savedValue = savedFilters[`${prefix}${operator}`];
    if (savedValue !== undefined) {
      filterValue.operator = operator;
      filterValue.value = deserializeFilterValue(field, savedValue);
      return filterValue;
    }
  }
  filterValue.value = savedFilters[`${prefix}equals`] ?? '';
  return filterValue;
};

const deserializeFilterValue = (field: FilterOption, value: string): string => {
  if (field.filterType !== 'datetime') {
    return value;
  }
  const date = new Date(value);
  if (Number.isNaN(date.getTime())) {
    return value;
  }
  return new Date(date.getTime() - date.getTimezoneOffset() * 60_000).toISOString().slice(0, 16);
};

const updateColumnVisibility = (index: number, event: Event) => {
  const input = event.currentTarget;
  if (!(input instanceof HTMLInputElement)) {
    throw new TypeError('Expected a column visibility checkbox');
  }

  const visibleIndexes = new Set(selectedColumnIndexes.value);
  if (input.checked) {
    visibleIndexes.add(index);
  } else {
    visibleIndexes.delete(index);
  }
  selectedColumnIndexes.value = [...visibleIndexes].sort((a, b) => a - b);
  hasUserPreference.value = true;
  persistColumnIndexes();
  applyColumnVisibility();
};

const toggleMenu = () => {
  menuOpen.value = !menuOpen.value;
  if (menuOpen.value) {
    columnSearch.value = '';
    void nextTick(() => {
      const selector = columnOptions.value.length > 15 ? 'input[type="search"]' : 'input[type="checkbox"]';
      pickerMenu.value?.querySelector<HTMLInputElement>(selector)?.focus();
    });
  }
};

const handleDocumentPointerDown = (event: PointerEvent) => {
  const target = event.target;
  if (menuOpen.value && target instanceof Node && !pickerElement.value?.contains(target)) {
    menuOpen.value = false;
  }
};

const handleDocumentKeyDown = (event: KeyboardEvent) => {
  if (menuOpen.value && event.key === 'Escape') {
    menuOpen.value = false;
    pickerButton.value?.focus();
  }
};

const handlePickerFocusOut = (event: FocusEvent) => {
  const nextTarget = event.relatedTarget;
  if (!(nextTarget instanceof Node) || !pickerElement.value?.contains(nextTarget)) {
    menuOpen.value = false;
  }
};

onMounted(async () => {
  toolbarTarget.value = document.querySelector<HTMLElement>('#page-heading > .d-flex');
  entityName.value = document.querySelector<HTMLElement>('#page-heading')?.dataset.cy?.replace(/Heading$/, '') ?? '';
  void retrieveReportDefines();
  mobileMediaQuery = window.matchMedia('(max-width: 767.98px)');
  isMobile.value = mobileMediaQuery.matches;
  mobileMediaQuery.addEventListener('change', updateViewport);
  document.addEventListener('pointerdown', handleDocumentPointerDown);
  document.addEventListener('keydown', handleDocumentKeyDown);

  await nextTick();
  const table = tableContainer.value?.querySelector('table');
  const firstHeaderRow = table?.querySelector('thead tr');
  tableElement.value = table ?? null;
  tableColumnCount.value = firstHeaderRow?.querySelectorAll('th').length ?? 0;

  if (firstHeaderRow) {
    const headers = Array.from(firstHeaderRow.querySelectorAll('th'));
    headerFields.value = headers.slice(0, -1).map(header => header.dataset.tableField ?? '');
    const entityName = window.location.pathname.split('/').filter(Boolean).pop() ?? '';
    const unsupportedFields = new Set(unsupportedSortFields[entityName] ?? []);
    columnOptions.value = headers.slice(0, -1).map((header, index) => ({
      index,
      label: header.textContent?.trim() || t('global.entityTable.unnamedColumn', { number: index + 1 }),
    }));
    const seenFilterFields = new Set<string>();
    filterOptions.value = headers.slice(0, -1).flatMap((header, index) => {
      const fieldName = header.querySelector<HTMLElement>('[data-filter-field]')?.dataset.filterField;
      if (!fieldName) {
        return [];
      }
      if (unsupportedFields.has(fieldName)) {
        return [];
      }

      const isRelation = fieldName.includes('.');
      const field = isRelation ? `${fieldName.split('.')[0]}Id` : fieldName;
      if (seenFilterFields.has(field)) {
        return [];
      }
      seenFilterFields.add(field);
      return [
        {
          field,
          label: columnOptions.value[index].label,
          isRelation,
          filterType: isRelation ? 'exact' : getEntityTableFilterType(entityName, field),
        },
      ];
    });

    const savedFilters = getEntityTableFilters();
    for (const field of filterOptions.value) {
      filterValues.value[field.field] = restoreFilterValue(field, savedFilters);
    }
  }

  const actionHeader = firstHeaderRow?.querySelector('th:last-child');
  if (actionHeader && !actionHeader.textContent?.trim()) {
    const accessibleLabel = document.createElement('span');
    accessibleLabel.className = 'visually-hidden';
    accessibleLabel.textContent = t('global.entityTable.actions');
    actionHeader.append(accessibleLabel);
  }

  storageKey = `ocmms:entity-table-columns:v1:${window.location.pathname.replace(/\/+$/, '') || '/'}`;
  if (entityName.value && headerFields.value.some(Boolean)) {
    try {
      const route = window.location.pathname.split('/').filter(Boolean).pop() ?? '';
      const columns = await getFrontendTableColumns(route);
      columnConfiguration.value = new Map(columns.map(column => [column.fieldName, column]));
    } catch (error) {
      console.error('Unable to load table configuration; using local defaults.', error);
      alertService.showError(t('global.entityTable.configurationUnavailable').toString());
    }
  }
  if (disposed) return;
  loadColumnIndexes();
  applyColumnVisibility();

  if (table) {
    table.addEventListener('click', preventDisabledSort, true);
    tableObserver = new MutationObserver(applyColumnVisibility);
    tableObserver.observe(table, { childList: true, subtree: true });
  }
});

onBeforeUnmount(() => {
  disposed = true;
  mobileMediaQuery?.removeEventListener('change', updateViewport);
  tableObserver?.disconnect();
  tableElement.value?.removeEventListener('click', preventDisabledSort, true);
  document.removeEventListener('pointerdown', handleDocumentPointerDown);
  document.removeEventListener('keydown', handleDocumentKeyDown);
});
</script>

<style scoped lang="scss">
.entity-table__viewport :deep(.entity-table__ordered tr) {
  display: flex;
}

.entity-table__viewport :deep(.entity-table__ordered th),
.entity-table__viewport :deep(.entity-table__ordered td) {
  flex: 0 0 160px;
  min-width: 0;
  overflow-wrap: anywhere;
}

.entity-table__toolbar {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: 0.5rem;
}

.entity-table__picker {
  position: relative;
}

.entity-table__toolbar-actions {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: 0.5rem;
}

.entity-table__toolbar-extra {
  display: flex;
  align-items: center;
  padding: 0.25rem;
  border: 1px solid var(--bs-border-color);
  border-radius: var(--bs-border-radius);
  background-color: var(--bs-tertiary-bg);
}

.entity-table__toolbar-extra :deep(.d-flex) {
  flex-wrap: wrap;
  align-items: center;
}

.entity-table__toolbar-extra :deep(.form-select) {
  width: auto;
  min-width: 0;
  max-width: 16rem;
  min-height: 2.75rem;
  font-size: 1rem;
}

.entity-table__toolbar-extra :deep(.btn) {
  min-height: 2.75rem;
  white-space: nowrap;
}

.entity-table__summary {
  color: var(--bs-secondary-color);
  font-size: 0.875rem;
  white-space: nowrap;
}

.entity-table__trigger {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  gap: 0.5rem;
  min-height: 2.75rem;
  touch-action: manipulation;
}

.entity-table__filter-panel {
  margin-bottom: 0.75rem;
  padding: 1rem;
  border: 1px solid var(--bs-border-color);
  border-radius: var(--bs-border-radius);
  background-color: var(--bs-body-bg);
}

.entity-table__filter-fields {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(min(100%, 20rem), 1fr));
  gap: 0.75rem;
  margin: 0;
  padding: 0;
  border: 0;
}

.entity-table__filter-fields legend {
  float: none;
  width: auto;
  margin-bottom: 0.5rem;
  font-size: 1rem;
}

.entity-table__filter-field {
  display: grid;
  gap: 0.375rem;
  min-width: 0;
  font-size: 0.875rem;
}

.entity-table__filter-field .form-control {
  min-height: 2.75rem;
  font-size: 1rem;
}

.entity-table__filter-field .form-select {
  min-height: 2.75rem;
  font-size: 1rem;
}

.entity-table__filter-inputs {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(0, 1fr));
  gap: 0.5rem;
  min-width: 0;
}

.entity-table__filter-error {
  margin: 0.75rem 0 0;
  color: var(--bs-danger-text-emphasis);
  font-size: 0.875rem;
}

.entity-table__filter-actions {
  display: flex;
  flex-wrap: wrap;
  gap: 0.5rem;
  margin-top: 0.75rem;
}

.entity-table__filter-actions .btn {
  min-height: 2.75rem;
}

.entity-table__menu {
  z-index: var(--bs-dropdown-zindex, 1000);
  top: calc(100% + 0.5rem);
  inset-inline-start: 0;
  inset-inline-end: auto;
  width: min(24rem, calc(100vw - 2rem));
  max-height: min(65vh, 28rem);
  overflow: auto;
  padding: 0.5rem;
  font-size: 1rem;
  font-weight: 400;
  line-height: 1.5;
}

.entity-table__options {
  min-width: 0;
  margin: 0;
  padding: 0;
  border: 0;
}

.entity-table__search {
  margin-bottom: 0.5rem;
  font-size: 1rem;
}

.entity-table__no-results {
  margin: 0.5rem;
  color: var(--bs-secondary-color);
  font-size: 0.875rem;
}

.entity-table__option {
  display: flex;
  align-items: center;
  gap: 0.625rem;
  min-height: 2.75rem;
  padding: 0.375rem 0.5rem;
  border-radius: var(--bs-border-radius-sm);
  overflow-wrap: anywhere;
  cursor: pointer;
}

.entity-table__option:hover {
  background-color: var(--bs-dropdown-link-hover-bg);
  color: var(--bs-dropdown-link-hover-color);
}

.entity-table__option input:focus-visible {
  outline: 2px solid var(--bs-primary);
  outline-offset: 2px;
}

.entity-table__option:hover input:focus-visible {
  outline-color: var(--bs-dropdown-link-hover-color);
}

.entity-table__option input {
  flex: 0 0 auto;
  width: 1rem;
  height: 1rem;
  accent-color: var(--bs-primary);
}

.entity-table__menu-actions {
  display: flex;
  flex-wrap: wrap;
  gap: 0.5rem;
  justify-content: space-between;
  margin-top: 0.5rem;
  padding-top: 0.75rem;
  border-top: 1px solid var(--bs-border-color);
}

.entity-table__menu-actions .btn {
  min-height: 2.75rem;
}

.entity-table__storage-error {
  margin: 0.75rem 0 0;
  color: var(--bs-danger-text-emphasis);
  font-size: 0.875rem;
}

.entity-table__viewport {
  border: 1px solid var(--bs-border-color);
  border-radius: var(--bs-border-radius);
  background-color: var(--bs-body-bg);
}

.entity-table__viewport :deep(table) {
  min-width: 100%;
  margin-bottom: 0;
}

.entity-table__viewport :deep(th),
.entity-table__viewport :deep(td) {
  max-width: 16rem;
  vertical-align: middle;
  overflow-wrap: anywhere;
}

.entity-table__viewport :deep(thead th) {
  padding-block: 0.875rem;
  background-color: var(--bs-tertiary-bg);
  color: var(--bs-emphasis-color);
  font-weight: 600;
  white-space: normal;
}

.entity-table__viewport :deep(tbody td) {
  padding-block: 0.75rem;
}

.entity-table:not(.is-dense) .entity-table__viewport :deep(table.table-striped) {
  --bs-table-striped-bg: transparent;
}

.entity-table__viewport :deep(.entity-table__column-hidden) {
  display: none;
}

.entity-table__viewport :deep(tbody td:last-child) {
  min-width: 8rem;
  white-space: nowrap;
}

.entity-table__viewport :deep(tbody td:last-child .btn-group) {
  gap: 0.375rem;
}

.entity-table__viewport :deep(tbody td:last-child .btn-group > .btn) {
  border-radius: var(--bs-btn-border-radius);
}

.entity-table__viewport :deep(tbody td:last-child .btn-group > a) {
  display: inline-flex;
}

.entity-table__viewport :deep(tbody td:last-child .btn) {
  min-width: 2.75rem;
  min-height: 2.75rem;
}

@media (max-width: 767.98px) {
  .entity-table__toolbar {
    align-items: center;
  }

  .entity-table__toolbar-actions {
    width: 100%;
  }

  .entity-table__toolbar-extra {
    max-width: 100%;
  }

  .entity-table__picker {
    flex: 0 0 100%;
  }

  .entity-table__menu {
    inset-inline: 0;
    width: auto;
  }
}

@media (hover: hover) and (pointer: fine) {
  .entity-table__viewport :deep(tbody tr:hover > *) {
    background-color: var(--bs-tertiary-bg);
  }
}
</style>
