export interface IArtemisConfiguration {
  id?: number;
  path?: string | null;
  host?: string | null;
  appKey?: string | null;
  appSecret?: string | null;
  pageSize?: string | null;
  enabled?: boolean | null;
  createdBy?: string | null;
  createdDate?: Date | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: Date | null;
}

export class ArtemisConfiguration implements IArtemisConfiguration {
  constructor(
    public id?: number,
    public path?: string | null,
    public host?: string | null,
    public appKey?: string | null,
    public appSecret?: string | null,
    public pageSize?: string | null,
    public enabled?: boolean | null,
    public createdBy?: string | null,
    public createdDate?: Date | null,
    public lastModifiedBy?: string | null,
    public lastModifiedDate?: Date | null,
  ) {
    this.enabled = this.enabled ?? false;
  }
}
