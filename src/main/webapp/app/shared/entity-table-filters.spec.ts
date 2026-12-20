import { type Ref, defineComponent, h, ref } from 'vue';
import { afterEach, describe, expect, it, vi } from 'vitest';
import { mount } from '@vue/test-utils';

import {
  applyEntityTableFilters,
  getCurrentEntityTableFilterParams,
  hasEntityTableFilterHandler,
  registerEntityTableFilterHandler,
} from './entity-table-filters';
import { getEntityTableFilterType } from './entity-table-filter-metadata';

const originalPath = window.location.pathname;
const createList = (page: Ref<number>, retrieve: () => unknown) =>
  defineComponent({
    setup() {
      registerEntityTableFilterHandler(page, retrieve);
      return () => h('div');
    },
  });

describe('entity table filters', () => {
  it('maps fields to the operators supported by their Criteria types', () => {
    expect(getEntityTableFilterType('equipment', 'description')).toBe('string');
    expect(getEntityTableFilterType('equipment', 'id')).toBe('number');
    expect(getEntityTableFilterType('equipment', 'manufactureDate')).toBe('date');
    expect(getEntityTableFilterType('equipment', 'createdDate')).toBe('datetime');
    expect(getEntityTableFilterType('equipment', 'ehssCritical')).toBe('boolean');
    expect(getEntityTableFilterType('equipment', 'manufacturerId')).toBe('exact');
  });

  afterEach(() => {
    window.history.pushState({}, '', originalPath);
    applyEntityTableFilters({});
  });

  it('stores criteria for the current route and notifies the registered list', () => {
    window.history.pushState({}, '', '/equipment');
    const page = ref(1);
    const retrieve = vi.fn();
    const wrapper = mount(createList(page, retrieve));

    expect(hasEntityTableFilterHandler()).toBe(true);
    applyEntityTableFilters({ 'tag.contains': 'pump' });

    expect(getCurrentEntityTableFilterParams()).toEqual({ 'tag.contains': 'pump' });
    expect(retrieve).toHaveBeenCalledOnce();

    wrapper.unmount();
    expect(hasEntityTableFilterHandler()).toBe(false);
  });

  it('returns to the first page before retrieving filtered results', () => {
    window.history.pushState({}, '', '/equipment');
    const page = ref(3);
    const retrieve = vi.fn();
    const wrapper = mount(createList(page, retrieve));

    applyEntityTableFilters({ 'tag.equals': 'pump-1' });

    expect(page.value).toBe(1);
    expect(retrieve).not.toHaveBeenCalled();
    wrapper.unmount();
  });
});
