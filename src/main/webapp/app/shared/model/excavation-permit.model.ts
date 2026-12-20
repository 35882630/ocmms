import { type IWorkPermit } from '@/shared/model/work-permit.model';

export interface IExcavationPermit {
  id?: number;
  depthMeters?: number;
  soilType?: string;
  undergroundUtilitiesLocated?: boolean;
  shoringRequired?: boolean;
  shoringInstalled?: boolean;
  barricadesInstalled?: boolean;
  permitToDigObtained?: boolean;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  workPermit?: IWorkPermit;
}

export class ExcavationPermit implements IExcavationPermit {
  constructor(
    public id?: number,
    public depthMeters?: number,
    public soilType?: string,
    public undergroundUtilitiesLocated?: boolean,
    public shoringRequired?: boolean,
    public shoringInstalled?: boolean,
    public barricadesInstalled?: boolean,
    public permitToDigObtained?: boolean,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public workPermit?: IWorkPermit,
  ) {
    this.undergroundUtilitiesLocated = this.undergroundUtilitiesLocated ?? false;
    this.shoringRequired = this.shoringRequired ?? false;
    this.shoringInstalled = this.shoringInstalled ?? false;
    this.barricadesInstalled = this.barricadesInstalled ?? false;
    this.permitToDigObtained = this.permitToDigObtained ?? false;
  }
}
