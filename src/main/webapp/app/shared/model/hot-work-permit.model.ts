import { type IWorkPermit } from '@/shared/model/work-permit.model';

export interface IHotWorkPermit {
  id?: number;
  activityType?: string;
  fireWatchRequired?: boolean;
  fireWatchName?: string | null;
  fireExtinguisherAvailable?: boolean;
  combustibleMaterialsCleared?: boolean;
  gasTestRequired?: boolean;
  gasTestResult?: number | null;
  fireBlanketUsed?: boolean;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
  workPermit?: IWorkPermit;
}

export class HotWorkPermit implements IHotWorkPermit {
  constructor(
    public id?: number,
    public activityType?: string,
    public fireWatchRequired?: boolean,
    public fireWatchName?: string | null,
    public fireExtinguisherAvailable?: boolean,
    public combustibleMaterialsCleared?: boolean,
    public gasTestRequired?: boolean,
    public gasTestResult?: number | null,
    public fireBlanketUsed?: boolean,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
    public workPermit?: IWorkPermit,
  ) {
    this.fireWatchRequired = this.fireWatchRequired ?? false;
    this.fireExtinguisherAvailable = this.fireExtinguisherAvailable ?? false;
    this.combustibleMaterialsCleared = this.combustibleMaterialsCleared ?? false;
    this.gasTestRequired = this.gasTestRequired ?? false;
    this.fireBlanketUsed = this.fireBlanketUsed ?? false;
  }
}
