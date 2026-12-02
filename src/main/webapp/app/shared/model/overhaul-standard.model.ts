import { type MaintenanceStandardStatus } from '@/shared/model/enumerations/maintenance-standard-status.model';
export interface IOverhaulStandard {
  id?: number;
  standardCode?: string;
  name?: string;
  version?: number;
  status?: keyof typeof MaintenanceStandardStatus;
  scope?: string;
  acceptanceCriteria?: string;
  safetyRequirements?: string | null;
  estimatedDurationHours?: number | null;
  validFrom?: Date | null;
  validTo?: Date | null;
  approvedAt?: Date | null;
  notes?: string | null;
}

export class OverhaulStandard implements IOverhaulStandard {
  constructor(
    public id?: number,
    public standardCode?: string,
    public name?: string,
    public version?: number,
    public status?: keyof typeof MaintenanceStandardStatus,
    public scope?: string,
    public acceptanceCriteria?: string,
    public safetyRequirements?: string | null,
    public estimatedDurationHours?: number | null,
    public validFrom?: Date | null,
    public validTo?: Date | null,
    public approvedAt?: Date | null,
    public notes?: string | null,
  ) {}
}
