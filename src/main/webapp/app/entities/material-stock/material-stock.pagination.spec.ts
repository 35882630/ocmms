import { describe, expect, it, vi } from 'vitest';

import { retrieveAllStockPages } from './material-stock.pagination';

describe('retrieveAllStockPages', () => {
  it('loads every page even when the API caps each response below the requested page size', async () => {
    const retrieve = vi.fn(async ({ page }: { page: number }) => {
      const pages = [[{ id: 1 }, { id: 2 }], [{ id: 3 }, { id: 4 }], [{ id: 5 }]];
      return { data: pages[page], headers: { 'x-total-count': '5' } };
    });

    await expect(retrieveAllStockPages(retrieve, 100)).resolves.toEqual([{ id: 1 }, { id: 2 }, { id: 3 }, { id: 4 }, { id: 5 }]);
    expect(retrieve.mock.calls.map(([query]) => query.page)).toEqual([0, 1, 2]);
    expect(retrieve.mock.calls[0][0]).toMatchObject({ size: 100, sort: ['id,asc'] });
  });

  it('fails visibly rather than returning an unverified partial list', async () => {
    const retrieve = vi.fn().mockResolvedValue({ data: [{ id: 1 }], headers: {} });

    await expect(retrieveAllStockPages(retrieve)).rejects.toThrow('x-total-count');
  });

  it('detects an API that repeats a page and cannot make progress', async () => {
    const retrieve = vi.fn().mockResolvedValue({ data: [{ id: 1 }], headers: { 'x-total-count': '2' } });

    await expect(retrieveAllStockPages(retrieve, 1)).rejects.toThrow('repeated a page');
  });
});
