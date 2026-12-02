export interface IOnSiteHeadCount {
  id?: number;
  orgIndexCode?: string | null;
  orgGroupName?: string | null;
  orgName?: string | null;
  orgGroupIndexCode?: string | null;
  orgCount?: number | null;
  memo?: string | null;
}

export class OnSiteHeadCount implements IOnSiteHeadCount {
  constructor(
    public id?: number,
    public orgIndexCode?: string | null,
    public orgGroupName?: string | null,
    public orgName?: string | null,
    public orgGroupIndexCode?: string | null,
    public orgCount?: number | null,
    public memo?: string | null,
  ) {}
}
