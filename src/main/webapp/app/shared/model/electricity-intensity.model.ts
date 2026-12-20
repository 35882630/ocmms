import { type IDashboardSubTopic } from '@/shared/model/dashboard-sub-topic.model';
import { type IPlantSection } from '@/shared/model/plant-section.model';
import { type IUnitOfMeasure } from '@/shared/model/unit-of-measure.model';

export interface IElectricityIntensity {
  id?: number;
  dataRecordTime?: Date | null;
  resultValue?: number | null;
  memo?: string | null;
  periodStart?: Date | null;
  periodEnd?: Date | null;
  consumptionKwh?: number | null;
  productionQuantity?: number | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  plantSection?: IPlantSection | null;
  uom?: IUnitOfMeasure | null;
  dashboardSubTopic?: IDashboardSubTopic | null;
}

export class ElectricityIntensity implements IElectricityIntensity {
  constructor(
    public id?: number,
    public dataRecordTime?: Date | null,
    public resultValue?: number | null,
    public memo?: string | null,
    public periodStart?: Date | null,
    public periodEnd?: Date | null,
    public consumptionKwh?: number | null,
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
