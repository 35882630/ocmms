import { beforeEach, describe, expect, it, vi } from 'vitest';
import { flushPromises, mount } from '@vue/test-utils';
import axios from 'axios';
import TableConfiguration from './table-configuration.vue';

const alerts = { showError: vi.fn(), showHttpError: vi.fn(), showSuccess: vi.fn() };
vi.mock('@/shared/alert/alert.service', () => ({ useAlertService: () => alerts }));

describe('table configuration', () => {
  beforeEach(() => {
    vi.clearAllMocks();
  });

  it('saves editable settings without allowing unsupported sorting', async () => {
    const column = {
      id: 1,
      entityRoute: 'asset-status',
      tableName: 'asset_status',
      fieldName: 'code',
      displayField: 'code',
      sortField: '',
      labelKey: 'ocmmsApp.assetStatus.code',
      canSort: false,
      sortable: false,
      defaultVisible: true,
      width: 0,
      displayOrder: 1,
    };
    const get = vi.spyOn(axios, 'get').mockResolvedValue({ data: [column] });
    const put = vi.spyOn(axios, 'put').mockResolvedValue({ data: column });
    const wrapper = mount(TableConfiguration);
    await flushPromises();
    expect(wrapper.findAll('tbody input[type="checkbox"]')[0].attributes('disabled')).toBeDefined();
    await wrapper.findAll('tbody input[type="number"]')[0].setValue(240);
    await wrapper.findAll('tbody input[type="number"]')[1].setValue(2);
    await wrapper.get('tbody button').trigger('click');
    await flushPromises();
    expect(put).toHaveBeenCalledWith('api/admin/frontend-table-columns/1', {
      sortable: false,
      defaultVisible: true,
      width: 240,
      displayOrder: 2,
    });
    expect(alerts.showSuccess).toHaveBeenCalledOnce();
    wrapper.unmount();
    get.mockRestore();
    put.mockRestore();
  });
});
