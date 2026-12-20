import { type MeterReadingMode } from '@/shared/model/enumerations/meter-reading-mode.model';
import { type UtilityType } from '@/shared/model/enumerations/utility-type.model';
import { type IFunctionalLocation } from '@/shared/model/functional-location.model';
import { type IPlantSection } from '@/shared/model/plant-section.model';
import { type IUnitOfMeasure } from '@/shared/model/unit-of-measure.model';
export interface IUtilityMeter {
  id?: number;
  meterCode?: string;
  name?: string;
  utilityType?: keyof typeof UtilityType;
  serialNumber?: string | null;
  readingMode?: keyof typeof MeterReadingMode;
  multiplier?: number;
  installationDate?: Date | null;
  active?: boolean;
  lastReadingAt?: Date | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  unit?: IUnitOfMeasure;
  plantSection?: IPlantSection | null;
  functionalLocation?: IFunctionalLocation | null;
}

export class UtilityMeter implements IUtilityMeter {
  constructor(
    public id?: number,
    public meterCode?: string,
    public name?: string,
    public utilityType?: keyof typeof UtilityType,
    public serialNumber?: string | null,
    public readingMode?: keyof typeof MeterReadingMode,
    public multiplier?: number,
    public installationDate?: Date | null,
    public active?: boolean,
    public lastReadingAt?: Date | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public unit?: IUnitOfMeasure,
    public plantSection?: IPlantSection | null,
    public functionalLocation?: IFunctionalLocation | null,
  ) {
    this.active = this.active ?? false;
  }
}
