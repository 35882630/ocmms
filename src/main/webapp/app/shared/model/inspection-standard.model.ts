import { type MaintenanceIntervalUnit } from '@/shared/model/enumerations/maintenance-interval-unit.model';
import { type MaintenanceStandardStatus } from '@/shared/model/enumerations/maintenance-standard-status.model';
export interface IInspectionStandard {
  id?: number;
  standardCode?: string;
  name?: string;
  version?: number;
  status?: keyof typeof MaintenanceStandardStatus;
  description?: string | null;
  frequencyValue?: number | null;
  frequencyUnit?: keyof typeof MaintenanceIntervalUnit | null;
  validFrom?: Date | null;
  validTo?: Date | null;
  approvedAt?: Date | null;
  notes?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
}

export class InspectionStandard implements IInspectionStandard {
  constructor(
    public id?: number,
    public standardCode?: string,
    public name?: string,
    public version?: number,
    public status?: keyof typeof MaintenanceStandardStatus,
    public description?: string | null,
    public frequencyValue?: number | null,
    public frequencyUnit?: keyof typeof MaintenanceIntervalUnit | null,
    public validFrom?: Date | null,
    public validTo?: Date | null,
    public approvedAt?: Date | null,
    public notes?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
  ) {}
}
