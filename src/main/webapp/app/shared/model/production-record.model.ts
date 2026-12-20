import { type ProductionRecordType } from '@/shared/model/enumerations/production-record-type.model';
import { type IPlantSection } from '@/shared/model/plant-section.model';
import { type IProcessOrder } from '@/shared/model/process-order.model';
import { type IProductionShiftSchedule } from '@/shared/model/production-shift-schedule.model';
import { type IUnitOfMeasure } from '@/shared/model/unit-of-measure.model';
export interface IProductionRecord {
  id?: number;
  recordCode?: string;
  periodStart?: Date;
  periodEnd?: Date;
  productionType?: keyof typeof ProductionRecordType;
  productCode?: string | null;
  productName?: string | null;
  producedQuantity?: number;
  goodQuantity?: number | null;
  scrapQuantity?: number | null;
  recordedAt?: Date;
  memo?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  productionShiftSchedule?: IProductionShiftSchedule | null;
  plantSection?: IPlantSection;
  unit?: IUnitOfMeasure;
  processOrder?: IProcessOrder | null;
}

export class ProductionRecord implements IProductionRecord {
  constructor(
    public id?: number,
    public recordCode?: string,
    public periodStart?: Date,
    public periodEnd?: Date,
    public productionType?: keyof typeof ProductionRecordType,
    public productCode?: string | null,
    public productName?: string | null,
    public producedQuantity?: number,
    public goodQuantity?: number | null,
    public scrapQuantity?: number | null,
    public recordedAt?: Date,
    public memo?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public productionShiftSchedule?: IProductionShiftSchedule | null,
    public plantSection?: IPlantSection,
    public unit?: IUnitOfMeasure,
    public processOrder?: IProcessOrder | null,
  ) {}
}
