import { type IAssetStatus } from '@/shared/model/asset-status.model';
import { type IAssetType } from '@/shared/model/asset-type.model';
import { type ICostCenter } from '@/shared/model/cost-center.model';
import { type ICurrency } from '@/shared/model/currency.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IOrganization } from '@/shared/model/organization.model';

export interface IFixedAsset {
  id?: number;
  assetCode?: string;
  description?: string | null;
  localDescription?: string | null;
  acquiredDate?: Date | null;
  capitalizedDate?: Date | null;
  capitalizedValue?: number | null;
  depreciationYear?: number | null;
  projectNumber?: string | null;
  contract?: string | null;
  department?: string | null;
  location?: string | null;
  room?: string | null;
  memo?: string | null;
  disposedDate?: Date | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  assetStatus?: IAssetStatus | null;
  assetType?: IAssetType | null;
  organization?: IOrganization | null;
  focalPoint?: IOrganizationMember | null;
  capitalizedCurrency?: ICurrency | null;
  costCenter?: ICostCenter | null;
}

export class FixedAsset implements IFixedAsset {
  constructor(
    public id?: number,
    public assetCode?: string,
    public description?: string | null,
    public localDescription?: string | null,
    public acquiredDate?: Date | null,
    public capitalizedDate?: Date | null,
    public capitalizedValue?: number | null,
    public depreciationYear?: number | null,
    public projectNumber?: string | null,
    public contract?: string | null,
    public department?: string | null,
    public location?: string | null,
    public room?: string | null,
    public memo?: string | null,
    public disposedDate?: Date | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public assetStatus?: IAssetStatus | null,
    public assetType?: IAssetType | null,
    public organization?: IOrganization | null,
    public focalPoint?: IOrganizationMember | null,
    public capitalizedCurrency?: ICurrency | null,
    public costCenter?: ICostCenter | null,
  ) {}
}
