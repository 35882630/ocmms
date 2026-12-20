import { type IWorkPermit } from '@/shared/model/work-permit.model';

export interface IConfinedSpacePermit {
  id?: number;
  spaceDescription?: string;
  oxygenPercent?: number;
  combustibleGasPercentLEL?: number;
  toxicGasPpm?: number;
  ventilationProvided?: boolean;
  attendantName?: string;
  rescuePlan?: string;
  isolationVerified?: boolean;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  workPermit?: IWorkPermit;
}

export class ConfinedSpacePermit implements IConfinedSpacePermit {
  constructor(
    public id?: number,
    public spaceDescription?: string,
    public oxygenPercent?: number,
    public combustibleGasPercentLEL?: number,
    public toxicGasPpm?: number,
    public ventilationProvided?: boolean,
    public attendantName?: string,
    public rescuePlan?: string,
    public isolationVerified?: boolean,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public workPermit?: IWorkPermit,
  ) {
    this.ventilationProvided = this.ventilationProvided ?? false;
    this.isolationVerified = this.isolationVerified ?? false;
  }
}
