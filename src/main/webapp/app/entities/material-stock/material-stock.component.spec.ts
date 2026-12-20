import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';

import { flushPromises, shallowMount } from '@vue/test-utils';

import MaterialStock from './material-stock.vue';

vi.mock('vue-i18n', () => ({ useI18n: () => ({ t: (key: string) => key }) }));

describe('MaterialStock', () => {
  let stockService: Record<string, ReturnType<typeof vi.fn>>;
  let warehouseService: { retrieve: ReturnType<typeof vi.fn> };
  let materialService: { retrieve: ReturnType<typeof vi.fn> };
  let procurementService: { retrieve: ReturnType<typeof vi.fn> };

  const mountComponent = () =>
    shallowMount(MaterialStock, {
      global: {
        provide: {
          materialStockService: () => stockService,
          warehouseService: () => warehouseService,
          materialInventoryService: () => materialService,
          procurementInformationService: () => procurementService,
        },
      },
    });

  beforeEach(() => {
    stockService = {
      retrieveLocations: vi.fn().mockResolvedValue([]),
      retrieveBalances: vi.fn().mockResolvedValue([]),
      retrieveDocuments: vi.fn().mockResolvedValue([]),
      createLocation: vi.fn().mockResolvedValue({}),
      updateLocation: vi.fn().mockResolvedValue({}),
      deleteLocation: vi.fn().mockResolvedValue(undefined),
      createDocument: vi.fn().mockResolvedValue({}),
      updateDocument: vi.fn().mockResolvedValue({}),
      deleteDocument: vi.fn().mockResolvedValue(undefined),
      postDocument: vi.fn().mockResolvedValue({}),
      reverseDocument: vi.fn().mockResolvedValue({}),
      reconcileMaterial: vi.fn().mockResolvedValue(undefined),
      reconcileProcurement: vi.fn().mockResolvedValue(undefined),
    };
    warehouseService = { retrieve: vi.fn().mockResolvedValue({ data: [], headers: { 'x-total-count': '0' } }) };
    materialService = { retrieve: vi.fn().mockResolvedValue({ data: [], headers: { 'x-total-count': '0' } }) };
    procurementService = { retrieve: vi.fn().mockResolvedValue({ data: [], headers: { 'x-total-count': '0' } }) };
  });

  afterEach(() => vi.clearAllMocks());

  it('rejects duplicate material-location lines before submitting a draft', async () => {
    const wrapper = mountComponent();
    await flushPromises();
    const component = wrapper.vm as any;
    component.documentForm.lines = [
      { materialId: 2, locationId: 4, quantity: '1', procurementId: null },
      { materialId: 2, locationId: 4, quantity: '5', procurementId: null },
    ];

    await component.saveDocument();

    expect(component.documentError).toBe('ocmmsApp.materialStock.duplicateLine');
    expect(stockService.createDocument).not.toHaveBeenCalled();
  });

  it('allows a zero count quantity and submits it without a client snapshot', async () => {
    const wrapper = mountComponent();
    await flushPromises();
    const component = wrapper.vm as any;
    component.documentForm.kind = 'COUNT';
    component.documentForm.lines = [{ materialId: 2, locationId: 4, quantity: '0', procurementId: null, snapshotQuantity: '9' }];

    await component.saveDocument();

    expect(stockService.createDocument).toHaveBeenCalledWith({
      kind: 'COUNT',
      lines: [{ materialId: 2, locationId: 4, quantity: '0' }],
    });
  });

  it('rejects a zero quantity for non-count documents', async () => {
    const wrapper = mountComponent();
    await flushPromises();
    const component = wrapper.vm as any;
    component.documentForm.kind = 'ISSUE';
    component.documentForm.lines = [{ materialId: 2, locationId: 4, quantity: '0', procurementId: null }];

    await component.saveDocument();

    expect(component.documentError).toBe('ocmmsApp.materialStock.invalidQuantity');
    expect(stockService.createDocument).not.toHaveBeenCalled();
  });

  it('shows load failures instead of silently treating them as empty results', async () => {
    stockService.retrieveDocuments.mockRejectedValueOnce({ response: { statusText: 'Service unavailable' } });

    const wrapper = mountComponent();
    await flushPromises();

    expect(wrapper.get('[data-cy="materialStockError"]').text()).toContain('Service unavailable');
  });

  it('only offers currently unknown stock and procurement values for historical reconciliation', async () => {
    materialService.retrieve.mockResolvedValue({
      data: [
        { id: 1, code: 'MAT-1', name: 'Unknown', availableStock: null },
        { id: 2, code: 'MAT-2', name: 'Known', availableStock: 0 },
        { id: 5, code: 'MAT-5', name: 'Not specified' },
      ],
      headers: { 'x-total-count': '3' },
    });
    procurementService.retrieve.mockResolvedValue({
      data: [
        { id: 3, purchaseOrder: 'PO-3', instocked: null },
        { id: 4, purchaseOrder: 'PO-4', instocked: 0 },
      ],
      headers: { 'x-total-count': '2' },
    });

    const wrapper = mountComponent();
    await flushPromises();
    const component = wrapper.vm as any;

    expect(component.unknownMaterials.map((material: { id: number }) => material.id)).toEqual([1]);
    expect(component.unknownProcurements.map((procurement: { id: number }) => procurement.id)).toEqual([3]);
    expect(materialService.retrieve).toHaveBeenCalledWith({ page: 0, size: 100, sort: ['id,asc'] });
  });

  it('posts a zero historical reconciliation quantity and surfaces backend errors', async () => {
    materialService.retrieve.mockResolvedValue({
      data: [{ id: 7, code: 'MAT-7', availableStock: null }],
      headers: { 'x-total-count': '1' },
    });
    stockService.reconcileMaterial.mockRejectedValueOnce({
      response: { data: { detail: 'The current stock value is no longer unknown.' } },
    });

    const wrapper = mountComponent();
    await flushPromises();
    const component = wrapper.vm as any;
    component.reconciliationMaterialId = 7;
    component.reconciliationMaterialQuantity = '0';

    await component.reconcileMaterial();

    expect(stockService.reconcileMaterial).toHaveBeenCalledWith(7, '0');
    expect(wrapper.get('[data-cy="materialStockError"]').text()).toContain('The current stock value is no longer unknown.');
  });

  it('does not let a known item be reconciled even if an ID is supplied directly', async () => {
    materialService.retrieve.mockResolvedValue({
      data: [{ id: 8, code: 'MAT-8', availableStock: 4 }],
      headers: { 'x-total-count': '1' },
    });

    const wrapper = mountComponent();
    await flushPromises();
    const component = wrapper.vm as any;
    component.reconciliationMaterialId = 8;
    component.reconciliationMaterialQuantity = '5';

    await component.reconcileMaterial();

    expect(stockService.reconcileMaterial).not.toHaveBeenCalled();
    expect(component.error).toBe('ocmmsApp.materialStock.invalidReconciliationQuantity');
  });

  it('preserves a 19-digit decimal string in a history reconciliation request', async () => {
    materialService.retrieve.mockResolvedValue({
      data: [{ id: 9, code: 'MAT-9', availableStock: null }],
      headers: { 'x-total-count': '1' },
    });

    const wrapper = mountComponent();
    await flushPromises();
    const component = wrapper.vm as any;
    component.reconciliationMaterialId = 9;
    component.reconciliationMaterialQuantity = '1234567890123456789.99';

    await component.reconcileMaterial();

    expect(stockService.reconcileMaterial).toHaveBeenCalledWith(9, '1234567890123456789.99');
  });

  it('rejects quantities exceeding DECIMAL precision without coercing them to numbers', async () => {
    const wrapper = mountComponent();
    await flushPromises();
    const component = wrapper.vm as any;
    component.documentForm.lines = [{ materialId: 2, locationId: 4, quantity: '12345678901234567890.00', procurementId: null }];

    await component.saveDocument();

    expect(component.documentError).toBe('ocmmsApp.materialStock.invalidQuantity');
    expect(stockService.createDocument).not.toHaveBeenCalled();
  });

  it('explains count snapshots and does not offer a reversal document for another reversal', async () => {
    stockService.retrieveDocuments.mockResolvedValue([
      {
        id: 12,
        kind: 'ISSUE',
        status: 'POSTED',
        originalDocumentId: 8,
        lines: [{ materialId: 1, locationId: 2, quantity: '4', postedDelta: '-4' }],
      },
      { id: 8, kind: 'ISSUE', status: 'POSTED', lines: [{ materialId: 1, locationId: 2, quantity: '4' }] },
    ]);
    stockService.retrieveLocations.mockResolvedValue([{ id: 2, code: 'A-2', description: 'Bin', warehouseId: 1 }]);
    materialService.retrieve.mockResolvedValue({
      data: [{ id: 1, code: 'MAT-1', name: 'Bolts', availableStock: 4 }],
      headers: { 'x-total-count': '1' },
    });

    const wrapper = mountComponent();
    await flushPromises();
    const component = wrapper.vm as any;
    component.documentForm.kind = 'COUNT';
    await wrapper.vm.$nextTick();

    expect(wrapper.get('[data-cy="countWorkflowInstructions"]').text()).toContain('countWorkflowIntro');
    const reversalButtons = wrapper.findAll('button').filter(button => button.text().includes('ocmmsApp.materialStock.reverse'));
    expect(reversalButtons).toHaveLength(1);
    expect(wrapper.text()).toContain('ocmmsApp.materialStock.postedDelta');
    expect(wrapper.text()).toContain('ocmmsApp.materialStock.reverses');
    expect(wrapper.text()).toContain('ocmmsApp.materialStock.kind.REVERSAL');
    await component.reverseDocument(12);
    expect(stockService.reverseDocument).not.toHaveBeenCalled();
  });

  it('preserves a 19-digit decimal string when creating a stock draft', async () => {
    const wrapper = mountComponent();
    await flushPromises();
    const component = wrapper.vm as any;
    component.documentForm.kind = 'RECEIPT';
    component.documentForm.lines = [{ materialId: 2, locationId: 4, quantity: '1234567890123456789.99', procurementId: null }];

    await component.saveDocument();

    expect(stockService.createDocument).toHaveBeenCalledWith({
      kind: 'RECEIPT',
      lines: [{ materialId: 2, locationId: 4, quantity: '1234567890123456789.99' }],
    });
  });
});
