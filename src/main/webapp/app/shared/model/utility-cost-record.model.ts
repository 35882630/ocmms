import { type ICurrency } from '@/shared/model/currency.model';
import { type UtilityCostType } from '@/shared/model/enumerations/utility-cost-type.model';
import { type UtilityType } from '@/shared/model/enumerations/utility-type.model';
import { type IUtilityMeter } from '@/shared/model/utility-meter.model';
export interface IUtilityCostRecord {
  id?: number;
  costRecordCode?: string;
  utilityType?: keyof typeof UtilityType;
  costType?: keyof typeof UtilityCostType;
  periodStart?: Date;
  periodEnd?: Date;
  usageQuantity?: number | null;
  unitPrice?: number | null;
  fixedCharge?: number | null;
  taxAmount?: number | null;
  totalAmount?: number;
  invoiceNumber?: string | null;
  recordedAt?: Date;
  memo?: string | null;
  meter?: IUtilityMeter;
  currency?: ICurrency;
}

export class UtilityCostRecord implements IUtilityCostRecord {
  constructor(
    public id?: number,
    public costRecordCode?: string,
    public utilityType?: keyof typeof UtilityType,
    public costType?: keyof typeof UtilityCostType,
    public periodStart?: Date,
    public periodEnd?: Date,
    public usageQuantity?: number | null,
    public unitPrice?: number | null,
    public fixedCharge?: number | null,
    public taxAmount?: number | null,
    public totalAmount?: number,
    public invoiceNumber?: string | null,
    public recordedAt?: Date,
    public memo?: string | null,
    public meter?: IUtilityMeter,
    public currency?: ICurrency,
  ) {}
}
