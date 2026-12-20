import { describe, expect, it } from 'vitest';

import { applyEntityTableFilters } from '@/shared/entity-table-filters';

import buildPaginationQueryOpts from './sorts';

describe('Sort', () => {
  it('should return an empty string if there is no pagination', () => {
    const result = buildPaginationQueryOpts(undefined);

    expect(result).toBe('');
  });

  it('adds active entity criteria to paginated requests', () => {
    const originalPath = window.location.pathname;
    window.history.pushState({}, '', '/equipment');
    applyEntityTableFilters({ 'tag.contains': 'pump valve' });

    const result = buildPaginationQueryOpts({ page: 0, size: 20, sort: ['id,asc'] });

    expect(result).toBe('tag.contains=pump%20valve&page=0&size=20&sort=id,asc');
    applyEntityTableFilters({}, '/equipment');
    window.history.pushState({}, '', originalPath);
  });
});
