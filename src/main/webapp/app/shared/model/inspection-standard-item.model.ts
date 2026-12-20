import { type InspectionMethod } from '@/shared/model/enumerations/inspection-method.model';
import { type IInspectionStandard } from '@/shared/model/inspection-standard.model';

export interface IInspectionStandardItem {
  id?: number;
  itemCode?: string;
  itemName?: string;
  inspectionPoint?: string | null;
  inspectionMethod?: keyof typeof InspectionMethod;
  acceptanceCriteria?: string;
  unit?: string | null;
  lowerLimit?: number | null;
  upperLimit?: number | null;
  sequenceNumber?: number;
  mandatory?: boolean;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  standard?: IInspectionStandard;
}

export class InspectionStandardItem implements IInspectionStandardItem {
  constructor(
    public id?: number,
    public itemCode?: string,
    public itemName?: string,
    public inspectionPoint?: string | null,
    public inspectionMethod?: keyof typeof InspectionMethod,
    public acceptanceCriteria?: string,
    public unit?: string | null,
    public lowerLimit?: number | null,
    public upperLimit?: number | null,
    public sequenceNumber?: number,
    public mandatory?: boolean,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public standard?: IInspectionStandard,
  ) {
    this.mandatory = this.mandatory ?? false;
  }
}
