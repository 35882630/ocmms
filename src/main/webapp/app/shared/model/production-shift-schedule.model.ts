import { type ShiftScheduleStatus } from '@/shared/model/enumerations/shift-schedule-status.model';
import { type IPlantSection } from '@/shared/model/plant-section.model';
import { type IProcessOrder } from '@/shared/model/process-order.model';
import { type IWorkShift } from '@/shared/model/work-shift.model';
export interface IProductionShiftSchedule {
  id?: number;
  scheduleCode?: string;
  workDate?: Date;
  plannedStart?: Date;
  plannedEnd?: Date;
  plannedQuantity?: number | null;
  status?: keyof typeof ShiftScheduleStatus;
  memo?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  workShift?: IWorkShift;
  plantSection?: IPlantSection;
  processOrder?: IProcessOrder | null;
}

export class ProductionShiftSchedule implements IProductionShiftSchedule {
  constructor(
    public id?: number,
    public scheduleCode?: string,
    public workDate?: Date,
    public plannedStart?: Date,
    public plannedEnd?: Date,
    public plannedQuantity?: number | null,
    public status?: keyof typeof ShiftScheduleStatus,
    public memo?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public workShift?: IWorkShift,
    public plantSection?: IPlantSection,
    public processOrder?: IProcessOrder | null,
  ) {}
}
