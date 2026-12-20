import { type IOverhaulStandard } from '@/shared/model/overhaul-standard.model';

export interface IOverhaulStandardStep {
  id?: number;
  stepCode?: string;
  sequenceNumber?: number;
  name?: string;
  description?: string | null;
  acceptanceCriteria?: string;
  mandatory?: boolean;
  estimatedDurationHours?: number | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  standard?: IOverhaulStandard;
}

export class OverhaulStandardStep implements IOverhaulStandardStep {
  constructor(
    public id?: number,
    public stepCode?: string,
    public sequenceNumber?: number,
    public name?: string,
    public description?: string | null,
    public acceptanceCriteria?: string,
    public mandatory?: boolean,
    public estimatedDurationHours?: number | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public standard?: IOverhaulStandard,
  ) {
    this.mandatory = this.mandatory ?? false;
  }
}
