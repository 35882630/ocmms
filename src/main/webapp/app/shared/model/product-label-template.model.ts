import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IOrganization } from '@/shared/model/organization.model';

export interface IProductLabelTemplate {
  id?: number;
  labelTextFirstLine?: string | null;
  labelTextSecondLine?: string | null;
  labelBarcodeText?: string | null;
  labelDesc?: string | null;
  code?: string | null;
  memo?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  developedBy?: IOrganizationMember | null;
  approvedBy?: IOrganizationMember | null;
  organization?: IOrganization | null;
}

export class ProductLabelTemplate implements IProductLabelTemplate {
  constructor(
    public id?: number,
    public labelTextFirstLine?: string | null,
    public labelTextSecondLine?: string | null,
    public labelBarcodeText?: string | null,
    public labelDesc?: string | null,
    public code?: string | null,
    public memo?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public developedBy?: IOrganizationMember | null,
    public approvedBy?: IOrganizationMember | null,
    public organization?: IOrganization | null,
  ) {}
}
