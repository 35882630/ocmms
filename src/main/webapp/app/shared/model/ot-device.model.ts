export interface IOtDevice {
  id?: number;
  description?: string | null;
  name?: string | null;
  ipAddress?: string | null;
  memo?: string | null;
  model?: string | null;
  location?: string | null;
  subnetMask?: string | null;
  userName?: string | null;
  password?: string | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
}

export class OtDevice implements IOtDevice {
  constructor(
    public id?: number,
    public description?: string | null,
    public name?: string | null,
    public ipAddress?: string | null,
    public memo?: string | null,
    public model?: string | null,
    public location?: string | null,
    public subnetMask?: string | null,
    public userName?: string | null,
    public password?: string | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
  ) {}
}
