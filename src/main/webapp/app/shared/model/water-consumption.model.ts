import { type ConsumptionRecordQuality } from '@/shared/model/enumerations/consumption-record-quality.model';
import { type IUnitOfMeasure } from '@/shared/model/unit-of-measure.model';
import { type IUtilityMeter } from '@/shared/model/utility-meter.model';

export interface IWaterConsumption {
  id?: number;
  dataRecordTime?: Date;
  periodStart?: Date;
  periodEnd?: Date;
  previousReading?: number | null;
  currentReading?: number | null;
  consumptionM3?: number;
  recordQuality?: keyof typeof ConsumptionRecordQuality;
  memo?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  meter?: IUtilityMeter;
  unit?: IUnitOfMeasure;
}

export class WaterConsumption implements IWaterConsumption {
  constructor(
    public id?: number,
    public dataRecordTime?: Date,
    public periodStart?: Date,
    public periodEnd?: Date,
    public previousReading?: number | null,
    public currentReading?: number | null,
    public consumptionM3?: number,
    public recordQuality?: keyof typeof ConsumptionRecordQuality,
    public memo?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public meter?: IUtilityMeter,
    public unit?: IUnitOfMeasure,
  ) {}
}
