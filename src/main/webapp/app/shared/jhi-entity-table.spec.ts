import { type Ref, defineComponent, h, ref } from 'vue';
import { afterEach, describe, expect, it, vi } from 'vitest';
import { flushPromises, mount } from '@vue/test-utils';
import axios from 'axios';

import {
  applyEntityTableFilters,
  getCurrentEntityTableFilterParams,
  registerEntityTableFilterHandler,
} from '@/shared/entity-table-filters';

import JhiEntityTable from './jhi-entity-table.vue';
import JhiReportExportButton from './jhi-report-export-button.vue';

const storageKey = () => `ocmms:entity-table-columns:v1:${window.location.pathname.replace(/\/+$/, '') || '/'}`;

const mountFilterList = (page: Ref<number>, retrieve: () => unknown) =>
  mount(
    defineComponent({
      setup() {
        registerEntityTableFilterHandler(page, retrieve);
        return () => h('div');
      },
    }),
  );

const mountTable = (headers: string) =>
  mount(JhiEntityTable, {
    attachTo: document.body,
    global: {
      provide: {
        alertService: { showError: vi.fn(), showHttpError: vi.fn() },
      },
    },
    slots: {
      default: `
        <table>
          <thead><tr>${headers}</tr></thead>
          <tbody><tr>${headers
            .replace(/<th[^>]*><\/th>$/, '<th></th>')
            .replace(/<th/g, '<td')
            .replace(/<\/th>/g, '</td>')}</tr></tbody>
        </table>
      `,
    },
  });

describe('JhiEntityTable', () => {
  afterEach(() => {
    vi.unstubAllGlobals();
    vi.restoreAllMocks();
    window.localStorage.removeItem(storageKey());
  });

  it('applies configured defaults, ordering, width and disabled sorting while retaining saved preferences', async () => {
    const originalPath = window.location.pathname;
    window.history.pushState({}, '', '/asset-status');
    const heading = document.createElement('h2');
    heading.id = 'page-heading';
    heading.dataset.cy = 'AssetStatusHeading';
    document.body.append(heading);
    const base = { entityRoute: 'asset-status', tableName: 'asset_status', displayField: '', sortField: '', labelKey: '', canSort: true };
    vi.spyOn(axios, 'get').mockResolvedValue({
      data: [
        { ...base, id: 1, fieldName: 'id', sortable: true, defaultVisible: false, width: 0, displayOrder: 1 },
        { ...base, id: 2, fieldName: 'code', sortable: false, defaultVisible: true, width: 240, displayOrder: 0 },
      ],
    });
    const changeOrder = vi.fn();
    const createWrapper = () =>
      mount(JhiEntityTable, {
        attachTo: document.body,
        global: {
          provide: {
            alertService: { showError: vi.fn(), showHttpError: vi.fn() },
            reportDefineService: () => ({ retrieveForDropdown: vi.fn().mockResolvedValue([]) }),
          },
        },
        slots: {
          default: () =>
            h('table', [
              h('thead', [
                h('tr', [
                  h('th', { 'data-table-field': 'id' }, 'ID'),
                  h('th', { 'data-table-field': 'code', onClick: changeOrder }, [h('span', { 'data-filter-field': 'code' }, 'Code')]),
                  h('th'),
                ]),
              ]),
              h('tbody', [h('tr', [h('td', '1'), h('td', 'A'), h('td')])]),
            ]),
        },
      });
    let wrapper = createWrapper();
    await flushPromises();
    expect(wrapper.get('thead th:first-child').classes()).toContain('entity-table__column-hidden');
    expect(wrapper.get('thead th:nth-child(2)').attributes('style')).toContain('240px');
    expect(wrapper.get('table').classes()).toContain('entity-table__ordered');
    await wrapper.get('thead th:nth-child(2)').trigger('click');
    expect(changeOrder).not.toHaveBeenCalled();
    wrapper.unmount();

    window.localStorage.setItem(storageKey(), JSON.stringify([0]));
    wrapper = createWrapper();
    await flushPromises();
    expect(wrapper.get('thead th:first-child').classes()).not.toContain('entity-table__column-hidden');
    expect(wrapper.get('thead th:nth-child(2)').classes()).toContain('entity-table__column-hidden');
    wrapper.unmount();
    window.localStorage.removeItem(storageKey());
    heading.remove();
    window.history.pushState({}, '', originalPath);
  });

  it('keeps report controls without an empty-configuration message', async () => {
    const wrapper = mount(JhiEntityTable, {
      attachTo: document.body,
      global: {
        provide: {
          alertService: { showError: vi.fn(), showHttpError: vi.fn() },
          reportDefineService: () => ({ retrieveForDropdown: vi.fn().mockResolvedValue([]) }),
        },
      },
      slots: {
        default: '<table><thead><tr><th>ID</th><th></th></tr></thead><tbody><tr><td>1</td><td></td></tr></tbody></table>',
      },
    });

    await flushPromises();

    expect(wrapper.find('[data-cy="entityReportSelect"]').exists()).toBe(true);
    expect(wrapper.find('.entity-table__toolbar-extra small').exists()).toBe(false);
    wrapper.unmount();
  });

  it('allows selecting columns and restores the saved selection for that route', async () => {
    const headers = '<th>ID</th><th>Name</th><th>Code</th><th>Created</th><th>Status</th><th>Owner</th><th></th>';
    let wrapper = mountTable(headers);

    await flushPromises();

    expect(wrapper.find('thead th:nth-child(6)').classes()).toContain('entity-table__column-hidden');
    expect(wrapper.classes()).toContain('is-dense');
    expect(wrapper.find('thead th:last-child .visually-hidden').exists()).toBe(true);
    const trigger = wrapper.get('.entity-table__trigger');
    expect(trigger.attributes('aria-expanded')).toBe('false');

    await trigger.trigger('click');
    const checkboxes = wrapper.findAll('.entity-table__menu input[type="checkbox"]');
    expect(checkboxes).toHaveLength(6);
    expect(wrapper.get('.entity-table__menu').isVisible()).toBe(true);

    await checkboxes[1].setValue(false);
    await checkboxes[5].setValue(true);
    expect(wrapper.find('thead th:nth-child(2)').classes()).toContain('entity-table__column-hidden');
    expect(wrapper.find('thead th:nth-child(6)').classes()).not.toContain('entity-table__column-hidden');
    wrapper.unmount();

    wrapper = mountTable(headers);
    await flushPromises();

    expect(wrapper.find('thead th:nth-child(2)').classes()).toContain('entity-table__column-hidden');
    expect(wrapper.find('thead th:nth-child(6)').classes()).not.toContain('entity-table__column-hidden');

    const originalPath = window.location.pathname;
    window.history.pushState({}, '', `${originalPath.replace(/\/$/, '')}/other-entity`);
    const otherEntityWrapper = mountTable(headers);
    await flushPromises();
    expect(otherEntityWrapper.find('thead th:nth-child(2)').classes()).not.toContain('entity-table__column-hidden');
    expect(otherEntityWrapper.find('thead th:nth-child(6)').classes()).toContain('entity-table__column-hidden');
    otherEntityWrapper.unmount();
    window.history.pushState({}, '', originalPath);

    await wrapper.get('.entity-table__trigger').trigger('click');
    await wrapper.get('.entity-table__menu-actions button:first-child').trigger('click');
    expect(wrapper.find('thead th:nth-child(6)').classes()).not.toContain('entity-table__column-hidden');

    await wrapper.get('.entity-table__menu-actions button:last-child').trigger('click');
    expect(wrapper.find('thead th:nth-child(2)').classes()).not.toContain('entity-table__column-hidden');
    expect(wrapper.find('thead th:nth-child(6)').classes()).toContain('entity-table__column-hidden');
    expect(window.localStorage.getItem(storageKey())).toBeNull();

    document.dispatchEvent(new KeyboardEvent('keydown', { key: 'Escape' }));
    await flushPromises();
    expect(wrapper.get('.entity-table__trigger').attributes('aria-expanded')).toBe('false');
    expect(document.activeElement).toBe(wrapper.get('.entity-table__trigger').element);
    wrapper.unmount();
  });

  it('uses the smaller visible-column limit on mobile', async () => {
    vi.spyOn(window, 'matchMedia').mockImplementation(
      () =>
        ({
          matches: true,
          addEventListener: vi.fn(),
          removeEventListener: vi.fn(),
        }) as unknown as MediaQueryList,
    );

    const wrapper = mountTable('<th>ID</th><th>Name</th><th>Code</th><th>Created</th><th>Status</th><th></th>');

    await flushPromises();

    expect(wrapper.find('thead th:nth-child(3)').classes()).toContain('entity-table__column-hidden');
    expect(wrapper.find('thead th:nth-child(5)').classes()).toContain('entity-table__column-hidden');
    expect(wrapper.find('thead th:last-child').classes()).not.toContain('entity-table__column-hidden');
    wrapper.unmount();
  });

  it('filters large column lists while preserving checkbox selection', async () => {
    const headers = `${Array.from({ length: 16 }, (_, index) => `<th>Column ${index + 1}</th>`).join('')}<th></th>`;
    const wrapper = mountTable(headers);

    await flushPromises();
    await wrapper.get('.entity-table__trigger').trigger('click');

    const search = wrapper.get('.entity-table__search');
    await search.setValue('Column 16');

    expect(wrapper.findAll('.entity-table__option')).toHaveLength(1);
    await wrapper.get('.entity-table__option input').setValue(true);
    expect(wrapper.find('thead th:nth-child(16)').classes()).not.toContain('entity-table__column-hidden');

    await search.setValue('no such column');
    expect(wrapper.find('.entity-table__no-results').exists()).toBe(true);
    wrapper.unmount();
  });

  it('submits column criteria to the entity list handler', async () => {
    const originalPath = window.location.pathname;
    window.history.pushState({}, '', '/equipment');
    const page = ref(1);
    const retrieve = vi.fn();
    const list = mountFilterList(page, retrieve);
    const wrapper = mountTable(
      '<th><span data-filter-field="id">ID</span></th><th><span data-filter-field="description">Description</span></th><th><span data-filter-field="ehssCritical">Critical</span></th><th></th>',
    );

    await flushPromises();
    await wrapper.get('.entity-table__toolbar-actions button:first-child').trigger('click');
    const filters = wrapper.findAll('.entity-table__filter-field input');
    await filters[0].setValue('42');
    await filters[1].setValue('GUARD HOUSE');
    await wrapper.findAll('.entity-table__filter-field select')[1].setValue('true');
    await wrapper.get('.entity-table__filter-actions button:first-child').trigger('click');

    expect(getCurrentEntityTableFilterParams()).toEqual({
      'id.equals': '42',
      'description.contains': 'GUARD HOUSE',
      'ehssCritical.equals': 'true',
    });
    expect(retrieve).toHaveBeenCalledOnce();
    wrapper.unmount();
    list.unmount();
    applyEntityTableFilters({}, '/equipment');
    window.history.pushState({}, '', originalPath);
  });

  it('applies a numeric comparison and inclusive date-time range', async () => {
    const originalPath = window.location.pathname;
    window.history.pushState({}, '', '/equipment');
    const page = ref(1);
    const retrieve = vi.fn();
    const list = mountFilterList(page, retrieve);
    const wrapper = mountTable(
      '<th><span data-filter-field="id">ID</span></th><th><span data-filter-field="createdDate">Created</span></th><th></th>',
    );
    const start = '2024-01-01T10:00';
    const end = '2024-01-01T17:00';

    await flushPromises();
    await wrapper.get('.entity-table__toolbar-actions button:first-child').trigger('click');
    const operators = wrapper.findAll('.entity-table__filter-field select');
    await operators[0].setValue('greaterThan');
    await operators[1].setValue('between');
    const inputs = wrapper.findAll('.entity-table__filter-field input');
    await inputs[0].setValue('10');
    await inputs[1].setValue(start);
    await inputs[2].setValue(end);
    await wrapper.get('.entity-table__filter-actions button:first-child').trigger('click');

    expect(getCurrentEntityTableFilterParams()).toEqual({
      'id.greaterThan': '10',
      'createdDate.greaterThanOrEqual': new Date(start).toISOString(),
      'createdDate.lessThanOrEqual': new Date(end).toISOString(),
    });
    expect(retrieve).toHaveBeenCalledOnce();
    wrapper.unmount();
    const restoredWrapper = mountTable(
      '<th><span data-filter-field="id">ID</span></th><th><span data-filter-field="createdDate">Created</span></th><th></th>',
    );
    await flushPromises();
    await restoredWrapper.get('.entity-table__toolbar-actions button:first-child').trigger('click');
    const restoredOperators = restoredWrapper.findAll('.entity-table__filter-field select');
    expect((restoredOperators[0].element as HTMLSelectElement).value).toBe('greaterThan');
    expect((restoredOperators[1].element as HTMLSelectElement).value).toBe('between');
    const restoredInputs = restoredWrapper.findAll('.entity-table__filter-field input');
    expect((restoredInputs[0].element as HTMLInputElement).value).toBe('10');
    expect((restoredInputs[1].element as HTMLInputElement).value).toBe(start);
    expect((restoredInputs[2].element as HTMLInputElement).value).toBe(end);
    restoredWrapper.unmount();
    list.unmount();
    applyEntityTableFilters({}, '/equipment');
    window.history.pushState({}, '', originalPath);
  });

  it('passes the selected entity report context to row export buttons', async () => {
    const heading = document.createElement('h2');
    heading.id = 'page-heading';
    heading.dataset.cy = 'EquipmentHeading';
    heading.innerHTML = '<div class="d-flex"></div>';
    document.body.append(heading);

    const retrieveForDropdown = vi.fn().mockResolvedValue([
      { id: 1, name: 'Equipment report', entityName: 'com.example.domain.Equipment' },
      { id: 2, name: 'Fixed asset report', entityName: 'com.example.domain.FixedAsset' },
    ]);
    const wrapper = mount(JhiEntityTable, {
      attachTo: document.body,
      global: {
        provide: {
          alertService: { showError: vi.fn(), showHttpError: vi.fn() },
          reportDefineService: () => ({ retrieveForDropdown }),
        },
        stubs: ['font-awesome-icon'],
      },
      slots: {
        default: () =>
          h('div', [
            h('table', [h('thead', [h('tr', [h('th', 'ID'), h('th', 'Name'), h('th')])])]),
            h(JhiReportExportButton, { entityId: 7 }),
          ]),
      },
    });

    try {
      await flushPromises();

      expect(retrieveForDropdown).toHaveBeenCalledOnce();
      const reportSelect = document.querySelector<HTMLSelectElement>('[data-cy="entityReportSelect"]');
      expect(reportSelect?.options).toHaveLength(2);
      if (!reportSelect) {
        throw new Error('Expected the report selector to be teleported into the page heading');
      }
      reportSelect.value = '1';
      reportSelect.dispatchEvent(new Event('change', { bubbles: true }));
      await flushPromises();
      expect(wrapper.get('[data-cy="entityReportExportButton"]').attributes('disabled')).toBeUndefined();
    } finally {
      wrapper.unmount();
      heading.remove();
    }
  });
});
