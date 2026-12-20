import { describe, expect, it, vi } from 'vitest';
import source from '../../../resources/static/acsevent.html?raw';

function createPage(fetchMock: typeof fetch) {
  const doc = new DOMParser().parseFromString(source, 'text/html');
  const script = doc.querySelector('script')?.textContent;
  if (!script) throw new Error('Attendance page script not found');
  const urlApi = { createObjectURL: vi.fn((_blob: Blob) => 'blob:test'), revokeObjectURL: vi.fn() };
  const api = new Function('document', 'fetch', 'alert', 'URL', `${script}; return { fetchData, exportCSV };`)(
    doc,
    fetchMock,
    vi.fn(),
    urlApi,
  ) as { fetchData: () => void; exportCSV: () => void };
  return { doc, api, urlApi };
}

describe('attendance page', () => {
  it('locks filters while querying and renders unknown event values safely', async () => {
    let resolveRequest: (response: Response) => void = () => {};
    const fetchMock = vi.fn(
      () =>
        new Promise<Response>(resolve => {
          resolveRequest = resolve;
        }),
    );
    const { doc, api } = createPage(fetchMock as typeof fetch);
    api.fetchData();

    expect((doc.querySelector('#startTime') as HTMLInputElement).disabled).toBe(true);
    expect((doc.querySelector('#exportBtn') as HTMLButtonElement).disabled).toBe(true);
    resolveRequest(
      new Response(
        JSON.stringify([
          {
            personName: '张三',
            orgName: '" onmouseover="alert(1)',
            eventName: '<img src=x>',
            inAndOutType: '<svg onload=alert(1)>',
            eventTime: '2026-01-01',
          },
        ]),
        { status: 200 },
      ),
    );
    await vi.waitFor(() => expect(doc.querySelector('#totalCount')?.textContent).toBe('1'));
    await vi.waitFor(() => expect((doc.querySelector('#startTime') as HTMLInputElement).disabled).toBe(false));
    expect(doc.querySelector('#tableBody img, #tableBody svg')).toBeNull();
    expect(doc.querySelector('.cell-org')?.hasAttribute('onmouseover')).toBe(false);
    expect(doc.querySelector('#tableBody')?.textContent).toContain('<svg onload=alert(1)>');
  });

  it('neutralizes spreadsheet formulas when exporting CSV', async () => {
    const fetchMock = vi
      .fn()
      .mockResolvedValue(
        new Response(JSON.stringify([{ personName: '=1+1', eventName: 'acs.acs.eventType.successFace' }]), { status: 200 }),
      );
    const { doc, api, urlApi } = createPage(fetchMock as typeof fetch);
    api.fetchData();
    await vi.waitFor(() => expect(doc.querySelector('#totalCount')?.textContent).toBe('1'));
    vi.spyOn(HTMLAnchorElement.prototype, 'click').mockImplementation(() => {});
    api.exportCSV();
    const blob = urlApi.createObjectURL.mock.calls[0][0];
    expect(await blob.text()).toContain("'=1+1");
    vi.restoreAllMocks();
  });

  it('reports an invalid response instead of presenting it as an empty result', async () => {
    const fetchMock = vi.fn().mockResolvedValue(new Response(JSON.stringify({ unexpected: true }), { status: 200 }));
    const log = vi.spyOn(console, 'error').mockImplementation(() => {});
    const { doc, api } = createPage(fetchMock as typeof fetch);
    api.fetchData();
    await vi.waitFor(() => expect(doc.querySelector('#statusBadge')?.textContent).toContain('无法识别的数据格式'));
    expect(doc.querySelector('.error-row')).not.toBeNull();
    log.mockRestore();
  });
});
