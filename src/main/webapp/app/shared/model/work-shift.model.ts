import { type WorkShiftType } from '@/shared/model/enumerations/work-shift-type.model';
export interface IWorkShift {
  id?: number;
  shiftCode?: string;
  name?: string;
  shiftType?: keyof typeof WorkShiftType;
  startTime?: Date;
  endTime?: Date;
  breakMinutes?: number;
  crossesMidnight?: boolean;
  active?: boolean;
}

export class WorkShift implements IWorkShift {
  constructor(
    public id?: number,
    public shiftCode?: string,
    public name?: string,
    public shiftType?: keyof typeof WorkShiftType,
    public startTime?: Date,
    public endTime?: Date,
    public breakMinutes?: number,
    public crossesMidnight?: boolean,
    public active?: boolean,
  ) {
    this.crossesMidnight = this.crossesMidnight ?? false;
    this.active = this.active ?? false;
  }
}
