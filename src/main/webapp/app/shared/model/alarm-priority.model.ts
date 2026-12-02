export interface IAlarmPriority {
  id?: number;
  code?: string | null;
  description?: string | null;
}

export class AlarmPriority implements IAlarmPriority {
  constructor(
    public id?: number,
    public code?: string | null,
    public description?: string | null,
  ) {}
}
