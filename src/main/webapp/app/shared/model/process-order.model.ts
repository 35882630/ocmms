import { type IOrganization } from '@/shared/model/organization.model';
import { type IProductLabelTemplate } from '@/shared/model/product-label-template.model';
import { type IUnitOfMeasure } from '@/shared/model/unit-of-measure.model';

export interface IProcessOrder {
  id?: number;
  processOrder?: string | null;
  recipeGroup?: string | null;
  recipeGroupDesc?: string | null;
  productMaterial?: string | null;
  productMaterialDesc?: string | null;
  productBatch?: string | null;
  grade?: string | null;
  color?: string | null;
  mrpController?: string | null;
  quantity?: number | null;
  trademark?: string | null;
  memo?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  unitOfMeasure?: IUnitOfMeasure | null;
  customer?: IOrganization | null;
  productLabelTemplate?: IProductLabelTemplate | null;
}

export class ProcessOrder implements IProcessOrder {
  constructor(
    public id?: number,
    public processOrder?: string | null,
    public recipeGroup?: string | null,
    public recipeGroupDesc?: string | null,
    public productMaterial?: string | null,
    public productMaterialDesc?: string | null,
    public productBatch?: string | null,
    public grade?: string | null,
    public color?: string | null,
    public mrpController?: string | null,
    public quantity?: number | null,
    public trademark?: string | null,
    public memo?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public unitOfMeasure?: IUnitOfMeasure | null,
    public customer?: IOrganization | null,
    public productLabelTemplate?: IProductLabelTemplate | null,
  ) {}
}
