import { type IMaintenanceStandard } from '@/shared/model/maintenance-standard.model';

export interface IMaintenanceStandardItem {
  id?: number;
  itemCode?: string;
  sequenceNumber?: number;
  action?: string;
  acceptanceCriteria?: string | null;
  mandatory?: boolean;
  estimatedDurationHours?: number | null;
  standard?: IMaintenanceStandard;
}

export class MaintenanceStandardItem implements IMaintenanceStandardItem {
  constructor(
    public id?: number,
    public itemCode?: string,
    public sequenceNumber?: number,
    public action?: string,
    public acceptanceCriteria?: string | null,
    public mandatory?: boolean,
    public estimatedDurationHours?: number | null,
    public standard?: IMaintenanceStandard,
  ) {
    this.mandatory = this.mandatory ?? false;
  }
}
