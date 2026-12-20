import { computed, defineComponent, inject, onMounted, reactive, ref } from 'vue';
import { useI18n } from 'vue-i18n';

import MaterialInventoryService from '@/entities/material-inventory/material-inventory.service';
import ProcurementInformationService from '@/entities/procurement-information/procurement-information.service';
import WarehouseService from '@/entities/warehouse/warehouse.service';
import { type IMaterialInventory } from '@/shared/model/material-inventory.model';
import { type IProcurementInformation } from '@/shared/model/procurement-information.model';
import {
  type IMaterialStockBalance,
  type IMaterialStockDocument,
  type IMaterialStockDocumentLine,
  type IMaterialStockDocumentRequest,
  type IMaterialStockLocation,
  type IMaterialStockLocationRequest,
  type MaterialStockDocumentDraftKind,
} from '@/shared/model/material-stock.model';
import { type IWarehouse } from '@/shared/model/warehouse.model';

import MaterialStockService from './material-stock.service';
import { retrieveAllStockPages } from './material-stock.pagination';

interface DocumentLineForm {
  materialId: number | null;
  locationId: number | null;
  quantity: string;
  procurementId: number | null;
  snapshotQuantity?: string | null;
}

const createEmptyLine = (): DocumentLineForm => ({ materialId: null, locationId: null, quantity: '', procurementId: null });
const documentKinds: MaterialStockDocumentDraftKind[] = ['OPENING', 'RECEIPT', 'ISSUE', 'COUNT'];
const decimalQuantityPattern = /^\d{1,19}(?:\.\d{1,2})?$/;

const isValidQuantity = (value: string, allowZero: boolean): boolean => {
  if (!decimalQuantityPattern.test(value)) return false;
  return allowZero || /[1-9]/.test(value);
};

export default defineComponent({
  name: 'MaterialStock',
  setup() {
    const { t: t$ } = useI18n();
    const stockService = inject('materialStockService', () => new MaterialStockService());
    const warehouseService = inject('warehouseService', () => new WarehouseService());
    const materialInventoryService = inject('materialInventoryService', () => new MaterialInventoryService());
    const procurementInformationService = inject('procurementInformationService', () => new ProcurementInformationService());

    const locations = ref<IMaterialStockLocation[]>([]);
    const balances = ref<IMaterialStockBalance[]>([]);
    const documents = ref<IMaterialStockDocument[]>([]);
    const warehouses = ref<IWarehouse[]>([]);
    const materials = ref<IMaterialInventory[]>([]);
    const procurements = ref<IProcurementInformation[]>([]);
    const isLoading = ref(false);
    const isBusy = ref(false);
    const error = ref('');
    const success = ref('');
    const documentError = ref('');
    const editingLocationId = ref<number | null>(null);
    const editingDocumentId = ref<number | null>(null);
    const locationForm = reactive<{ code: string; description: string; warehouseId: number | null }>({
      code: '',
      description: '',
      warehouseId: null,
    });
    const documentForm = reactive<{ kind: MaterialStockDocumentDraftKind; lines: DocumentLineForm[] }>({
      kind: 'RECEIPT',
      lines: [createEmptyLine()],
    });
    const balanceMaterialId = ref('');
    const balanceLocationId = ref('');
    const reconciliationMaterialId = ref<number | null>(null);
    const reconciliationMaterialQuantity = ref('');
    const reconciliationProcurementId = ref<number | null>(null);
    const reconciliationProcurementQuantity = ref('');

    const filteredBalances = computed(() =>
      balances.value.filter(
        balance =>
          (!balanceMaterialId.value || balance.materialId === Number(balanceMaterialId.value)) &&
          (!balanceLocationId.value || balance.locationId === Number(balanceLocationId.value)),
      ),
    );
    const unknownMaterials = computed(() => materials.value.filter(material => material.availableStock === null));
    const unknownProcurements = computed(() => procurements.value.filter(procurement => procurement.instocked === null));

    const responseError = (reason: unknown): string => {
      const failure = reason as {
        message?: string;
        response?: { data?: { message?: string; title?: string; detail?: string }; statusText?: string };
      };
      return (
        failure.response?.data?.detail ??
        failure.response?.data?.message ??
        failure.response?.data?.title ??
        failure.response?.statusText ??
        failure.message ??
        t$('ocmmsApp.materialStock.requestFailed').toString()
      );
    };

    const loadData = async () => {
      isLoading.value = true;
      error.value = '';
      success.value = '';
      try {
        const [locationData, balanceData, documentData, warehouseResponse, materialResponse, procurementResponse] = await Promise.all([
          stockService().retrieveLocations(),
          stockService().retrieveBalances(),
          stockService().retrieveDocuments(),
          retrieveAllStockPages<IWarehouse>(query => warehouseService().retrieve(query)),
          retrieveAllStockPages<IMaterialInventory>(query => materialInventoryService().retrieve(query)),
          retrieveAllStockPages<IProcurementInformation>(query => procurementInformationService().retrieve(query)),
        ]);
        locations.value = locationData;
        balances.value = balanceData;
        documents.value = documentData;
        warehouses.value = warehouseResponse;
        materials.value = materialResponse;
        procurements.value = procurementResponse;
      } catch (reason) {
        error.value = responseError(reason);
        return false;
      } finally {
        isLoading.value = false;
      }
      return true;
    };

    const runAction = async (action: () => Promise<unknown>, message: string, refresh = true) => {
      isBusy.value = true;
      error.value = '';
      success.value = '';
      try {
        await action();
        if (refresh && !(await loadData())) return;
        success.value = message;
      } catch (reason) {
        error.value = responseError(reason);
      } finally {
        isBusy.value = false;
      }
    };

    const resetLocationForm = () => {
      editingLocationId.value = null;
      locationForm.code = '';
      locationForm.description = '';
      locationForm.warehouseId = null;
    };

    const editLocation = (location: IMaterialStockLocation) => {
      editingLocationId.value = location.id;
      locationForm.code = location.code;
      locationForm.description = location.description;
      locationForm.warehouseId = location.warehouseId;
    };

    const saveLocation = async () => {
      if (locationForm.warehouseId == null) return;
      const request: IMaterialStockLocationRequest = {
        code: locationForm.code,
        description: locationForm.description,
        warehouseId: locationForm.warehouseId,
      };
      const id = editingLocationId.value;
      await runAction(
        () => (id != null ? stockService().updateLocation(id, request) : stockService().createLocation(request)),
        t$('ocmmsApp.materialStock.locationSaved').toString(),
      );
      if (!error.value) resetLocationForm();
    };

    const deleteLocation = async (id: number) => {
      await runAction(() => stockService().deleteLocation(id), t$('ocmmsApp.materialStock.locationDeleted').toString());
    };

    const addDocumentLine = () => documentForm.lines.push(createEmptyLine());
    const removeDocumentLine = (index: number) => {
      if (documentForm.lines.length > 1) documentForm.lines.splice(index, 1);
    };

    const resetDocumentForm = () => {
      editingDocumentId.value = null;
      documentForm.kind = 'RECEIPT';
      documentForm.lines.splice(0, documentForm.lines.length, createEmptyLine());
      documentError.value = '';
    };

    const editDocument = (document: IMaterialStockDocument) => {
      if (document.kind === 'REVERSAL' || document.originalDocumentId != null) return;
      editingDocumentId.value = document.id;
      documentForm.kind = document.kind;
      documentForm.lines.splice(
        0,
        documentForm.lines.length,
        ...document.lines.map(line => ({
          materialId: line.materialId,
          locationId: line.locationId,
          quantity: line.quantity,
          procurementId: line.procurementId ?? null,
          snapshotQuantity: line.snapshotQuantity,
        })),
      );
      documentError.value = '';
    };

    const buildDocumentRequest = (): IMaterialStockDocumentRequest | null => {
      documentError.value = '';
      const seen = new Set<string>();
      const lines: Array<Omit<IMaterialStockDocumentLine, 'snapshotQuantity' | 'postedDelta'>> = [];
      for (const [index, line] of documentForm.lines.entries()) {
        if (line.materialId == null || line.locationId == null || line.quantity.trim() === '') {
          documentError.value = t$('ocmmsApp.materialStock.completeLines', { line: index + 1 }).toString();
          return null;
        }
        if (!isValidQuantity(line.quantity, documentForm.kind === 'COUNT')) {
          documentError.value = t$('ocmmsApp.materialStock.invalidQuantity', { line: index + 1 }).toString();
          return null;
        }
        const key = `${line.materialId}:${line.locationId}`;
        if (seen.has(key)) {
          documentError.value = t$('ocmmsApp.materialStock.duplicateLine').toString();
          return null;
        }
        seen.add(key);
        lines.push({
          materialId: line.materialId,
          locationId: line.locationId,
          quantity: line.quantity,
          ...(documentForm.kind === 'RECEIPT' && line.procurementId != null ? { procurementId: line.procurementId } : {}),
        });
      }
      return { kind: documentForm.kind, lines };
    };

    const saveDocument = async () => {
      const request = buildDocumentRequest();
      if (!request) return;
      const id = editingDocumentId.value;
      await runAction(
        () => (id != null ? stockService().updateDocument(id, request) : stockService().createDocument(request)),
        t$('ocmmsApp.materialStock.documentSaved').toString(),
      );
      if (!error.value) resetDocumentForm();
    };

    const postDocument = async (id: number) => {
      await runAction(() => stockService().postDocument(id), t$('ocmmsApp.materialStock.documentPosted').toString());
    };
    const reverseDocument = async (id: number) => {
      if (
        !documents.value.some(
          document =>
            document.id === id && document.status === 'POSTED' && document.kind !== 'REVERSAL' && document.originalDocumentId == null,
        )
      )
        return;
      await runAction(() => stockService().reverseDocument(id), t$('ocmmsApp.materialStock.documentReversed').toString());
    };
    const deleteDocument = async (id: number) => {
      await runAction(() => stockService().deleteDocument(id), t$('ocmmsApp.materialStock.documentDeleted').toString());
      if (!error.value && editingDocumentId.value === id) resetDocumentForm();
    };

    const reconcileMaterial = async () => {
      const id = reconciliationMaterialId.value;
      const quantity = reconciliationMaterialQuantity.value;
      if (id == null || !unknownMaterials.value.some(material => material.id === id) || !isValidQuantity(quantity, true)) {
        success.value = '';
        error.value = t$('ocmmsApp.materialStock.invalidReconciliationQuantity').toString();
        return;
      }
      await runAction(() => stockService().reconcileMaterial(id, quantity), t$('ocmmsApp.materialStock.historyReconciled').toString());
      if (!error.value) {
        reconciliationMaterialId.value = null;
        reconciliationMaterialQuantity.value = '';
      }
    };

    const reconcileProcurement = async () => {
      const id = reconciliationProcurementId.value;
      const quantity = reconciliationProcurementQuantity.value;
      if (id == null || !unknownProcurements.value.some(procurement => procurement.id === id) || !isValidQuantity(quantity, true)) {
        success.value = '';
        error.value = t$('ocmmsApp.materialStock.invalidReconciliationQuantity').toString();
        return;
      }
      await runAction(() => stockService().reconcileProcurement(id, quantity), t$('ocmmsApp.materialStock.historyReconciled').toString());
      if (!error.value) {
        reconciliationProcurementId.value = null;
        reconciliationProcurementQuantity.value = '';
      }
    };

    const warehouseLabel = (id: number) => {
      const warehouse = warehouses.value.find(item => item.id === id);
      return warehouse ? `${warehouse.code} — ${warehouse.description}` : `#${id}`;
    };
    const materialLabel = (id: number) => {
      const material = materials.value.find(item => item.id === id);
      return material ? `${material.code} — ${material.name}` : `#${id}`;
    };
    const locationLabel = (id: number) => locations.value.find(location => location.id === id)?.code ?? `#${id}`;

    onMounted(loadData);

    return {
      t$,
      locations,
      balances,
      documents,
      warehouses,
      materials,
      procurements,
      isLoading,
      isBusy,
      error,
      success,
      documentError,
      editingLocationId,
      editingDocumentId,
      locationForm,
      documentForm,
      documentKinds,
      balanceMaterialId,
      balanceLocationId,
      filteredBalances,
      reconciliationMaterialId,
      reconciliationMaterialQuantity,
      reconciliationProcurementId,
      reconciliationProcurementQuantity,
      unknownMaterials,
      unknownProcurements,
      loadData,
      saveLocation,
      editLocation,
      resetLocationForm,
      deleteLocation,
      addDocumentLine,
      removeDocumentLine,
      resetDocumentForm,
      editDocument,
      saveDocument,
      postDocument,
      reverseDocument,
      deleteDocument,
      reconcileMaterial,
      reconcileProcurement,
      warehouseLabel,
      materialLabel,
      locationLabel,
    };
  },
});
