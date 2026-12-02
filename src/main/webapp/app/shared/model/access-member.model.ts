export interface IAccessMember {
  id?: number;
  orgIndexCode?: string | null;
  orgName?: string | null;
  personId?: string | null;
  personName?: string | null;
  inAndOutType?: string | null;
  lastEventTime?: Date | null;
}

export class AccessMember implements IAccessMember {
  constructor(
    public id?: number,
    public orgIndexCode?: string | null,
    public orgName?: string | null,
    public personId?: string | null,
    public personName?: string | null,
    public inAndOutType?: string | null,
    public lastEventTime?: Date | null,
  ) {}
}
