import axios, { AxiosHeaders, type AxiosResponse } from 'axios';
import { afterEach, describe, expect, it, vi } from 'vitest';

import { requestAllReportExport, requestItemReportExport } from './report-export';

const createBlobResponse = (data: Blob): AxiosResponse<Blob> => ({
  data,
  status: 200,
  statusText: 'OK',
  headers: new AxiosHeaders(),
  config: { headers: new AxiosHeaders() },
});

describe('report export requests', () => {
  afterEach(() => {
    vi.restoreAllMocks();
  });

  it('requests a report for all records as a blob', async () => {
    const blob = new Blob(['report']);
    const post = vi.spyOn(axios, 'post').mockResolvedValue(createBlobResponse(blob));

    await expect(requestAllReportExport(12, 'PDF')).resolves.toBe(blob);

    expect(post).toHaveBeenCalledWith('api/report/12/PDF', null, { responseType: 'blob' });
  });

  it('requests a report for one record as a blob', async () => {
    const blob = new Blob(['report']);
    const post = vi.spyOn(axios, 'post').mockResolvedValue(createBlobResponse(blob));

    await expect(requestItemReportExport(12, 'CSV', 34)).resolves.toBe(blob);

    expect(post).toHaveBeenCalledWith('api/report/12/CSV/34', null, { responseType: 'blob' });
  });
});
