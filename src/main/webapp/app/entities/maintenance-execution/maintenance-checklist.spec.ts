import { beforeEach, describe, expect, it, vi } from 'vitest';
import { flushPromises, mount } from '@vue/test-utils';
import axios from 'axios';
import MaintenanceChecklist from './maintenance-checklist.vue';

const alerts = { showError: vi.fn(), showSuccess: vi.fn() };
vi.mock('@/shared/alert/alert.service', () => ({ useAlertService: () => alerts }));

describe('maintenance checklist', () => {
  beforeEach(() => vi.restoreAllMocks());

  it('retains unsaved entries when uploading and saves before completion', async () => {
    Object.defineProperty(window, 'confirm', { configurable: true, value: vi.fn().mockReturnValueOnce(false).mockReturnValueOnce(true) });
    const item = {
      controlPoint: 'V1',
      originalState: 'open',
      actionTaken: 'closed',
      operatorName: 'operator',
      restorationStatus: 'RESTORED',
      actualState: 'open',
      checkerName: 'checker',
      checkedAt: '2026-12-07T12:00',
      remarks: '',
    };
    const checklist = { id: 1, version: 0, completedAt: null, completedBy: null, items: [item], archives: [] };
    vi.spyOn(axios, 'get').mockResolvedValue({ data: checklist });
    const post = vi.spyOn(axios, 'post');
    post.mockResolvedValueOnce({ data: { ...checklist, archives: [{ id: 2, fileName: 'scan.pdf' }] } });
    post.mockResolvedValueOnce({ data: { ...checklist, version: 2, completedAt: '2026-12-07T13:00:00Z' } });
    const put = vi.spyOn(axios, 'put').mockResolvedValue({ data: { ...checklist, version: 1, items: [{ ...item, controlPoint: 'V2' }] } });
    const wrapper = mount(MaintenanceChecklist, { props: { executionId: 7 } });
    await flushPromises();
    await wrapper.find('input').setValue('V2');
    const input = wrapper.get('input[type="file"]');
    Object.defineProperty(input.element, 'files', { value: [new File(['%PDF-'], 'scan.pdf', { type: 'application/pdf' })] });
    await input.trigger('change');
    await flushPromises();
    expect((wrapper.find('input').element as HTMLInputElement).value).toBe('V2');
    await wrapper.get('button.btn-success').trigger('click');
    expect(put).not.toHaveBeenCalled();
    await wrapper.get('button.btn-success').trigger('click');
    await flushPromises();
    expect(put).toHaveBeenCalledWith(
      'api/maintenance-executions/7/checklist',
      expect.objectContaining({
        version: 0,
        items: [expect.objectContaining({ controlPoint: 'V2' })],
      }),
    );
    expect(post).toHaveBeenLastCalledWith('api/maintenance-executions/7/checklist/complete', { version: 1 });
    wrapper.unmount();
  });
});
