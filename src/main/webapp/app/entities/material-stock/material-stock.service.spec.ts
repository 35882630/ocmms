import { afterEach, describe, expect, it, vi } from 'vitest';

import axios from 'axios';

import MaterialStockService from './material-stock.service';

describe('MaterialStockService', () => {
  afterEach(() => vi.restoreAllMocks());

  it('uses the stock locations and balance endpoints', async () => {
    const get = vi.spyOn(axios, 'get').mockResolvedValue({ data: [] });
    const service = new MaterialStockService();

    await service.retrieveLocations();
    await service.retrieveBalances();

    expect(get).toHaveBeenNthCalledWith(1, 'api/material-stock/locations');
    expect(get).toHaveBeenNthCalledWith(2, 'api/material-stock/balances');
  });

  it('creates and posts a stock document using the documented contract', async () => {
    const post = vi.spyOn(axios, 'post').mockResolvedValue({ data: { id: 8, kind: 'COUNT', status: 'DRAFT', lines: [] } });
    const service = new MaterialStockService();
    const request = { kind: 'COUNT' as const, lines: [{ materialId: 3, locationId: 5, quantity: '0' }] };

    await service.createDocument(request);
    await service.postDocument(8);

    expect(post).toHaveBeenNthCalledWith(1, 'api/material-stock/documents', request);
    expect(post).toHaveBeenNthCalledWith(2, 'api/material-stock/documents/8/post');
  });

  it('submits explicit non-negative history reconciliation requests', async () => {
    const post = vi.spyOn(axios, 'post').mockResolvedValue({});
    const service = new MaterialStockService();

    await service.reconcileMaterial(17, '0');
    await service.reconcileProcurement(29, '1234567890123456789.99');

    expect(post).toHaveBeenNthCalledWith(1, 'api/material-stock/reconcile/materials/17', { quantity: '0' });
    expect(post).toHaveBeenNthCalledWith(2, 'api/material-stock/reconcile/procurements/29', { quantity: '1234567890123456789.99' });
  });
});
