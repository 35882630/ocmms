export interface IArtemisConfiguration {
  id?: number;
  path?: string | null;
  host?: string | null;
  appKey?: string | null;
  appSecret?: string | null;
  pageSize?: string | null;
  enabled?: boolean | null;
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
  ) {
    this.enabled = this.enabled ?? false;
  }
}
