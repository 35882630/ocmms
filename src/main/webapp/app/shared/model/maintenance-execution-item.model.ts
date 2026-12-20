import { type MaintenanceResultStatus } from '@/shared/model/enumerations/maintenance-result-status.model';
import { type IInspectionStandardItem } from '@/shared/model/inspection-standard-item.model';
import { type IMaintenanceExecution } from '@/shared/model/maintenance-execution.model';
import { type IMaintenanceStandardItem } from '@/shared/model/maintenance-standard-item.model';
import { type IOverhaulStandardStep } from '@/shared/model/overhaul-standard-step.model';
export interface IMaintenanceExecutionItem {
  id?: number;
  sequenceNumber?: number;
  itemName?: string;
  expectedCriteria?: string | null;
  measuredValue?: number | null;
  measuredText?: string | null;
  actualResult?: string | null;
  resultStatus?: keyof typeof MaintenanceResultStatus;
  notes?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  execution?: IMaintenanceExecution;
  inspectionStandardItem?: IInspectionStandardItem | null;
  maintenanceStandardItem?: IMaintenanceStandardItem | null;
  overhaulStandardStep?: IOverhaulStandardStep | null;
}

export class MaintenanceExecutionItem implements IMaintenanceExecutionItem {
  constructor(
    public id?: number,
    public sequenceNumber?: number,
    public itemName?: string,
    public expectedCriteria?: string | null,
    public measuredValue?: number | null,
    public measuredText?: string | null,
    public actualResult?: string | null,
    public resultStatus?: keyof typeof MaintenanceResultStatus,
    public notes?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public execution?: IMaintenanceExecution,
    public inspectionStandardItem?: IInspectionStandardItem | null,
    public maintenanceStandardItem?: IMaintenanceStandardItem | null,
    public overhaulStandardStep?: IOverhaulStandardStep | null,
  ) {}
}
