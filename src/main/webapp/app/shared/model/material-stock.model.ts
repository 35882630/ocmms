export type MaterialStockDocumentKind = 'OPENING' | 'RECEIPT' | 'ISSUE' | 'COUNT' | 'REVERSAL';
export type MaterialStockDocumentDraftKind = Exclude<MaterialStockDocumentKind, 'REVERSAL'>;
export type MaterialStockDocumentStatus = 'DRAFT' | 'POSTED' | 'REVERSED';

export interface IMaterialStockLocation {
  id: number;
  code: string;
  description: string;
  warehouseId: number;
}

export interface IMaterialStockLocationRequest {
  code: string;
  description: string;
  warehouseId: number;
}

export interface IMaterialStockBalance {
  materialId: number;
  locationId: number;
  quantity: string;
}

export interface IMaterialStockDocumentLine {
  materialId: number;
  locationId: number;
  quantity: string;
  procurementId?: number | null;
  snapshotQuantity?: string | null;
  postedDelta?: string | null;
}

export interface IMaterialStockDocument {
  id: number;
  kind: MaterialStockDocumentKind;
  status: MaterialStockDocumentStatus;
  lines: IMaterialStockDocumentLine[];
  originalDocumentId?: number | null;
}

export interface IMaterialStockDocumentRequest {
  kind: MaterialStockDocumentDraftKind;
  lines: Array<Omit<IMaterialStockDocumentLine, 'snapshotQuantity' | 'postedDelta'>>;
}
