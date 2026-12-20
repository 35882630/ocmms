import { type IDashboardSubTopic } from '@/shared/model/dashboard-sub-topic.model';
import { type ConsumptionRecordQuality } from '@/shared/model/enumerations/consumption-record-quality.model';
import { type ElectricityType } from '@/shared/model/enumerations/electricity-type.model';
import { type IPlantSection } from '@/shared/model/plant-section.model';
import { type IUnitOfMeasure } from '@/shared/model/unit-of-measure.model';
import { type IUtilityMeter } from '@/shared/model/utility-meter.model';
export interface IElectricityConsumption {
  id?: number;
  dataRecordTime?: Date | null;
  resultValue?: number | null;
  memo?: string | null;
  electricityType?: keyof typeof ElectricityType | null;
  periodStart?: Date | null;
  periodEnd?: Date | null;
  previousReading?: number | null;
  currentReading?: number | null;
  consumptionKwh?: number | null;
  recordQuality?: keyof typeof ConsumptionRecordQuality | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  meter?: IUtilityMeter | null;
  plantSection?: IPlantSection | null;
  uom?: IUnitOfMeasure | null;
  dashboardSubTopic?: IDashboardSubTopic | null;
}

export class ElectricityConsumption implements IElectricityConsumption {
  constructor(
    public id?: number,
    public dataRecordTime?: Date | null,
    public resultValue?: number | null,
    public memo?: string | null,
    public electricityType?: keyof typeof ElectricityType | null,
    public periodStart?: Date | null,
    public periodEnd?: Date | null,
    public previousReading?: number | null,
    public currentReading?: number | null,
    public consumptionKwh?: number | null,
    public recordQuality?: keyof typeof ConsumptionRecordQuality | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public meter?: IUtilityMeter | null,
    public plantSection?: IPlantSection | null,
    public uom?: IUnitOfMeasure | null,
    public dashboardSubTopic?: IDashboardSubTopic | null,
  ) {}
}
