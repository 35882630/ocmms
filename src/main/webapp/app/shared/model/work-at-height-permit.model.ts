import { type IWorkPermit } from '@/shared/model/work-permit.model';

export interface IWorkAtHeightPermit {
  id?: number;
  workHeightMeters?: number;
  fallProtectionRequired?: boolean;
  fallProtectionInspected?: boolean;
  scaffoldUsed?: boolean;
  scaffoldInspectionValid?: boolean;
  rescuePlan?: string;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  workPermit?: IWorkPermit;
}

export class WorkAtHeightPermit implements IWorkAtHeightPermit {
  constructor(
    public id?: number,
    public workHeightMeters?: number,
    public fallProtectionRequired?: boolean,
    public fallProtectionInspected?: boolean,
    public scaffoldUsed?: boolean,
    public scaffoldInspectionValid?: boolean,
    public rescuePlan?: string,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public workPermit?: IWorkPermit,
  ) {
    this.fallProtectionRequired = this.fallProtectionRequired ?? false;
    this.fallProtectionInspected = this.fallProtectionInspected ?? false;
    this.scaffoldUsed = this.scaffoldUsed ?? false;
    this.scaffoldInspectionValid = this.scaffoldInspectionValid ?? false;
  }
}
