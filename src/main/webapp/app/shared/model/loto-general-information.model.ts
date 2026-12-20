export interface ILotoGeneralInformation {
  id?: number;
  logoUrl?: string | null;
  preparation?: string | null;
  restorationEnergySource?: string | null;
  safetyReminder?: string | null;
  shutdown?: string | null;
  title?: string | null;
  execution?: string | null;
  pointReminder?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
}

export class LotoGeneralInformation implements ILotoGeneralInformation {
  constructor(
    public id?: number,
    public logoUrl?: string | null,
    public preparation?: string | null,
    public restorationEnergySource?: string | null,
    public safetyReminder?: string | null,
    public shutdown?: string | null,
    public title?: string | null,
    public execution?: string | null,
    public pointReminder?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
  ) {}
}
