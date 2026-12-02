export interface IOrganization {
  id?: number;
  code?: string;
  description?: string | null;
  address?: string | null;
  phone?: string | null;
  mail?: string | null;
  disabled?: boolean | null;
}

export class Organization implements IOrganization {
  constructor(
    public id?: number,
    public code?: string,
    public description?: string | null,
    public address?: string | null,
    public phone?: string | null,
    public mail?: string | null,
    public disabled?: boolean | null,
  ) {
    this.disabled = this.disabled ?? false;
  }
}
