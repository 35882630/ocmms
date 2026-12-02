import { type SafetyDayType } from '@/shared/model/enumerations/safety-day-type.model';
export interface ISafetyOperationDay {
  id?: number;
  safetyDayType?: keyof typeof SafetyDayType | null;
  startDay?: Date | null;
  days?: number | null;
  endDay?: Date | null;
  memo?: string | null;
}

export class SafetyOperationDay implements ISafetyOperationDay {
  constructor(
    public id?: number,
    public safetyDayType?: keyof typeof SafetyDayType | null,
    public startDay?: Date | null,
    public days?: number | null,
    public endDay?: Date | null,
    public memo?: string | null,
  ) {}
}
