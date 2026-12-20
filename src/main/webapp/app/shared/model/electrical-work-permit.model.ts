import { type IWorkPermit } from '@/shared/model/work-permit.model';

export interface IElectricalWorkPermit {
  id?: number;
  equipmentOrCircuit?: string;
  voltage?: number;
  isolationVerified?: boolean;
  lotoApplied?: boolean;
  absenceOfVoltageVerified?: boolean;
  groundingApplied?: boolean;
  arcFlashPpeAvailable?: boolean;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  workPermit?: IWorkPermit;
}

export class ElectricalWorkPermit implements IElectricalWorkPermit {
  constructor(
    public id?: number,
    public equipmentOrCircuit?: string,
    public voltage?: number,
    public isolationVerified?: boolean,
    public lotoApplied?: boolean,
    public absenceOfVoltageVerified?: boolean,
    public groundingApplied?: boolean,
    public arcFlashPpeAvailable?: boolean,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public workPermit?: IWorkPermit,
  ) {
    this.isolationVerified = this.isolationVerified ?? false;
    this.lotoApplied = this.lotoApplied ?? false;
    this.absenceOfVoltageVerified = this.absenceOfVoltageVerified ?? false;
    this.groundingApplied = this.groundingApplied ?? false;
    this.arcFlashPpeAvailable = this.arcFlashPpeAvailable ?? false;
  }
}
