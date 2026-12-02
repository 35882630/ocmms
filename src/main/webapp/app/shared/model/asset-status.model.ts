export interface IAssetStatus {
  id?: number;
  code?: string | null;
  description?: string | null;
}

export class AssetStatus implements IAssetStatus {
  constructor(
    public id?: number,
    public code?: string | null,
    public description?: string | null,
  ) {}
}
