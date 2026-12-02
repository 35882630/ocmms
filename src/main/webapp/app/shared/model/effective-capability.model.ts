import { type IDashboardSubTopic } from '@/shared/model/dashboard-sub-topic.model';
import { type IUnitOfMeasure } from '@/shared/model/unit-of-measure.model';

export interface IEffectiveCapability {
  id?: number;
  dataRecordTime?: Date | null;
  resultValue?: number | null;
  memo?: string | null;
  uom?: IUnitOfMeasure | null;
  dashboardSubTopic?: IDashboardSubTopic | null;
}

export class EffectiveCapability implements IEffectiveCapability {
  constructor(
    public id?: number,
    public dataRecordTime?: Date | null,
    public resultValue?: number | null,
    public memo?: string | null,
    public uom?: IUnitOfMeasure | null,
    public dashboardSubTopic?: IDashboardSubTopic | null,
  ) {}
}
