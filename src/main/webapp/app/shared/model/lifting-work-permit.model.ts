import { type IWorkPermit } from '@/shared/model/work-permit.model';

export interface ILiftingWorkPermit {
  id?: number;
  liftingPlanNumber?: string;
  loadDescription?: string;
  loadWeightTons?: number;
  liftingEquipment?: string;
  equipmentInspectionValid?: boolean;
  operatorQualified?: boolean;
  riggingInspected?: boolean;
  groundBearingChecked?: boolean;
  exclusionZoneEstablished?: boolean;
  signalPersonName?: string;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  workPermit?: IWorkPermit;
}

export class LiftingWorkPermit implements ILiftingWorkPermit {
  constructor(
    public id?: number,
    public liftingPlanNumber?: string,
    public loadDescription?: string,
    public loadWeightTons?: number,
    public liftingEquipment?: string,
    public equipmentInspectionValid?: boolean,
    public operatorQualified?: boolean,
    public riggingInspected?: boolean,
    public groundBearingChecked?: boolean,
    public exclusionZoneEstablished?: boolean,
    public signalPersonName?: string,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public workPermit?: IWorkPermit,
  ) {
    this.equipmentInspectionValid = this.equipmentInspectionValid ?? false;
    this.operatorQualified = this.operatorQualified ?? false;
    this.riggingInspected = this.riggingInspected ?? false;
    this.groundBearingChecked = this.groundBearingChecked ?? false;
    this.exclusionZoneEstablished = this.exclusionZoneEstablished ?? false;
  }
}
