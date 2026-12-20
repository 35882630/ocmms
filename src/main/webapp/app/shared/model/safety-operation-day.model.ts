import { type SafetyDayType } from '@/shared/model/enumerations/safety-day-type.model';
export interface ISafetyOperationDay {
  id?: number;
  safetyDayType?: keyof typeof SafetyDayType | null;
  startDay?: Date | null;
  days?: number | null;
  endDay?: Date | null;
  memo?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
}

export class SafetyOperationDay implements ISafetyOperationDay {
  constructor(
    public id?: number,
    public safetyDayType?: keyof typeof SafetyDayType | null,
    public startDay?: Date | null,
    public days?: number | null,
    public endDay?: Date | null,
    public memo?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
  ) {}
}
