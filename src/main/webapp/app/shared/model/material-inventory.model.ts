import { type IAbcIndicator } from '@/shared/model/abc-indicator.model';
import { type IInstockType } from '@/shared/model/instock-type.model';
import { type IMaterialCategory } from '@/shared/model/material-category.model';
import { type IMaterialDiscipline } from '@/shared/model/material-discipline.model';
import { type IMaterialType } from '@/shared/model/material-type.model';
import { type IOrganizationMember } from '@/shared/model/organization-member.model';
import { type IUnitOfMeasure } from '@/shared/model/unit-of-measure.model';
import { type IUnspscCode } from '@/shared/model/unspsc-code.model';

export interface IMaterialInventory {
  id?: number;
  totalInstocked?: number | null;
  currentStock?: number | null;
  availableStock?: number | null;
  minStock?: number | null;
  maxStock?: number | null;
  reorderStock?: number | null;
  shelfLifeDay?: number | null;
  useLife?: boolean | null;
  code?: string | null;
  name?: string | null;
  criticalPart?: boolean | null;
  shortDescription?: string | null;
  longDescription?: string | null;
  hazardousMaterial?: boolean | null;
  instockRequirement?: string | null;
  totalOutstocked?: number | null;
  avgUnitPrice?: number | null;
  safetyStock?: number | null;
  onOrderQuantity?: number | null;
  toOrderQuantity?: number | null;
  owner?: IOrganizationMember | null;
  abcIndicator?: IAbcIndicator | null;
  unitOfMeasure?: IUnitOfMeasure | null;
  materialType?: IMaterialType | null;
  materialDiscipline?: IMaterialDiscipline | null;
  materialCategory?: IMaterialCategory | null;
  instockType?: IInstockType | null;
  unspscCode?: IUnspscCode | null;
}

export class MaterialInventory implements IMaterialInventory {
  constructor(
    public id?: number,
    public totalInstocked?: number | null,
    public currentStock?: number | null,
    public availableStock?: number | null,
    public minStock?: number | null,
    public maxStock?: number | null,
    public reorderStock?: number | null,
    public shelfLifeDay?: number | null,
    public useLife?: boolean | null,
    public code?: string | null,
    public name?: string | null,
    public criticalPart?: boolean | null,
    public shortDescription?: string | null,
    public longDescription?: string | null,
    public hazardousMaterial?: boolean | null,
    public instockRequirement?: string | null,
    public totalOutstocked?: number | null,
    public avgUnitPrice?: number | null,
    public safetyStock?: number | null,
    public onOrderQuantity?: number | null,
    public toOrderQuantity?: number | null,
    public owner?: IOrganizationMember | null,
    public abcIndicator?: IAbcIndicator | null,
    public unitOfMeasure?: IUnitOfMeasure | null,
    public materialType?: IMaterialType | null,
    public materialDiscipline?: IMaterialDiscipline | null,
    public materialCategory?: IMaterialCategory | null,
    public instockType?: IInstockType | null,
    public unspscCode?: IUnspscCode | null,
  ) {
    this.useLife = this.useLife ?? false;
    this.criticalPart = this.criticalPart ?? false;
    this.hazardousMaterial = this.hazardousMaterial ?? false;
  }
}
