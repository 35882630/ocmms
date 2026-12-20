export interface IAssetType {
  id?: number;
  code?: string;
  description?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
}

export class AssetType implements IAssetType {
  constructor(
    public id?: number,
    public code?: string,
    public description?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
  ) {}
}
