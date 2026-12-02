export interface IAssetType {
  id?: number;
  code?: string;
  description?: string | null;
}

export class AssetType implements IAssetType {
  constructor(
    public id?: number,
    public code?: string,
    public description?: string | null,
  ) {}
}
