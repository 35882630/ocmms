import { beforeEach, describe, expect, it, vi } from 'vitest';
import { flushPromises, mount } from '@vue/test-utils';
import axios from 'axios';
import WorkTaskAttachments from './work-task-attachments.vue';

const alerts = { showError: vi.fn(), showSuccess: vi.fn() };
vi.mock('@/shared/alert/alert.service', () => ({ useAlertService: () => alerts }));

describe('work task attachments', () => {
  beforeEach(() => {
    vi.restoreAllMocks();
    vi.clearAllMocks();
  });

  it('uploads a file with its description and shows server-supplied uploader information', async () => {
    vi.spyOn(axios, 'get').mockResolvedValue({ data: [] });
    const attachment = {
      id: 12,
      fileName: 'scan.pdf',
      description: 'Inspection',
      contentType: 'application/pdf',
      uploadedBy: 'operator',
      uploadedAt: '2026-12-10T12:00:00Z',
    };
    const post = vi.spyOn(axios, 'post').mockResolvedValue({ data: attachment });
    const wrapper = mount(WorkTaskAttachments, { props: { workTaskId: 7 } });
    await flushPromises();
    await wrapper.get('input:not([type="file"])').setValue(' Inspection ');
    const input = wrapper.get('input[type="file"]');
    const file = new File(['%PDF-'], 'scan.pdf', { type: 'application/pdf' });
    Object.defineProperty(input.element, 'files', { configurable: true, value: [file] });
    await wrapper.get('form').trigger('submit');
    await flushPromises();

    expect(post).toHaveBeenCalledOnce();
    expect(post.mock.calls[0][0]).toBe('api/work-tasks/7/attachments');
    const form = post.mock.calls[0][1] as FormData;
    expect(form.get('file')).toBe(file);
    expect(form.get('description')).toBe('Inspection');
    expect(wrapper.text()).toContain('scan.pdf');
    expect(wrapper.text()).toContain('Inspection');
    expect(wrapper.text()).toContain('operator');
    expect((wrapper.get('input:not([type="file"])').element as HTMLInputElement).value).toBe('');
  });

  it('keeps entered data on failure and does not upload whitespace descriptions', async () => {
    vi.spyOn(axios, 'get').mockResolvedValue({ data: [] });
    const post = vi.spyOn(axios, 'post').mockRejectedValue(new Error('failed'));
    const wrapper = mount(WorkTaskAttachments, { props: { workTaskId: 7 } });
    await flushPromises();
    const description = wrapper.get('input:not([type="file"])');
    const input = wrapper.get('input[type="file"]');
    Object.defineProperty(input.element, 'files', { configurable: true, value: [new File(['%PDF-'], 'scan.pdf')] });
    await description.setValue('   ');
    await wrapper.get('form').trigger('submit');
    expect(post).not.toHaveBeenCalled();
    await description.setValue('Inspection');
    await wrapper.get('form').trigger('submit');
    await flushPromises();
    expect(alerts.showError).toHaveBeenCalled();
    expect((description.element as HTMLInputElement).value).toBe('Inspection');
    expect(wrapper.text()).not.toContain('scan.pdf');
  });

  it('downloads the selected attachment from its work task', async () => {
    const get = vi.spyOn(axios, 'get');
    get.mockResolvedValueOnce({
      data: [{ id: 12, fileName: 'scan.pdf', description: 'Inspection', uploadedBy: 'operator', uploadedAt: '2026-12-10T12:00:00Z' }],
    });
    get.mockResolvedValueOnce({ data: new Blob(['%PDF-']) });
    vi.stubGlobal('URL', Object.assign(URL, { createObjectURL: vi.fn().mockReturnValue('blob:test'), revokeObjectURL: vi.fn() }));
    const click = vi.spyOn(HTMLAnchorElement.prototype, 'click').mockImplementation(() => {});
    const wrapper = mount(WorkTaskAttachments, { props: { workTaskId: 7 } });
    await flushPromises();
    await wrapper.get('li button').trigger('click');
    await flushPromises();

    expect(get).toHaveBeenLastCalledWith('api/work-tasks/7/attachments/12', { responseType: 'blob' });
    expect(click).toHaveBeenCalledOnce();
    vi.unstubAllGlobals();
  });

  it.each([
    ['image/png', 'image.png'],
    ['image/jpeg', 'photo.jpg'],
    ['application/pdf', 'scan.pdf'],
  ])('previews uploaded %s files and closes the preview', async (contentType, fileName) => {
    const get = vi.spyOn(axios, 'get');
    get.mockResolvedValueOnce({
      data: [{ id: 12, fileName, description: 'Inspection', contentType, uploadedBy: 'operator', uploadedAt: '2026-12-10T12:00:00Z' }],
    });
    get.mockResolvedValueOnce({ data: new Blob(['content'], { type: contentType }) });
    const wrapper = mount(WorkTaskAttachments, { props: { workTaskId: 7 } });
    await flushPromises();
    await wrapper.get('li button.btn-outline-secondary').trigger('click');
    const selector = contentType === 'application/pdf' ? 'iframe.attachment-pdf' : 'img.attachment-image';
    await vi.waitFor(() => expect(wrapper.find(selector).exists()).toBe(true));

    expect(get).toHaveBeenLastCalledWith(
      'api/work-tasks/7/attachments/12',
      expect.objectContaining({ responseType: 'blob', signal: expect.any(AbortSignal) }),
    );
    expect(wrapper.get(selector).attributes('src')).toMatch(new RegExp(`^data:${contentType};base64,`));
    expect(wrapper.get('#work-task-attachment-preview-title').text()).toBe(fileName);
    await wrapper.get('section[aria-labelledby="work-task-attachment-preview-title"] button').trigger('click');
    expect(wrapper.find(selector).exists()).toBe(false);
    wrapper.unmount();
  });

  it('reports unsupported or mismatched content without displaying a preview', async () => {
    const get = vi.spyOn(axios, 'get');
    get.mockResolvedValueOnce({
      data: [
        { id: 12, fileName: 'unknown', contentType: 'text/html' },
        { id: 13, fileName: 'scan.pdf', contentType: 'application/pdf' },
      ],
    });
    get.mockResolvedValueOnce({ data: new Blob(['html'], { type: 'text/html' }) });
    const wrapper = mount(WorkTaskAttachments, { props: { workTaskId: 7 } });
    await flushPromises();
    await wrapper.findAll('li button.btn-outline-secondary')[0].trigger('click');
    expect(get).toHaveBeenCalledTimes(1);
    await wrapper.findAll('li button.btn-outline-secondary')[1].trigger('click');
    await flushPromises();
    expect(alerts.showError).toHaveBeenCalledTimes(2);
    expect(wrapper.find('iframe.attachment-pdf').exists()).toBe(false);
    expect(wrapper.find('img.attachment-image').exists()).toBe(false);
    wrapper.unmount();
  });

  it('aborts an in-flight preview when leaving the work task', async () => {
    const get = vi.spyOn(axios, 'get');
    get.mockResolvedValueOnce({ data: [{ id: 12, fileName: 'scan.pdf', contentType: 'application/pdf' }] });
    let signal: AbortSignal | undefined;
    get.mockImplementationOnce((_url, config) => {
      signal = config?.signal as AbortSignal;
      return new Promise(() => {});
    });
    const wrapper = mount(WorkTaskAttachments, { props: { workTaskId: 7 } });
    await flushPromises();
    await wrapper.get('li button.btn-outline-secondary').trigger('click');
    expect(signal?.aborted).toBe(false);
    wrapper.unmount();
    expect(signal?.aborted).toBe(true);
  });
});
