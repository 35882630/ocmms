import { type MaintenanceIntervalUnit } from '@/shared/model/enumerations/maintenance-interval-unit.model';
import { type MaintenanceStandardStatus } from '@/shared/model/enumerations/maintenance-standard-status.model';
import { type MaintenanceStrategy } from '@/shared/model/enumerations/maintenance-strategy.model';
export interface IMaintenanceStandard {
  id?: number;
  standardCode?: string;
  name?: string;
  version?: number;
  strategy?: keyof typeof MaintenanceStrategy;
  status?: keyof typeof MaintenanceStandardStatus;
  description?: string | null;
  intervalValue?: number | null;
  intervalUnit?: keyof typeof MaintenanceIntervalUnit | null;
  recommendedAction?: string | null;
  validFrom?: Date | null;
  validTo?: Date | null;
  approvedAt?: Date | null;
  notes?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
}

export class MaintenanceStandard implements IMaintenanceStandard {
  constructor(
    public id?: number,
    public standardCode?: string,
    public name?: string,
    public version?: number,
    public strategy?: keyof typeof MaintenanceStrategy,
    public status?: keyof typeof MaintenanceStandardStatus,
    public description?: string | null,
    public intervalValue?: number | null,
    public intervalUnit?: keyof typeof MaintenanceIntervalUnit | null,
    public recommendedAction?: string | null,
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
