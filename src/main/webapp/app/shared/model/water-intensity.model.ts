import { type IDashboardSubTopic } from '@/shared/model/dashboard-sub-topic.model';
import { type IPlantSection } from '@/shared/model/plant-section.model';
import { type IUnitOfMeasure } from '@/shared/model/unit-of-measure.model';

export interface IWaterIntensity {
  id?: number;
  resultValue?: number | null;
  dataRecordTime?: Date | null;
  memo?: string | null;
  periodStart?: Date | null;
  periodEnd?: Date | null;
  consumptionM3?: number | null;
  productionQuantity?: number | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  plantSection?: IPlantSection | null;
  uom?: IUnitOfMeasure | null;
  dashboardSubTopic?: IDashboardSubTopic | null;
}

export class WaterIntensity implements IWaterIntensity {
  constructor(
    public id?: number,
    public resultValue?: number | null,
    public dataRecordTime?: Date | null,
    public memo?: string | null,
    public periodStart?: Date | null,
    public periodEnd?: Date | null,
    public consumptionM3?: number | null,
    public productionQuantity?: number | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public plantSection?: IPlantSection | null,
    public uom?: IUnitOfMeasure | null,
    public dashboardSubTopic?: IDashboardSubTopic | null,
  ) {}
}
